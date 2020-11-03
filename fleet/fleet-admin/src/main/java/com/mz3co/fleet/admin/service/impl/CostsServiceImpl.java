package com.mz3co.fleet.admin.service.impl;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mz3co.fleet.admin.httpModel.HttpCosts;
import com.mz3co.fleet.admin.httpModel.HttpCostsSearchForm;
import com.mz3co.fleet.admin.httpModel.HttpVan;
import com.mz3co.fleet.admin.httpModel.HttpVanSearchForm;
import com.mz3co.fleet.admin.service.ContainerService;
import com.mz3co.fleet.admin.service.CostsService;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.admin.util.FleetConst;
import com.mz3co.fleet.admin.util.FleetUtils;
import com.mz3co.fleet.admin.util.MyUtil;
import com.mz3co.fleet.admin.util.UserLoginSessionUtil;
import com.mz3co.fleet.dataaccess.dao.ContactMapper;
import com.mz3co.fleet.dataaccess.dao.ContainerMapper;
import com.mz3co.fleet.dataaccess.dao.CostsMapper;
import com.mz3co.fleet.dataaccess.dao.TrackingLogMapper;
import com.mz3co.fleet.dataaccess.dao.VehicleMapper;
import com.mz3co.fleet.dataaccess.model.Contact;
import com.mz3co.fleet.dataaccess.model.ContactExample;
import com.mz3co.fleet.dataaccess.model.Container;
import com.mz3co.fleet.dataaccess.model.ContainerExample;
import com.mz3co.fleet.dataaccess.model.Costs;
import com.mz3co.fleet.dataaccess.model.CostsExample;
import com.mz3co.fleet.dataaccess.model.Van;
import com.mz3co.fleet.dataaccess.model.VanExample;
import com.mz3co.fleet.dataaccess.model.VanTask;
import com.mz3co.fleet.dataaccess.model.VanTaskExample;
import com.mz3co.fleet.dataaccess.model.VehicleExample;
import com.mz3co.fleet.dataaccess.model.CostsExample.Criteria;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.dataaccess.model.Vehicle;
import com.mz3co.fleet.page.Page;
import com.mz3co.fleet.util.TrackingLogCode;

@Service
public class CostsServiceImpl implements CostsService {

	@Autowired
	private ContainerService containerService;
	@Autowired
	private ContainerMapper containerMapper;
	@Autowired
	private CostsMapper costsMapper;
	@Autowired
	private ContactMapper contactMapper;
	@Autowired
	private VehicleMapper vehicleMapper;
	@Autowired
	private TrackingLogMapper trackingLogMapper;

	public TrackingLog createTrackingLog(Costs cost, String employeeName) {
		TrackingLog trackingLog = new TrackingLog();
		// 业务号
		trackingLog
				.setBusinessId(cost.getBusinessId() == null ? new BigDecimal(-1)
						: cost.getBusinessId());
		// 类型

		String type = "";
		if (cost.getBusinessType().equals("container")) {
			type = "集卡";
		} else if (cost.getBusinessType().equals("van")) {
			type = "厢车";
		} else if (cost.getBusinessType().equals("bulkVehicle")) {
			type = "散货";
		} else if (cost.getBusinessType().equals("frozenVehicle")) {
			type = "冷藏";
		} else if (cost.getBusinessType().equals("danVehicle")) {
			type = "危化车";
		}
		trackingLog.setType(type);
		// 操作时间
		trackingLog.setTime(new Date());
		trackingLog.setEmployeeName(employeeName);
		if (cost.getIsFormal() == null) {
			trackingLog.setTag(null);
		} else if (cost.getIsFormal() == 1) {
			trackingLog.setTag(TrackingLogCode.TAG[1]);
		} else {
			trackingLog.setTag(TrackingLogCode.TAG[0]);
		}
		trackingLog.setStatus(TrackingLogCode.STATUS[0]);
		return trackingLog;
	}

	@Override
	public Costs update(Costs costs, String employeeName) {
		costsMapper.updateByPrimaryKeySelective(costs);
		TrackingLog trackingLog = createTrackingLog(costs, employeeName);
		trackingLog.setOprate("修改:其他费用");
		Contact contact = contactMapper.selectByPrimaryKey(new Long(costs
				.getFleetName()));
		String remark = contact.getCname() + "/" + costs.getInExp() + "/"
				+ costs.getCostName() + "/" + costs.getCostMoney() + "";
		if (costs.getCheckFlag().equals("1")) {
			remark += "/" + "已审核";
		}
		trackingLog.setRemark(remark);

		trackingLogMapper.insert(trackingLog);
		return costs;
	}

	@Transactional
	@Override
	public void update(List<Costs> costs, String employeeName) {
		for (Costs eachCost : costs) {
			update(eachCost, employeeName);
		}
	}

	@Override
	public Costs insert(Costs costs, String employeeName) {
		costs.setDelStatus((short) 0);

		costs.setIsFormal(costs.getIsFormal() == null ? 0 : costs.getIsFormal());
		costs.setFormalId(costs.getFormalId() == null? new BigDecimal("-1" ): costs.getFormalId());
		costsMapper.insert(costs);
		TrackingLog trackingLog = createTrackingLog(costs, employeeName);
		trackingLog.setOprate("增加:其他费用");
		Contact contact = contactMapper.selectByPrimaryKey(new Long(costs
				.getFleetName()));
		String remark = contact.getCname() + "/" + costs.getInExp() + "/"
				+ costs.getCostName() + "/" + costs.getCostMoney();
		if (costs.getCheckFlag().equals("1")) {
			remark += "/" + "已审核";
		}
		trackingLog.setRemark(remark);
		trackingLogMapper.insert(trackingLog);
		return costs;
	}

	@Transactional
	@Override
	public void insert(List<Costs> costs, String employeeName) {
		for (Costs eachCost : costs) {
			insert(eachCost, employeeName);
		}
	}

	@Override
	public Costs delete(Costs costs, String employeeName) {
		costs.setDelStatus((short) 1);
		costsMapper.updateByPrimaryKeySelective(costs);
		TrackingLog trackingLog = createTrackingLog(costs, employeeName);
		trackingLog.setOprate("驳回:其他费用");
		Contact contact = contactMapper.selectByPrimaryKey(new Long(costs
				.getFleetName()));
		String remark = contact.getCname() + "/" + costs.getInExp() + "/"
				+ costs.getCostName() + "/" + costs.getCostMoney();
		if (costs.getCheckFlag().equals("1")) {
			remark += "/" + "已审核";
		}
		trackingLog.setRemark(remark);
		trackingLogMapper.insert(trackingLog);
		return costs;
	}

	@Override
	public Costs delete(Costs costs, String employeeName, boolean flag) {
		costs.setDelStatus((short) 1);
		costsMapper.deleteByPrimaryKey(costs.getId());
		TrackingLog trackingLog = createTrackingLog(costs, employeeName);
		trackingLog.setOprate("删除:其他费用");
		Contact contact = contactMapper.selectByPrimaryKey(new Long(costs
				.getFleetName()));
		String remark = contact.getCname() + "/" + costs.getInExp() + "/"
				+ costs.getCostName() + "/" + costs.getCostMoney();
		if (costs.getCheckFlag().equals("1")) {
			remark += "/" + "已审核";
		}
		trackingLog.setRemark(remark);
		trackingLogMapper.insert(trackingLog);
		return costs;
	}

	@Override
	public boolean delete(BigDecimal businessId, String employeeName) {
		CostsExample example = new CostsExample();
		Criteria criteria = example.createCriteria();
		criteria.andBusinessIdEqualTo(businessId)
				.andDelStatusEqualTo((short) 0);

		return false;

	}

	@Override
	public Map<String, Object> getCostsByBusinessId(BigDecimal businessId,
			String businessType, String isFormal, List<BigDecimal> vehicleIds,
			Long contactId, Date timeStart, Date timeEnd, Integer pageSize,
			Integer pageNow) {

		Map<String, Object> map = new HashMap<>();
		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		config.registerJsonValueProcessor(Date.class,
				new DateJsonValueProcessor("yyyy-MM-dd"));

		CostsExample example = new CostsExample();
		Criteria criteria = example.createCriteria();
		criteria.andDelStatusEqualTo((short) 0);
		if (isFormal != null && isFormal.equals("1")) {

		} else
			criteria.andIsFormalEqualTo((short) 0);
		if (businessId != null) {// 如果是业务费用则根据businessId和businessType字段关联费用
			criteria.andBusinessIdEqualTo(businessId);
		}
		if (businessType != null) {
			criteria.andBusinessTypeEqualTo(businessType);
		}
		if (contactId != null) {// 特殊费用则根据vehicleId和contactId关联
			criteria.andFleetNameEqualTo(contactId.toString());
		}
		if (vehicleIds != null) {
			criteria.andVehicleIdIn(vehicleIds);
		}
		if (timeStart != null && timeEnd != null) {
			criteria.andHappenDateBetween(timeStart, timeEnd);
		}
		// criteria.andDelStatusNotEqualTo((short) 1);
		Integer totalRecords = costsMapper.countByExample(example);
		Page page = new Page();
		page.setBegin((pageNow - 1) * pageSize);
		page.setEnd(pageNow * pageSize);
		example.setPage(page);
		List<Costs> list = costsMapper.selectByExample(example);
		List<HttpCosts> httpCostsList = new ArrayList<HttpCosts>();
		for (Costs cos : list) {
			HttpCosts httpCos = new HttpCosts();
			BeanUtils.copyProperties(cos, httpCos);
			if (!FleetUtils.isEmptyStr(cos.getFleetName())) {
				Contact contact = FleetConst.CONTACT_ID_MAP.get(new Long(cos
						.getFleetName()));
				httpCos.setFleetNameTxt(contact.getCname());
			}
			if (cos.getVehicleId() != null) {
				Vehicle vehicle = FleetConst.VEHICLE_ID_MAP.get(cos
						.getVehicleId());
				if (vehicle == null) {
					System.out.println("asd");
				}
				httpCos.setVehicleNoTxt(vehicle.getVehicleNo());
			}
			httpCostsList.add(httpCos);
		}
		HashSet<HttpCosts> h = new HashSet<HttpCosts>(httpCostsList);
		list.clear();
		list.addAll(h);

		map.put("rows", JSONArray.fromObject(list, config));
		map.put("total", totalRecords);
		return map;
	}

	@Override
	public Costs getByPrimaryKey(BigDecimal id) {
		// TODO Auto-generated method stub
		return costsMapper.selectByPrimaryKey(id);
	}



	@Override
	public JSONArray getCostsByBusinessIds(String businessIds) {
		if (businessIds == null || businessIds.equals("")) {
			return null;
		}
		String[] businessIdA = businessIds.split(",");
		List<BigDecimal> bList = new ArrayList<BigDecimal>();
		for (String b : businessIdA) {
			bList.add(new BigDecimal(b));
		}
		CostsExample example = new CostsExample();
		com.mz3co.fleet.dataaccess.model.CostsExample.Criteria criteria = example
				.createCriteria();
		criteria.andBusinessIdIn(bList);
		criteria.andCarryIdEqualTo(new BigDecimal(0));
		criteria.andDelStatusEqualTo((short) 0);
		List<Costs> getCostsList = costsMapper.selectByExample(example);
		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		config.registerJsonValueProcessor(Date.class,
				new DateJsonValueProcessor("yyyy-MM-dd"));

		return JSONArray.fromObject(getCostsList, config);
	}

	@Override
	public boolean isCostChecked(String businessId) {
		if (businessId == null || businessId.equals("")) {
			return true;
		}
		CostsExample example = new CostsExample();
		com.mz3co.fleet.dataaccess.model.CostsExample.Criteria criteria = example
				.createCriteria();
		criteria.andBusinessIdEqualTo(new BigDecimal(businessId));
		// criteria.andCarryIdEqualTo(new BigDecimal(0));
		criteria.andDelStatusEqualTo((short) 0);

		List<Costs> getContainerCostsList = costsMapper.selectByExample(example);
		for (Costs cost : getContainerCostsList) {
			if (cost.getCheckFlag().equals("1")) {
				return true;
			}
		}
		return false;
	}

	//根据费用的businessId，costname，remark（自动导入），inExp，fleetName判断费用是否存在

	private Costs getCosts(Costs cost) {
		// TODO Auto-generated method stub
		
		CostsExample example = new CostsExample();
		Criteria criteria = example.createCriteria();
		
		criteria.andBusinessIdEqualTo(cost.getBusinessId());
		criteria.andFleetNameEqualTo(cost.getFleetName());
		criteria.andCostNameEqualTo(cost.getCostName());
		criteria.andInExpEqualTo(cost.getInExp());
		criteria.andRemarkEqualTo(cost.getRemark());
		criteria.andBusinessTypeEqualTo(cost.getBusinessType());
		criteria.andVehicleIdEqualTo(cost.getVehicleId());
		criteria.andIsCarryEqualTo(cost.getIsCarry());
		criteria.andIsFormalEqualTo(cost.getIsFormal());
		
		criteria.andCaculateCostIdEqualTo(cost.getCaculateCostId());
		
		List<Costs> costsList = costsMapper.selectByExample(example);
		
		if(costsList.size() >0)
			return costsList.get(0);
		
		
		return null;
	}
	
	@Override
	public  void insertOrUpdateCosts(Costs cost,String employeeName){
		
		Costs existCost = this.getCosts(cost) ;
		
		//费用已存在			
		if(existCost != null){
		
			cost.setId(existCost.getId());
			this.update(cost,employeeName);
			
		}else
			// 插入费用表
			this.insert(cost, employeeName);
	}
	
	@Override
	public Map<String, Object> getVanByPage(HttpCostsSearchForm costsSearchForm, Integer pageSize, Integer pageNow) {
		String queryOption = costsSearchForm.getQueryOption();
		String queryText = costsSearchForm.getQueryText();
		String timeStart = costsSearchForm.getTimeStart();
		String timeEnd = costsSearchForm.getTimeEnd();
		String inExp = costsSearchForm.getInExp();//收付标记
		String costName = costsSearchForm.getCostName();//费用名称
		Map<String, Object> map = new HashMap<String, Object>();
		CostsExample example = new CostsExample();
		Criteria criteria = example.createCriteria();
		
		criteria.andDelStatusEqualTo((short) 0);
		criteria.andBusinessTypeEqualTo("extra");//只显示特殊费用
		//根据时间查询
		try {
				
			if (!StringUtils.isEmpty(timeStart)) {
					criteria.andHappenDateGreaterThanOrEqualTo(FleetUtils.formatDate(timeStart));
			}
			if (!StringUtils.isEmpty(timeEnd)) {
					criteria.andHappenDateLessThanOrEqualTo(FleetUtils.formatDate(timeEnd));
			}

		} catch (ParseException e) {
			e.printStackTrace();
			}

		if (!StringUtils.isEmpty(queryOption) && !StringUtils.isEmpty(queryText)) {
			if (queryOption.equals("contact")) {//往来户（结算单位）单一查询
					ContactExample e1 = new ContactExample();
					e1.or().andCnameLike("%" + queryText + "%");
					List<Contact> list = contactMapper.selectByExample(e1);
					List<String> ids = new ArrayList<String>();
					for (Contact v : list)
						ids.add(v.getId().toString());
					if (ids.size() != 0)
						criteria.andFleetNameIn(ids);
					else
						criteria.andDelStatusEqualTo((short) 1);
			}
			if (queryOption.equals("vehicle")) {//车辆多选查询
				String[] contacts = queryText.split(",");
				 //criteria.andVehicleTypeIn(Arrays.asList(contacts));
				VehicleExample e1 = new VehicleExample();
				for (String con : contacts) {
					//e1.or().andVehicleNoLike("%" + con + "%");
					e1.or().andVehicleNoEqualTo(con);
				}
				List<Vehicle> list = vehicleMapper.selectByExample(e1);
				List<BigDecimal> ids = new ArrayList<BigDecimal>();
				for (Vehicle v : list)
					ids.add(v.getId());
				if (ids.size() != 0)
					criteria.andVehicleIdIn(ids);
				else
					criteria.andDelStatusEqualTo((short) 1);// 置空
			}
		}
		
		//收付标记
        if (!FleetUtils.isEmptyStr(inExp)) {
            criteria.andInExpEqualTo(inExp);
        }
        //费用名称
        if(!FleetUtils.isEmptyStr(costName))
        	//criteria.andCostNameEqualTo(costName);//单选费用
        {
        	String[] costNames = costName.split(",");
        	List<String> costnameList = new ArrayList<String>();
    		for (String costname : costNames) {
    			costnameList.add(costname);
    		}
    		criteria.andCostNameIn(costnameList);
        }

		
		int totalRecords = costsMapper.countByExample(example);
		Page page = new Page();
		page.setBegin((pageNow - 1) * pageSize);
		page.setEnd(pageNow * pageSize);
		example.setPage(page);

		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));

		List<Costs> costsList = costsMapper.selectByExample(example);
		List<HttpCosts> httpCostsList = new ArrayList<>();
		for (Costs eachCosts : costsList) {
			HttpCosts httpCosts = new HttpCosts();
			BeanUtils.copyProperties(eachCosts, httpCosts);
			if (eachCosts.getVehicleId()!=null) {
				httpCosts.setVehicleNoTxt(FleetConst.VEHICLE_ID_MAP.get(eachCosts.getVehicleId()).getVehicleNo());
			}
			if (!FleetUtils.isEmptyStr(eachCosts.getFleetName())) {
				Contact contact = FleetConst.CONTACT_ID_MAP.get(Long.parseLong(eachCosts.getFleetName()));
				httpCosts.setFleetNameTxt(contact.getCname());
			}
			httpCostsList.add(httpCosts);
		}
		JSONArray resultArray = JSONArray.fromObject(httpCostsList, config);
		map.put("rows", resultArray);
		map.put("total", totalRecords);

		return map;
	}

}
