package com.mz3co.fleet.admin.service.impl;

import java.math.BigDecimal;
import java.math.MathContext;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mz3co.fleet.admin.service.ContactService;
import com.mz3co.fleet.admin.service.CostsService;
import com.mz3co.fleet.admin.service.EmployeeService;
import com.mz3co.fleet.admin.service.MileagePriceService;
import com.mz3co.fleet.admin.service.MileageService;
import com.mz3co.fleet.admin.service.VanTaskService;
import com.mz3co.fleet.admin.service.VehicleSevice;
import com.mz3co.fleet.admin.util.FleetConst;
import com.mz3co.fleet.admin.util.UserLoginSessionUtil;
import com.mz3co.fleet.dataaccess.dao.TrackingLogMapper;
import com.mz3co.fleet.dataaccess.dao.VanMapper;
import com.mz3co.fleet.dataaccess.dao.VanTaskMapper;
import com.mz3co.fleet.dataaccess.model.Contact;
import com.mz3co.fleet.dataaccess.model.Costs;
import com.mz3co.fleet.dataaccess.model.Mileage;
import com.mz3co.fleet.dataaccess.model.MileagePrice;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.dataaccess.model.Van;
import com.mz3co.fleet.dataaccess.model.VanExample;
import com.mz3co.fleet.dataaccess.model.VanTask;
import com.mz3co.fleet.dataaccess.model.VanTaskExample;
import com.mz3co.fleet.dataaccess.model.VanTaskExample.Criteria;
import com.mz3co.fleet.dataaccess.model.Vehicle;
import com.mz3co.fleet.util.TrackingLogCode;

@Service
public class VanTaskServiceImpl implements VanTaskService {

	@Autowired
	private VanTaskMapper vanTaskMapper;

	@Autowired
	private VanMapper vanMapper;

	@Autowired
	private MileageService mileageService;

	@Autowired
	private VehicleSevice vehicleSevice;

	@Autowired
	private CostsService costsService;

	@Autowired
	private ContactService contactService;

	@Autowired
	private MileagePriceService mileagePriceService;

	@Autowired
	private TrackingLogMapper trackingLogMapper;

	@Autowired
	private HttpSession session;

	@Autowired
	private EmployeeService employeeService;

	@Transactional
	public String autoCalculateCost(BigDecimal ids[]) {

		if (ids == null || ids.length == 0)
			return "没有可计算费用的任务！";

		StringBuffer calculateResult = new StringBuffer("");

		List<Van> vanList = this._getVans(ids);

		// List<MileageDictionary> dics = mileageDictionaryMapper
		// .selectByExample(mileageDictionaryExample);
		for (Van van : vanList) {

			// 审核后不能自动计算费用
			if (!StringUtils.isEmpty(van.getCheckSign())
					&& van.getCheckSign().equals("是")) {
				calculateResult.append("总单ID：" + van.getId() + "已审核，运费未计算！/n");
				continue;

			}

			List<VanTask> vanTaskList = this._getVanTasks(van.getId());

			// 没有任务
			if (vanTaskList.size() < 1) {
				calculateResult.append("总单ID：" + van.getId() + "没有任务，运费未计算！/n");
				continue;
			}

			if (StringUtils.isEmpty(van.getVehicleNo())) {
				calculateResult.append("总单ID：" + van.getId()
						+ "没有分配车辆，运费未计算！/n");
				continue;
			}
			
			
			this._calculateCost(van, vanTaskList, calculateResult, this._isPinChe(vanTaskList) ?"是":"否");

//			// 按拼车计算
//			if (this._isPinChe(vanTaskList))
//				this._calculatePinCost(van, vanTaskList, calculateResult,);
//
//				
//			else
//				// 按不拼车计算
//				this._calculateUnPinCost(van, vanTaskList.get(0),
//						calculateResult);
		}

		return StringUtils.isEmpty(calculateResult.toString()) ? "费用自动计算完成"
				: calculateResult.toString();
	}
	
	
	/**
	 * 厢车里有多个任务的，计算他是整车还是拼车，应该是按下面的要求的
		1.看‘运输单号’如果一致就按照整车计算，不一致按拼车计算；
		2.如果‘目的地’一致‘运输单号’不一致，按照整车计算；
	 * @param vanTaskList
	 * @return
	 */
	
	private boolean _isPinChe(List<VanTask> vanTaskList){
		
		if(vanTaskList.size() == 1)
			return false;
		
		Set<String> transportBillSet = new HashSet<String>();
		
		Set<String> unloadNameSet = new HashSet<String>();
		
		for (VanTask vanTask : vanTaskList) {

			transportBillSet.add(vanTask.getTransportBill());
			
			unloadNameSet.add(vanTask.getUnloadName());

		}
		
		//运单一致，按整车，不拼车
		if(transportBillSet.size() == 1)
			return false;
		else{
			
			if(unloadNameSet.size() == 1)
				return false;
			else
				return true;
		}
			
		
		
		
	}
	
	/**
	 * 
		 * 运费计算公式，收 实际吨位（吨位） = 数量 / 件吨比 计费吨位（仅用于计算产值） = 实际吨位 > 保底 ? 实际吨位 : 保底 费用
		 * = 公里数 * 计费吨位 * 单价
	 * @param van
	 * @param vanTaskList
	 * @param calculateResult
	 * @param isPinChe
	 */
	// 计算拼车费用
	private void _calculateCost(Van van, List<VanTask> vanTaskList,
			StringBuffer calculateResult,String isPinChe) {

		StringBuffer businessCompany = new StringBuffer();
		
		DecimalFormat df = new DecimalFormat("#0.00");
		
		DecimalFormat df1 = new DecimalFormat("#0.0");

//		float realMilage = 0;
//		float realTon = 0;
//		float amount = 0;
//		float outputValue = 0;
		
		BigDecimal realMilage = new BigDecimal(0);
		BigDecimal realTon = new BigDecimal(0);
		BigDecimal amount = new BigDecimal(0);
		BigDecimal outputValue = new BigDecimal(0);
		

		for (VanTask vanTask : vanTaskList) {
			vanTask.setUnloadCode(isPinChe);

			this._doCalculate(van, vanTask, calculateResult);
			
			realMilage = realMilage.add(new BigDecimal(vanTask.getTaskMileage() == null?"0":vanTask.getTaskMileage()));
			realTon = realTon.add(new BigDecimal(vanTask.getTaskTon() == null?"0":vanTask.getTaskTon().toString()));
			amount = amount.add(new BigDecimal(vanTask.getAmount() == null?"0":vanTask.getAmount()));
			outputValue = outputValue.add(new BigDecimal(vanTask.getTaskOutput() == null?"0":vanTask.getTaskOutput()));
			
			
//			realMilage = realMilage +Float.parseFloat(vanTask.getTaskMileage() == null?"0":vanTask.getTaskMileage());
//			realTon = realTon +Float.parseFloat(vanTask.getTaskTon()== null?"0":vanTask.getTaskTon().toString());
//			amount = amount +Float.parseFloat(vanTask.getAmount() == null?"0":vanTask.getAmount());
//			outputValue = outputValue +Float.parseFloat(vanTask.getTaskOutput() ==null?"0":vanTask.getTaskOutput());

			businessCompany.append(vanTask.getUnloadName()).append(" ")
					.append(vanTask.getAmount()).append(" ");

		}
	
		
		van.setRealMileage(df.format(realMilage));
		van.setRealTon(df1.format(realTon));
		van.setRealPiece(df.format(amount));
		van.setOutputValue(df.format(outputValue));

		van.setBusinessCompany(businessCompany.toString());

		vanMapper.updateByPrimaryKeySelective(van);

	}

	
	

//	// 计算不拼车费用
//
//	private void _calculateUnPinCost(Van van, VanTask vanTask,
//			StringBuffer calculateResult) {
//		// 否 为不拼车
//		vanTask.setUnloadCode("否");
//
//		/*
//		 * 运费计算公式，收 实际吨位（吨位） = 数量 / 件吨比 计费吨位（仅用于计算产值） = 实际吨位 > 保底 ? 实际吨位 : 保底 费用
//		 * = 公里数 * 计费吨位 * 单价
//		 */
//		if (!this._doCalculate(van, vanTask, calculateResult))
//			return;
//
//
//		DecimalFormat df = new DecimalFormat("#0.00");
//		
//		StringBuffer businessCompany = new StringBuffer();
//
//		// 修改总单表信息
//		businessCompany.append(vanTask.getUnloadName()).append(" ")
//				.append(vanTask.getAmount()).append(" ");
//
//		van.setBusinessCompany(businessCompany.toString());
//
//		
//		van.setRealMileage(vanTask.getTaskMileage());
//
//		van.setRealTon(df.format(vanTask.getTaskTon()==null?"0":vanTask.getTaskTon().floatValue()));
//		van.setRealPiece(vanTask.getAmount());
//		van.setOutputValue(vanTask.getTaskOutput());
//
//		vanMapper.updateByPrimaryKeySelective(van);
//
//	}
//
//	// 计算拼车费用
//	private void _calculatePinCost(Van van, List<VanTask> vanTaskList,
//			StringBuffer calculateResult) {
//
//		StringBuffer businessCompany = new StringBuffer();
//		
//		DecimalFormat df = new DecimalFormat("#0.00");
//
//		double realMilage = 0;
//		double realTon = 0;
//		double amount = 0;
//		double outputValue = 0;
//		
//
//		for (VanTask vanTask : vanTaskList) {
//			vanTask.setUnloadCode("是");
//
//			this._doCalculate(van, vanTask, calculateResult);
//			
//			realMilage = realMilage +Double.parseDouble(vanTask.getTaskMileage() == null?"0":vanTask.getTaskMileage());
//			realTon = realTon +Double.parseDouble(vanTask.getTaskTon()== null?"0":vanTask.getTaskTon().toString());
//			amount = amount +Double.parseDouble(vanTask.getAmount() == null?"0":vanTask.getAmount());
//			outputValue = outputValue +Double.parseDouble(vanTask.getTaskOutput() ==null?"0":vanTask.getTaskOutput());
//
//			businessCompany.append(vanTask.getUnloadName()).append(" ")
//					.append(vanTask.getAmount()).append(" ");
//
//		}
//	
//		
//		van.setRealMileage(df.format(realMilage));
//		van.setRealTon(df.format(realTon));
//		van.setRealPiece(df.format(amount));
//		van.setOutputValue(df.format(outputValue));
//
//		van.setBusinessCompany(businessCompany.toString());
//
//		vanMapper.updateByPrimaryKeySelective(van);
//
//	}

	// 根据任务，运价信息计算费用
	private boolean _doCalculate(Van van, VanTask vanTask,
			StringBuffer calculateResult) {

		Mileage mileage = this._getMileage(vanTask);

		if (mileage == null) {
			calculateResult.append("总单ID：" + van.getId()
					+ "，没有找到相应的里程表数据，自动计算失败！");
			return false;
		}

		// 包括里程和运价的对象列表
		List<MileagePrice> mpList = mileagePriceService
				.getMileagePriceByMileageId(vanTask.getStartDate(),
						mileage.getId());

		if (mpList == null || mpList.size() < 1) {
			calculateResult.append("总单ID：" + van.getId()
					+ "，没有找到相应的运价信息，自动计算失败！");
			return false;

		}
		DecimalFormat df = new DecimalFormat("#0.00");
		DecimalFormat df0 = new DecimalFormat("#0");

		BigDecimal baseTon = new BigDecimal(mileage.getBaseTon());
		BigDecimal scale = new BigDecimal(mileage.getScale());
//		float baseTon = Float.parseFloat(mileage.getBaseTon()); // 保底吨位
//		float scale = Float.parseFloat(mileage.getScale()); // 件吨比
		
		for (MileagePrice mp : mpList) {
			Costs cost = new Costs();
			
			
			if(StringUtils.isEmpty(vanTask.getAmount())){
				calculateResult.append("总单ID：" + van.getId() +",数量为空，没有找到相应的运价信息，自动计算失败！");
				
				
				continue;
				
			}else
				vanTask.setAmount(StringUtils.remove(vanTask.getAmount(),","));
			
			BigDecimal  amount = new BigDecimal(vanTask.getAmount());
			BigDecimal  taskMileage = new BigDecimal(mp.getMiles());
			BigDecimal  costRate = new BigDecimal(mp.getPrice());
			
			
//			BigDecimal   = new BigDecimal();
			
//			float amount = Float.parseFloat(vanTask.getAmount());
//			
//			float taskMileage = Float.parseFloat(mp.getMiles()); // 中烟里程
//			float costRate = Float.parseFloat(mp.getPrice()); //
//			BigDecimal   = new BigDecimal();
			BigDecimal ton = amount.divide(scale, MathContext.DECIMAL64).compareTo(baseTon) <0 ? baseTon
					: (amount.divide(scale, MathContext.DECIMAL64)  );
			//四舍五入保留小数点后1位
			ton = ton.setScale(1, BigDecimal.ROUND_HALF_UP);
			
//			//四舍五入保留小数点后1位
//			BigDecimal b = new BigDecimal(ton);
//			ton = b.setScale(1, BigDecimal.ROUND_HALF_UP).floatValue();
//			
				
			// 运费
//			float costMoney = ton * taskMileage * costRate;
			
			BigDecimal costMoney = ton.multiply(taskMileage).multiply(costRate);
			String money = "";
			

			// 计算应收，中烟费用
			if ("中烟".equals(mp.getPriceType())) {
				cost.setFleetName(van.getClientCode());
				cost.setInExp("收");
				cost.setCostName("带货费");
				vanTask.setCostRate(costRate);
				
				//四舍五入保留小数点后2位
//				BigDecimal cm = new BigDecimal(Float.toString(costMoney));
				money = df.format(costMoney.setScale(2, BigDecimal.ROUND_HALF_UP).floatValue());
			
				vanTask.setTaskOutput(money);
				
				vanTask.setTaskMileage(mp.getMiles());
			} else {
				// 获取车辆类型
				Vehicle vehicle = vehicleSevice.getByPrimaryKey(new BigDecimal(
						van.getVehicleNo()));

				
				if ("驾驶员".equals(mp.getPriceType())) {

				
				// 如果是不是自有车辆， 不需要计算司机 应付工资（费用）
				if (!"是".equals(vehicle.getIsDhy()))
					continue;

				if (StringUtils.isEmpty(van.getDriverCode())) {
					calculateResult.append("总单ID：" + van.getId()
							+ "，没有找到相应的司机ID，自动计算失败！");
					continue;
				}
				cost.setFleetName(van.getDriverCode());
				cost.setInExp("付");
				cost.setCostName("工资");
				
				//乘以司机的系数
				costMoney = this._caculateDriverCost(van,costMoney, calculateResult);
				if( costMoney.compareTo(new BigDecimal("-1")) == 0)
					continue;
			
				//四舍五入保留小数点后2位
//				BigDecimal cm = new BigDecimal(Float.toString(costMoney));
				money  = df0.format(costMoney.setScale(0, BigDecimal.ROUND_HALF_UP).floatValue());
				
				vanTask.setStandardRate(costRate);
				vanTask.setStandardOutput(money);

			} else if ("外部结算".equals(mp.getPriceType())) {// 计算外部车队(运输公司) 应付费用
				
				if ("是".equals(vehicle.getIsDhy()))
					continue;
				
				// 根据客户，进行+-设置
				Contact contact = contactService.getByPrimaryKey(Long
						.parseLong(van.getTransportCompany()));

				if (contact.getCostChange() == null
						|| contact.getCostChange().longValue() == 0)
					;
				else
					costMoney = costMoney.subtract(new BigDecimal( contact.getCostChange())) ;
				
				//四舍五入保留小数点后2位
//				BigDecimal cm = new BigDecimal(Float.toString(costMoney));
				money =df0.format( costMoney.setScale(0, BigDecimal.ROUND_HALF_UP).floatValue());

				 
				cost.setFleetName(van.getTransportCompany());
				cost.setInExp("付");
				cost.setCostName("带货费");
				vanTask.setStandardRate(costRate);
				vanTask.setStandardOutput(money);

			} else
				continue;
			 
				
				vanTask.setStandardMileage(mp.getMiles());
			}

			// caculateCostId 为总单ID
			cost.setCaculateCostId(vanTask.getId());
	
			cost.setFeeRate(mp.getPrice());
			cost.setCostMoney(money);
			cost.setHappenDate(van.getTransportDate());//
			cost.setRemark("自动导入");
			cost.setCheckFlag("0");
			cost.setDelStatus((short) 0);
			cost.setBusinessId(van.getId());
			cost.setBusinessType("van");
			cost.setVehicleId(new BigDecimal(van.getVehicleNo()));
			cost.setIsCarry((short) 0);
			cost.setIsFormal((short) 0);
			
			//插入或更新自动计算费用
			costsService.insertOrUpdateCosts(cost, UserLoginSessionUtil
					.getLoginEmployeeName(session, employeeService));
	
			
			vanTask.setTaskTon(ton);
			

		}

		// 根据更新厢车任务表信息
		return this.update(vanTask);
	}
	
	private BigDecimal _caculateDriverCost(Van van,BigDecimal costMoney,
			StringBuffer calculateResult){
		
	
		// 通过司机的运价率计算司机的工资,为散货司机运价率
		String driverCostRate = FleetConst.getCodeLibraryText(354,
				new BigDecimal("360"));

		if (StringUtils.isEmpty(driverCostRate)) {
			calculateResult.append("总单ID：" + van.getId()
					+ "，没有找到司机运价率，司机工资自动计算失败！");
			return new BigDecimal("-1");
		}

		try {
			return costMoney.multiply(new BigDecimal(driverCostRate.trim())) ;//* Float.parseFloat(driverCostRate.trim());
			
			
		} catch (Exception e) {
			e.printStackTrace();
			calculateResult.append("司机运价率不规范，计算失败！");
			return new BigDecimal("-1");
		}
	}

	// 根据任务信息，获取里程表信息
	private Mileage _getMileage(VanTask vanTask) {
		Mileage mileage = new Mileage();

		mileage.setVehicleType("厢车");
		mileage.setStartAddr(vanTask.getStartFrom());
		mileage.setEndAddr(vanTask.getUnloadName());

		//装运类型（托盘、拼车）为null 或是否拼车时 不做自动计算，
		if(StringUtils.isEmpty(vanTask.getUnloadCode()) || StringUtils.isEmpty(vanTask.getTransportType()))
			return null;
		
		mileage.setIsPin(vanTask.getUnloadCode());
		mileage.setScatterOrTray(vanTask.getTransportType());

		return mileageService.getMileage(mileage);
	}

	private List<Van> _getVans(BigDecimal ids[]) {

		VanExample example = new VanExample();
		example.or().andIdIn(Arrays.asList(ids));
		List<Van> vanList = vanMapper.selectByExample(example);

		return vanList;
	}

	private List<VanTask> _getVanTasks(BigDecimal vanId) {

		VanTaskExample example = new VanTaskExample();
		
		
		example.createCriteria().andBusinessIdEqualTo(vanId).andDelStatusEqualTo(Short.valueOf("0"));//0 未删除的任务
		
		List<VanTask> vanTaskList = vanTaskMapper.selectByExample(example);

		return vanTaskList;
	}

	@Override
	public boolean update(VanTask vanTask) {

		if (!this.doTracking(vanTask, UserLoginSessionUtil
				.getLoginEmployeeName(session, employeeService)))
			return false;

		int f = vanTaskMapper.updateByPrimaryKeySelective(vanTask);
		BigDecimal busid = vanTaskMapper.selectByPrimaryKey(vanTask.getId())
				.getBusinessId();
		this.companyCal(busid);
		return f == 1 ? true : false;
	}

	private boolean doTracking(VanTask vanTask, String employeeName) {

		TrackingLog trackingLog = new TrackingLog();

		// 根据id
		trackingLog.setBusinessId(vanTask.getBusinessId());
		// 厢车
		trackingLog.setType(TrackingLogCode.TYPE[1]);
		// 操作人
		trackingLog.setEmployeeName(employeeName);

		trackingLog.setTime(new Date());
		trackingLog.setStatus(TrackingLogCode.STATUS[0]);

		/*
		 * // 录带货 if (vanTask.getId() == null) {
		 * 
		 * trackingLog.setOprate(TrackingLogCode.CONTAINERCARRY_OPRATE[0]);
		 * trackingLog.setRemark("运费" + vanTask.getMoney);
		 * 
		 * return trackingLogMapper.insert(trackingLog) == 1 ? true : false; }
		 * 
		 * VanTask oldcontainer = this.getByPrimaryKey(vanTask .getId());
		 * 
		 * if (oldcontainer != null && !"".equals(containerCarry.getMoney())) {
		 * // 录运费 if (oldcontainer.getMoney() == null ||
		 * "".equals(oldcontainer.getMoney()))
		 * trackingLog.setOprate(TrackingLogCode.CONTAINERCARRY_OPRATE[1]); //
		 * 修改运费 else if
		 * (!containerCarry.getMoney().equals(oldcontainer.getMoney())) {
		 * trackingLog.setOprate(TrackingLogCode.CONTAINERCARRY_OPRATE[2]);
		 * trackingLog.setRemark("修改前的运费是:" + oldcontainer.getMoney());
		 * 
		 * }
		 * 
		 * }
		 */
		return trackingLogMapper.insert(trackingLog) == 1 ? true : false;

	}

	@Override
	public boolean insert(VanTask vanTask) {

		if (!this.doTracking(vanTask, UserLoginSessionUtil
				.getLoginEmployeeName(session, employeeService)))
			return false;

		vanTask.setDelStatus((short) 0); // ����
		int f = vanTaskMapper.insert(vanTask);
		this.companyCal(vanTask.getBusinessId());
		return f == 1 ? true : false;
	}

	@Override
	public boolean delete(VanTask vanTask) {

		vanTask.setDelStatus((short) 1);
		int f = vanTaskMapper.updateByPrimaryKeySelective(vanTask);
		BigDecimal busid = vanTaskMapper.selectByPrimaryKey(vanTask.getId())
				.getBusinessId();
		this.companyCal(busid);

		return f == 1 ? true : false;
	}

	@Override
	public void companyCal(BigDecimal id) {
		Van van = vanMapper.selectByPrimaryKey(id);
		StringBuffer businessCompany = new StringBuffer();
		VanTaskExample example = new VanTaskExample();
		example.or().andBusinessIdEqualTo(id).andDelStatusEqualTo((short) 0);
		List<VanTask> tasks = vanTaskMapper.selectByExample(example);
		for (VanTask t : tasks) {
			businessCompany.append(t.getUnloadName()).append(" ")
					.append(t.getAmount()).append(" ");
		}
		van.setBusinessCompany(businessCompany.toString());
		vanMapper.updateByPrimaryKeySelective(van);
		return;
	}

	@Override
	public List<VanTask> getVanTaskByBusinessId(BigDecimal businessId) {

		VanTaskExample example = new VanTaskExample();
		Criteria criteria = example.createCriteria();
		criteria.andBusinessIdEqualTo(businessId);
		criteria.andDelStatusNotEqualTo((short) 1);
		List<VanTask> list = vanTaskMapper.selectByExample(example);
		return list;
	}

	@Override
	public VanTask getByPrimaryKey(BigDecimal id) {
		// TODO Auto-generated method stub
		return vanTaskMapper.selectByPrimaryKey(id);
	}

}
