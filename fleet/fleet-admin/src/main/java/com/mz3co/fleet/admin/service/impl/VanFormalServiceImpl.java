package com.mz3co.fleet.admin.service.impl;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JsonConfig;

import org.apache.commons.lang.math.NumberUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.mz3co.fleet.admin.httpModel.HttpVan;
import com.mz3co.fleet.admin.httpModel.HttpVanSearchForm;
import com.mz3co.fleet.admin.service.VanFormalService;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.admin.util.FleetConst;
import com.mz3co.fleet.admin.util.FleetUtils;
import com.mz3co.fleet.admin.util.MyUtil;
import com.mz3co.fleet.dataaccess.dao.ContactMapper;
import com.mz3co.fleet.dataaccess.dao.CostsMapper;
import com.mz3co.fleet.dataaccess.dao.TrackingLogMapper;
import com.mz3co.fleet.dataaccess.dao.VanFormalMapper;
import com.mz3co.fleet.dataaccess.dao.VanTaskMapper;
import com.mz3co.fleet.dataaccess.dao.VehicleMapper;
import com.mz3co.fleet.dataaccess.model.Contact;
import com.mz3co.fleet.dataaccess.model.ContactExample;
import com.mz3co.fleet.dataaccess.model.ContainerFormal;
import com.mz3co.fleet.dataaccess.model.Costs;
import com.mz3co.fleet.dataaccess.model.CostsExample;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.dataaccess.model.Van;
import com.mz3co.fleet.dataaccess.model.VanFormal;
import com.mz3co.fleet.dataaccess.model.VanFormalExample;
import com.mz3co.fleet.dataaccess.model.VanTask;
import com.mz3co.fleet.dataaccess.model.VanTaskExample;
import com.mz3co.fleet.dataaccess.model.VanFormalExample.Criteria;
import com.mz3co.fleet.dataaccess.model.Vehicle;
import com.mz3co.fleet.dataaccess.model.VehicleExample;
import com.mz3co.fleet.page.Page;
import com.mz3co.fleet.util.TrackingLogCode;

@Service
public class VanFormalServiceImpl implements VanFormalService {
	@Autowired
	private VanFormalMapper vanFormalMapper;
	@Autowired
	private ContactMapper contactMapper;
	@Autowired
	private VehicleMapper vehicleMapper;

	@Autowired
	private CostsMapper costsMapper;
	
	@Autowired 
	private TrackingLogMapper   trackingLogMapper;
	@Autowired
	private VanTaskMapper vanTaskMapper;
	

	@Override
	public Map<String, Object> getVanFormalByPage(HttpVanSearchForm vanSearchForm, Integer pageSize, Integer pageNow) {
		String selectTime = vanSearchForm.getSelectTime();
		String queryOption = vanSearchForm.getQueryOption();
		String queryText = vanSearchForm.getQueryText();
		String startTime = vanSearchForm.getStartTime();
		String timeStart = vanSearchForm.getTimeStart();
		String timeEnd = vanSearchForm.getTimeEnd();
		Map<String, Object> map = new HashMap<String, Object>();
		VanFormalExample example = new VanFormalExample();
		Criteria criteria = example.createCriteria();

		if (!StringUtils.isEmpty(selectTime) && selectTime.equals("entryDate")) {
			try {
				if (!StringUtils.isEmpty(timeStart)) {
					criteria.andEntryDateGreaterThanOrEqualTo(FleetUtils.formatDate(timeStart));
				}
				if (!StringUtils.isEmpty(timeEnd)) {
					criteria.andEntryDateLessThanOrEqualTo(FleetUtils.formatDate(timeEnd));
				}

			} catch (ParseException e) {
				e.printStackTrace();
			}
		} else {
			try {
				if (!FleetUtils.isEmptyStr(startTime) && !startTime.equals("")) {
	                criteria.andTransportDateGreaterThanOrEqualTo(FleetUtils.formatDate(startTime));
	                criteria.andTransportDateLessThanOrEqualTo(FleetUtils.formatDate(startTime));
	            }
				if (!StringUtils.isEmpty(timeStart)) {
					criteria.andTransportDateGreaterThanOrEqualTo(FleetUtils.formatDate(timeStart));
				}
				if (!StringUtils.isEmpty(timeEnd)) {
					criteria.andTransportDateLessThanOrEqualTo(FleetUtils.formatDate(timeEnd));
				}

			} catch (ParseException e) {
				e.printStackTrace();
			}

		}

		if (!StringUtils.isEmpty(queryOption) && !StringUtils.isEmpty(queryText)) {
			if (queryOption.equals("fleetName")) {//车队
				ContactExample e1 = new ContactExample();
				e1.or().andCnameLike("%" + queryText + "%");
				List<Contact> list = contactMapper.selectByExample(e1);
				List<String> ids = new ArrayList<String>();
				for (Contact v : list)
					ids.add(v.getId().toString());
				if (ids.size() != 0)
					criteria.andTransportCompanyIn(ids);
				else
					criteria.andDelStatusEqualTo((short) 1);
			}
			if (queryOption.equals("vehicleNo")) {
				VehicleExample e1 = new VehicleExample();
				e1.or().andVehicleNoLike("%" + queryText + "%");
				List<Vehicle> list = vehicleMapper.selectByExample(e1);
				List<String> ids = new ArrayList<String>();
				for (Vehicle v : list)
					ids.add(v.getId().toString());
				if (ids.size() != 0)
					criteria.andVehicleNoIn(ids);
				else
					criteria.andDelStatusEqualTo((short) 1);// 置空
			}
			if (queryOption.equals("clientName")) {
				ContactExample e1 = new ContactExample();
				e1.or().andCnameLike("%" + queryText + "%").andTypeLike("%客户%");
				List<Contact> list = contactMapper.selectByExample(e1);
				List<String> ids = new ArrayList<String>();
				for (Contact v : list)
					ids.add(v.getId().toString());
				
				if (ids.size() != 0)
					//criteria.andClientNameIn(ids);
					criteria.andClientCodeIn(ids);
				else
					criteria.andDelStatusEqualTo((short) 1);
			}
			if (queryOption.equals("selfCode")) {
				VehicleExample e1 = new VehicleExample();
				e1.or().andSelfCodeLike("%" + queryText + "%");
				List<Vehicle> list = vehicleMapper.selectByExample(e1);
				List<String> ids = new ArrayList<String>();
				for (Vehicle v : list)
					ids.add(v.getId().toString());
				if (ids.size() != 0)
					criteria.andVehicleNoIn(ids);
				else
					criteria.andDelStatusEqualTo((short) 1);// 置空
			}
			if (queryOption.equals("destination")) {
				VanTaskExample e1 = new VanTaskExample();
				e1.or().andUnloadNameLike("%" + queryText + "%");
				List<VanTask> list = vanTaskMapper.selectByExample(e1);
				List<BigDecimal> ids = new ArrayList<BigDecimal>();
				for (VanTask v : list)
					ids.add(v.getBusinessId());
				if (ids.size() != 0)
					//criteria.andIdIn(ids);//总单任务里任务通过businessId关联总单的Id
					criteria.andBusinessIdIn(ids);//运单任务里任务通过businessID关联运单的businessID
				else
					criteria.andDelStatusEqualTo((short) 1);// 置空
			}
			if (queryOption.equals("transportBill")) {//运输单号
				VanTaskExample e1 = new VanTaskExample();
				e1.or().andTransportBillLike("%" + queryText + "%");
				List<VanTask> list = vanTaskMapper.selectByExample(e1);
				List<BigDecimal> ids = new ArrayList<BigDecimal>();
				for (VanTask v : list)
					ids.add(v.getBusinessId());
				if (ids.size() != 0)
					criteria.andBusinessIdIn(ids);//运单任务里任务通过businessID关联运单的businessID
				else
					criteria.andDelStatusEqualTo((short) 1);// 置空
			}
			if (queryOption.equals("driverName")) {//司机
				criteria.andDriverNameLike("%" + queryText + "%");
			}
			if (queryOption.equals("businessId")) {//业务号
				criteria.andBusinessIdEqualTo(new BigDecimal(queryText));
			}

		}

		criteria.andDelStatusEqualTo((short) 0);

		int totalRecords = vanFormalMapper.countByExample(example);
		Page page = new Page();
		page.setBegin((pageNow - 1) * pageSize);
		page.setEnd(pageNow * pageSize);
		example.setPage(page);

		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));

		List<VanFormal> vanList = vanFormalMapper.selectByExample(example);
		List<HttpVan> httpVanList = new ArrayList<>();
		for (VanFormal eachVan : vanList) {
			HttpVan httpVan = new HttpVan();
			BeanUtils.copyProperties(eachVan, httpVan);
			if (!FleetUtils.isEmptyStr(eachVan.getVehicleNo())) {
				Vehicle vehicle = FleetConst.VEHICLE_ID_MAP.get(new BigDecimal(eachVan.getVehicleNo()));
				httpVan.setVehicleNoTxt(FleetConst.VEHICLE_ID_MAP.get(new BigDecimal(eachVan.getVehicleNo())).getVehicleNo());
				httpVan.setIsDhy(vehicle.getIsDhy());//是否自有车辆
			}
			if (!FleetUtils.isEmptyStr(eachVan.getTransportCompany())) {
				Contact contact = FleetConst.CONTACT_ID_MAP.get(Long.parseLong(eachVan.getTransportCompany()));
				if(contact!=null)
					httpVan.setTransportCompanyTxt(contact.getCname());
			}
			if (!FleetUtils.isEmptyStr(eachVan.getClientCode())) {
				Contact contact = FleetConst.CONTACT_ID_MAP.get(Long.parseLong(eachVan.getClientCode()));
				httpVan.setClientNameTxt(contact.getCname());
			}
			httpVanList.add(httpVan);
		}
		JSONArray resultArray = JSONArray.fromObject(httpVanList, config);
		map.put("rows", resultArray);
		map.put("total", totalRecords);

		return map;
	}

	private VanFormalExample getQueryExample(String option, String queryText, String loadTime, String timeStart, String timeEnd) {
		VanFormalExample example = new VanFormalExample();
		VanFormalExample.Criteria criteria = example.createCriteria();
		if (!StringUtils.isEmpty(option) && !StringUtils.isEmpty(queryText)) { // not
																				// query
																				// by
																				// time
			if (option.equals("businessId") && MyUtil.isBigDecimal(queryText)) {
				criteria.andBusinessIdEqualTo(new BigDecimal(queryText));
			} else if (option.equals("vehicleNo")) {
				criteria.andVehicleNoLike("%" + queryText + "%");
			} else if (option.equals("clientName")) {
				criteria.andClientNameLike("%" + queryText + "%");
			}
			// 新增按任务地点查询
			else if (option.equals("endAddr")) {
				criteria.andTaskLike("%" + queryText + "%");
			}
		} else if (option != null && option.equals("transportDate")) { // query
																		// by
																		// TransportDate
			if (timeStart != null && !timeStart.equals(""))
				criteria.andTransportDateGreaterThanOrEqualTo(DateHandler.strToDate(timeStart, "yyyy-MM-dd"));
			if (timeEnd != null && !timeEnd.equals(""))
				criteria.andTransportDateLessThanOrEqualTo(DateHandler.strToDate(timeEnd, "yyyy-MM-dd"));
		} else if (option != null && option.equals("entryDate")) { // query by
																	// entryTime
			if (timeStart != null && !timeStart.equals(""))
				criteria.andEntryDateGreaterThanOrEqualTo(DateHandler.strToDate(timeStart, "yyyy-MM-dd"));
			if (timeEnd != null && !timeEnd.equals(""))
				criteria.andEntryDateLessThanOrEqualTo(DateHandler.strToDate(timeEnd, "yyyy-MM-dd"));
		}
		criteria.andDelStatusNotEqualTo((short) 1);
		example.setOrderByClause(" business_id desc");
		return example;
	}

	@Override
	public boolean update(VanFormal vanFormal) {
		return vanFormalMapper.updateByPrimaryKeySelective(vanFormal) == 1;
	}

	@Transactional
	@Override
	public boolean update(List<VanFormal> vanFormalList) {
		if (vanFormalList == null || vanFormalList.size() == 0)
			return false;
		for (VanFormal vanFormal : vanFormalList) {
			if (!update(vanFormal)) {
				return false;
			}
		}
		return true;
	}

	@Override
	public VanFormal getByPrimaryKey(BigDecimal id) {
		return vanFormalMapper.selectByPrimaryKey(id);
	}

	@Override
	public VanFormal getByBussinessId(BigDecimal id) {
		VanFormalExample example = new VanFormalExample();
		example.createCriteria().andBusinessIdEqualTo(id);
		List<VanFormal> list = vanFormalMapper.selectByExample(example);
		if (list == null || list.size() == 0)
			return null;
		return list.get(0);
	}
	boolean doTrackingLog(VanFormal van, String employeeName, String operate, String tag, String remark) {
		TrackingLog trackingLog = new TrackingLog();
		// 根据id
		trackingLog.setBusinessId(van.getId());
		// 集卡
		trackingLog.setType(TrackingLogCode.TYPE[1]);
		// 操作人
		trackingLog.setEmployeeName(employeeName);
		// 审核
		trackingLog.setOprate(operate);
		// 日志类型:总单运单
		trackingLog.setTag(tag);
		// 完成
		trackingLog.setTime(new Date());
		trackingLog.setStatus(TrackingLogCode.STATUS[0]);
		if (trackingLogMapper.insert(trackingLog) != 1)
			return false;
		return true;
	} 
	
	@Override
	public void insertVanAndCosts(VanFormal vanFormal) {
		if(vanFormal.getId()==null){
			vanFormal.setDelStatus((short) 0);
			vanFormalMapper.insert(vanFormal);
			//审核通过，将所有总单的费用记录都加上运单id
			CostsExample example = new CostsExample();
			CostsExample.Criteria criteria = example.createCriteria(); 
			criteria.andBusinessIdEqualTo(vanFormal.getBusinessId());
			List<Costs> list = costsMapper.selectByExample(example);
			for(Costs cost : list){
			    cost.setFormalId(vanFormal.getId());
			    cost.setDelStatus((short)0);
			    costsMapper.updateByPrimaryKeySelective(cost);
			}
		}	
	}
	
	
	@Override
	public VanFormal insertNullVanFormal(String employeeName) {
		VanFormal vanFormal = new VanFormal();
		vanFormal.setDelStatus((short) 0);
		if (vanFormalMapper.insertSelectiveAndGetId(vanFormal) != 1)
			return null;
		vanFormal.setEntryDate(new Date());
		doTrackingLog(vanFormal, employeeName, "录单", TrackingLogCode.TAG[1], null);
		return vanFormal;
	}

	@Override
	public boolean delete(VanFormal vanFormal) {
		/*CostsExample example = new CostsExample();
		com.mz3co.fleet.dataaccess.model.CostsExample.Criteria criteria = example.createCriteria();
		example = new CostsExample();
		criteria = example.createCriteria();
		criteria.andIsFormalEqualTo((short)1).andFormalIdEqualTo(vanFormal.getId()).andDelStatusEqualTo((short)0).andBusinessIdEqualTo(vanFormal.getBusinessId());
		List<Costs> list = costsMapper.selectByExample(example);        
		list = costsMapper.selectByExample(example);
		for(Costs cost : list){
		   cost.setFormalId(null);
		   //运单中输入的费用驳回后置为删除状态，重新审核后费用还原--fqm
		   if(cost.getIsFormal()==1){
			   cost.setDelStatus((short) 1);
		   }
		   costsMapper.updateByPrimaryKey(cost);
		}*/
		
		// 将运单新增费用记录标记为DEL状态
		CostsExample example = new CostsExample();
		com.mz3co.fleet.dataaccess.model.CostsExample.Criteria criteria = example
				.createCriteria();
		// 查询运单录入的、运单ID等于当前的ID的所有未删除的数据
		criteria.andIsFormalEqualTo((short) 1)
				.andFormalIdEqualTo(vanFormal.getId())
				.andDelStatusEqualTo((short) 0)
				.andBusinessIdEqualTo(vanFormal.getBusinessId());
		List<Costs> list = costsMapper.selectByExample(example);
		for (Costs cost : list) {
			cost.setDelStatus((short) 1);
			costsMapper.updateByPrimaryKeySelective(cost);
		}

		// 删除原来总单费用记录中的运单id记录
		example = new CostsExample();
		criteria = example.createCriteria();
		criteria.andIsFormalEqualTo((short) 0)
				.andFormalIdEqualTo(vanFormal.getId())
				.andDelStatusEqualTo((short) 0)
				.andBusinessIdEqualTo(vanFormal.getBusinessId());
		list = costsMapper.selectByExample(example);
		for (Costs cost : list) {
			cost.setFormalId(null);
			costsMapper.updateByPrimaryKey(cost);
		}
		
		vanFormal.setDelStatus((short) 1);
		return vanFormalMapper.updateByPrimaryKeySelective(vanFormal) == 1;
	}

	@Transactional
	@Override
	public boolean delete(List<String> ids) {
		for (String eachId : ids) {
			if (!NumberUtils.isDigits(eachId)) {
				return false;
			}
			VanFormal vanFormal = getByPrimaryKey(new BigDecimal(eachId));
			if (!delete(vanFormal)) {
				return false;
			}
		}
		return true;
	}

	@Override
	public boolean insert(VanFormal vanFormal, String employeeName) {
		vanFormal.setDelStatus((short) 0);
		vanFormal.setBusinessType("van");
		return vanFormalMapper.insertSelective(vanFormal) == 1;
	}

	@Transactional
	@Override
	public boolean insert(List<VanFormal> vanFormalList, String employeeName) {
		if (vanFormalList == null || vanFormalList.size() == 0)
			return false;
		for (VanFormal vanFormal : vanFormalList) {
			if (!insert(vanFormal, employeeName)) {
				return false;
			}
		}
		return true;
	}

	@Transactional
	@Override
	public boolean insertOrUpdate(List<VanFormal> vanFormalList, String employeeName) {
		if (vanFormalList == null || vanFormalList.size() == 0)
			return false;
		for (VanFormal vanFormal : vanFormalList) {
			if (!(vanFormal.getId() == null ? insert(vanFormal, employeeName) : update(vanFormal))) {
				return false;
			}
		}
		return true;
	}

	@Override
	public JSONArray listExcelName(MultipartFile clientFile) throws IOException {
		JSONObject json = new JSONObject();
		JSONArray jsonArray = new JSONArray();
		InputStream is = clientFile.getInputStream();

		XSSFWorkbook wb = new XSSFWorkbook(is);
		XSSFSheet sheet = wb.getSheetAt(0);
		XSSFRow row = sheet.getRow(0);
		int colNum = row.getPhysicalNumberOfCells();
		for (int i = 0; i < colNum; i++) {
			json.put("name", String.valueOf(row.getCell(i)).trim());
			jsonArray.add(json);
			json.clear();
		}
		return jsonArray;
	}

	@Override
	public List<?> importExcel(MultipartFile clientFile, String tbName, String template) throws IOException {
		InputStream is = clientFile.getInputStream();
		XSSFWorkbook wb = new XSSFWorkbook(is);
		XSSFSheet sheet = wb.getSheetAt(0);
		int rowNum = sheet.getLastRowNum();
		XSSFRow rowtitle = sheet.getRow(0);
		XSSFRow row = sheet.getRow(0);
		int colNum = row.getPhysicalNumberOfCells();
		List<Map<String, String>> list = new ArrayList<Map<String, String>>();
		for (int i = 1; i <= rowNum; i++) {
			Map<String, String> map = new HashMap<String, String>();
			row = sheet.getRow(i);
			for (int j = 0; j < colNum; j++) {
				String tmp = String.valueOf(row.getCell(j)).trim();
				map.put(String.valueOf(rowtitle.getCell(j)).trim(), tmp);
			}
			map.put("pk", null);
			list.add(map);
		}
		// 得到json中的表名和字段
		JSONArray tempArray = JSONArray.fromObject(template);
		List<Map<String, String>> mapListJson = (List) tempArray;
		JSONObject jsonobject = new JSONObject();
		for (int i = 0; i < mapListJson.size(); i++) {
			Map<String, String> obj = mapListJson.get(i);

			for (Entry<String, String> entry : obj.entrySet()) {
				String strkey1 = entry.getKey();
				String strval1 = entry.getValue();
				// 取出各个字段
				String[] strval2 = strval1.split(",");
				// 取出的字段与excel对比
				for (String field : strval2) {

					for (int j = 0; j < colNum; j++) {
						if (field.equals(String.valueOf(rowtitle.getCell(j)).trim())) {
							for (int m = 1; m <= rowNum; m++) {

								row = sheet.getRow(m);
								String tmp = String.valueOf(row.getCell(j)).trim();
								jsonobject.put(String.valueOf(rowtitle.getCell(j)).trim(), tmp);

							}
						}
					}
				}
				System.out.println("KEY:" + strkey1 + "  -->  Value:" + strval1 + "\n");
			}
		}
		return list;
	}

	public boolean isCostChecked(String businessId) {

		if (businessId == null || businessId.equals("")) {
			return true;
		}
		CostsExample example = new CostsExample();
		com.mz3co.fleet.dataaccess.model.CostsExample.Criteria criteria = example.createCriteria();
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
}
