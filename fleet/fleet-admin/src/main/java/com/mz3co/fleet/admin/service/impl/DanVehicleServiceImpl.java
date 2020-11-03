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
import com.mz3co.fleet.admin.httpModel.HttpDanVehicle;
import com.mz3co.fleet.admin.httpModel.HttpSearchForm;
import com.mz3co.fleet.admin.service.CostsService;
import com.mz3co.fleet.admin.service.DanVehicleFormalService;
import com.mz3co.fleet.admin.service.DanVehicleService;
import com.mz3co.fleet.admin.service.EmployeeService;
import com.mz3co.fleet.admin.service.VehicleSevice;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.admin.util.FleetConst;
import com.mz3co.fleet.admin.util.FleetUtils;
import com.mz3co.fleet.admin.util.UserLoginSessionUtil;
import com.mz3co.fleet.dataaccess.dao.ContactMapper;
import com.mz3co.fleet.dataaccess.dao.CostsMapper;
import com.mz3co.fleet.dataaccess.dao.DanVehicleMapper;
import com.mz3co.fleet.dataaccess.dao.TrackingLogMapper;
import com.mz3co.fleet.dataaccess.dao.VehicleMapper;
import com.mz3co.fleet.dataaccess.model.Contact;
import com.mz3co.fleet.dataaccess.model.Costs;
import com.mz3co.fleet.dataaccess.model.CostsExample;
import com.mz3co.fleet.dataaccess.model.DanVehicle;
import com.mz3co.fleet.dataaccess.model.DanVehicleExample;
import com.mz3co.fleet.dataaccess.model.DanVehicleExample.Criteria;
import com.mz3co.fleet.dataaccess.model.DanVehicleFormal;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.dataaccess.model.Vehicle;
import com.mz3co.fleet.page.Page;
import com.mz3co.fleet.util.TrackingLogCode;

/**
 * @author Best_ 
 * 2015年11月26日 下午11:11:38
 */
@Service
public class DanVehicleServiceImpl implements DanVehicleService
{

	@Autowired
	private CostsService costsService;

	
    @Autowired
    private DanVehicleMapper danVehicleMapper;
    @Autowired
    private TrackingLogMapper trackingLogMapper;
    @Autowired
    private DanVehicleFormalService danVehicleFormalService;
    @Autowired
    private CostsMapper costmapper;
    @Autowired
    private CostsMapper costsMapper;
    @Autowired
    private ContactMapper contactMapper;
    @Autowired
    private VehicleMapper vehicleMapper;
    
	@Autowired
	private VehicleSevice vehicleSevice;
	

	@Autowired
	private HttpSession session;

	@Autowired
	private EmployeeService employeeService;



    
    
	/**
	 * 危化品车费用自动计算公式
如果‘计价方式’是‘装’；带货费=重量（装）*运价
如果‘计价方式’是‘卸’；带货费=重量（卸）*运价
费用自动增加收客户的‘带货费’
	 */
    
	@Transactional
	public String autoCalculateCost(BigDecimal ids[]) {

		if (ids == null || ids.length == 0)
			return "没有可计算费用的总单！";

		StringBuffer calculateResult = new StringBuffer("");

		List<DanVehicle> danVehicleList = this._getDanVehicles(ids);

		for (DanVehicle danVehicle : danVehicleList) {

			// 审核后不能自动计算费用
			if (!StringUtils.isEmpty(danVehicle.getCheckSign())
					&& danVehicle.getCheckSign().equals("是")) {
				calculateResult.append("总单ID：" + danVehicle.getId()
						+ "已审核，运费未计算！/n");
				continue;

			}

			if (StringUtils.isEmpty(danVehicle.getVehicleNo())) {
				calculateResult.append("总单ID：" + danVehicle.getId()
						+ "没有分配车辆，运费未计算！/n");
				continue;
			}

			this._doCalculate(danVehicle, calculateResult);

		}

		return calculateResult.length() == 0 ? "费用计算完成" : calculateResult
				.toString();
	}
	
	/**
	 * 危化品车费用自动计算公式
如果‘计价方式’是‘装’；运费=重量（装）*运价
如果‘计价方式’是‘卸’；运费=重量（卸）*运价
费用自动增加收客户的‘带货费’

工资是根据收客户的‘运费’*危险品工资公式

外部车辆不计算工资，就一个收的运费

	 */
	
	// 根据总单，计算运价费用
		private boolean _doCalculate(DanVehicle danVehicle,
				StringBuffer calculateResult) {

				
				if(StringUtils.isEmpty(danVehicle.getPriceType())){
					calculateResult.append("总单ID：" + "计价方式为空，自动计算失败！");
					return false;
					
				}
				
				BigDecimal ton = new BigDecimal(0);

				//计价类型
				if("卸".equals(danVehicle.getPriceType())){
					
					try{
						 ton = new BigDecimal(danVehicle.getUnloadTon());
				
					}catch(Exception e){

						calculateResult.append("总单ID：" + "卸载重量有误，自动计算失败！");
						return false;
					}		
						
				}else{
					
					try{
						ton = new BigDecimal(danVehicle.getUnloadTon());
				
					}catch(Exception e){

						calculateResult.append("总单ID：" + "装车重量有误，自动计算失败！");
						return false;
					}
				}
		
					
				BigDecimal  costRate = new BigDecimal(0);
				try{
					costRate =new BigDecimal(danVehicle.getCarryRate()); //
			
				}catch(Exception e){

					calculateResult.append("总单ID：" + "运价信息有误，自动计算失败！");
					return false;
				}		
				
			
				DecimalFormat df = new DecimalFormat("#0.00");
				DecimalFormat df0 = new DecimalFormat("#0");

				BigDecimal costMoney = ton.multiply( costRate) ;
				
				String money ="";

					// 获取车辆类型
					Vehicle vehicle = vehicleSevice.getByPrimaryKey(new BigDecimal(
							danVehicle.getVehicleNo()));
				
					// 如果是不是自有车辆， 不需要计算司机 应付工资（费用）
					if ("是".equals(vehicle.getIsDhy())){
						
						//
						Long contactId = FleetConst.getContact("司机",
								danVehicle.getDriverName());

						if (contactId == null) {
							calculateResult.append("危化品总单ID：" + danVehicle.getId()
									+ "，没有找到对应的司机，付司机工资自动计算失败！");
							
						}else{
							
							//计算并插入司机的费用
							BigDecimal driverCostMoney = this._caculateDriverCost(danVehicle, contactId,costMoney, calculateResult);
							
							//四舍五入取整
//							BigDecimal cm = new BigDecimal(Float.toString(driverCostMoney));
							money =df0.format( driverCostMoney.setScale(0, BigDecimal.ROUND_HALF_UP).floatValue());

							
							danVehicle.setMoneyOut(money);
//							if( costMoney != -1)
							if( costMoney.compareTo(new BigDecimal(-1)) != 0)
								this.update(danVehicle, UserLoginSessionUtil
										.getLoginEmployeeName(session, employeeService));
							
						}

						
			}

				
				Costs cost = new Costs();
				
				cost.setFleetName(danVehicle.getClientName());
				cost.setInExp("收");
				cost.setCostName("带货费");

//				danVehicle.setCarryRate(Float.toString(costRate));

				danVehicle.setMoney(df.format(costMoney));
				
				cost.setCaculateCostId(danVehicle.getId());
				
				//四舍五入保留小数点后2位
//				BigDecimal cm = new BigDecimal(Float.toString(costMoney));
				money = df.format(costMoney.setScale(2, BigDecimal.ROUND_HALF_UP).floatValue());
				
				cost.setFeeRate(costRate.toString());
				cost.setCostMoney(money);
				cost.setHappenDate(DateHandler.strToDate(danVehicle.getStartTime(),"yyyy-MM-dd"));  //
				cost.setRemark("自动导入");
				cost.setCheckFlag("0");
				cost.setDelStatus((short) 0);
				cost.setBusinessId(danVehicle.getId());
				cost.setBusinessType("danVehicle");
				cost.setVehicleId(new BigDecimal(danVehicle.getVehicleNo()));
				cost.setIsCarry((short) 0);
				cost.setIsFormal((short) 0);
				
				//插入或更新自动计算费用
				costsService.insertOrUpdateCosts(cost, UserLoginSessionUtil
						.getLoginEmployeeName(session, employeeService));

				return this.update(danVehicle, UserLoginSessionUtil
						.getLoginEmployeeName(session, employeeService));
		}

	
		private BigDecimal _caculateDriverCost(DanVehicle danVehicle,Long contactId,BigDecimal costMoney,
				StringBuffer calculateResult){
			
			DecimalFormat df = new DecimalFormat("#0.00");

			Costs cost = new Costs();
			cost.setFleetName(contactId + "");
			cost.setInExp("付");
			cost.setCostName("工资");
		
			// 通过司机的运价率计算司机的工资,为散货司机运价率
			String driverCostRate = FleetConst.getCodeLibraryText(354,
					new BigDecimal("363"));

			if (StringUtils.isEmpty(driverCostRate)) {
				calculateResult.append("总单ID：" + danVehicle.getId()
						+ "，没有找到司机运价率，司机工资自动计算失败！");
				return new BigDecimal(-1);
			}
			
			
			try{
				costMoney  = costMoney.multiply(new BigDecimal(driverCostRate)); //计算司机运费
		
			}catch(Exception e){

				calculateResult.append("总单ID：" + "司机运价率不规范，司机工资自动计算失败！");
				return new BigDecimal(-1);
			}		
				
				cost.setCaculateCostId(danVehicle.getId());
				cost.setFeeRate(driverCostRate);
				cost.setCostMoney(df.format(costMoney ));
				cost.setHappenDate(DateHandler.strToDate(danVehicle.getStartTime(),"yyyy-MM-dd"));  //
				cost.setRemark("自动导入");
				cost.setCheckFlag("0");
				cost.setDelStatus((short) 0);
				cost.setBusinessId(danVehicle.getId());
				cost.setBusinessType("danVehicle");
				cost.setVehicleId(new BigDecimal(danVehicle.getVehicleNo()));
				cost.setIsCarry((short) 0);
				cost.setIsFormal((short) 0);
				
				//插入或更新自动计算费用
				costsService.insertOrUpdateCosts(cost, UserLoginSessionUtil
						.getLoginEmployeeName(session, employeeService));
				
				
				return costMoney; 
				
				
		
		}

	
	
	/**
	 * 
	 * @param ids
	 * @return
	 */
	
	private List<DanVehicle> _getDanVehicles(BigDecimal ids[]) {

		DanVehicleExample example = new DanVehicleExample();
		example.or().andIdIn(Arrays.asList(ids));
		List<DanVehicle> danVehicleList = danVehicleMapper
				.selectByExample(example);

		return danVehicleList;
	}


    @Override
    public DanVehicle insertNull(String employeeName,String businessType) {
       DanVehicle danVehicle = new DanVehicle();
        if(businessType.equals("danVehicle")){//危化车拖卡业务类型时间为第二天
            danVehicle.setStartTime(DateHandler.dateToStr(
                    DateHandler.addDay(new Date(), 1), "yyyy-MM-dd HH:mm:ss"));
        }else {//带货时间为当天
            danVehicle.setStartTime(DateHandler.dateToStr(new Date(), "yyyy-MM-dd HH:mm:ss"));
        }

        danVehicle.setEditTime(DateHandler.dateToStr(new Date(),
                "yyyy-MM-dd HH:mm:ss"));
        danVehicle.setBusinessType(businessType);
        danVehicle.setDelStatus((short) 0);
        if (danVehicleMapper.insert(danVehicle) != 1)
            return null;
        danVehicle.setId(danVehicleMapper.selectMaxId());
        return danVehicle;
    }

    @Override
    public boolean insert(DanVehicle danVehicle,String employeeName) {
        danVehicle.setStartTime(DateHandler.dateToStr(
                DateHandler.addDay(new Date(), 1), "yyyy-MM-dd HH:mm:ss"));
        danVehicle.setEditTime(DateHandler.dateToStr(new Date(),
                "yyyy-MM-dd HH:mm:ss"));

        danVehicle.setDelStatus((short) 0);
        // 记录日志
        if(this.doTracking(danVehicle, employeeName) && danVehicleMapper.insert(danVehicle) ==1)
            return true;

        return false;
    }

    @Override
    public boolean update(DanVehicle danVehicle, String employeeName) {
        // 如有更新或记录日志失败即返回
        return this.doTracking(danVehicle, employeeName)
                && danVehicleMapper.updateByPrimaryKeySelective(danVehicle) == 1 ? true
                : false;


    }
    @Override
    public boolean update(DanVehicle danVehicle, String employeeName, boolean isReject) {
        //驳回记录
        TrackingLog trackingLog = new TrackingLog();
        // 根据id
        trackingLog.setBusinessId(danVehicle.getId());
        // 危化品
        trackingLog.setType(TrackingLogCode.TYPE[4]);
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
        return trackingLogMapper.insert(trackingLog) == 1 && danVehicleMapper.updateByPrimaryKeySelective(danVehicle) == 1;
    }
    @Override
    public boolean updateOfCheckBy(String id, String employeeName) {

        DanVehicle danVehicle = danVehicleMapper
                .selectByPrimaryKey(new BigDecimal(id));

        if (danVehicle == null)
            return true;

        danVehicle.setCheckSign("是");

        TrackingLog trackingLog = new TrackingLog();

        // 根据id
        trackingLog.setBusinessId(danVehicle.getId());
        // 危化品
        trackingLog.setType(TrackingLogCode.TYPE[4]);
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

        DanVehicleFormal danVehicleFormal = new DanVehicleFormal();

        BeanUtils.copyProperties(danVehicle, danVehicleFormal);

        danVehicleFormal.setId(null);

        danVehicleFormal.setBusinessId(danVehicle.getId());

        danVehicleFormalService.insertAndCosts(danVehicleFormal);

        danVehicleMapper.updateByPrimaryKeySelective(danVehicle);

        return true;
    }



    private boolean doTracking(DanVehicle danVehicle, String employeeName) {

        TrackingLog trackingLog = this.createTrackingLog(danVehicle,
                employeeName);
        if (trackingLog == null || trackingLog.getOprate() == null || "".equals(trackingLog.getOprate()))
            return true;


        return trackingLogMapper.insert(trackingLog) == 1 ? true : false;
    }

    private TrackingLog createTrackingLog(DanVehicle danVehicle, String employeeName) {

        TrackingLog trackingLog = new TrackingLog();
        trackingLog.setBusinessId(danVehicle.getId());
        // 危化品
        trackingLog.setType(TrackingLogCode.TYPE[4]);
        // 操作人
        trackingLog.setEmployeeName(employeeName);
        trackingLog.setTime(new Date());
        trackingLog.setStatus(TrackingLogCode.STATUS[0]);
        //日志类型:总单
        trackingLog.setTag(TrackingLogCode.TAG[0]);
        // 记录 录单
        if (danVehicle.getId() == null) {
            trackingLog.setOprate(TrackingLogCode.CONTAINER_OPRATE[0]);

            trackingLog.setRemark("");
            return trackingLog;
        }

       DanVehicle oldDanVehicle = danVehicleMapper.selectByPrimaryKey(danVehicle
                .getId());
        String oprate = "";
        String remark = "";
        /*if (!"".equals(danVehicle.getBoxNo())) {
            // 录箱号
            if (oldDanVehicle.getBoxNo() == null)
                oprate = TrackingLogCode.CONTAINER_OPRATE[1];
                // 修改箱号
            else if (!danVehicle.getBoxNo().equals(oldDanVehicle.getBoxNo())) {

                oprate = TrackingLogCode.CONTAINER_OPRATE[2];
                remark = "修改前箱号:" + oldDanVehicle.getBoxNo();
            }
        }

        if (!"".equals(danVehicle.getSealNo())) {

            // 录封号
            if (oldDanVehicle.getSealNo() == null)
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[3];
                // 修改封号
            else if (!danVehicle.getSealNo().equals(oldDanVehicle.getSealNo())) {
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[4];

                remark += " " + "修改前封号:" + oldDanVehicle.getSealNo();
            }
        }

        if (!"".equals(danVehicle.getBillNo())) {
            // 录提单号
            if (oldDanVehicle.getBillNo() == null)
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[5];

                // 修改提单号
            else if (!danVehicle.getBillNo().equals(oldDanVehicle.getBillNo())) {
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[6];
                remark += " " + "修改前提单号:" + oldDanVehicle.getBillNo();
            }

        }*/
        trackingLog.setOprate(oprate);

        trackingLog.setRemark(remark);

        return trackingLog;
    }
    @Override
    public boolean delete(DanVehicle danVehicle) {
		//删除总单对应的费用--fqm
    	CostsExample example = new CostsExample();
		com.mz3co.fleet.dataaccess.model.CostsExample.Criteria criteria = example.createCriteria();
		criteria.andDelStatusEqualTo((short)0).andBusinessIdEqualTo(danVehicle.getId()).andBusinessTypeEqualTo("danVehicle");
		List<Costs> list = costsMapper.selectByExample(example);
		for(Costs cost : list){
		    cost.setDelStatus((short) 1);
		    costsMapper.updateByPrimaryKeySelective(cost);
		}

        danVehicle.setDelStatus((short) 1);
        danVehicleMapper.updateByPrimaryKeySelective(danVehicle);

        return danVehicleMapper.updateByPrimaryKeySelective(danVehicle) == 1?true:false;
    }

    @Override
    public Map<String, Object> getByPage(HttpSearchForm danVehicleSearchForm, Integer pageSize, Integer pageNow) {
        String option = danVehicleSearchForm.getQueryOption();
        String timeQueryOption = danVehicleSearchForm.getTimeQueryOption();
        String queryText = danVehicleSearchForm.getQueryText();
        String StartTime = danVehicleSearchForm.getStartTime();
        String timeStart = danVehicleSearchForm.getTimeStart();
        String timeEnd = danVehicleSearchForm.getTimeEnd();
        String businessType = danVehicleSearchForm.getBusinessType();
        Map<String, Object> map = new HashMap<String, Object>();
        DanVehicleExample example = null;
        try{
            example = FleetUtils.getFleetGenericExample(option, timeQueryOption, queryText, businessType,
                    DanVehicleExample.class, contactMapper, vehicleMapper, StartTime, timeStart, timeEnd);
            int totalRecords = danVehicleMapper.countByExample(example);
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
    
            List<DanVehicle> danVehicleList = danVehicleMapper.selectByExample(example);
            List<HttpDanVehicle> httpDanVehicleList=new ArrayList<HttpDanVehicle>();
            for(DanVehicle danVehicle:danVehicleList){//httpContainer增加返回字段，前端通过formatter将对应的id映射到新增的字段上
                HttpDanVehicle httpDan=new HttpDanVehicle();
                BeanUtils.copyProperties(danVehicle, httpDan);
                if(danVehicle.getFleetName()!=null){
                    Contact contact=FleetConst.CONTACT_ID_MAP.get(new Long(danVehicle.getFleetName()));
                    httpDan.setFleetNameTxt(contact.getCname());
                }
                if(danVehicle.getClientName()!=null){
                    Contact contact=FleetConst.CONTACT_ID_MAP.get(new Long(danVehicle.getClientName()));
                    httpDan.setClientNameTxt(contact.getCname());
                }
                if(danVehicle.getVehicleNo()!=null){
                    Vehicle vehicle=FleetConst.VEHICLE_ID_MAP.get(new BigDecimal(danVehicle.getVehicleNo()));
                    httpDan.setVehicleNoTxt(vehicle.getVehicleNo());
                }
    
                httpDanVehicleList.add(httpDan);
            }
            
            JSONArray resultArray = JSONArray.fromObject(httpDanVehicleList, config);
            map.put("rows", resultArray);
            map.put("total", totalRecords);
        }
        catch(Exception e){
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
    public DanVehicle getByPrimaryKey(BigDecimal id) {
        return danVehicleMapper.selectByPrimaryKey(id);
    }

    @Override
    public DanVehicle getByBusinessKey(BigDecimal businessId) {
        DanVehicleExample example = new DanVehicleExample();
        Criteria criteria = example.createCriteria();
        criteria.andIdEqualTo(businessId);
        List<DanVehicle> list = danVehicleMapper.selectByExample(example);
        BigDecimal id = list.get(0).getId();
        return danVehicleMapper.selectByPrimaryKey(id);
    }

    /**
     * 审核检查，根据指定月份，查询存在为审核记录的日期
     */
    @Override
    public Map<String, Integer> auditCheck(String option, String businessType) {

        Map<String, Integer> returnMap = new HashMap<String, Integer>();
        DanVehicleExample example = new DanVehicleExample();
        Criteria criteria = example.createCriteria();

        // 设置查询的截止月份
        String startDate = DateHandler.dateToStr(
                DateHandler.strToDate(option, "yyyy-MM"), "yyyy-MM");
        String endDate = DateHandler.dateToStr(DateHandler.addMonth(
                DateHandler.strToDate(option, "yyyy-MM"), 1), "yyyy-MM");

        criteria.andStartTimeBetween(startDate, endDate);

        criteria.andCheckSignIsNull();

        criteria.andBusinessTypeEqualTo(businessType).andDelStatusEqualTo((short)0);
        // example.setOrderByClause("order by Start_time asc");

        List<DanVehicle> list = danVehicleMapper.selectByExample(example);

        for (DanVehicle d: list) {

            String StartTime = convertStartTimeToJSCalendarFormat(d.getStartTime());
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
    public boolean update2(DanVehicle danVehicle, String employeeName) {

        if (!this.doTracking(danVehicle, employeeName))
            return false;
        return danVehicleMapper.updateByPrimaryKeySelective(danVehicle) == 1 ? true
                : false;
    }

    /**
     *
     * 根据id得到businessid
     *
     * @return
     */
    @Override
    public BigDecimal convertIdtoBusinessId(BigDecimal id)
    {
        DanVehicle danVehicle = danVehicleMapper.selectByPrimaryKey(id);
        return danVehicle == null ? null : danVehicle.getId();
    }
    
    public JSONArray getDanVehicleCosts(String businessIds) {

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
        List<Costs> getDanVehicleCostsList = costmapper.selectByExample(example);
        JsonConfig config = new JsonConfig();
        config.setIgnoreDefaultExcludes(false);
        config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));
        return  JSONArray.fromObject(getDanVehicleCostsList, config);

    }
    @Transactional
    @Override
    public boolean delete(List<String> ids) {
        for (String eachId : ids) {
            if (!NumberUtils.isDigits(eachId)) {
                return false;
            }
            DanVehicle danVehicle = getByPrimaryKey(new BigDecimal(eachId));
            if (!delete(danVehicle)) {
                return false;
            }
        }
        return true;
    }
    
    public boolean updateOfCheckBy(BigDecimal id, String employeeName, boolean isCheckSigned) {
        DanVehicle danVehicle = danVehicleMapper.selectByPrimaryKey(id);
        if (danVehicle== null) return false;
       danVehicle.setCheckSign(isCheckSigned ? "是" : "否");
        return danVehicleMapper.updateByPrimaryKeySelective(danVehicle) == 1;
    }

    @Transactional
    public boolean updateOfCheckBy(List<BigDecimal> ids, String employeeName, boolean isCheckSigned) {
        for (BigDecimal eachId : ids) {
            if (!updateOfCheckBy(eachId, employeeName, isCheckSigned)) {
                return false;
            }
        }
        return true;
    }
    
    

    @Override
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
        return  JSONArray.fromObject(getContainerCostsList, config);
    }

}
