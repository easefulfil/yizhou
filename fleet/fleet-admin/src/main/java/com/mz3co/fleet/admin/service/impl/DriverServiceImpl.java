package com.mz3co.fleet.admin.service.impl;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;

import com.mz3co.fleet.dataaccess.model.Client;
import com.mz3co.fleet.dataaccess.model.ClientExample;
import com.mz3co.fleet.dataaccess.model.Contact;
import com.mz3co.fleet.dataaccess.model.ContactExample;
import com.mz3co.fleet.dataaccess.model.Driver;
import com.mz3co.fleet.dataaccess.model.DriverExample;
import com.mz3co.fleet.dataaccess.model.Vehicle;
import com.mz3co.fleet.dataaccess.model.VehicleExample;
import com.mz3co.fleet.dataaccess.model.DriverExample.Criteria;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.dataaccess.dao.ContactMapper;
import com.mz3co.fleet.dataaccess.dao.DriverMapper;
import com.mz3co.fleet.admin.httpModel.HttpClientCombox;
import com.mz3co.fleet.admin.httpModel.HttpDriverCombox;
import com.mz3co.fleet.admin.httpModel.HttpDriverSearchForm;
import com.mz3co.fleet.admin.httpModel.HttpVehicleSearchForm;
import com.mz3co.fleet.admin.service.DriverService;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.page.Page;

@Service
public class DriverServiceImpl implements DriverService {
	@Autowired
	private DriverMapper driverMapper;
	@Autowired
	private ContactMapper contactMapper;

	@Override
	public Driver insert(Driver driver) {

		driver.setDelStatus((short) 0);
		driverMapper.insertSelective(driver);

		return driver;
	}

	@Override
	public Driver update(Driver driver) {
		driverMapper.updateByPrimaryKeySelective(driver);
		return driver;
	}

	@Override
	public Driver delete(Driver driver) {
		driver.setDelStatus((short) 1);
		driverMapper.updateByPrimaryKeySelective(driver);
		return driver;
	}

	@Override
	public Driver getByPrimaryKey(Long eId) {
		// Auto-generated method stub
		return driverMapper.selectByPrimaryKey(eId);
	}

	@Override
	public List<HttpDriverCombox> getDriverCombox(String type) {
		type="司机";
		ContactExample example = new ContactExample();

		com.mz3co.fleet.dataaccess.model.ContactExample.Criteria criteria = example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1); // not deleted
		if (type != null && !"".equals(type))
			criteria.andTypeEqualTo(type);

		List<Contact> list = contactMapper.selectByExample(example);

		List<HttpDriverCombox> httpList = new ArrayList();

		for (Contact c : list) {
			HttpDriverCombox hc = new HttpDriverCombox();
			hc.seteCname(c.getCname());
			hc.seteCode(c.getCode());
			hc.seteId(c.getId());
			hc.setTel(c.getTel());
			httpList.add(hc);
		}

		return httpList;
	}

	/*
	 * public Map<String,Object> getDriverByPage(Driver driver, Integer
	 * pageSize, Integer pageNow) { DriverExample example = new DriverExample();
	 * Criteria criteria = example.createCriteria();
	 * if(!StringUtils.isEmpty(driver.geteCname())){
	 * criteria.andECnameLike("%"+driver.geteCname()+"%"); }
	 * if(!StringUtils.isEmpty(driver.getAreaName())){
	 * if(!driver.getAreaName().equals("ALL"))
	 * criteria.andAreaNameEqualTo(driver.getAreaName()); }
	 * 
	 * criteria.andDelStatusNotEqualTo((short) 1); //û�б�ɾ��� int totalRecords =
	 * driverMapper.countByExample(example); Page page=new Page();
	 * page.setBegin((pageNow-1)*pageSize); page.setEnd(pageNow*pageSize);
	 * example.setPage(page);
	 * 
	 * JsonConfig config = new JsonConfig();
	 * config.setIgnoreDefaultExcludes(false);
	 * config.registerJsonValueProcessor(Date.class, new
	 * DateJsonValueProcessor("yyyy-MM-dd"));
	 * 
	 * List<Driver> driverList=driverMapper.selectByExample(example);
	 * List<HttpDriver> httpDriverList=new ArrayList<HttpDriver>(); for(Driver
	 * dir:driverList){ HttpDriver httpDir=new HttpDriver();
	 * BeanUtils.copyProperties(dir, httpDir); if(dir.getRoleId()!=null){ Cdrole
	 * role=cdroleMapper.selectByPrimaryKey(dir.getRoleId());
	 * httpDir.setRoleName(role.getText()); }
	 * 
	 * httpDriverList.add(httpDir); } Map<String,Object> map=new
	 * HashMap<String,Object>(); JSONArray resultArray =
	 * JSONArray.fromObject(driverList,config); //System.out.println("json:" +
	 * resultArray.toString()); map.put("rows", resultArray); map.put("total",
	 * totalRecords); return map; }
	 */
	public Map<String, Object> getDriverByPage(HttpDriverSearchForm driverSearchForm, Integer pageSize, Integer pageNow) {
		String option = driverSearchForm.getQueryOption();
		String eCname = driverSearchForm.geteCname();
		String areaName = driverSearchForm.getAreaName();
		String timeStart = driverSearchForm.getTimeStart();
		String timeEnd = driverSearchForm.getTimeEnd();
		/*
		 * try { if (eCname != null&&! new String(eCname.getBytes("ISO-8859-1"),
		 * "UTF-8").contains("?")) try { eCname = new
		 * String(eCname.getBytes("ISO-8859-1"), "UTF-8"); } catch
		 * (UnsupportedEncodingException e) { // TODO Auto-generated catch block
		 * e.printStackTrace(); } } catch (UnsupportedEncodingException e1) { //
		 * TODO Auto-generated catch block e1.printStackTrace(); }
		 */

		DriverExample example = getQueryExample(option, eCname, areaName, timeStart, timeEnd);

		int totalRecords = driverMapper.countByExample(example);
		Page page = new Page();
		if (pageNow != null || pageSize != null) {
			page.setBegin((pageNow - 1) * pageSize);
			page.setEnd(pageNow * pageSize);
			example.setPage(page);
		}
		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));
		config.registerJsonValueProcessor(Object.class, new DateJsonValueProcessor("yyyy-MM-dd"));

		List<Driver> driverList = driverMapper.selectByExample(example);

		Map<String, Object> map = new HashMap<String, Object>();
		JSONArray resultArray = JSONArray.fromObject(driverList, config);

		map.put("rows", resultArray);
		map.put("total", totalRecords);
		return map;
	}

	private DriverExample getQueryExample(String option, String eCname, String areaName, String timeStart, String timeEnd) {
		DriverExample example = new DriverExample();
		Criteria criteria = example.createCriteria();

		if (!StringUtils.isEmpty(eCname)) {
			criteria.andECnameLike("%" + eCname + "%");
		}

		if (option != null && option.equals("licenseExaminationDate")) {
			if (timeStart != null && !timeStart.equals(""))
				criteria.andLicenseExaminationDateGreaterThanOrEqualTo(DateHandler.strToDate(timeStart, "yyyy-MM-dd"));
			if (timeEnd != null && !timeEnd.equals(""))
				criteria.andLicenseExaminationDateLessThanOrEqualTo(DateHandler.strToDate(timeEnd, "yyyy-MM-dd"));
		} else if (option != null && option.equals("qualificationExaminationDate")) {
			if (timeStart != null && !timeStart.equals(""))
				criteria.andQualificationExaminationDateGreaterThanOrEqualTo(DateHandler.strToDate(timeStart, "yyyy-MM-dd"));
			if (timeEnd != null && !timeEnd.equals(""))
				criteria.andQualificationExaminationDateLessThanOrEqualTo(DateHandler.strToDate(timeEnd, "yyyy-MM-dd"));
		}
		if (areaName != null) {
			String[] vehis = areaName.split(",");

			List<String> list = new ArrayList<String>();

			for (String vehi : vehis) {
				list.add(vehi);
			}
			// if(!vehicleType.equals("ALL"))
			criteria.andAreaNameIn(list);
			// example.or().andVehicleTypeEqualTo(vehi);

		}

		criteria.andDelStatusNotEqualTo((short) 1); // û�б�ɾ���
		return example;
	}
}
