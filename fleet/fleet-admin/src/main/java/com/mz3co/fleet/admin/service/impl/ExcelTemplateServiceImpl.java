package com.mz3co.fleet.admin.service.impl;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.service.ExcelTemplateService;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.dataaccess.dao.ExcelTemplateMapper;
import com.mz3co.fleet.dataaccess.model.ExcelTemplate;
import com.mz3co.fleet.dataaccess.model.ExcelTemplateExample;
import com.mz3co.fleet.dataaccess.model.ExcelTemplateExample.Criteria;
import com.mz3co.fleet.page.Page;
@Service
public class ExcelTemplateServiceImpl implements ExcelTemplateService {
	
	
	
	@Autowired
	private  ExcelTemplateMapper excelTemplateMapper;

	

	@Override
	public Map<String, Object> getExcelTemplateByPage(
			ExcelTemplate excelTemplate, Integer pageSize, Integer pageNow) {
		// TODO Auto-generated method stub
		ExcelTemplateExample example=new ExcelTemplateExample();
		Criteria  criteria =example.createCriteria();
		criteria.andDelStatusEqualTo((short)0);
		int totalRecords=excelTemplateMapper.countByExample(example);
		
		if(pageNow!=null||pageSize!=null){
		Page page=new Page();
		page.setBegin((pageNow-1)*pageSize);
		page.setEnd(pageNow*pageSize);
		example.setPage(page);
		}
		JsonConfig jsonConfig=new JsonConfig();
		jsonConfig.setIgnoreDefaultExcludes(false);
		jsonConfig.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd HH:mm:ss"));
		List<ExcelTemplate> excelTemplateList=excelTemplateMapper.selectByExample(example);
		Map<String, Object> map = new HashMap<String, Object>();
		JSONArray resultArray = JSONArray.fromObject(excelTemplateList,jsonConfig);
		map.put("rows", resultArray);
		map.put("total", totalRecords);
		return map;
	
	}

	@Override
	public ExcelTemplate getByPrimaryKey(Long Id) {
		// TODO Auto-generated method stub
		return excelTemplateMapper.selectByPrimaryKey(Id);
	}

	@Override
	public ExcelTemplate update(ExcelTemplate excelTemplate) {
		// TODO Auto-generated method stub
		excelTemplateMapper.updateByPrimaryKeySelective(excelTemplate);
		return excelTemplate;
	}

	@Override
	public ExcelTemplate delete(ExcelTemplate excelTemplate) {
		// TODO Auto-generated method stub
		excelTemplate.setDelStatus((short) 1);
		excelTemplateMapper.updateByPrimaryKeySelective(excelTemplate);
		return excelTemplate;
	}

	@Override
	public ExcelTemplate insert(ExcelTemplate excelTemplate) {
		// TODO Auto-generated method stub
	
		excelTemplateMapper.insertSelective(excelTemplate);
		return excelTemplate;
	}
	
	
}
