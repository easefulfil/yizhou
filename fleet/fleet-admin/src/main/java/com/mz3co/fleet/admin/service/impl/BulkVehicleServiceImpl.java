package com.mz3co.fleet.admin.service.impl;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mz3co.fleet.admin.exception.ExampleNotAvailiableException;
import com.mz3co.fleet.admin.httpModel.HttpBulkVehicle;
import com.mz3co.fleet.admin.httpModel.HttpCodeLibraryCombox;
import com.mz3co.fleet.admin.httpModel.HttpSearchForm;
import com.mz3co.fleet.admin.service.BulkVehicleFormalService;
import com.mz3co.fleet.admin.service.BulkVehicleService;
import com.mz3co.fleet.admin.service.ContactService;
import com.mz3co.fleet.admin.service.CostsService;
import com.mz3co.fleet.admin.service.EmployeeService;
import com.mz3co.fleet.admin.service.MileagePriceService;
import com.mz3co.fleet.admin.service.MileageService;
import com.mz3co.fleet.admin.service.VehicleSevice;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.admin.util.FleetConst;
import com.mz3co.fleet.admin.util.FleetUtils;
import com.mz3co.fleet.admin.util.UserLoginSessionUtil;
import com.mz3co.fleet.dataaccess.dao.BulkVehicleFormalMapper;
import com.mz3co.fleet.dataaccess.dao.BulkVehicleMapper;
import com.mz3co.fleet.dataaccess.dao.ContactMapper;
import com.mz3co.fleet.dataaccess.dao.CostsMapper;
import com.mz3co.fleet.dataaccess.dao.TrackingLogMapper;
import com.mz3co.fleet.dataaccess.dao.VehicleMapper;
import com.mz3co.fleet.dataaccess.model.BulkVehicle;
import com.mz3co.fleet.dataaccess.model.BulkVehicleExample;
import com.mz3co.fleet.dataaccess.model.BulkVehicleFormal;
import com.mz3co.fleet.dataaccess.model.Contact;
import com.mz3co.fleet.dataaccess.model.Costs;
import com.mz3co.fleet.dataaccess.model.CostsExample;
import com.mz3co.fleet.dataaccess.model.Mileage;
import com.mz3co.fleet.dataaccess.model.MileagePrice;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.dataaccess.model.Van;
import com.mz3co.fleet.dataaccess.model.VanExample;
import com.mz3co.fleet.dataaccess.model.VanTask;
import com.mz3co.fleet.dataaccess.model.Vehicle;
import com.mz3co.fleet.page.Page;
import com.mz3co.fleet.util.TrackingLogCode;

/**
 * @author Best_ 2015年11月26日 下午11:20:33
 */
@Service
public class BulkVehicleServiceImpl implements BulkVehicleService {
	@Autowired
	private BulkVehicleMapper bulkVehicleMapper;
	@Autowired
	private BulkVehicleFormalService bulkVehicleFormalService;
	@Autowired
	private TrackingLogMapper trackingLogMapper;
	@Autowired
	private BulkVehicleFormalMapper bulkVehicleFormalMapper;

	@Autowired
	private CostsService costsService;
	@Autowired
    private CostsMapper costsMapper;

	@Autowired
	private ContactMapper contactMapper;
	@Autowired
	private VehicleMapper vehicleMapper;

	@Autowired
	private VehicleSevice vehicleSevice;

	@Autowired
	private ContactService contactService;

	@Autowired
	private MileageService mileageService;

	@Autowired
	private MileagePriceService mileagePriceService;

	@Autowired
	private HttpSession session;

	@Autowired
	private EmployeeService employeeService;

	@Transactional
	public String autoCalculateCost(BigDecimal ids[]) {

		if (ids == null || ids.length == 0)
			return "没有可计算费用的总单！";

		StringBuffer calculateResult = new StringBuffer("");

		List<BulkVehicle> bulkVehicleList = this._getBulkVehicles(ids);

		for (BulkVehicle bulkVehicle : bulkVehicleList) {

			// 审核后不能自动计算费用
			if (!StringUtils.isEmpty(bulkVehicle.getCheckSign())
					&& bulkVehicle.getCheckSign().equals("是")) {
				calculateResult.append("总单ID：" + bulkVehicle.getId()
						+ "已审核，运费未计算！/n");
				continue;

			}

			if (StringUtils.isEmpty(bulkVehicle.getVehicleNo())) {
				calculateResult.append("总单ID：" + bulkVehicle.getId()
						+ "没有分配车辆，运费未计算！/n");
				continue;
			}

			this._calculateCost(bulkVehicle, calculateResult);

		}

		return calculateResult.length() == 0 ? "费用计算完成" : calculateResult
				.toString();
	}

	// 计算费用

	private void _calculateCost(BulkVehicle bulkVehicle,
			StringBuffer calculateResult) {
		/*
		 * 运费计算公式，收 实际吨位（吨位） = 数量 / 件吨比 费用 = 公里数 * 计费吨位 * 单价
		 */

		if (!this._doCalculate(bulkVehicle, calculateResult))
			return;

	}

	// 根据总单，计算运价费用
	private boolean _doCalculate(BulkVehicle bulkVehicle,
			StringBuffer calculateResult) {

		Mileage mileage = this._getMileage(bulkVehicle);

		if (mileage == null) {
			calculateResult.append("总单ID：" + bulkVehicle.getId()
					+ "，没有找到相应的里程表数据，自动计算失败！");
			return false;
		}

		// 包括里程和运价的对象列表
		List<MileagePrice> mpList = mileagePriceService
				.getMileagePriceByMileageId(DateHandler.strToDate(
						bulkVehicle.getStartTime(), "yyyy-MM-dd"), mileage
						.getId());

		if (mpList == null || mpList.size() < 1) {
			calculateResult.append("总单ID：" + bulkVehicle.getId()
					+ "，没有找到相应的运价信息，自动计算失败！");
			return false;
		}
		DecimalFormat df = new DecimalFormat("#0.00");
		DecimalFormat df0 = new DecimalFormat("#0");

		BigDecimal scale = new BigDecimal(mileage.getScale());
		
		// float baseTon = Float.parseFloat(mileage.getBaseTon()); // 保底吨位
//		float scale = Float.parseFloat(mileage.getScale()); // 件吨比

		for (MileagePrice mp : mpList) {
			Costs cost = new Costs();
			
			if(StringUtils.isEmpty(bulkVehicle.getAmount())){
				calculateResult.append("总单ID：" + "数量为空，没有找到相应的运价信息，自动计算失败！");
				continue;
				
			}else
				bulkVehicle.setAmount(StringUtils.remove(bulkVehicle.getAmount(),","));
	
			BigDecimal  ton = new BigDecimal(bulkVehicle.getAmount());
			BigDecimal  taskMileage = new BigDecimal(mp.getMiles());
			BigDecimal  costRate = new BigDecimal(mp.getPrice());
	
			
//			float amount = Float.parseFloat(bulkVehicle.getAmount());
//			float taskMileage = Float.parseFloat(mp.getMiles()); //
//			float costRate = Float.parseFloat(mp.getPrice()); //
//			float ton = amount;// (amount / scale);
			// < baseTon ? baseTon
			// : (amount / scale);

			// 运费
			BigDecimal costMoney = ton.multiply(taskMileage).multiply(costRate);
//			float costMoney = ton * taskMileage * costRate;
			String money = "";

			// 计算应收，中烟费用
			if ("中烟".equals(mp.getPriceType())) {
				cost.setFleetName(bulkVehicle.getClientName());
				cost.setInExp("收");
				cost.setCostName("带货费");
				
				//四舍五入保留小数点后2位
//				BigDecimal cm = new BigDecimal(Float.toString(costMoney));
				money = df.format(costMoney.setScale(2, BigDecimal.ROUND_HALF_UP).floatValue());

				bulkVehicle.setCarryRate(costRate.toString());

				bulkVehicle.setMoney(money);

			} else{
				// 获取车辆类型
				Vehicle vehicle = vehicleSevice.getByPrimaryKey(new BigDecimal(
						bulkVehicle.getVehicleNo()));

				if ("驾驶员".equals(mp.getPriceType())) {

				
			
				// 如果是不是自有车辆， 不需要计算司机 应付工资（费用）
				if (!"是".equals(vehicle.getIsDhy()))
					continue;

				Long contactId = FleetConst.getContact("司机",
						bulkVehicle.getDriverName());

				if (contactId == null) {
					calculateResult.append("散货ID：" + bulkVehicle.getId()
							+ "，没有找到对应的司机，付司机工资自动计算失败！");
					return false;
				}

				cost.setFleetName(contactId + "");
				cost.setInExp("付");
				cost.setCostName("工资");
				
				
				//乘以司机的系数
				costMoney = this._caculateDriverCost(bulkVehicle,costMoney, calculateResult);
				if( costMoney.compareTo(new BigDecimal(-1)) == 0)
					continue;

				//四舍五入取整
//				BigDecimal cm = new BigDecimal(Float.toString(costMoney));
				money =df0.format( costMoney.setScale(0, BigDecimal.ROUND_HALF_UP).floatValue());

				bulkVehicle.setCarryRateOut(costRate.toString());

				bulkVehicle.setMilesOut(mp.getMiles());
				bulkVehicle.setMoneyOut(money);

			} else if ("外部结算".equals(mp.getPriceType())) {// 计算外部车队(运输公司) 应付费用

				
				// 如果是自有车辆， 不需要计算外部结算费用（费用）
				if ("是".equals(vehicle.getIsDhy()))
					continue;

				
				// 根据客户，进行+-设置
				Contact contact = contactService.getByPrimaryKey(Long
						.parseLong(bulkVehicle.getFleetName()));

				if (contact.getCostChange() == null
						|| contact.getCostChange().longValue() == 0)
					;
				else
					costMoney = costMoney.subtract( new BigDecimal(contact.getCostChange()));

				cost.setFleetName(contact.getId() + "");
				cost.setInExp("付");
				cost.setCostName("带货费");
				
				
				//四舍五入保留小数点后2位
//				BigDecimal cm = new BigDecimal(Float.toString(costMoney));
				money = df.format(costMoney.setScale(2, BigDecimal.ROUND_HALF_UP).floatValue());


				bulkVehicle.setCarryRateOut(costRate.toString());
				bulkVehicle.setMilesOut(mp.getMiles());
				bulkVehicle.setMoneyOut(money);

			} else
				continue;
			 }

			//CaculateCostId 计算费用的ID
			cost.setCaculateCostId(bulkVehicle.getId());
			cost.setFeeRate(mp.getPrice());
			cost.setCostMoney(money);
			cost.setHappenDate(DateHandler.strToDate(bulkVehicle.getStartTime(),"yyyy-MM-dd"));  //
			cost.setRemark("自动导入");
			cost.setCheckFlag("0");
			cost.setDelStatus((short) 0);
			cost.setBusinessId(bulkVehicle.getId());
			cost.setBusinessType("bulkVehicle");
			cost.setVehicleId(new BigDecimal(bulkVehicle.getVehicleNo()));
			cost.setIsCarry((short) 0);
			cost.setIsFormal((short) 0);
			
			//插入或更新自动计算费用
			costsService.insertOrUpdateCosts(cost, UserLoginSessionUtil
					.getLoginEmployeeName(session, employeeService));
				
			
			bulkVehicle.setMiles(mp.getMiles());
			bulkVehicle.setTon(ton.toString());

		}

		// 根据更新厢车总单表信息
		return this.update(bulkVehicle, UserLoginSessionUtil
				.getLoginEmployeeName(session, employeeService));
	}
	
	private BigDecimal _caculateDriverCost(BulkVehicle bulkVehicle,BigDecimal costMoney,
			StringBuffer calculateResult){
		
	
		// 通过司机的运价率计算司机的工资,为散货司机运价率
		String driverCostRate = FleetConst.getCodeLibraryText(354,
				new BigDecimal("356"));

		if (StringUtils.isEmpty(driverCostRate)) {
			calculateResult.append("总单ID：" + bulkVehicle.getId()
					+ "，没有找到司机运价率，司机工资自动计算失败！");
			return new BigDecimal(-1);
		}

		try {
			return costMoney.multiply(new BigDecimal(driverCostRate.trim()));
			
			
		} catch (Exception e) {
			e.printStackTrace();
			calculateResult.append("司机运价率不规范，计算失败！");
			return new BigDecimal(-1);
		}
	}


	// 根据总单信息，获取里程表信息
	private Mileage _getMileage(BulkVehicle bulkVehicle) {
		Mileage mileage = new Mileage();

		mileage.setVehicleType("散货");
		mileage.setStartAddr(bulkVehicle.getStartAddr());
		mileage.setEndAddr(bulkVehicle.getEndAddr());

		// mileage.setIsPin(vanTask.getUnloadCode());
		// mileage.setScatterOrTray(vanTask.getTransportType());

		return mileageService.getMileage(mileage);
	}

	private List<BulkVehicle> _getBulkVehicles(BigDecimal ids[]) {

		BulkVehicleExample example = new BulkVehicleExample();
		example.or().andIdIn(Arrays.asList(ids));
		List<BulkVehicle> bulkVehicleList = bulkVehicleMapper
				.selectByExample(example);

		return bulkVehicleList;
	}

	@Override
	public BulkVehicle insertNull(String employeeName, String businessType) {
		BulkVehicle bulkVehicle = new BulkVehicle();
		// 这里需要处理
		if (businessType.equals("bulkVehicle")) {// 拖卡业务类型时间为第二天
			bulkVehicle.setStartTime(DateHandler.dateToStr(
					DateHandler.addDay(new Date(), 1), "yyyy-MM-dd HH:mm:ss"));
		} else {// 带货时间为当天
			bulkVehicle.setStartTime(DateHandler.dateToStr(new Date(),
					"yyyy-MM-dd HH:mm:ss"));
		}

		bulkVehicle.setEditTime(DateHandler.dateToStr(new Date(),
				"yyyy-MM-dd HH:mm:ss"));
		bulkVehicle.setBusinessType(businessType);
		bulkVehicle.setDelStatus((short) 0);
		if (bulkVehicleMapper.insert(bulkVehicle) != 1)
			return null;
		bulkVehicle.setId(bulkVehicleMapper.selectMaxId());
		return bulkVehicle;
	}

	@Override
	public boolean insert(BulkVehicle bulkVehicle, String employeeName) {
		bulkVehicle.setStartTime(DateHandler.dateToStr(
				DateHandler.addDay(new Date(), 1), "yyyy-MM-dd HH:mm:ss"));
		bulkVehicle.setEditTime(DateHandler.dateToStr(new Date(),
				"yyyy-MM-dd HH:mm:ss"));

		bulkVehicle.setDelStatus((short) 0);
		// 记录日志
		if (this.doTracking(bulkVehicle, employeeName)
				&& bulkVehicleMapper.insert(bulkVehicle) == 1)
			return true;

		return false;
	}

	@Override
	public boolean update(BulkVehicle bulkVehicle, String employeeName) {
		bulkVehicle.setMoneyTotal("");// 修改运费重新计算“中烟”、“大红鹰”收的费用

		// 如有更新或记录日志失败即返回
		return this.doTracking(bulkVehicle, employeeName)
				&& bulkVehicleMapper.updateByPrimaryKeySelective(bulkVehicle) == 1 ? true
				: false;

	}

	@Override
	public boolean update(BulkVehicle bulkVehicle, String employeeName,
			boolean isReject) {
		bulkVehicle.setMoneyTotal("");// 修改运费重新计算“中烟”、“大红鹰”收的费用
		// 驳回记录
		TrackingLog trackingLog = new TrackingLog();
		// 根据id
		trackingLog.setBusinessId(bulkVehicle.getId());
		// 散货
		trackingLog.setType(TrackingLogCode.TYPE[2]);
		// 操作人
		trackingLog.setEmployeeName(employeeName);
		// 审核
		trackingLog.setOprate("驳回");
		// 日志类型:总单运单
		trackingLog.setTag(TrackingLogCode.TAG[2]);
		// 完成
		trackingLog.setStatus(TrackingLogCode.STATUS[0]);
		trackingLog.setTime(new Date());
		trackingLog.setStatus(TrackingLogCode.STATUS[0]);
		return trackingLogMapper.insert(trackingLog) == 1
				&& bulkVehicleMapper.updateByPrimaryKeySelective(bulkVehicle) == 1;
	}

	private boolean doTracking(BulkVehicle bulkVehicle, String employeeName) {

		TrackingLog trackingLog = this.createTrackingLog(bulkVehicle,
				employeeName);
		if (trackingLog == null || trackingLog.getOprate() == null
				|| "".equals(trackingLog.getOprate()))
			return true;

		return trackingLogMapper.insert(trackingLog) == 1 ? true : false;
	}

	private TrackingLog createTrackingLog(BulkVehicle bulkVehicle,
			String employeeName) {
		TrackingLog trackingLog = new TrackingLog();

		// 根据id
		trackingLog.setBusinessId(bulkVehicle.getId());
		// trackingLog.setBusinessId(containerMapper.selectMaxId());

		// 散货
		trackingLog.setType(TrackingLogCode.TYPE[2]);
		// 操作人
		trackingLog.setEmployeeName(employeeName);

		trackingLog.setTime(new Date());
		trackingLog.setStatus(TrackingLogCode.STATUS[0]);
		// 日志类型:总单
		trackingLog.setTag(TrackingLogCode.TAG[0]);
		// 记录 录单
		if (bulkVehicle.getId() == null) {
			trackingLog.setOprate(TrackingLogCode.CONTAINER_OPRATE[0]);

			trackingLog.setRemark("");
			return trackingLog;
		}

		BulkVehicle oldBulkVehicle = bulkVehicleMapper
				.selectByPrimaryKey(bulkVehicle.getId());

		String oprate = "";
		String remark = "";

		if (!"".equals(bulkVehicle.getBoxNo())) {
			// 录箱号
			if (oldBulkVehicle.getBoxNo() == null)
				oprate = TrackingLogCode.CONTAINER_OPRATE[1];
			// 修改箱号
			else if (!bulkVehicle.getBoxNo().equals(oldBulkVehicle.getBoxNo())) {

				oprate = TrackingLogCode.CONTAINER_OPRATE[2];
				remark = "修改前箱号:" + oldBulkVehicle.getBoxNo();
			}
		}

		if (!"".equals(bulkVehicle.getSealNo())) {

			// 录封号
			if (oldBulkVehicle.getSealNo() == null)
				oprate += " " + TrackingLogCode.CONTAINER_OPRATE[3];
			// 修改封号
			else if (!bulkVehicle.getSealNo()
					.equals(oldBulkVehicle.getSealNo())) {
				oprate += " " + TrackingLogCode.CONTAINER_OPRATE[4];

				remark += " " + "修改前封号:" + oldBulkVehicle.getSealNo();
			}
		}

		if (!"".equals(bulkVehicle.getBillNo())) {
			// 录提单号
			if (oldBulkVehicle.getBillNo() == null)
				oprate += " " + TrackingLogCode.CONTAINER_OPRATE[5];

			// 修改提单号
			else if (!bulkVehicle.getBillNo()
					.equals(oldBulkVehicle.getBillNo())) {
				oprate += " " + TrackingLogCode.CONTAINER_OPRATE[6];
				remark += " " + "修改前提单号:" + oldBulkVehicle.getBillNo();
			}

		}
		trackingLog.setOprate(oprate);

		trackingLog.setRemark(remark);

		return trackingLog;
	}

	@Override
	public boolean updateOfCheckBy(String id, String employeeName) {
		BulkVehicle bulkVehicle = bulkVehicleMapper
				.selectByPrimaryKey(new BigDecimal(id));
		if (bulkVehicle == null)
			return true;
		bulkVehicle.setCheckSign("是");
		TrackingLog trackingLog = new TrackingLog();
		// 根据id
		trackingLog.setBusinessId(bulkVehicle.getId());
		// 散货
		trackingLog.setType(TrackingLogCode.TYPE[2]);
		// 操作人
		trackingLog.setEmployeeName(employeeName);
		// 审核
		trackingLog.setOprate(TrackingLogCode.CONTAINER_OPRATE[12]);
		// 日志类型:总单运单
		trackingLog.setTag(TrackingLogCode.TAG[2]);
		// 完成
		trackingLog.setStatus(TrackingLogCode.STATUS[0]);
	
		trackingLog.setTime(new Date());
		trackingLog.setStatus(TrackingLogCode.STATUS[0]);
	
		if (trackingLogMapper.insert(trackingLog) != 1)
			return false;
	
		BulkVehicleFormal bulkVehicleFormal = new BulkVehicleFormal();
	
		BeanUtils.copyProperties(bulkVehicle, bulkVehicleFormal);
	
		bulkVehicleFormal.setId(null);
	
		bulkVehicleFormal.setBusinessId(bulkVehicle.getId());
	
		bulkVehicleFormalService.insertAndCosts(bulkVehicleFormal);
	
		bulkVehicleMapper.updateByPrimaryKeySelective(bulkVehicle);
	
		return true;
	}

	@Override
	public boolean delete(BulkVehicle bulkVehicle) {
		//删除总单对应的费用--fqm
    	CostsExample example = new CostsExample();
		com.mz3co.fleet.dataaccess.model.CostsExample.Criteria criteria = example.createCriteria();
		criteria.andDelStatusEqualTo((short)0).andBusinessIdEqualTo(bulkVehicle.getId()).andBusinessTypeEqualTo("bulkVehicle");
		List<Costs> list = costsMapper.selectByExample(example);
		for(Costs cost : list){
		    cost.setDelStatus((short) 1);
		    costsMapper.updateByPrimaryKeySelective(cost);
		}

		bulkVehicle.setDelStatus((short) 1);
		bulkVehicleMapper.updateByPrimaryKeySelective(bulkVehicle);

		return bulkVehicleMapper.updateByPrimaryKeySelective(bulkVehicle) == 1 ? true
				: false;
	}

	@Override
	public Map<String, Object> getByPage(HttpSearchForm bulkVehicleSearchForm,
			Integer pageSize, Integer pageNow) {
		String option = bulkVehicleSearchForm.getQueryOption();
		String timeQueryOption = bulkVehicleSearchForm.getTimeQueryOption();
		String queryText = bulkVehicleSearchForm.getQueryText();
		String StartTime = bulkVehicleSearchForm.getStartTime();
		String timeStart = bulkVehicleSearchForm.getTimeStart();
		String timeEnd = bulkVehicleSearchForm.getTimeEnd();
		String businessType = bulkVehicleSearchForm.getBusinessType();
		Map<String, Object> map = new HashMap<String, Object>();
		BulkVehicleExample example = null;
		try {
			example = FleetUtils.getFleetGenericExample(option,
					timeQueryOption, queryText, businessType,
					BulkVehicleExample.class, contactMapper, vehicleMapper,
					StartTime, timeStart, timeEnd);
			int totalRecords = bulkVehicleMapper.countByExample(example);
			Page page = new Page();
			if (pageSize == 0 && pageNow == 0) {
				page.setBegin(0);
				page.setEnd(totalRecords);
			} else {
				page.setBegin((pageNow - 1) * pageSize);
				page.setEnd(pageNow * pageSize);
			}

			example.setPage(page);

			JsonConfig config = new JsonConfig();
			config.setIgnoreDefaultExcludes(false);
			config.registerJsonValueProcessor(Date.class,
					new DateJsonValueProcessor("yyyy-MM-dd"));

			List<BulkVehicle> bulkVehicleList = bulkVehicleMapper
					.selectByExample(example);

			List<HttpBulkVehicle> httpBulkVehicleList = new ArrayList<HttpBulkVehicle>();
			for (BulkVehicle bulkVehicle : bulkVehicleList) {// httpBulkVehicle增加返回字段，前端通过formatter将对应的id映射到新增的字段上
				HttpBulkVehicle httpBuv = new HttpBulkVehicle();
				BeanUtils.copyProperties(bulkVehicle, httpBuv);
				if (bulkVehicle.getFleetName() != null) {
					Contact contact = FleetConst.CONTACT_ID_MAP.get(new Long(
							bulkVehicle.getFleetName()));
					httpBuv.setFleetNameTxt(contact.getCname());
				}
				if (bulkVehicle.getClientName() != null) {
					Contact contact = FleetConst.CONTACT_ID_MAP.get(new Long(
							bulkVehicle.getClientName()));
					httpBuv.setClientNameTxt(contact.getCname());
				}
				if (bulkVehicle.getVehicleNo() != null) {
					Vehicle vehicle = FleetConst.VEHICLE_ID_MAP
							.get(new BigDecimal(bulkVehicle.getVehicleNo()));
					httpBuv.setVehicleNoTxt(vehicle.getVehicleNo());
				}
				httpBulkVehicleList.add(httpBuv);
			}
			JSONArray resultArray = JSONArray.fromObject(httpBulkVehicleList,
					config);
			map.put("rows", resultArray);
			map.put("total", totalRecords);
		} catch (Exception e) {
			if (!(e instanceof ExampleNotAvailiableException)) {
				e.printStackTrace();
			}
			map.put("rows", new JSONArray());
			map.put("total", "0");
		}
		return map;
	}

	// 判断是否是数字字符串
	public boolean isNumeric(String str) {
		for (int i = 0; i < str.length(); i++) {
			if (!Character.isDigit(str.charAt(i))) {
				return false;
			}
		}
		return true;
	}

	public BulkVehicle getByPrimaryKey(BigDecimal id) {
		// TODO Auto-generated method stub
		return bulkVehicleMapper.selectByPrimaryKey(id);
	}

	@Override
	public BulkVehicle getByBusinessKey(BigDecimal businessId) {
		BulkVehicleExample example = new BulkVehicleExample();
		BulkVehicleExample.Criteria criteria = example.createCriteria();
		criteria.andIdEqualTo(businessId);
		List<BulkVehicle> list = bulkVehicleMapper.selectByExample(example);
		BigDecimal id = list.get(0).getId();
		return bulkVehicleMapper.selectByPrimaryKey(id);
	}

	/**
	 * 审核检查，根据指定月份，查询存在为审核记录的日期
	 */
	@Override
	public Map<String, Integer> auditCheck(String option, String businessType) {

		Map<String, Integer> returnMap = new HashMap<String, Integer>();
		BulkVehicleExample example = new BulkVehicleExample();
		BulkVehicleExample.Criteria criteria = example.createCriteria();

		// 设置查询的截止月份
		String startDate = DateHandler.dateToStr(
				DateHandler.strToDate(option, "yyyy-MM"), "yyyy-MM");
		String endDate = DateHandler.dateToStr(DateHandler.addMonth(
				DateHandler.strToDate(option, "yyyy-MM"), 1), "yyyy-MM");

		criteria.andStartTimeBetween(startDate, endDate);
		criteria.andCheckSignIsNull();
		criteria.andBusinessTypeEqualTo(businessType).andDelStatusEqualTo(
				(short) 0);
		// example.setOrderByClause("order by Start_time asc");

		List<BulkVehicle> list = bulkVehicleMapper.selectByExample(example);

		for (BulkVehicle bulkVehicle : list) {

			String StartTime = convertStartTimeToJSCalendarFormat(bulkVehicle
					.getStartTime());
			// 设置未审核的记录数
			Integer uncheckedCount = returnMap.get(StartTime) == null ? 1
					: ((Integer) returnMap.get(StartTime) + 1);
			returnMap.put(StartTime, uncheckedCount);
		}
		return returnMap;
	}

	private String convertStartTimeToJSCalendarFormat(String StartTime) {
		Date date = DateHandler.strToDate(StartTime, "yyyy-MM-dd");
		Calendar calender = Calendar.getInstance();
		calender.setTime(date);
		return calender.get(Calendar.YEAR) + ","
				+ (calender.get(Calendar.MONTH) + 1) + ","
				+ calender.get(Calendar.DATE);
	}

	public boolean update2(BulkVehicle bulkVehicle, String employeeName) {
		if (!this.doTracking(bulkVehicle, employeeName))
			return false;
		return bulkVehicleMapper.updateByPrimaryKeySelective(bulkVehicle) == 1 ? true
				: false;
	}

	@Override
	public BigDecimal convertIdtoBusinessId(BigDecimal id) {
		BulkVehicle bulkVehicle = bulkVehicleMapper.selectByPrimaryKey(id);
		return bulkVehicle == null ? null : bulkVehicle.getId();
	}

	public JSONArray getBulkVehicleCosts(String businessIds) {
		// if(businessIds==null || businessIds.equals("")){
		// return null;
		// }
		// String[] businessIdA = businessIds.split(",");
		// List<BigDecimal> bList = new ArrayList<BigDecimal>();
		// for(String b :businessIdA){
		// bList.add(new BigDecimal(b));
		// }
		// CostsExample example = new CostsExample();
		// com.mz3co.fleet.dataaccess.model.CostsExample.Criteria criteria =
		// example.createCriteria();
		// criteria.andBusinessIdIn(bList);
		// criteria.andCarryIdEqualTo(new BigDecimal(0));
		// criteria.andDelStatusEqualTo((short)0);
		// List<Costs> getBulkVehicleCostsList =
		// costmapper.selectByExample(example);
		// JsonConfig config = new JsonConfig();
		// config.setIgnoreDefaultExcludes(false);
		// config.registerJsonValueProcessor(Date.class, new
		// DateJsonValueProcessor("yyyy-MM-dd"));
		return this.getBulkVehicleCosts(businessIds);// JSONArray.fromObject(getBulkVehicleCostsList,
														// config);

	}

	@Transactional
	@Override
	public boolean delete(List<String> ids) {
		for (String eachId : ids) {
			if (!NumberUtils.isDigits(eachId)) {
				return false;
			}
			BulkVehicle bulkVehicle = getByPrimaryKey(new BigDecimal(eachId));
			if (!delete(bulkVehicle)) {
				return false;
			}
		}
		return true;
	}

	public boolean updateOfCheckBy(BigDecimal id, String employeeName,
			boolean isCheckSigned) {
		BulkVehicle bulkVehicle = bulkVehicleMapper.selectByPrimaryKey(id);
		if (bulkVehicle == null)
			return false;
		bulkVehicle.setCheckSign(isCheckSigned ? "是" : "否");
		return bulkVehicleMapper.updateByPrimaryKeySelective(bulkVehicle) == 1;
	}

	@Transactional
	public boolean updateOfCheckBy(List<BigDecimal> ids, String employeeName,
			boolean isCheckSigned) {
		for (BigDecimal eachId : ids) {
			if (!updateOfCheckBy(eachId, employeeName, isCheckSigned)) {
				return false;
			}
		}
		return true;
	}

	@Override
	public JSONArray getCosts(String businessIds) {
		// if(businessIds==null || businessIds.equals("")){
		// return null;
		// }
		// String[] businessIdA = businessIds.split(",");
		// List<BigDecimal> bList = new ArrayList<BigDecimal>();
		// for(String b :businessIdA){
		// bList.add(new BigDecimal(b));
		// }
		// CostsExample example = new CostsExample();
		// com.mz3co.fleet.dataaccess.model.CostsExample.Criteria criteria =
		// example.createCriteria();
		// criteria.andBusinessIdIn(bList);
		// criteria.andCarryIdEqualTo(new BigDecimal(0));
		// criteria.andDelStatusEqualTo((short)0);
		// List<Costs> getCostsList = costmapper.selectByExample(example);
		// JsonConfig config = new JsonConfig();
		// config.setIgnoreDefaultExcludes(false);
		// config.registerJsonValueProcessor(Date.class, new
		// DateJsonValueProcessor("yyyy-MM-dd"));
		return costsService.getCostsByBusinessIds(businessIds);
	}

	@Override
	public boolean isCostChecked(String businessId) {
		// if(businessId==null || businessId.equals("")){
		// return true;
		// }
		// CostsExample example = new CostsExample();
		// com.mz3co.fleet.dataaccess.model.CostsExample.Criteria criteria =
		// example.createCriteria();
		// criteria.andBusinessIdEqualTo(new BigDecimal(businessId));
		// //criteria.andCarryIdEqualTo(new BigDecimal(0));
		// criteria.andDelStatusEqualTo((short)0);
		//
		// List<Costs> getContainerCostsList =
		// costmapper.selectByExample(example);
		// for(Costs cost : getContainerCostsList){
		// if(cost.getCheckFlag().equals("1")){
		// return true;
		// }
		// }
		return costsService.isCostChecked(businessId);
	}

	@Override
	public BulkVehicle getByBillNo ( String billNo ) {

		BulkVehicleExample example = new BulkVehicleExample();
		example.or().andBillNoEqualTo(billNo);


		List<BulkVehicle> bulkVehicleList = bulkVehicleMapper
				.selectByExample(example);

		if(bulkVehicleList ==null ||bulkVehicleList.size() ==0)

			return null;
		else
			return bulkVehicleList.get(0);
	}
}
