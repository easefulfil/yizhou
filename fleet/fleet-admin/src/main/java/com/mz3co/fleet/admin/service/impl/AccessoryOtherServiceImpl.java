package com.mz3co.fleet.admin.service.impl;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.service.AccessoryOtherService;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.dataaccess.dao.AccessoryOtherMapper;
import com.mz3co.fleet.dataaccess.model.AccessoryOther;
import com.mz3co.fleet.dataaccess.model.AccessoryOtherExample;
import com.mz3co.fleet.page.Page;

@Service
public class AccessoryOtherServiceImpl implements AccessoryOtherService {
	@Autowired
	private AccessoryOtherMapper accessoryOtherMapper;
	
	@Override
	public Boolean insert(AccessoryOther accessoryOther) {
	
		accessoryOther.setDelStatus((short)0);
		accessoryOther.setInsertTime(DateHandler.strToDate(new SimpleDateFormat("yyyy-MM-dd").format(new Date()),"yyyy-MM-dd"));
		accessoryOtherMapper.insertSelective(accessoryOther); 
		return true;
	}


	@Override
	public Map<String, Object> getAccessoryOtherByPage(
			AccessoryOther accessoryOther, Integer pageSize, Integer pageNow) {
		AccessoryOtherExample example=	new AccessoryOtherExample();
		AccessoryOtherExample.Criteria criteria=example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1);
		if(!StringUtils.isEmpty(accessoryOther.getAccName())){
			criteria.andAccNameLike("%"+accessoryOther.getAccName()+"%");
		}
		int totalRecords =accessoryOtherMapper.countByExample(example);
		if(pageNow!=null||pageSize!=null)
		{
		Page page = new Page();
		page.setBegin((pageNow - 1) * pageSize);
		page.setEnd(pageNow * pageSize);
		example.setPage(page);
		}
		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		config.registerJsonValueProcessor(Date.class,
				new DateJsonValueProcessor("yyyy-MM-dd"));
	    List<AccessoryOther>  AccOthList=accessoryOtherMapper.selectByExample(example);
		Map<String, Object> map = new HashMap<String, Object>();
		JSONArray resultArray = JSONArray.fromObject(AccOthList,config);
		map.put("rows", resultArray);
		map.put("total", totalRecords);
		return map;
	}

}
