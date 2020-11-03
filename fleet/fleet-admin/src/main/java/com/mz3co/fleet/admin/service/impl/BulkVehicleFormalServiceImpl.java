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
import org.springframework.transaction.annotation.Transactional;

import com.mz3co.fleet.admin.exception.ExampleNotAvailiableException;
import com.mz3co.fleet.admin.httpModel.HttpBulkVehicleFormal;
import com.mz3co.fleet.admin.httpModel.HttpSearchForm;
import com.mz3co.fleet.admin.service.BulkVehicleFormalService;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.admin.util.FleetConst;
import com.mz3co.fleet.admin.util.FleetUtils;
import com.mz3co.fleet.dataaccess.dao.BulkVehicleFormalMapper;
import com.mz3co.fleet.dataaccess.dao.ContactMapper;
import com.mz3co.fleet.dataaccess.dao.CostsFormalMapper;
import com.mz3co.fleet.dataaccess.dao.CostsMapper;
import com.mz3co.fleet.dataaccess.dao.TrackingLogMapper;
import com.mz3co.fleet.dataaccess.dao.VehicleMapper;
import com.mz3co.fleet.dataaccess.model.BulkVehicleFormal;
import com.mz3co.fleet.dataaccess.model.BulkVehicleFormalExample;
import com.mz3co.fleet.dataaccess.model.Contact;
import com.mz3co.fleet.dataaccess.model.Costs;
import com.mz3co.fleet.dataaccess.model.CostsExample;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.dataaccess.model.Vehicle;
import com.mz3co.fleet.page.Page;
import com.mz3co.fleet.util.TrackingLogCode;


/**
 * @author Best_
 * 2015年11月24日 下午2:26:43
 */
@Service
public class BulkVehicleFormalServiceImpl implements BulkVehicleFormalService
{
    @Autowired
    private BulkVehicleFormalMapper bulkVehicleFormalMapper;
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
    public boolean insert(BulkVehicleFormal bulkVehicleFormal, String employeeName) {
        bulkVehicleFormal.setDelStatus((short) 0);
        if(this.doTracking(bulkVehicleFormal, employeeName) && bulkVehicleFormalMapper.insertSelective(bulkVehicleFormal) == 1)
            return true;
        return false;
    }

    @Override
    public void insertAndCosts(BulkVehicleFormal bulkVehicleFormal) {
        if(bulkVehicleFormal.getId()==null){
            bulkVehicleFormal.setDelStatus((short) 0);
            bulkVehicleFormalMapper.insert(bulkVehicleFormal);
            //审核通过，将所有总单的费用记录都加上运单id
            CostsExample example = new CostsExample();
            CostsExample.Criteria criteria = example.createCriteria();
            criteria.andBusinessIdEqualTo(bulkVehicleFormal.getBusinessId());
            List<Costs> list = costsMapper.selectByExample(example);
            for(Costs cost : list){
                cost.setFormalId(bulkVehicleFormal.getId());
                cost.setDelStatus((short)0);
                costsMapper.updateByPrimaryKeySelective(cost);
            }
        }
    }

    @Override
    public BulkVehicleFormal insertNull(String employeeName, String businessType) {
        BulkVehicleFormal bulkVehicleFormal = new BulkVehicleFormal();
        if(businessType.equals("bulkVehicle")){//拖卡业务类型时间为第二天
            bulkVehicleFormal.setStartTime(DateHandler.dateToStr(
                    DateHandler.addDay(new Date(), 1), "yyyy-MM-dd HH:mm:ss"));
        }else {//带货时间为当天
            bulkVehicleFormal.setStartTime(DateHandler.dateToStr(new Date(), "yyyy-MM-dd HH:mm:ss"));
        }
        bulkVehicleFormal.setEditTime(DateHandler.dateToStr(new Date(),
                "yyyy-MM-dd HH:mm:ss"));
        bulkVehicleFormal.setBusinessType(businessType);
        bulkVehicleFormal.setDelStatus((short) 0);
        if (bulkVehicleFormalMapper.insert(bulkVehicleFormal) != 1)
            return null;
        bulkVehicleFormal.setId(bulkVehicleFormalMapper.selectMaxId());
        return bulkVehicleFormal;
    }
    
    @Transactional
    @Override
    public boolean update(List<BulkVehicleFormal> bulkVehicleFormalList, String employeeName)
    {
        if (bulkVehicleFormalList == null || bulkVehicleFormalList.size() == 0) return false;
        for (BulkVehicleFormal bulkVehicleFormal : bulkVehicleFormalList) {
            if (!update(bulkVehicleFormal, employeeName))
                return false;
        }
        return true;
    }
    @Override
    public boolean update(BulkVehicleFormal bulkVehicleFormal, String employeeName) {
        return this.doTracking(bulkVehicleFormal, employeeName) && bulkVehicleFormalMapper.updateByPrimaryKeySelective(bulkVehicleFormal) == 1;
    }
    @Transactional
    @Override
    public BulkVehicleFormal delete(BulkVehicleFormal bulkVehicleFormal) {
        bulkVehicleFormal.setDelStatus((short) 1);
        bulkVehicleFormalMapper.updateByPrimaryKeySelective(bulkVehicleFormal);
        if(bulkVehicleFormal.getBusinessId() == null) return bulkVehicleFormal;
        //将运单新增记录标记为DEL状态
        CostsExample example = new CostsExample();
        com.mz3co.fleet.dataaccess.model.CostsExample.Criteria criteria = example.createCriteria();
        //查询运单录入的、运单ID等于当前的ID的所有未删除的数据
        criteria.andIsFormalEqualTo((short)1).andFormalIdEqualTo(bulkVehicleFormal.getId()).andDelStatusEqualTo((short)0).andBusinessIdEqualTo(bulkVehicleFormal.getBusinessId());
        List<Costs> list = costsMapper.selectByExample(example);
        for(Costs cost : list){
            cost.setDelStatus((short) 1);
            costsMapper.updateByPrimaryKeySelective(cost);
        }
        
        //删除原来总单费用记录中的运单id记录
        example = new CostsExample();
        criteria = example.createCriteria();
        criteria.andIsFormalEqualTo((short)0).andFormalIdEqualTo(bulkVehicleFormal.getId()).andDelStatusEqualTo((short)0).andBusinessIdEqualTo(bulkVehicleFormal.getBusinessId());
        list = costsMapper.selectByExample(example);
        for(Costs cost : list){
            cost.setFormalId(null);
            //运单中输入的费用驳回后置为删除状态，重新审核后费用还原--fqm
            if(cost.getIsFormal()==1){
            	cost.setDelStatus((short) 1);
            }
            costsMapper.updateByPrimaryKey(cost);
        }
        return bulkVehicleFormal;
    }
    
    private boolean doTracking(BulkVehicleFormal bulkVehicleFormal, String employeeName) {
        TrackingLog trackingLog = this.createTrackingLog(bulkVehicleFormal, employeeName);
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
    private TrackingLog createTrackingLog(BulkVehicleFormal bulkVehicleFormal, String employeeName) {
        TrackingLog trackingLog = new TrackingLog();
        // 根据id
        trackingLog.setBusinessId(bulkVehicleFormal.getBusinessId());
        //trackingLog.setBusinessId(containerMapper.selectMaxId());
        // 散货
        trackingLog.setType(TrackingLogCode.TYPE[2]);
        // 操作人
        trackingLog.setEmployeeName(employeeName);
        //操作时间
        trackingLog.setTime(new Date());
        //状态
        trackingLog.setStatus(TrackingLogCode.STATUS[0]);
        //日志类型：运单
        trackingLog.setTag(TrackingLogCode.TAG[1]);
        
        // 记录 录单
        if (bulkVehicleFormal.getId() == null) {
            trackingLog.setOprate(TrackingLogCode.CONTAINER_OPRATE[0]);

            trackingLog.setRemark("");
            return trackingLog;
        }

        BulkVehicleFormal oldBulkVehicleFormal = bulkVehicleFormalMapper.selectByPrimaryKey(bulkVehicleFormal.getId());

        String oprate = "";
        String remark = "";

        if (!"".equals(bulkVehicleFormal.getBoxNo())) {
            // 录箱号
            if (oldBulkVehicleFormal.getBoxNo() == null)
                oprate = TrackingLogCode.CONTAINER_OPRATE[1];
                // 修改箱号
            else if (!bulkVehicleFormal.getBoxNo().equals(oldBulkVehicleFormal.getBoxNo())) {

                oprate = TrackingLogCode.CONTAINER_OPRATE[2];
                remark = "修改前箱号:" + oldBulkVehicleFormal.getBoxNo();
            }
        }

        if (!"".equals(bulkVehicleFormal.getSealNo())) {

            // 录封号
            if (oldBulkVehicleFormal.getSealNo() == null)
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[3];
                // 修改封号
            else if (!bulkVehicleFormal.getSealNo().equals(oldBulkVehicleFormal.getSealNo())) {
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[4];

                remark += " " + "修改前封号:" + oldBulkVehicleFormal.getSealNo();
            }
        }

        if (!"".equals(bulkVehicleFormal.getBillNo())) {
            // 录提单号
            if (oldBulkVehicleFormal.getBillNo() == null)
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[5];

                // 修改提单号
            else if (!bulkVehicleFormal.getBillNo().equals(oldBulkVehicleFormal.getBillNo())) {
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[6];
                remark += " " + "修改前提单号:" + oldBulkVehicleFormal.getBillNo();
            }

        }
        trackingLog.setOprate(oprate);

        trackingLog.setRemark(remark);

        return trackingLog;
    }
    @Override
    public Map<String, Object> getByPage(HttpSearchForm bulkVehicleSearchForm, Integer pageSize, Integer pageNow) {
        String option=bulkVehicleSearchForm.getQueryOption();
        String timeQueryOption = bulkVehicleSearchForm.getTimeQueryOption();
        String businessType = bulkVehicleSearchForm.getBusinessType();
        String queryText=bulkVehicleSearchForm.getQueryText();
        String editTime=bulkVehicleSearchForm.getStartTime();
        String timeStart=bulkVehicleSearchForm.getTimeStart();
        String timeEnd=bulkVehicleSearchForm.getTimeEnd();
        Map<String,Object> map=new HashMap<String,Object>();
        BulkVehicleFormalExample example=null;
        try {
            example = FleetUtils.getFleetGenericExample(option, timeQueryOption, queryText, businessType,
                    BulkVehicleFormalExample.class, contactMapper, vehicleMapper, editTime, timeStart, timeEnd);
            example.setOrderByClause(" business_id desc");
            int totalRecords = bulkVehicleFormalMapper.countByExample(example);
            Page page = new Page();
            page.setBegin((pageNow - 1) * pageSize);
            page.setEnd(pageNow * pageSize);
            if (example != null)
                example.setPage(page);

            JsonConfig config = new JsonConfig();
            config.setIgnoreDefaultExcludes(false);
            config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));

            List<BulkVehicleFormal> bulkVehicleFormalList = bulkVehicleFormalMapper.selectByExample(example);
            List<HttpBulkVehicleFormal> httpList = new ArrayList<>();
            for (BulkVehicleFormal bulkVehicleFormal : bulkVehicleFormalList) {
                HttpBulkVehicleFormal httpBulkVehicleFormal = new HttpBulkVehicleFormal();
                BeanUtils.copyProperties(bulkVehicleFormal, httpBulkVehicleFormal);
                if (!FleetUtils.isEmptyStr(bulkVehicleFormal.getFleetName())) {
                    Contact fleet = FleetConst.CONTACT_ID_MAP.get(Long.valueOf(bulkVehicleFormal.getFleetName()));
                    httpBulkVehicleFormal.setFleetNameTxt(fleet.getCname());
                }
                if (bulkVehicleFormal.getVehicleNo() != null) {
                    Vehicle vehicle = FleetConst.VEHICLE_ID_MAP.get(new BigDecimal(bulkVehicleFormal.getVehicleNo()));
                    httpBulkVehicleFormal.setVehicleNoTxt(vehicle.getVehicleNo());
                    httpBulkVehicleFormal.setIsDhy(vehicle.getIsDhy());//是否自有车辆
                }
                if (!FleetUtils.isEmptyStr(bulkVehicleFormal.getClientName())) {
                    Contact client = FleetConst.CONTACT_ID_MAP.get(Long.valueOf(bulkVehicleFormal.getClientName()));
                    httpBulkVehicleFormal.setClientNameTxt(client.getCname());
                }
                httpList.add(httpBulkVehicleFormal);
            }
            JSONArray resultArray = JSONArray.fromObject(httpList, config);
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
    public BulkVehicleFormal getByPrimaryKey(BigDecimal id) {
        return bulkVehicleFormalMapper.selectByPrimaryKey(id);
    }
}
