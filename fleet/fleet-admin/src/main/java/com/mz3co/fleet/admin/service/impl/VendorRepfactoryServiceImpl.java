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

import com.mz3co.fleet.admin.httpModel.HttpFactoryCombox;
import com.mz3co.fleet.admin.service.VendorRepfactoryService;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.dataaccess.dao.VendorRepfactoryMapper;
import com.mz3co.fleet.dataaccess.model.VendorRepfactory;
import com.mz3co.fleet.dataaccess.model.VendorRepfactoryExample;
import com.mz3co.fleet.dataaccess.model.VendorRepfactoryExample.Criteria;
import com.mz3co.fleet.page.Page;
@Service
public class VendorRepfactoryServiceImpl implements VendorRepfactoryService {
	@Autowired
	private VendorRepfactoryMapper vendorRepfactoryMapper;

	@Override
	public Boolean insert(VendorRepfactory vendorRepfactory) {
		vendorRepfactory.setDelStatus((short) 0);
		vendorRepfactoryMapper.insertSelective(vendorRepfactory);
		return true;
	}

	@Override
	public Boolean update(VendorRepfactory vendorRepfactory) {
		vendorRepfactoryMapper.updateByPrimaryKeySelective(vendorRepfactory);
		return true;
	}

	@Override
	public VendorRepfactory delete(VendorRepfactory vendorRepfactory) {
		vendorRepfactory.setDelStatus((short) 1);
		vendorRepfactoryMapper.updateByPrimaryKeySelective(vendorRepfactory);
		return vendorRepfactory;
	}

	@Override
	public VendorRepfactory getByPrimaryKey(BigDecimal Id) {
		// TODO Auto-generated method stub
		return vendorRepfactoryMapper.selectByPrimaryKey(Id);
	}

	@Override
	public Map<String, Object> getVendorRepfactoryByPage(
			VendorRepfactory vendorRepfactory, Integer pageSize, Integer pageNow) {
		VendorRepfactoryExample example = new VendorRepfactoryExample();
		Criteria criteria = example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1);
		int totalRecords = vendorRepfactoryMapper.countByExample(example);
		Page page = new Page();
		page.setBegin((pageNow - 1) * pageSize);
		page.setEnd(pageNow * pageSize);
		example.setPage(page);

		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		config.registerJsonValueProcessor(Date.class,
				new DateJsonValueProcessor("yyyy-MM-dd"));
		List<VendorRepfactory> vendorRepList = vendorRepfactoryMapper
				.selectByExample(example);
		Map<String, Object> map = new HashMap<String, Object>();
		JSONArray resultArray = JSONArray.fromObject(vendorRepList, config);
		map.put("rows", resultArray);
		map.put("total", totalRecords);
		return map;
	}
	@Override
	public List<HttpFactoryCombox> getFactoryCombox(String type) {
		VendorRepfactoryExample example = new VendorRepfactoryExample();
		Criteria criteria = example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1);
		if(type!=null&&!"".equals(type))
			criteria.andTypeEqualTo(type);
		List<VendorRepfactory> list=vendorRepfactoryMapper.selectByExample(example);
	   List<HttpFactoryCombox> 	httpList=new ArrayList();
	   for (VendorRepfactory v : list) {
		   HttpFactoryCombox hf=new HttpFactoryCombox();
		   BeanUtils.copyProperties(v, hf);
			httpList.add(hf);
		}

		return httpList;
	
	
	}
}
