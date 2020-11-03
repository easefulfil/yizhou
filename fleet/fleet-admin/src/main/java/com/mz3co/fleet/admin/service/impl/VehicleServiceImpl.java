package com.mz3co.fleet.admin.service.impl;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JsonConfig;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.httpModel.HttpVehicle;
import com.mz3co.fleet.admin.httpModel.HttpVehicleNoCombox;
import com.mz3co.fleet.admin.httpModel.HttpVehicleSearchForm;
import com.mz3co.fleet.admin.service.VehicleSevice;
import com.mz3co.fleet.admin.util.ConstInitBean;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.admin.util.EasyuiTreeNode;
import com.mz3co.fleet.admin.util.FleetConst;
import com.mz3co.fleet.dataaccess.dao.VehicleMapper;
import com.mz3co.fleet.dataaccess.model.CodeLibraryExample;
import com.mz3co.fleet.dataaccess.model.Mileage;
import com.mz3co.fleet.dataaccess.model.Vehicle;
import com.mz3co.fleet.dataaccess.model.VehicleExample;
import com.mz3co.fleet.dataaccess.model.VehicleExample.Criteria;
import com.mz3co.fleet.page.Page;
import com.mz3co.sysadmin.service.utils.SysConst;

@Service
public class VehicleServiceImpl implements VehicleSevice {
	@Autowired
	private VehicleMapper vehicleMapper;

	@Override
	public Vehicle delete(Vehicle vehicle) {
		vehicle.setDelStatus((short) 1);
		vehicleMapper.updateByPrimaryKeySelective(vehicle);

		this.init_RESOURCES();
		return vehicle;
	}

	@Override
	public Vehicle update(Vehicle vehicle) {
		vehicleMapper.updateByPrimaryKeySelective(vehicle);

		this.init_RESOURCES();
		return vehicle;
	}

	@Override
	public Vehicle insert(Vehicle vehicle) {
		VehicleExample example = new VehicleExample();
		example.createCriteria().andVehicleNoEqualTo(vehicle.getVehicleNo());
		List<Vehicle> list = vehicleMapper.selectByExample(example);
		if (list.size() > 0) {
			if (vehicle.getIsjk() != null
					&& vehicle.getIsjk().equals(list.get(0).getIsjk()))
				return null;
			else if (vehicle.getIssh() != null
					&& vehicle.getIssh().equals(list.get(0).getIssh())) {
				return null;
			} else if (vehicle.getIsxc() != null
					&& vehicle.getIsxc().equals(list.get(0).getIsxc())) {
				return null;
			} else if (vehicle.getIslc() != null
					&& vehicle.getIslc().equals(list.get(0).getIslc())) {
				return null;
			} else if (vehicle.getIswhp() != null
					&& vehicle.getIswhp().equals(list.get(0).getIswhp())) {
				return null;
			} else {
				vehicle.setDelStatus((short) 0);
				vehicle.setId(list.get(0).getId());
				vehicleMapper.updateByPrimaryKeySelective(vehicle);
			}
		} else {
			vehicle.setDelStatus((short) 0);
			vehicleMapper.insertSelective(vehicle);
		}

		this.init_RESOURCES();
		return vehicle;
	}

	@Override
	public List<EasyuiTreeNode> getTree(String id, Vehicle vehicle) {
		String vehicleNo = null;
		VehicleExample example = new VehicleExample();
		Criteria criteria = example.createCriteria();
		List<Vehicle> vehlist = new ArrayList<Vehicle>();
		if (!StringUtils.isEmpty(id))
			criteria.andIdEqualTo(new BigDecimal(id));
		else
			criteria.andIdIsNotNull();
		criteria.andDelStatusNotEqualTo((short) 1);
		//车辆维修中车牌查询
		if (vehicle.getVehicleNo() != null) {

			try {
				vehicleNo = new String(vehicle.getVehicleNo().getBytes(
						"ISO-8859-1"), "UTF-8");
				criteria.andVehicleNoLike("%" + vehicleNo + "%");
			} catch (UnsupportedEncodingException e) { // TODO Auto-generated
														// catch block
				e.printStackTrace();
			}
		}
		 
		example.setOrderByClause("id");
		vehlist = vehicleMapper.selectByExample(example);
		List<String> list = new ArrayList<String>();
		for (Vehicle veh : vehlist) {
			String type = veh.getVehicleType();
			if (type != null)
				list.add(type);
		}
		HashSet h = new HashSet(list);
		list.clear();
		list.addAll(h);
		List<EasyuiTreeNode> tree = new ArrayList<EasyuiTreeNode>();
		for (int i = 0; i < list.size(); i++) {
			for (Vehicle veh : vehlist) {
				if (veh.getVehicleType() == list.get(i)) {
					EasyuiTreeNode node = new EasyuiTreeNode();
					node.setId(veh.getId().toString());
					node.setType(veh.getVehicleType());
					node.setIconCls("icon-lorryadd");
					// node.setText(veh.getVehicleNo());
					if (!StringUtils.isEmpty(veh.getVehicleNo()))
						node.setChildren(getSubCatalog(veh.getVehicleType(),
								vehicleNo));
					tree.add(node);
				}
			}
		}
		System.out.println(tree);		
		return tree;
	}

	private List<EasyuiTreeNode> getSubCatalog(String type, String vehicleNo) {
		VehicleExample example = new VehicleExample();
		Criteria criteria = example.createCriteria();
		List<Vehicle> vehlist = new ArrayList<Vehicle>();
		if (type != null)
			criteria.andVehicleTypeEqualTo(type);
		else
			criteria.andVehicleTypeIsNull();
		List<EasyuiTreeNode> tree = new ArrayList<EasyuiTreeNode>();
		criteria.andDelStatusNotEqualTo((short) 1);
		if (!StringUtils.isEmpty(vehicleNo))
			criteria.andVehicleNoLike("%" + vehicleNo + "%");
		vehlist = vehicleMapper.selectByExample(example);
		for (Vehicle veh : vehlist) {
			EasyuiTreeNode node = new EasyuiTreeNode();
			node.setId(veh.getId().toString());
			node.setText(veh.getVehicleNo());
			node.setType(veh.getVehicleType());
			node.setIconCls("icon-search");
			tree.add(node);
		}

		return tree;
	}

	@Override
	public Map<String, Object> getVehicleByPage(
			HttpVehicleSearchForm vehicleSearchForm, Integer pageSize,
			Integer pageNow) {
		String option = vehicleSearchForm.getQueryOption();
		String statusOption = vehicleSearchForm.getStatusQueryOption();
		String vehicleNo = vehicleSearchForm.getVehicleNo();
		// String queryText = vehicleSearchForm.getQueryText();
		String timeStart = vehicleSearchForm.getTimeStart();
		String timeEnd = vehicleSearchForm.getTimeEnd();
		String vehicleType = vehicleSearchForm.getVehicleType();
		String business = vehicleSearchForm.getBusiness();
		String isDhy = vehicleSearchForm.getIsDhy();
		String own_company = vehicleSearchForm.getOwn_company();
		String selfCode = vehicleSearchForm.getSelfCode();
		String vehicleBelong = vehicleSearchForm.getVehicleBelong();

		/*
		 * try { if (vehicleNo != null&&! new
		 * String(vehicleNo.getBytes("ISO-8859-1"), "UTF-8").contains("?")) try
		 * { vehicleNo = new String(vehicleNo.getBytes("ISO-8859-1"), "UTF-8");
		 * } catch (UnsupportedEncodingException e) { e.printStackTrace(); } }
		 * catch (UnsupportedEncodingException e1) { e1.printStackTrace(); }
		 */
		// if (vehicleType != null&&!vehicleType.contains("车"))
		/*
		 * try { vehicleType = new String(vehicleType.getBytes("ISO-8859-1"),
		 * "UTF-8"); } catch (UnsupportedEncodingException e) {
		 * e.printStackTrace(); }
		 */
		VehicleExample example = getQueryExample(selfCode, option,
				statusOption, vehicleNo, vehicleType, business, timeStart,
				timeEnd, isDhy, own_company,vehicleBelong);

		Page page = new Page();
		if (pageNow != null || pageSize != null) {
			page.setBegin((pageNow - 1) * pageSize);
			page.setEnd(pageNow * pageSize);
			example.setPage(page);
		}
		List<Vehicle> vehicleList = vehicleMapper.selectByExample(example);
		
		//按车牌号排序（字母、数字升序）
   	    Collections.sort(vehicleList, new Comparator<Vehicle>()   {
         public int compare(Vehicle o1, Vehicle o2) {
             return o1.getVehicleNo().toString().compareTo(o2.getVehicleNo().toString());
         }
   	    });
		int totalRecords = vehicleMapper.countByExample(example);


		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		// 此处有修改
		config.registerJsonValueProcessor(Date.class,
				new DateJsonValueProcessor("yyyy-MM-dd HH:mm:ss"));
		config.registerJsonValueProcessor(Object.class,
				new DateJsonValueProcessor("MM-dd"));

		Map<String, Object> map = new HashMap<String, Object>();
		JSONArray resultArray = JSONArray.fromObject(vehicleList, config);
		map.put("rows", resultArray);
		map.put("total", totalRecords);
		System.out.print(JSONArray.fromObject(map));
		return map;
	}

	private VehicleExample getQueryExample(String selfCode, String option,
			String statusOption, String vehicleNo, String vehicleType,
			String business, String timeStart, String timeEnd, String isDhy,
			String own_company,String vehicleBelong) {
		VehicleExample example = new VehicleExample();
		// 自编号
		if (!StringUtils.isEmpty(selfCode)
				&& !StringUtils.isEmpty(selfCode.trim())) {
			example.or().andSelfCodeLike("%" + selfCode.trim() + "%");
			return example;
		}

		Criteria criteria1 = example.createCriteria();
		Criteria criteria2 = example.createCriteria();
		Criteria criteria3 = example.createCriteria();
		Criteria criteria4 = example.createCriteria();

		divideCriteria(criteria1, option, statusOption, selfCode, vehicleNo,
				vehicleType, business, timeStart, timeEnd, isDhy, own_company,vehicleBelong);
		divideCriteria(criteria2, option, statusOption, selfCode, vehicleNo,
				vehicleType, business, timeStart, timeEnd, isDhy, own_company,vehicleBelong);
		divideCriteria(criteria3, option, statusOption, selfCode, vehicleNo,
				vehicleType, business, timeStart, timeEnd, isDhy, own_company,vehicleBelong);
		divideCriteria(criteria4, option, statusOption, selfCode, vehicleNo,
				vehicleType, business, timeStart, timeEnd, isDhy, own_company,vehicleBelong);

		if (!StringUtils.isEmpty(option) && !StringUtils.isEmpty(timeStart)
				&& !StringUtils.isEmpty(timeEnd)) {
			// 季检提醒
			if (option.equals("examineSeasonDate")) {
				criteria1.andExamineSeasonDate1GreaterThanOrEqualTo(timeStart)
						.andExamineSeasonDate1LessThanOrEqualTo(timeEnd);
				criteria2.andExamineSeasonDate2GreaterThanOrEqualTo(timeStart)
						.andExamineSeasonDate2LessThanOrEqualTo(timeEnd);
				criteria3.andExamineSeasonDate3GreaterThanOrEqualTo(timeStart)
						.andExamineSeasonDate3LessThanOrEqualTo(timeEnd);
				criteria4.andExamineSeasonDate4GreaterThanOrEqualTo(timeStart)
						.andExamineSeasonDate4LessThanOrEqualTo(timeEnd);
				example.or(criteria1);
				example.or(criteria2);
				example.or(criteria3);
				example.or(criteria4);
			}
			// 年检提醒
			else if (option.equals("serviceExamineDate")) {
				criteria1.andServiceExamineDate1Between(timeStart, timeEnd);
				criteria2.andServiceExamineDate2Between(timeStart, timeEnd);
				example.or(criteria1);
				example.or(criteria2);
			}
		}

		return example;
	}

	private Criteria divideCriteria(Criteria criteria, String option,
			String statusOption, String selfCode, String vehicleNo,
			String vehicleType, String business, String timeStart,
			String timeEnd, String isDhy, String own_company,String vehicleBelong) {

		// 车牌号
		if (!StringUtils.isEmpty(vehicleNo)
				&& !StringUtils.isEmpty(vehicleNo.trim())) {
			criteria.andVehicleNoLike("%" + vehicleNo.trim() + "%");
		}

		// 状态
		if (!StringUtils.isEmpty(statusOption)) {
			if ("空车".equals(statusOption)) {
				criteria.andStatusEqualTo("空车");
			} else if ("装货中".equals(statusOption)) {
				criteria.andStatusEqualTo("装货中");
			} else if ("运输中".equals(statusOption)) {
				criteria.andStatusEqualTo("运输中");
			} else if ("卸货中".equals(statusOption)) {
				criteria.andStatusEqualTo("卸货中");
			} else if ("返程".equals(statusOption)) {
				criteria.andStatusEqualTo("返程");
			}
		}

		// 所属公司
		if (!StringUtils.isEmpty(own_company)
				&& !StringUtils.isEmpty(own_company.trim())) {
			criteria.andOwnCompanyLike("%" + own_company.trim() + "%");
		}

		// 自有车辆
		if (!StringUtils.isEmpty(isDhy)) {
			if (isDhy.equals("是")) {
				criteria.andIsDhyLike("是");
			}
			if (isDhy.equals("否")) {
				criteria.andIsDhyLike("否");
			}
		}

		// 业务类型

		if (!StringUtils.isEmpty(business)) {
			if (business.contains("container")) {
				criteria.andIsjkEqualTo("是");
			}
			if (business.contains("van")) {
				criteria.andIsxcEqualTo("是");
			}
			if (business.contains("bulkvehicle")) {
				criteria.andIsshEqualTo("是");
			}
			if (business.contains("frozenvehicle")) {
				criteria.andIslcEqualTo("是");
			}
			if (business.contains("danvehicle")) {
				criteria.andIswhpEqualTo("是");
			}

		}

		// 没有被删除过的
		criteria.andDelStatusNotEqualTo((short) 1);

		// 车辆类型
		if (!StringUtils.isEmpty(vehicleType)) {
			String[] vtypes = vehicleType.split(",");
			criteria.andVehicleTypeIn(Arrays.asList(vtypes));
		}
		
		// 车辆归属
		if(!StringUtils.isEmpty(vehicleBelong)){
			criteria.andVehicleBelongEqualTo(vehicleBelong);
		}

		// 检查计划时间段查询
		if (!StringUtils.isEmpty(option) && !StringUtils.isEmpty(timeStart)
				&& !StringUtils.isEmpty(timeEnd)) {

			// 机油更换提醒
			if (option.equals("oilRemind")) {
				criteria.andOilRemindBetween(timeStart, timeEnd);
			}

			// 轮毂保养提醒
			else if (option.equals("hubRemind")) {
				criteria.andHubRemindBetween(timeStart, timeEnd);
			}

			// 强制保险提醒
			else if (option.equals("compulsoryInsuranceTime")) {
				criteria.andCompulsoryInsuranceTimeBetween(timeStart, timeEnd);
			}

			// 商业保险提醒
			else if (option.equals("businessInsuranceTime")) {
				criteria.andBusinessInsuranceTimeBetween(timeStart, timeEnd);
			}

			// 货运保险提醒
			else if (option.equals("carrierInsuranceTime")) {
				criteria.andCarrierInsuranceTimeBetween(timeStart, timeEnd);
			}

		}

		return criteria;
	}

	@Override
	public Vehicle getByPrimaryKey(BigDecimal Id) {
		return vehicleMapper.selectByPrimaryKey(Id);
	}

	@Override
	public List<HttpVehicleNoCombox> getVehicleNoCombox(String vehicleType,
			String fleetName) {
		List<HttpVehicleNoCombox> result = new ArrayList<HttpVehicleNoCombox>();
		// 加入vehicleType为空，则返回空，因此最好保证vehicalType必须不能为空
		if (vehicleType == null
				|| (!FleetConst.VEHICAL_MAP.containsKey(vehicleType) && !"全部"
						.equals(vehicleType))) {
			return null;
		}
		if ("全部".equals(vehicleType)) {

			/*
			 * for (Map<String, List<HttpVehicleNoCombox>> map :
			 * FleetConst.VEHICAL_MAP.values()) { for (List<HttpVehicleNoCombox>
			 * list : map.values()) { if (result == null) result = new
			 * ArrayList<HttpVehicleNoCombox>(); result.addAll(list); } }
			 */
			VehicleExample example = new VehicleExample();
			example.setOrderByClause("VEHICLE_NO ASC");
			Criteria criteria = example.createCriteria();
			short delStatus = 1;
			criteria.andDelStatusNotEqualTo(delStatus);
			List<Vehicle> list = vehicleMapper.selectByExample(example);
			List<HttpVehicleNoCombox> httpList = null;
			for (Vehicle v : list) {
				FleetConst.VEHICLE_ID_MAP.put(v.getId(), v);
				HttpVehicleNoCombox hv = new HttpVehicleNoCombox();
				BeanUtils.copyProperties(v, hv);
				result.add(hv);
			}

		} else {
			Map<String, List<HttpVehicleNoCombox>> map = FleetConst.VEHICAL_MAP
					.get(vehicleType);
			if (fleetName == null) {
				for (List<HttpVehicleNoCombox> list : map.values()) {
					if (result == null)
						result = new ArrayList<HttpVehicleNoCombox>();
					result.addAll(list);
				}
			} else if (!map.containsKey(fleetName)) {
				return null;
			} else {
				result = map.get(fleetName);
			}
		}
		return result;
	}

	@Override
	public void init_RESOURCES() {
		FleetConst.VEHICAL_MAP = new HashMap<String, Map<String, List<HttpVehicleNoCombox>>>();
		FleetConst.VEHICLE_ID_MAP = new HashMap<>();
		FleetConst.VEHICLE_NAME_MAP =  new HashMap<>();
		VehicleExample example = new VehicleExample();
		Criteria criteria = example.createCriteria();
		short delStatus = 1;
		criteria.andDelStatusNotEqualTo(delStatus);
		List<Vehicle> list = vehicleMapper.selectByExample(example);
		List<HttpVehicleNoCombox> httpList = null;
		for (Vehicle v : list) {
			
			FleetConst.VEHICLE_NAME_MAP.put(v.getVehicleNo(), v.getId());
			FleetConst.VEHICLE_ID_MAP.put(v.getId(), v);
			HttpVehicleNoCombox hv = new HttpVehicleNoCombox();
			BeanUtils.copyProperties(v, hv);
			// if (!FleetConst.VEHICAL_MAP.containsKey(v.getVehicleType())) {
			// httpList = new ArrayList<HttpVehicleNoCombox>();
			// FleetConst.VEHICAL_MAP.put(v.getVehicleType(), httpList);
			// } else {
			// httpList = FleetConst.VEHICAL_MAP.get(v.getVehicleType());
			// }
			if ("是".equals(v.getIsjk())) {
				addVehicleMap(hv, "集卡");
			}
			if ("是".equals(v.getIsxc())) {
				addVehicleMap(hv, "厢车");
			}
			if ("是".equals(v.getIssh())) {
				addVehicleMap(hv, "散货车");
			}
			if ("是".equals(v.getIslc())) {
				addVehicleMap(hv, "冷藏车");
			}
			if ("是".equals(v.getIswhp())) {
				addVehicleMap(hv, "危化车");
			} else {
				addVehicleMap(hv, "其他");
			}
		}
	}

	private void addVehicleMap(HttpVehicleNoCombox hv, String vehicleType) {
		Map<String, List<HttpVehicleNoCombox>> httpMap = null;
		List<HttpVehicleNoCombox> httpList = null;
		if (!FleetConst.VEHICAL_MAP.containsKey(vehicleType)) {
			// httpList = new ArrayList<HttpVehicleNoCombox>();
			httpMap = new HashMap<String, List<HttpVehicleNoCombox>>();
			FleetConst.VEHICAL_MAP.put(vehicleType, httpMap);
			if (!httpMap.containsKey(hv.getOwnCompany())) {
				httpList = new ArrayList<HttpVehicleNoCombox>();
				httpMap.put(hv.getOwnCompany(), httpList);
			} else {
				httpList = httpMap.get(hv.getOwnCompany());
			}
		} else {
			httpMap = FleetConst.VEHICAL_MAP.get(vehicleType);
			if (!httpMap.containsKey(hv.getOwnCompany())) {
				httpList = new ArrayList<HttpVehicleNoCombox>();
				httpMap.put(hv.getOwnCompany(), httpList);
			} else {
				httpList = httpMap.get(hv.getOwnCompany());
			}
		}
		httpList.add(hv);
	}

}
