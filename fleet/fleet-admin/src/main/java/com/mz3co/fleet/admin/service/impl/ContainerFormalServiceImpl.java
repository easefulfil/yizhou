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
import com.mz3co.fleet.admin.httpModel.HttpContainerFormal;
import com.mz3co.fleet.admin.httpModel.HttpSearchForm;
import com.mz3co.fleet.admin.service.ContainerFormalService;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.admin.util.FleetConst;
import com.mz3co.fleet.admin.util.FleetUtils;
import com.mz3co.fleet.dataaccess.dao.ContactMapper;
import com.mz3co.fleet.dataaccess.dao.ContainerFormalMapper;
import com.mz3co.fleet.dataaccess.dao.CostsFormalMapper;
import com.mz3co.fleet.dataaccess.dao.CostsMapper;
import com.mz3co.fleet.dataaccess.dao.TrackingLogMapper;
import com.mz3co.fleet.dataaccess.dao.VehicleMapper;
import com.mz3co.fleet.dataaccess.model.Contact;
import com.mz3co.fleet.dataaccess.model.ContainerFormal;
import com.mz3co.fleet.dataaccess.model.ContainerFormalExample;
import com.mz3co.fleet.dataaccess.model.Costs;
import com.mz3co.fleet.dataaccess.model.CostsExample;
import com.mz3co.fleet.dataaccess.model.CostsExample.Criteria;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.dataaccess.model.Vehicle;
import com.mz3co.fleet.page.Page;
import com.mz3co.fleet.util.TrackingLogCode;
@Service
public class ContainerFormalServiceImpl implements ContainerFormalService{
	@Autowired
	private ContainerFormalMapper containerFormalMapper;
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
    public boolean insert(ContainerFormal containerFormal, String employeeName) {
        containerFormal.setDelStatus((short) 0);
        if(this.doTracking(containerFormal, employeeName) && containerFormalMapper.insertSelective(containerFormal) == 1)
            return true;
        return false;
    }
    
	@Override
	public void insertAndCosts(ContainerFormal containerFormal) {
		if(containerFormal.getId()==null){
			containerFormal.setDelStatus((short) 0);
			containerFormalMapper.insert(containerFormal);
			//审核通过，将所有总单的费用记录都加上运单id
			CostsExample example = new CostsExample();
			Criteria criteria = example.createCriteria(); 
			criteria.andBusinessIdEqualTo(containerFormal.getBusinessId());
			List<Costs> list = costsMapper.selectByExample(example);
			for(Costs cost : list){
			    cost.setFormalId(containerFormal.getId());
			    cost.setDelStatus((short)0);
			    costsMapper.updateByPrimaryKeySelective(cost);
			}
		}	
	}

    @Override
    public ContainerFormal insertNull(String employeeName, String businessType) {
        ContainerFormal container = new ContainerFormal();
        if(businessType.equals("container")){//拖卡业务类型时间为第二天
            container.setStartTime(DateHandler.dateToStr(
                    DateHandler.addDay(new Date(), 1), "yyyy-MM-dd HH:mm:ss"));
        }else {//带货时间为当天
            container.setStartTime(DateHandler.dateToStr(new Date(), "yyyy-MM-dd HH:mm:ss"));
        }
        container.setEditTime(DateHandler.dateToStr(new Date(),
                "yyyy-MM-dd HH:mm:ss"));
        container.setBusinessType(businessType);
        container.setDelStatus((short) 0);
        if (containerFormalMapper.insert(container) != 1)
            return null;
        container.setId(containerFormalMapper.selectMaxId());
        return container;
    }

    @Override
	public boolean update(ContainerFormal containerFormal, String employeeName) {
		containerFormal.setDelStatus((short) 0);
		return this.doTracking(containerFormal, employeeName)
                && containerFormalMapper.updateByPrimaryKeySelective(containerFormal) == 1 ? true : false;
	}

    @Override
	public ContainerFormal delete(ContainerFormal containerFormal) {
		containerFormal.setDelStatus((short) 1);
		containerFormalMapper.updateByPrimaryKeySelective(containerFormal);
		if(containerFormal.getBusinessId() == null) return containerFormal;
		//将运单新增记录标记为DEL状态
		CostsExample example = new CostsExample();
		com.mz3co.fleet.dataaccess.model.CostsExample.Criteria criteria = example.createCriteria();
		//查询运单录入的、运单ID等于当前的ID的所有未删除的数据
		criteria.andIsFormalEqualTo((short)1).andFormalIdEqualTo(containerFormal.getId()).andDelStatusEqualTo((short)0).andBusinessIdEqualTo(containerFormal.getBusinessId());
		List<Costs> list = costsMapper.selectByExample(example);
		for(Costs cost : list){
		    cost.setDelStatus((short) 1);
		    costsMapper.updateByPrimaryKeySelective(cost);
		}
		
		//删除原来总单费用记录中的运单id记录
		example = new CostsExample();
        criteria = example.createCriteria();
        criteria.andIsFormalEqualTo((short)0).andFormalIdEqualTo(containerFormal.getId()).andDelStatusEqualTo((short)0).andBusinessIdEqualTo(containerFormal.getBusinessId());
        list = costsMapper.selectByExample(example);
        for(Costs cost : list){
            cost.setFormalId(null);
            //运单中输入的费用驳回后置为删除状态，重新审核后费用还原--fqm
            if(cost.getIsFormal()==1){
            	cost.setDelStatus((short) 1);
            }
            costsMapper.updateByPrimaryKey(cost);
        }
        
		return containerFormal;
	}
    
    private boolean doTracking(ContainerFormal containerFormal, String employeeName) {
        TrackingLog trackingLog = this.createTrackingLog(containerFormal, employeeName);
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
    private TrackingLog createTrackingLog(ContainerFormal containerFormal, String employeeName) {
        TrackingLog trackingLog = new TrackingLog();
        // 根据id
        trackingLog.setBusinessId(containerFormal.getBusinessId());
        //trackingLog.setBusinessId(containerMapper.selectMaxId());
        // 集卡
        trackingLog.setType(TrackingLogCode.TYPE[0]);
        // 操作人
        trackingLog.setEmployeeName(employeeName);
        //操作时间
        trackingLog.setTime(new Date());
        //状态
        trackingLog.setStatus(TrackingLogCode.STATUS[0]);
        //日志类型：运单
        trackingLog.setTag(TrackingLogCode.TAG[1]);
        
        // 记录 录单
        if (containerFormal.getId() == null) {
            trackingLog.setOprate(TrackingLogCode.CONTAINER_OPRATE[0]);

            trackingLog.setRemark("");
            return trackingLog;
        }

        ContainerFormal oldContainerFormal = containerFormalMapper.selectByPrimaryKey(containerFormal.getId());

        String oprate = "";
        String remark = "";

        if (!"".equals(containerFormal.getBoxNo())) {
            // 录箱号
            if (oldContainerFormal.getBoxNo() == null)
                oprate = TrackingLogCode.CONTAINER_OPRATE[1];
                // 修改箱号
            else if (!containerFormal.getBoxNo().equals(oldContainerFormal.getBoxNo())) {

                oprate = TrackingLogCode.CONTAINER_OPRATE[2];
                remark = "修改前箱号:" + oldContainerFormal.getBoxNo();
            }
        }

        if (!"".equals(containerFormal.getSealNo())) {

            // 录封号
            if (oldContainerFormal.getSealNo() == null)
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[3];
                // 修改封号
            else if (!containerFormal.getSealNo().equals(oldContainerFormal.getSealNo())) {
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[4];

                remark += " " + "修改前封号:" + oldContainerFormal.getSealNo();
            }
        }

        if (!"".equals(containerFormal.getBillNo())) {
            // 录提单号
            if (oldContainerFormal.getBillNo() == null)
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[5];

                // 修改提单号
            else if (!containerFormal.getBillNo().equals(oldContainerFormal.getBillNo())) {
                oprate += " " + TrackingLogCode.CONTAINER_OPRATE[6];
                remark += " " + "修改前提单号:" + oldContainerFormal.getBillNo();
            }

        }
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
        ContainerFormalExample example = null;
        try {
            example = FleetUtils.getFleetGenericExample(option, timeQueryOption, queryText, businessType,
                    ContainerFormalExample.class, contactMapper, vehicleMapper, editTime, timeStart, timeEnd);
            example.setOrderByClause(" business_id desc");
            int totalRecords = containerFormalMapper.countByExample(example);
            Page page=new Page();
            page.setBegin((pageNow-1)*pageSize);
            page.setEnd(pageNow * pageSize);
            if (example != null)
                example.setPage(page);

            JsonConfig config = new JsonConfig();
            config.setIgnoreDefaultExcludes(false);
            config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));

            List<ContainerFormal> containerFormalList=containerFormalMapper.selectByExample(example);
            List<HttpContainerFormal> httpList = new ArrayList<>();
            for (ContainerFormal cf : containerFormalList) {
                HttpContainerFormal httpContainerFormal = new HttpContainerFormal();
                BeanUtils.copyProperties(cf, httpContainerFormal);
                if (!FleetUtils.isEmptyStr(cf.getFleetName())) {
                    Contact fleet = FleetConst.CONTACT_ID_MAP.get(Long.valueOf(cf.getFleetName()));
                    httpContainerFormal.setFleetNameTxt(fleet.getCname());
                }
                if (cf.getVehicleNo() != null) {
                    Vehicle vehicle = FleetConst.VEHICLE_ID_MAP.get(new BigDecimal(cf.getVehicleNo()));
                    httpContainerFormal.setVehicleNoTxt(vehicle.getVehicleNo());
                    httpContainerFormal.setIsDhy(vehicle.getIsDhy());//是否自有车辆
                }
                if (!FleetUtils.isEmptyStr(cf.getClientName())) {
                    Contact client = FleetConst.CONTACT_ID_MAP.get(Long.valueOf(cf.getClientName()));
                    httpContainerFormal.setClientNameTxt(client.getCname());
                }
                httpList.add(httpContainerFormal);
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
	public ContainerFormal getByPrimaryKey(BigDecimal id) {
		return containerFormalMapper.selectByPrimaryKey(id);
	}

    @Override
    public boolean update(List<ContainerFormal> t, String employeeName) {
        if (t == null || t.size() == 0) return false;
        for (ContainerFormal containerFormal : t) {
            if (!update(containerFormal, employeeName))
                return false;
        }
        return true;
    }
}
