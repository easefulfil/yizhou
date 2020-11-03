package com.mz3co.fleet.admin.service.impl;
import java.math.BigDecimal;
import java.math.MathContext;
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
import com.mz3co.fleet.admin.httpModel.HttpContainer;
import com.mz3co.fleet.admin.httpModel.HttpSearchForm;
import com.mz3co.fleet.admin.service.ContactService;
import com.mz3co.fleet.admin.service.ContainerFormalService;
import com.mz3co.fleet.admin.service.ContainerService;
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
import com.mz3co.fleet.dataaccess.dao.ContactMapper;
import com.mz3co.fleet.dataaccess.dao.ContainerMapper;
import com.mz3co.fleet.dataaccess.dao.CostsMapper;
import com.mz3co.fleet.dataaccess.dao.TrackingLogMapper;
import com.mz3co.fleet.dataaccess.dao.VehicleMapper;
import com.mz3co.fleet.dataaccess.model.BulkVehicle;
import com.mz3co.fleet.dataaccess.model.BulkVehicleExample;
import com.mz3co.fleet.dataaccess.model.Contact;
import com.mz3co.fleet.dataaccess.model.Container;
import com.mz3co.fleet.dataaccess.model.ContainerExample;
import com.mz3co.fleet.dataaccess.model.ContainerExample.Criteria;
import com.mz3co.fleet.dataaccess.model.ContainerFormal;
import com.mz3co.fleet.dataaccess.model.Costs;
import com.mz3co.fleet.dataaccess.model.CostsExample;
import com.mz3co.fleet.dataaccess.model.Mileage;
import com.mz3co.fleet.dataaccess.model.MileagePrice;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.dataaccess.model.Vehicle;
import com.mz3co.fleet.page.Page;
import com.mz3co.fleet.util.TrackingLogCode;
@Service
public class ContainerServiceImpl implements ContainerService {
    @Autowired
    private ContainerMapper containerMapper;
    @Autowired
    private TrackingLogMapper trackingLogMapper;
    @Autowired
    private ContainerFormalService containerFormalService;
    @Autowired
    private CostsMapper costmapper;
    @Autowired
    private CostsMapper costsMapper;
    @Autowired
    private ContactMapper contactMapper;
    @Autowired
    private VehicleMapper vehicleMapper;
    
    @Autowired
	private CostsService costsService;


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
	
    @Override
    public Container insertNull(String employeeName,String businessType) {
        Container container = new Container();
        if(businessType.equals("container")){//拖卡业务类型时间为第二天
            container.setStartTime(DateHandler.dateToStr(
                    DateHandler.addDay(new Date(), 1), "yyyy-MM-dd HH:mm:ss").replaceAll("\\s(.*)", " 08:00:00"));
        }else {//带货时间为当天
            container.setStartTime(DateHandler.dateToStr(new Date(), "yyyy-MM-dd HH:mm:ss").replaceAll("\\s(.*)", " 08:00:00"));
        }
        container.setEditTime(DateHandler.dateToStr(new Date(),
                "yyyy-MM-dd HH:mm:ss"));
        container.setBusinessType(businessType);
        container.setDelStatus((short) 0);
        if (containerMapper.insert(container) != 1)
            return null;
        container.setId(containerMapper.selectMaxId());
        return container;
    }
    @Override
    public boolean insert(Container container,String employeeName) {
        container.setStartTime(DateHandler.dateToStr(
                DateHandler.addDay(new Date(), 1), "yyyy-MM-dd HH:mm:ss"));
        container.setEditTime(DateHandler.dateToStr(new Date(),
                "yyyy-MM-dd HH:mm:ss"));

        container.setDelStatus((short) 0);
        // 记录日志
        if(this.doTracking(container, employeeName) && containerMapper.insert(container) ==1)
            return true;

        return false;
    }
    @Override
    public boolean update(Container container, String employeeName) {
        container.setMoneyTotal("");//修改运费重新计算“中烟”、“大红鹰”收的费用
        // 如有更新或记录日志失败即返回
        return this.doTracking(container, employeeName)
                && containerMapper.updateByPrimaryKeySelective(container) == 1 ? true
                : false;
    }
    @Override
    public boolean update(Container container, String employeeName, boolean isReject) {
        container.setMoneyTotal("");//修改运费重新计算“中烟”、“大红鹰”收的费用
        //驳回记录
        TrackingLog trackingLog = new TrackingLog();
        // 根据id
        trackingLog.setBusinessId(container.getId());
        // 集卡
        trackingLog.setType(TrackingLogCode.TYPE[0]);
        // 操作人
        trackingLog.setEmployeeName(employeeName);
        // 审核
        trackingLog.setOprate("驳回");
        //日志类型:总单运单
        trackingLog.setTag(TrackingLogCode.TAG[2]);
        // 完成
        trackingLog.setStatus(TrackingLogCode.STATUS[0]);
        trackingLog.setTime(new Date());
        trackingLog.setStatus(TrackingLogCode.STATUS[0]);
        
        //不产生录单记录
        return trackingLogMapper.insert(trackingLog) == 1 && containerMapper.updateByPrimaryKeySelective(container) == 1;
    }
    @Override
    public boolean updateOfCheckBy(String id, String employeeName) {
        Container container = containerMapper
                .selectByPrimaryKey(new BigDecimal(id));
        if (container == null)
            return true;
        container.setCheckSign("是");
        TrackingLog trackingLog = new TrackingLog();
        // 根据id
        trackingLog.setBusinessId(container.getId());
        // 集卡
        trackingLog.setType(TrackingLogCode.TYPE[0]);
        // 操作人
        trackingLog.setEmployeeName(employeeName);
        // 审核
        trackingLog.setOprate(TrackingLogCode.CONTAINER_OPRATE[12]);
        //日志类型:总单运单
        trackingLog.setTag(TrackingLogCode.TAG[2]);
        // 完成
        trackingLog.setStatus(TrackingLogCode.STATUS[0]);
        trackingLog.setTime(new Date());
        trackingLog.setStatus(TrackingLogCode.STATUS[0]);
        if (trackingLogMapper.insert(trackingLog) != 1)
            return false;
        ContainerFormal containerFormal = new ContainerFormal();
        BeanUtils.copyProperties(container, containerFormal);
        containerFormal.setId(null);
        containerFormal.setBusinessId(container.getId());
        containerFormalService.insertAndCosts(containerFormal);
        containerMapper.updateByPrimaryKeySelective(container);
        return true;
    }
    private boolean doTracking(Container container, String employeeName) {
        TrackingLog trackingLog = this.createTrackingLog(container,
                employeeName);
        if (trackingLog == null || trackingLog.getOprate() == null || "".equals(trackingLog.getOprate()))
            return true;
        return trackingLogMapper.insert(trackingLog) == 1 ? true : false;
    }

    /**
     * 创建箱单跟踪的日志
     *
     * @param container
     * @return
     */
    private TrackingLog createTrackingLog(Container container,
                                          String employeeName) {
        TrackingLog trackingLog = new TrackingLog();
        // 根据id
        trackingLog.setBusinessId(container.getId());
        //trackingLog.setBusinessId(containerMapper.selectMaxId());
        // 集卡
        trackingLog.setType(TrackingLogCode.TYPE[0]);
        // 操作人
        trackingLog.setEmployeeName(employeeName);
        trackingLog.setTime(new Date());
        trackingLog.setStatus(TrackingLogCode.STATUS[0]);
        //日志类型:总单
        trackingLog.setTag(TrackingLogCode.TAG[0]);
        // 记录 录单
        if (container.getId() == null) {
            trackingLog.setOprate(TrackingLogCode.CONTAINER_OPRATE[0]);

            trackingLog.setRemark("");
            return trackingLog;
        }

        Container oldContainer = containerMapper.selectByPrimaryKey(container
                .getId());

        String oprate = "";
        String remark = "";

        if (!"".equals(container.getBoxNo())) {
            // 录箱号
            if (oldContainer.getBoxNo() == null)
                oprate = TrackingLogCode.CONTAINER_OPRATE[1];
                // 修改箱号
            else if (!container.getBoxNo().equals(oldContainer.getBoxNo())) {

                oprate = TrackingLogCode.CONTAINER_OPRATE[2];
                remark = "修改前箱号:" + oldContainer.getBoxNo();
            }
        }

        if (!"".equals(container.getSealNo())) {

            // 录封号
            if (oldContainer.getSealNo() == null)
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[3];
                // 修改封号
            else if (!container.getSealNo().equals(oldContainer.getSealNo())) {
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[4];

                remark += " " + "修改前封号:" + oldContainer.getSealNo();
            }
        }

        if (!"".equals(container.getBillNo())) {
            // 录提单号
            if (oldContainer.getBillNo() == null)
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[5];

                // 修改提单号
            else if (!container.getBillNo().equals(oldContainer.getBillNo())) {
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[6];
                remark += " " + "修改前提单号:" + oldContainer.getBillNo();
            }

        }
        trackingLog.setOprate(oprate);

        trackingLog.setRemark(remark);

        return trackingLog;
    }
    @Override
    public boolean delete(Container container) {
    	//删除总单对应的费用--fqm
    	CostsExample example = new CostsExample();
		com.mz3co.fleet.dataaccess.model.CostsExample.Criteria criteria = example.createCriteria();
		//查询运单录入的、运单ID等于当前的ID的所有未删除的数据
		criteria.andDelStatusEqualTo((short)0).andBusinessIdEqualTo(container.getId()).andBusinessTypeEqualTo("container");
		List<Costs> list = costsMapper.selectByExample(example);
		for(Costs cost : list){
		    cost.setDelStatus((short) 1);
		    costsMapper.updateByPrimaryKeySelective(cost);
		}

        container.setDelStatus((short) 1);
        containerMapper.updateByPrimaryKeySelective(container);
        return containerMapper.updateByPrimaryKeySelective(container) == 1 ? true : false;
    }

    @Override
    public Map<String, Object> getByPage(HttpSearchForm containerSearchForm, Integer pageSize, Integer pageNow) {
        String option = containerSearchForm.getQueryOption();
        String timeOption = containerSearchForm.getTimeQueryOption();
        String queryText = containerSearchForm.getQueryText();
        String StartTime = containerSearchForm.getStartTime();
        String timeStart = containerSearchForm.getTimeStart();
        String timeEnd = containerSearchForm.getTimeEnd();
        String businessType = containerSearchForm.getBusinessType();
        
        Map<String, Object> map = new HashMap<String, Object>();
        
        ContainerExample example = null;
        try {
            example = FleetUtils.getFleetGenericExample(option, timeOption, queryText, businessType,
                    ContainerExample.class, contactMapper, vehicleMapper, StartTime, timeStart, timeEnd);
            int totalRecords = containerMapper.countByExample(example);
            example.setOrderByClause(" id desc");
            Page page = new Page();
            if(pageSize == 0 && pageNow == 0){
            	page.setBegin(0);
                page.setEnd(totalRecords);
            }else{
            	page.setBegin((pageNow - 1) * pageSize);
                page.setEnd(pageNow * pageSize);
            }
            
            example.setPage(page);

            JsonConfig config = new JsonConfig();
            config.setIgnoreDefaultExcludes(false);
            config.registerJsonValueProcessor(Date.class,
                    new DateJsonValueProcessor("yyyy-MM-dd"));

            List<Container> containerList = containerMapper
                    .selectByExample(example);

            List<HttpContainer> httpContainerList = new ArrayList<HttpContainer>();
            for(Container con:containerList){//httpContainer增加返回字段，前端通过formatter将对应的id映射到新增的字段上
                HttpContainer httpCon=new HttpContainer();
                BeanUtils.copyProperties(con, httpCon);
                if(con.getFleetName()!=null){
                    Contact contact= FleetConst.CONTACT_ID_MAP.get(new Long(con.getFleetName()));
                    
                    httpCon.setFleetNameTxt(contact==null?"":contact.getCname());
                }
                if(con.getClientName()!=null){
                    Contact contact=FleetConst.CONTACT_ID_MAP.get(new Long(con.getClientName()));
                    httpCon.setClientNameTxt(contact==null?"":contact.getCname());
                }
                if(con.getVehicleNo()!=null){
                    Vehicle vehicle= FleetConst.VEHICLE_ID_MAP.get(new BigDecimal(con.getVehicleNo()));
                    httpCon.setVehicleNoTxt(vehicle==null?"":vehicle.getVehicleNo());
                }
                httpContainerList.add(httpCon);
            }
            JSONArray resultArray = JSONArray.fromObject(httpContainerList, config);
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
    //判断是否是数字字符串
    public boolean isNumeric(String str)
    {
        for (int i=0;i<str.length();i++)
        {
            if (!Character.isDigit(str.charAt(i)))
            {
                return false;
            }
        }
        return true;
    }
    public Container getByPrimaryKey(BigDecimal id) {
        // TODO Auto-generated method stub
        return containerMapper.selectByPrimaryKey(id);
    }
    @Override
    public Container getByBusinessKey(BigDecimal businessId) {
        ContainerExample example = new ContainerExample();
        Criteria criteria = example.createCriteria();
        criteria.andIdEqualTo(businessId);
        List<Container> list = containerMapper.selectByExample(example);
        BigDecimal id = list.get(0).getId();
        return containerMapper.selectByPrimaryKey(id);
    }

    @Override
    public Map<String, Integer> auditCheck(String option, String businessType) {
        Map<String, Integer> returnMap = new HashMap<String, Integer>();
        ContainerExample example = new ContainerExample();
        Criteria criteria = example.createCriteria();
        // 设置查询的截止月份
        String startDate = DateHandler.dateToStr(
                DateHandler.strToDate(option, "yyyy-MM"), "yyyy-MM");
        String endDate = DateHandler.dateToStr(DateHandler.addMonth(
                DateHandler.strToDate(option, "yyyy-MM"), 1), "yyyy-MM");
        criteria.andStartTimeBetween(startDate, endDate);
        criteria.andCheckSignIsNull();
        criteria.andBusinessTypeEqualTo(businessType).andDelStatusEqualTo((short)0);
        List<Container> list = containerMapper.selectByExample(example);
        for (Container c : list) {
            String StartTime = convertStartTimeToJSCalendarFormat(c.getStartTime());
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
    public boolean update2(Container container, String employeeName) {
        if (!this.doTracking(container, employeeName))
            return false;
        return containerMapper.updateByPrimaryKeySelective(container) == 1 ? true
                : false;
    }
    @Override
    public BigDecimal convertIdtoBusinessId(BigDecimal id)
    {
        Container container = containerMapper.selectByPrimaryKey(id);
        return container == null ? null : container.getId();
    }
    
    @Override
    public JSONArray getCosts(String businessIds) {

        if(businessIds==null || businessIds.equals("")){
            return null;
        }
        String[] businessIdA = businessIds.split(",");
        List<BigDecimal> bList = new ArrayList<BigDecimal>();
        for(String b :businessIdA){
            bList.add(new BigDecimal(b));
        }
        CostsExample example = new CostsExample();
        com.mz3co.fleet.dataaccess.model.CostsExample.Criteria criteria = example.createCriteria();
        criteria.andBusinessIdIn(bList);
        criteria.andCarryIdEqualTo(new BigDecimal(0));
        criteria.andDelStatusEqualTo((short)0);
        List<Costs> getContainerCostsList = costmapper.selectByExample(example);
        JsonConfig config = new JsonConfig();
        config.setIgnoreDefaultExcludes(false);
        config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));
        return	JSONArray.fromObject(getContainerCostsList, config);
    }
    
    public boolean isCostChecked(String businessId) {

        if(businessId==null || businessId.equals("")){
            return true;
        }
        CostsExample example = new CostsExample();
        com.mz3co.fleet.dataaccess.model.CostsExample.Criteria criteria = example.createCriteria();
        criteria.andBusinessIdEqualTo(new BigDecimal(businessId));
        //criteria.andCarryIdEqualTo(new BigDecimal(0));
        criteria.andDelStatusEqualTo((short)0);
        List<Costs> getContainerCostsList = costmapper.selectByExample(example);
        for(Costs cost : getContainerCostsList){
            if(cost.getCheckFlag().equals("1")){
                return true;
            }
        }
        return false;
    }
    @Override
    public boolean delete(List<String> ids) {
        for (String eachId : ids) {
            if (!NumberUtils.isDigits(eachId)) {
                return false;
            }
            Container container = getByPrimaryKey(new BigDecimal(eachId));
            if (!delete(container)) {
                return false;
            }
        }
        return true;
    }
    
	@Override
	@Transactional
	public String autoCalculateCost(BigDecimal ids[]) {

		if (ids == null || ids.length == 0)
			return "没有可计算费用的任务！";

		StringBuffer calculateResult = new StringBuffer("");

		List<Container> containerList = this._getContainers(ids);

		for (Container container : containerList) {

			// 审核后不能自动计算费用
			if (!StringUtils.isEmpty(container.getCheckSign())
					&& container.getCheckSign().equals("是")) {
				calculateResult.append("总单ID：" + container.getId()
						+ "已审核，运费未计算！");
				continue;

			}

			if (StringUtils.isEmpty(container.getVehicleNo())) {
				calculateResult.append("总单ID：" + container.getId()
						+ "没有分配车辆，运费未计算！");
				continue;
			}
			
			this._calculateCost(container, calculateResult);

		}

		return calculateResult.length() == 0?"费用自动计算完成":calculateResult.toString() ;
	}

	// 计算费用

	private void _calculateCost(Container container,
			StringBuffer calculateResult) {
		/*
		 * 运费计算公式，收 实际吨位（吨位） = 数量 / 件吨比 
		 * 费用 = 公里数 * 计费吨位 * 单价
		 */
		
		if (!this._doCalculate(container, calculateResult))
			return;

	}
	// 根据总单，计算运价费用
	private boolean _doCalculate(Container container,
			StringBuffer calculateResult) {

		Mileage mileage = this._getMileage(container);

		if (mileage == null) {
			calculateResult.append("任务ID：" + container.getId()
					+ "，没有找到相应的里程表数据，自动计算失败！");
			return false;
		}

		// 包括里程和运价的对象列表
		List<MileagePrice> mpList = mileagePriceService
				.getMileagePriceByMileageId(DateHandler.strToDate(
						container.getStartTime(), "yyyy-MM-dd"), mileage
						.getId());

		if (mpList == null || mpList.size() < 1) {
			calculateResult.append("任务ID：" + container.getId()
					+ "，没有找到相应的运价信息，自动计算失败！");
			return false;
		}
		
		DecimalFormat df0 = new DecimalFormat("#0");
		
		DecimalFormat df = new DecimalFormat("#0.00");
		
		DecimalFormat df1 = new DecimalFormat("#0.0");

		BigDecimal baseTon = new BigDecimal(mileage.getBaseTon());
		BigDecimal scale = new BigDecimal(mileage.getScale());
//		float baseTon = Float.parseFloat(mileage.getBaseTon()); // 保底吨位
//		float scale = Float.parseFloat(mileage.getScale()); // 件吨比

		for (MileagePrice mp : mpList) {
			Costs cost = new Costs();

			if(StringUtils.isEmpty(container.getAmount())){
				calculateResult.append("总单ID：" + "数量为空，没有找到相应的运价信息，自动计算失败！");
				continue;
				
			}else
				container.setAmount(StringUtils.remove(container.getAmount(),","));
	


			BigDecimal  amount = new BigDecimal(container.getAmount());
			BigDecimal  taskMileage = new BigDecimal(mp.getMiles());
			BigDecimal  costRate = new BigDecimal(mp.getPrice());
			
			
//			BigDecimal   = new BigDecimal();
			
//			float amount = Float.parseFloat(vanTask.getAmount());
//			
//			float taskMileage = Float.parseFloat(mp.getMiles()); // 中烟里程
//			float costRate = Float.parseFloat(mp.getPrice()); //
//			BigDecimal   = new BigDecimal();
			BigDecimal ton = amount.divide(scale, MathContext.DECIMAL64).compareTo(baseTon) <0 ? baseTon
					: (amount.divide(scale, MathContext.DECIMAL64));
			
			//四舍五入保留小数点后1位
			ton = ton.setScale(1, BigDecimal.ROUND_HALF_UP);

			
			
//			float amount = Float.parseFloat(container.getAmount());
//			float taskMileage = Float.parseFloat(mp.getMiles()); 
//			float costRate = Float.parseFloat(mp.getPrice()); 
//			float ton = (amount / scale) < baseTon ? baseTon : (amount / scale);
//			
//			//四舍五入保留小数点后1位
//			BigDecimal b = new BigDecimal(ton);
//			ton = b.setScale(1, BigDecimal.ROUND_HALF_UP).floatValue();
//			System.out.println(f1);
			// 运费
//			float costMoney = ton * taskMileage * costRate;
			// 运费
			BigDecimal costMoney =  ton.multiply(taskMileage).multiply(costRate);
			String money = "";
			// 计算应收，中烟费用
			if ("中烟".equals(mp.getPriceType())) {
				cost.setFleetName(container.getClientName());
				cost.setInExp("收");
				cost.setCostName("带货费");

				//四舍五入保留小数点后2位
//				BigDecimal cm = new BigDecimal(Float.toString(costMoney));
				money = df.format(costMoney.setScale(2, BigDecimal.ROUND_HALF_UP).floatValue());
				
				container.setCarryRate(costRate.toString());
				container.setMiles(mp.getMiles());
				container.setMoney(money);
			} else {
				
				// 获取车辆类型
				Vehicle vehicle = vehicleSevice.getByPrimaryKey(new BigDecimal(
						container.getVehicleNo()));

				if ("驾驶员".equals(mp.getPriceType()) ) {

			
				// 如果是不是自有车辆， 不需要计算司机 应付工资（费用）
				if (!"是".equals(vehicle.getIsDhy())) 
					continue;

					Long contactId = FleetConst.getContact("司机",
							container.getDriverName());

					if (contactId == null) {
						calculateResult.append("集卡带货ID：" + container.getId()
								+ "，没有找到对应的司机，付司机工资自动计算失败！");
						return false;
					}

					cost.setFleetName(contactId+"");
					cost.setInExp("付");
					cost.setCostName("工资");

					//乘以司机的系数
					costMoney = this._caculateDriverCost(container,costMoney, calculateResult);
//					if( costMoney == -1)
					if( costMoney.compareTo(new BigDecimal(-1)) == 0)
						continue;

					container.setCarryRateOut(costRate.toString());
					
					container.setMilesOut(mp.getMiles());
					
					//四舍五入取整
//					BigDecimal cm = new BigDecimal(Float.toString(costMoney));
					money =df0.format( costMoney.setScale(0, BigDecimal.ROUND_HALF_UP).floatValue());
					
					container.setMoneyOut(money);
					

				} else if("外部结算".equals(mp.getPriceType())){// 计算外部车队(运输公司) 应付费用

					
					// 如果是自有车辆， 不需要计算外部结算费用（费用）
					if ("是".equals(vehicle.getIsDhy())) 
						continue;

					
					// 根据客户，进行+-设置
					Contact contact = contactService.getByPrimaryKey(Long
							.parseLong(container.getFleetName()));

					if (contact.getCostChange() == null
							|| contact.getCostChange().longValue() == 0)
						;
					else
						costMoney = costMoney.subtract(new BigDecimal( contact.getCostChange()));

					cost.setFleetName(contact.getId()+"");
					cost.setInExp("付");
					cost.setCostName("带货费");

					//四舍五入保留小数点后2位
//					BigDecimal cm = new BigDecimal(Float.toString(costMoney));
					money = df.format(costMoney.setScale(2, BigDecimal.ROUND_HALF_UP).floatValue());
					
					container.setCarryRateOut(costRate.toString());
					container.setMilesOut(mp.getMiles());
					container.setMoneyOut(money);

				}else
					continue;
			}
			
			cost.setCaculateCostId(container.getId());
			cost.setFeeRate(mp.getPrice());
			cost.setCostMoney(money);
			cost.setHappenDate(DateHandler.strToDate(container.getStartTime(),"yyyy-MM-dd"));//new Date()
			cost.setRemark("自动导入");
			cost.setCheckFlag("0");
			cost.setDelStatus((short) 0);
			cost.setBusinessId(container.getId());
			cost.setBusinessType("container");
			cost.setVehicleId(new BigDecimal(container.getVehicleNo()));
			cost.setIsCarry((short) 1);
			cost.setIsFormal((short) 0);
			
//			cost.setCostMoney(df.format(costMoney));
			
			//插入或更新自动计算费用
			costsService.insertOrUpdateCosts(cost, UserLoginSessionUtil
					.getLoginEmployeeName(session, employeeService));
			
		

			
			container.setTon(df1.format(ton) );
			container.setTonOut(df1.format(ton ));
			

		}

		// 根据更新厢车任务表信息
		return this.update(container, UserLoginSessionUtil
				.getLoginEmployeeName(session, employeeService));
	}
	
	private BigDecimal _caculateDriverCost(Container container,BigDecimal costMoney,
			StringBuffer calculateResult){
		
	
		// 通过司机的运价率计算司机的工资,为散货司机运价率
		String driverCostRate = FleetConst.getCodeLibraryText(354,
				new BigDecimal("358"));

		if (StringUtils.isEmpty(driverCostRate)) {
			calculateResult.append("总单ID：" + container.getId()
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
	
	
	// 根据任务信息，获取里程表信息
	private Mileage _getMileage(Container container) {
		Mileage mileage = new Mileage();

		mileage.setVehicleType("集卡");
		mileage.setStartAddr(container.getStartAddr());
		mileage.setEndAddr(container.getEndAddr());

		//装运类型（托盘、拼车）为null 或是否拼车时 不做自动计算，
		if(StringUtils.isEmpty(container.getIsPin()) || StringUtils.isEmpty(container.getPutType()))
			return null;
		
		mileage.setIsPin(container.getIsPin());
		mileage.setScatterOrTray(container.getPutType());

		return mileageService.getMileage(mileage);
	}

	private List<Container> _getContainers(BigDecimal ids[]) {

		ContainerExample example = new ContainerExample();
		example.or().andIdIn(Arrays.asList(ids));
		List<Container> containerList = containerMapper.selectByExample(example);

		return containerList;
	}
}
