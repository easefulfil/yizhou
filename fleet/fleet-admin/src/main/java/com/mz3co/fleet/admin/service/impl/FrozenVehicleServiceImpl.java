package com.mz3co.fleet.admin.service.impl;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JsonConfig;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.mz3co.fleet.admin.httpModel.HttpFrozenVehicleSearchForm;
import com.mz3co.fleet.admin.httpModel.HttpFrozenVehicle;
import com.mz3co.fleet.admin.service.FrozenVehicleFormalService;
import com.mz3co.fleet.admin.service.FrozenVehicleService;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.admin.util.FleetConst;
import com.mz3co.fleet.admin.util.FleetUtils;
import com.mz3co.fleet.admin.util.MyUtil;
import com.mz3co.fleet.dataaccess.dao.ContactMapper;
import com.mz3co.fleet.dataaccess.dao.CostsMapper;
import com.mz3co.fleet.dataaccess.dao.FrozenVehicleFormalMapper;
import com.mz3co.fleet.dataaccess.dao.FrozenVehicleMapper;
import com.mz3co.fleet.dataaccess.dao.FrozenVehicleTaskMapper;
import com.mz3co.fleet.dataaccess.dao.TrackingLogMapper;
import com.mz3co.fleet.dataaccess.dao.VehicleMapper;
import com.mz3co.fleet.dataaccess.model.Contact;
import com.mz3co.fleet.dataaccess.model.ContactExample;
import com.mz3co.fleet.dataaccess.model.Costs;
import com.mz3co.fleet.dataaccess.model.CostsExample;
import com.mz3co.fleet.dataaccess.model.FrozenVehicle;
import com.mz3co.fleet.dataaccess.model.FrozenVehicleExample;
import com.mz3co.fleet.dataaccess.model.FrozenVehicleTask;
import com.mz3co.fleet.dataaccess.model.FrozenVehicleTaskExample;
import com.mz3co.fleet.dataaccess.model.VanTask;
import com.mz3co.fleet.dataaccess.model.VanTaskExample;
import com.mz3co.fleet.dataaccess.model.FrozenVehicleExample.Criteria;
import com.mz3co.fleet.dataaccess.model.FrozenVehicleFormal;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.dataaccess.model.Vehicle;
import com.mz3co.fleet.dataaccess.model.VehicleExample;
import com.mz3co.fleet.page.Page;
import com.mz3co.fleet.util.TrackingLogCode;

/**
 * Created by liu on 2015/7/29.
 */
@Service
public class FrozenVehicleServiceImpl implements FrozenVehicleService {
	@Autowired
	private FrozenVehicleMapper frozenVehicleMapper;
	@Autowired
	private FrozenVehicleFormalMapper frozenVehicleFormalMapper;
	@Autowired
	private ContactMapper contactMapper;
	@Autowired
	private VehicleMapper vehicleMapper;
	@Autowired
	private TrackingLogMapper trackingLogMapper;
	@Autowired
	private FrozenVehicleFormalService frozenVehicleFormalService;
	
	@Autowired
	private FrozenVehicleTaskMapper frozenVehicleTaskMapper;
	@Autowired
    private CostsMapper costsMapper;
	

	@Override
	public Map<String, Object> getFrozenVehicleByPage(HttpFrozenVehicleSearchForm frozenVehicleSearchForm, Integer pageSize, Integer pageNow) {
		String selectTime = frozenVehicleSearchForm.getSelectTime();
		String queryOption = frozenVehicleSearchForm.getQueryOption();
		//String timeQueryOption = frozenVehicleSearchForm.getTimeQueryOption();
		String queryText = frozenVehicleSearchForm.getQueryText();
		//String loadTime = frozenVehicleSearchForm.getLoadTime();
		String startTime = frozenVehicleSearchForm.getStartTime();
		String timeStart = frozenVehicleSearchForm.getTimeStart();
		String timeEnd = frozenVehicleSearchForm.getTimeEnd();
		Map<String, Object> map = new HashMap<String, Object>();
		FrozenVehicleExample example = new FrozenVehicleExample();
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
					criteria.andDelStatusEqualTo((short) 1);// 置空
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
					criteria.andClientNameIn(ids);
				else
					criteria.andDelStatusEqualTo((short) 1);
			}
			if (queryOption.equals("destination")) {
				FrozenVehicleTaskExample e1 = new FrozenVehicleTaskExample();
				e1.or().andUnloadNameLike("%" + queryText + "%");
				List<FrozenVehicleTask> list = frozenVehicleTaskMapper.selectByExample(e1);
				List<BigDecimal> ids = new ArrayList<BigDecimal>();
				for (FrozenVehicleTask v : list)
					ids.add(v.getBusinessId());
				if (ids.size() != 0)
					criteria.andIdIn(ids);
				else
					criteria.andDelStatusEqualTo((short) 1);// 置空
			}
			if (queryOption.equals("driverName")) {//司机
				criteria.andDriverNameLike("%" + queryText + "%");
			}

		}

		criteria.andDelStatusEqualTo((short) 0);

		int totalRecords = frozenVehicleMapper.countByExample(example);
		Page page = new Page();
		page.setBegin((pageNow - 1) * pageSize);
		page.setEnd(pageNow * pageSize);
		example.setPage(page);

		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));

		List<FrozenVehicle> vanList = frozenVehicleMapper.selectByExample(example);
		List<HttpFrozenVehicle> httpVanList = new ArrayList<>();
		for (FrozenVehicle eachVan : vanList) {
			HttpFrozenVehicle httpVan = new HttpFrozenVehicle();
			BeanUtils.copyProperties(eachVan, httpVan);
			if (!FleetUtils.isEmptyStr(eachVan.getVehicleNo())) {
				httpVan.setVehicleNoTxt(FleetConst.VEHICLE_ID_MAP.get(new BigDecimal(eachVan.getVehicleNo())).getVehicleNo());
			}
			if (!FleetUtils.isEmptyStr(eachVan.getTransportCompany())) {
				Contact contact = FleetConst.CONTACT_ID_MAP.get(Long.parseLong(eachVan.getTransportCompany()));
				httpVan.setTransportCompanyTxt(contact.getCname());
			}
			if (!FleetUtils.isEmptyStr(eachVan.getClientName())) {
				Contact contact = FleetConst.CONTACT_ID_MAP.get(Long.parseLong(eachVan.getClientName()));
				httpVan.setClientNameTxt(contact.getCname());
			}
			httpVanList.add(httpVan);
		}
		JSONArray resultArray = JSONArray.fromObject(httpVanList, config);
		map.put("rows", resultArray);
		map.put("total", totalRecords);

		return map;
	}

	private FrozenVehicleExample getQueryExample(String option, String queryText, String loadTime, String timeStart, String timeEnd) {
		FrozenVehicleExample example = new FrozenVehicleExample();
		FrozenVehicleExample.Criteria criteria = example.createCriteria();
		if (!StringUtils.isEmpty(option) && !queryByTime(option) && !StringUtils.isEmpty(queryText)) { // not
																										// query
																										// by
																										// time
			if (option.equals("businessId") && MyUtil.isBigDecimal(queryText)) {
				criteria.andBusinessIdEqualTo(new BigDecimal(queryText));
			} else if (option.equals("vehicleNo")) {
				criteria.andVehicleNoLike("%" + queryText + "%");
			} else if (option.equals("clientName")) {
				criteria.andClientNameLike("%" + queryText + "%");
			}/*
			 * else if (option.equals("billNo")) {
			 * criteria.andBillNoEqualTo(queryText); } else if
			 * (option.equals("boxNo")) { criteria.andBoxNoEqualTo(queryText); }
			 * else if (option.equals("fleetName")) {
			 * criteria.andFleetNameLike("%" + queryText + "%"); }
			 */
		} /*
		 * else if (option != null && option.equals("loadTime")) { // query by
		 * // loadTime // -one day
		 * 
		 * if (loadTime != null && !loadTime.equals("")) {
		 * criteria.andLoadTimeGreaterThanOrEqualTo(loadTime + " 00:00");
		 * criteria.andLoadTimeLessThanOrEqualTo(loadTime + " 24:00"); } if
		 * (timeStart != null && !timeStart.equals(""))
		 * criteria.andLoadTimeGreaterThanOrEqualTo(timeStart + " 00:00"); if
		 * (timeEnd != null && !timeEnd.equals(""))
		 * criteria.andLoadTimeLessThanOrEqualTo(timeEnd + " 24:00"); }
		 */
		else if (option != null && option.equals("transportDate")) { // query by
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
		}/*
		 * else if (vehicleNo != null&&vehicleNo.equals("vehicleNo")) {
		 * criteria.andVehicleNoEqualTo(vehicleNo); }
		 */
		criteria.andDelStatusNotEqualTo((short) 1);
		example.setOrderByClause(" business_id desc");
		return example;
	}

	private boolean queryByTime(String option) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean update(FrozenVehicle van, String employeeName, boolean isReject) {
		// 驳回记录
		TrackingLog trackingLog = new TrackingLog();
		// 根据id
		trackingLog.setBusinessId(van.getId());
		// 集卡
		trackingLog.setType(TrackingLogCode.TYPE[3]);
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

		// 不产生录单记录
		return trackingLogMapper.insert(trackingLog) == 1 && frozenVehicleMapper.updateByPrimaryKeySelective(van) == 1;
	}

	@Override
	public boolean update(FrozenVehicle frozenVehicle, String employeeName) {
		// 如有更新或记录日志失败即返回
		/*
		 * return this.doTracking(van, employeeName) &&
		 * vanMapper.updateByPrimaryKeySelective(van) == 1 ? true : false;
		 */
		return frozenVehicleMapper.updateByPrimaryKeySelective(frozenVehicle) == 1 ? true : false;
	}

	private boolean doTracking(FrozenVehicle frozenVehicle, String employeeName) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public FrozenVehicle getByPrimaryKey(BigDecimal id) {
		// TODO Auto-generated method stub
		return frozenVehicleMapper.selectByPrimaryKey(id);
	}

	private String convertTransportDateToJSCalendarFormat(String TransportDate) {
		Date date = DateHandler.strToDate(TransportDate, "yyyy-MM-dd");
		Calendar calender = Calendar.getInstance();
		calender.setTime(date);
		return calender.get(Calendar.YEAR) + "," + (calender.get(Calendar.MONTH) + 1) + "," + calender.get(Calendar.DATE);
	}

	@Override
	public Map<String, Integer> auditCheck(String option, String businessType) {
		Map<String, Integer> returnMap = new HashMap();
		FrozenVehicleExample example = new FrozenVehicleExample();
		Criteria criteria = example.createCriteria();
		// 设置查询的截止月份
		Date startDate = DateHandler.strToDate(option, "yyyy-MM");
		Date endDate = DateHandler.strToDate(DateHandler.dateToStr(DateHandler.addMonth(DateHandler.strToDate(option, "yyyy-MM"), 1), "yyyy-MM"), "yyyy-MM");
		criteria.andTransportDateBetween(startDate, endDate);
		criteria.andCheckSignIsNull();
		criteria.andBusinessTypeEqualTo(businessType).andDelStatusEqualTo((short) 0);
		List<FrozenVehicle> list = frozenVehicleMapper.selectByExample(example);
		for (FrozenVehicle c : list) {
			String StartTime = convertTransportDateToJSCalendarFormat(DateHandler.dateToStr(c.getTransportDate(), "yyyy-MM-dd"));
			// 设置未审核的记录数
			Integer uncheckedCount = returnMap.get(StartTime) == null ? 1 : ((Integer) returnMap.get(StartTime) + 1);
			returnMap.put(StartTime, uncheckedCount);
		}
		return returnMap;
	}

	@Override
	public FrozenVehicle getByBusinessKey(BigDecimal businessId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public FrozenVehicle insertNullFrozenVehicle(String employeeName) {
		FrozenVehicle frozenVehicle = new FrozenVehicle();
		frozenVehicle.setBusinessType("frozenVehicle");
		frozenVehicle.setDelStatus((short) 0);
		if (frozenVehicleMapper.insert(frozenVehicle) != 1)
			return null;
		frozenVehicle.setId(frozenVehicleMapper.selectMaxId());
		frozenVehicle.setEntryDate(new Date());
		// 记录日志
		doTrackingLog(frozenVehicle, employeeName, "录单", TrackingLogCode.TAG[0], null);
		return frozenVehicle;
	}

	@Override
	public BigDecimal getNextBusinessId() {
		java.text.SimpleDateFormat df = new java.text.SimpleDateFormat("yyyyMMdd");
		java.util.Calendar calendar = java.util.Calendar.getInstance();
		calendar.roll(java.util.Calendar.DAY_OF_YEAR, 1);
		String LoadTime = df.format(calendar.getTime());
		String start = LoadTime + "0001";
		BigDecimal bid = frozenVehicleMapper.selectMaxBusinessId();
		BigDecimal nextBid;
		if (bid != null && bid.toString().compareTo(start) >= 0)
			nextBid = bid.add(new BigDecimal("1"));
		else
			nextBid = new BigDecimal(start);
		return nextBid;
	}

	@Override
	public boolean updateOfCheckBy(BigDecimal id, String employeeName, boolean isCheckSigned) {
		FrozenVehicle frozenVehicle = frozenVehicleMapper.selectByPrimaryKey(id);
		if (frozenVehicle == null)
			return false;
		frozenVehicle.setCheckSign(isCheckSigned ? "是" : "否");
		return frozenVehicleMapper.updateByPrimaryKeySelective(frozenVehicle) == 1;
	}
	
	
	@Override
	public boolean updateOfCheckBy(String id,String employeeName){
	      boolean flag = false;
	        FrozenVehicle frozenVehicle = frozenVehicleMapper
	                .selectByPrimaryKey(new BigDecimal(id));
	        if (frozenVehicle == null)
	            return true;
	        frozenVehicle.setCheckSign("是");
	        TrackingLog trackingLog = new TrackingLog();
	        // 根据id
	        trackingLog.setBusinessId(frozenVehicle.getId());
	        // 集卡
	        trackingLog.setType(TrackingLogCode.TYPE[3]);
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
	        FrozenVehicleFormal frozenVehicleFormal = new FrozenVehicleFormal();
	        BeanUtils.copyProperties(frozenVehicle, frozenVehicleFormal);
	        frozenVehicleFormal.setId(null);
	        frozenVehicleFormal.setBusinessId(frozenVehicle.getId());
	        frozenVehicleFormalService.insertVanAndCosts(frozenVehicleFormal);
	        frozenVehicleMapper.updateByPrimaryKeySelective(frozenVehicle);
	        return true;
		
	}

	@Override
	public boolean delete(FrozenVehicle frozenVehicle) {
		//删除总单对应的费用--fqm
    	CostsExample example = new CostsExample();
		com.mz3co.fleet.dataaccess.model.CostsExample.Criteria criteria = example.createCriteria();
		//查询运单录入的、运单ID等于当前的ID的所有未删除的数据
		criteria.andDelStatusEqualTo((short)0).andBusinessIdEqualTo(frozenVehicle.getId()).andBusinessTypeEqualTo("frozenVehicle");
		List<Costs> list = costsMapper.selectByExample(example);
		for(Costs cost : list){
		    cost.setDelStatus((short) 1);
		    costsMapper.updateByPrimaryKeySelective(cost);
		}
		
		frozenVehicle.setDelStatus((short) 1);
		return frozenVehicleMapper.updateByPrimaryKeySelective(frozenVehicle) == 1;
	}

	@Transactional
	@Override
	public boolean delete(List<String> ids) {
		for (String eachId : ids) {
			if (!NumberUtils.isDigits(eachId)) {
				return false;
			}
			FrozenVehicle frozenVehicle = getByPrimaryKey(new BigDecimal(eachId));
			if (!delete(frozenVehicle)) {
				return false;
			}
		}
		return true;
	}

	@Override
	public boolean insert(FrozenVehicle frozenVehicle, String employeeName) {
		frozenVehicle.setDelStatus((short) 0);
		frozenVehicle.setBusinessType("frozenVehicle");
		return frozenVehicleMapper.insert(frozenVehicle) == 1;
	}

	@Override
	public BigDecimal convertIdtoBusinessId(BigDecimal id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public JSONArray getFrozenVehicleCosts(String businessIds) {
		// TODO Auto-generated method stub
		return null;
	}

	public String converse(String key, String filePath) {
		Properties props = new Properties();
		try {
			InputStream in = new BufferedInputStream(new FileInputStream(filePath));
			props.load(in);
			String value = props.getProperty(key);
			System.out.println(key + "键的值是:" + value);
			return value;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}

	}

	@Transactional
	@Override
	public boolean updateOfCheckBy(List<BigDecimal> ids, String employeeName, boolean isCheckSigned) {
		for (BigDecimal eachId : ids) {
			if (!updateOfCheckBy(eachId, employeeName, isCheckSigned)) {
				return false;
			}
		}
		return true;
	}

	@Override
	public JSONArray listExcelName(MultipartFile clientFile) throws IOException {
		// ExcelReader excelReader = new ExcelReader();
		JSONObject json = new JSONObject();
		JSONArray jsonArray = new JSONArray();
		java.io.InputStream is = clientFile.getInputStream();

		XSSFWorkbook wb = new XSSFWorkbook(is);
		XSSFSheet sheet = wb.getSheetAt(0);
		int rowNum = sheet.getLastRowNum();
		XSSFRow row = sheet.getRow(0);
		int colNum = row.getPhysicalNumberOfCells();
		List list = new ArrayList();
		// HttpSession session=request.getSession(true);
		for (int i = 0; i < colNum; i++) {
			// String temp =
			// converse(String.valueOf(row.getCell(i)).trim(),filePath);

			// json.put("code",temp);
			json.put("name", String.valueOf(row.getCell(i)).trim());
			jsonArray.add(json);

			json.clear();
		}
		return jsonArray;
	}

	@Override
	public List<?> importExcel(MultipartFile clientFile, String tbName, String template) throws IOException {
		JSONObject json = new JSONObject();
		JSONArray jsonArray = new JSONArray();
		java.io.InputStream is = clientFile.getInputStream();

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
			// Object table = JSONObject.toBean(jsonobject,tbName.getClass());
			list.add(map);
		}
		// 得到json中的表名和字段
		JSONArray tempArray = JSONArray.fromObject(template);
		List<Map<String, String>> mapListJson = (List) tempArray;
		JSONObject jsonobject = new JSONObject();
		for (int i = 0; i < mapListJson.size(); i++) {
			Map<String, String> obj = mapListJson.get(i);

			for (Map.Entry<String, String> entry : obj.entrySet()) {
				String strkey1 = entry.getKey();
				String strval1 = entry.getValue();
				/*
				 * if(tbName!=strkey1) return null;
				 */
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
						Object table = JSONObject.toBean(jsonobject, tbName.getClass());
						// list.add(table);
					}
				}
				System.out.println("KEY:" + strkey1 + "  -->  Value:" + strval1 + "\n");

			}
		}

		return list;
	}

	boolean doTrackingLog(FrozenVehicle van, String employeeName, String operate, String tag, String remark) {
		TrackingLog trackingLog = new TrackingLog();
		// 根据id
		trackingLog.setBusinessId(van.getId());
		// 集卡
		trackingLog.setType(TrackingLogCode.TYPE[3]);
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

	@Transactional
	@Override
	public boolean checkBill(String[] ids, String employeeName) {
		if (ids == null || ids.length == 0)
			return false;
		List<BigDecimal> idList = new ArrayList<>();
		for (String eachId : ids) {
			if (NumberUtils.isDigits(eachId)) {
				idList.add(new BigDecimal(eachId));
			} else {
				return false;
			}
		}
		FrozenVehicleExample example = new FrozenVehicleExample();
		FrozenVehicleExample.Criteria criteria = example.createCriteria();
		criteria.andIdIn(idList);
		List<FrozenVehicle> frozenVehicleList = frozenVehicleMapper.selectByExample(example);
		for (FrozenVehicle frozenVehicle : frozenVehicleList) {
			frozenVehicle.setCheckSign("是");
			FrozenVehicleFormal frozenVehicleFormal = new FrozenVehicleFormal();
			BeanUtils.copyProperties(frozenVehicle, frozenVehicleFormal);
			frozenVehicleFormal.setId(null);
			frozenVehicleFormal.setBusinessId(frozenVehicle.getId());
			if (frozenVehicleFormalMapper.insertSelective(frozenVehicleFormal) == 0) {
				return false;
			}
			if (frozenVehicleMapper.updateByPrimaryKeySelective(frozenVehicle) == 0) {
				return false;
			}
			if (!doTrackingLog(frozenVehicle, employeeName, "审核", TrackingLogCode.TAG[2], null))
				return false;
		}
		return true;
	}

}
