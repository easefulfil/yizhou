package com.mz3co.fleet.admin.service.impl;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.exception.ExampleNotAvailiableException;
import com.mz3co.fleet.admin.httpModel.HttpDanVehicleFormal;
import com.mz3co.fleet.admin.httpModel.HttpSearchForm;
import com.mz3co.fleet.admin.service.DanVehicleFormalService;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.admin.util.FleetConst;
import com.mz3co.fleet.admin.util.FleetUtils;
import com.mz3co.fleet.dataaccess.dao.ContactMapper;
import com.mz3co.fleet.dataaccess.dao.CostsFormalMapper;
import com.mz3co.fleet.dataaccess.dao.CostsMapper;
import com.mz3co.fleet.dataaccess.dao.DanVehicleFormalMapper;
import com.mz3co.fleet.dataaccess.dao.TrackingLogMapper;
import com.mz3co.fleet.dataaccess.dao.VehicleMapper;
import com.mz3co.fleet.dataaccess.model.Contact;
import com.mz3co.fleet.dataaccess.model.Costs;
import com.mz3co.fleet.dataaccess.model.CostsExample;
import com.mz3co.fleet.dataaccess.model.DanVehicleFormal;
import com.mz3co.fleet.dataaccess.model.DanVehicleFormalExample;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.dataaccess.model.Vehicle;
import com.mz3co.fleet.dataaccess.model.CostsExample.Criteria;
import com.mz3co.fleet.page.Page;
import com.mz3co.fleet.util.TrackingLogCode;

/**
 * @author Best_
 * 2015年11月27日 上午11:41:46
 */
@Service
public class DanVehicleFormalServiceImpl implements DanVehicleFormalService
{
    @Autowired
    private DanVehicleFormalMapper danVehicleFormalMapper;
    @Autowired
    private TrackingLogMapper trackingLogMapper;
    @Autowired
    private CostsMapper costsMapper;

    @Autowired
    private CostsFormalMapper costsFormalMapper;

    @Autowired
    private ContactMapper contactMapper;

    @Autowired
    private VehicleMapper vehicleMapper;
    
    @Override
    public boolean insert(DanVehicleFormal danVehicleFormal, String employeeName) {
        danVehicleFormal.setDelStatus((short) 0);
        if(this.doTracking(danVehicleFormal, employeeName) && danVehicleFormalMapper.insertSelective(danVehicleFormal) == 1)
        return true;
    return false;
    }

    @Override
    public void insertAndCosts(DanVehicleFormal danVehicleFormal) {
    	if(danVehicleFormal.getId()==null){
    		danVehicleFormal.setDelStatus((short) 0);
    		danVehicleFormalMapper.insert(danVehicleFormal);
			//审核通过，将所有总单的费用记录都加上运单id
			CostsExample example = new CostsExample();
			Criteria criteria = example.createCriteria(); 
			criteria.andBusinessIdEqualTo(danVehicleFormal.getBusinessId());
			List<Costs> list = costsMapper.selectByExample(example);
			for(Costs cost : list){
			    cost.setFormalId(danVehicleFormal.getId());
			    cost.setDelStatus((short)0);
			    costsMapper.updateByPrimaryKeySelective(cost);
			}
		}	 
    }

    @Override
    public DanVehicleFormal insertNull(String employeeName, String businessType) {
        DanVehicleFormal danVehicle = new DanVehicleFormal();
        if(businessType.equals("danVehicle")){//拖卡业务类型时间为第二天
            danVehicle.setStartTime(DateHandler.dateToStr(DateHandler.addDay(new Date(), 1), "yyyy-MM-dd hh:mm:ss"));
        }else {//带货时间为当天
            danVehicle.setStartTime(DateHandler.dateToStr(new Date(), "yyyy-MM-dd HH:mm:ss"));
        }
        danVehicle.setEditTime(DateHandler.dateToStr(new Date(),
                "yyyy-MM-dd HH:mm:ss"));
        danVehicle.setBusinessType(businessType);
        danVehicle.setDelStatus((short) 0);
        if (danVehicleFormalMapper.insert(danVehicle) != 1)
            return null;
        danVehicle.setId(danVehicleFormalMapper.selectMaxId());
        return danVehicle;
    }

    

    

    @Override
    public boolean update(DanVehicleFormal danVehicleFormal, String employeeName) {
        danVehicleFormal.setDelStatus((short) 0);
        return this.doTracking(danVehicleFormal, employeeName) && danVehicleFormalMapper.updateByPrimaryKeySelective(danVehicleFormal) == 1;
    }

    @Override
    public DanVehicleFormal delete(DanVehicleFormal danVehicleFormal) {
        danVehicleFormal.setDelStatus((short) 1);
        danVehicleFormalMapper.updateByPrimaryKeySelective(danVehicleFormal);
        if(danVehicleFormal.getBusinessId() == null) return danVehicleFormal;
    //将运单新增记录标记为DEL状态
    CostsExample example = new CostsExample();
    com.mz3co.fleet.dataaccess.model.CostsExample.Criteria criteria = example.createCriteria();
    //查询运单录入的、运单ID等于当前的ID的所有未删除的数据
    criteria.andIsFormalEqualTo((short)1).andFormalIdEqualTo(danVehicleFormal.getId()).andDelStatusEqualTo((short)0).andBusinessIdEqualTo(danVehicleFormal.getBusinessId());
    List<Costs> list = costsMapper.selectByExample(example);
    for(Costs cost : list){
        cost.setDelStatus((short) 1);
        costsMapper.updateByPrimaryKeySelective(cost);
    }
        
    //删除原来总单费用记录中的运单id记录
    example = new CostsExample();
        criteria = example.createCriteria();
        criteria.andIsFormalEqualTo((short)0).andFormalIdEqualTo(danVehicleFormal.getId()).andDelStatusEqualTo((short)0).andBusinessIdEqualTo(danVehicleFormal.getBusinessId());
        list = costsMapper.selectByExample(example);
        for(Costs cost : list){
            cost.setFormalId(null);
            //运单中输入的费用驳回后置为删除状态，重新审核后费用还原--fqm
            if(cost.getIsFormal()==1){
            	cost.setDelStatus((short) 1);
            }
            costsMapper.updateByPrimaryKey(cost);
        }
        return danVehicleFormal;
    }
    private boolean doTracking(DanVehicleFormal danVehicleFormal, String employeeName) {
        TrackingLog trackingLog = this.createTrackingLog(danVehicleFormal, employeeName);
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
    private TrackingLog createTrackingLog(DanVehicleFormal danVehicleFormal, String employeeName) {
        TrackingLog trackingLog = new TrackingLog();
        // 根据id
        trackingLog.setBusinessId(danVehicleFormal.getBusinessId());
        //trackingLog.setBusinessId(danVehicleMapper.selectMaxId());
        // 危化车
        trackingLog.setType(TrackingLogCode.TYPE[4]);
        // 操作人
        trackingLog.setEmployeeName(employeeName);
        //操作时间
        trackingLog.setTime(new Date());
        //状态
        trackingLog.setStatus(TrackingLogCode.STATUS[0]);
        //日志类型：运单
        trackingLog.setTag(TrackingLogCode.TAG[1]);
        
        // 记录 录单
        if (danVehicleFormal.getId() == null) {
            trackingLog.setOprate(TrackingLogCode.CONTAINER_OPRATE[0]);

            trackingLog.setRemark("");
            return trackingLog;
        }

        DanVehicleFormal olddanVehicleFormal = danVehicleFormalMapper.selectByPrimaryKey(danVehicleFormal.getId());

        String oprate = "";
        String remark = "";

        /*if (!"".equals(danVehicleFormal.getBoxNo())) {
            // 录箱号
            if (olddanVehicleFormal.getBoxNo() == null)
                oprate = TrackingLogCode.CONTAINER_OPRATE[1];
                // 修改箱号
            else if (!danVehicleFormal.getBoxNo().equals(olddanVehicleFormal.getBoxNo())) {

                oprate = TrackingLogCode.CONTAINER_OPRATE[2];
                remark = "修改前箱号:" + olddanVehicleFormal.getBoxNo();
            }
        }

        if (!"".equals(danVehicleFormal.getSealNo())) {

            // 录封号
            if (olddanVehicleFormal.getSealNo() == null)
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[3];
                // 修改封号
            else if (!danVehicleFormal.getSealNo().equals(olddanVehicleFormal.getSealNo())) {
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[4];

                remark += " " + "修改前封号:" + olddanVehicleFormal.getSealNo();
            }
        }

        if (!"".equals(danVehicleFormal.getBillNo())) {
            // 录提单号
            if (olddanVehicleFormal.getBillNo() == null)
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[5];

                // 修改提单号
            else if (!danVehicleFormal.getBillNo().equals(olddanVehicleFormal.getBillNo())) {
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[6];
                remark += " " + "修改前提单号:" + olddanVehicleFormal.getBillNo();
            }

        }*/
        trackingLog.setOprate(oprate);

        trackingLog.setRemark(remark);

        return trackingLog;
    }
    @Override
    public Map<String, Object> getByPage(HttpSearchForm containerSearchForm, Integer pageSize, Integer pageNow) {
        String option=containerSearchForm.getQueryOption();
        String timeQueryOption = containerSearchForm.getTimeQueryOption();
        String businessType = containerSearchForm.getBusinessType();
        String queryText=containerSearchForm.getQueryText();
        String editTime=containerSearchForm.getStartTime();
        String timeStart=containerSearchForm.getTimeStart();
        String timeEnd=containerSearchForm.getTimeEnd();
        Map<String,Object> map=new HashMap<String,Object>();
        try {
            DanVehicleFormalExample example=FleetUtils.getFleetGenericExample(option, timeQueryOption, queryText, businessType,
                    DanVehicleFormalExample.class, contactMapper, vehicleMapper, editTime, timeStart, timeEnd);
            example.setOrderByClause(" business_id desc");
            int totalRecords = danVehicleFormalMapper.countByExample(example);
            Page page=new Page();
            page.setBegin((pageNow-1)*pageSize);
            page.setEnd(pageNow*pageSize);
            if (example != null)
                example.setPage(page);
                
            JsonConfig config = new JsonConfig();
            config.setIgnoreDefaultExcludes(false);
            config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));

            List<DanVehicleFormal> danVehicleFormalList=danVehicleFormalMapper.selectByExample(example);
            List<HttpDanVehicleFormal> httpList = new ArrayList<>();
            for (DanVehicleFormal df : danVehicleFormalList) {
                HttpDanVehicleFormal httpDanVehicleFormal = new HttpDanVehicleFormal();
                BeanUtils.copyProperties(df, httpDanVehicleFormal);
                if (!FleetUtils.isEmptyStr(df.getFleetName())) {
                    Contact fleet = FleetConst.CONTACT_ID_MAP.get(Long.valueOf(df.getFleetName()));
                    httpDanVehicleFormal.setFleetNameTxt(fleet.getCname());
                }
                if (df.getVehicleNo() != null) {
                    Vehicle vehicle = FleetConst.VEHICLE_ID_MAP.get(new BigDecimal(df.getVehicleNo()));
                    httpDanVehicleFormal.setVehicleNoTxt(vehicle.getVehicleNo());
                    httpDanVehicleFormal.setIsDhy(vehicle.getIsDhy());//是否自有车辆
                }
                if (!FleetUtils.isEmptyStr(df.getClientName())) {
                    Contact client = FleetConst.CONTACT_ID_MAP.get(Long.valueOf(df.getClientName()));
                    httpDanVehicleFormal.setClientNameTxt(client.getCname());
                }
                httpList.add(httpDanVehicleFormal);
            }
            
            JSONArray resultArray  = JSONArray.fromObject(httpList,config);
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

    @Override
    public DanVehicleFormal getByPrimaryKey(BigDecimal id) {
        return danVehicleFormalMapper.selectByPrimaryKey(id);
    }

    @Override
    public boolean update(List<DanVehicleFormal> t, String employeeName) {
        if (t == null || t.size() == 0) return false;
        for (DanVehicleFormal danVehicleFormal : t) {
            if (!update(danVehicleFormal, employeeName))
                return false;
        }
        return true;
    }
}

