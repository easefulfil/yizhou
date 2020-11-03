package com.mz3co.fleet.admin.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.service.AccessoryService;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.dataaccess.dao.AccessoryMapper;
import com.mz3co.fleet.dataaccess.dao.StockMapper;
import com.mz3co.fleet.dataaccess.model.Accessory;
import com.mz3co.fleet.dataaccess.model.AccessoryExample;
import com.mz3co.fleet.dataaccess.model.Stock;
import com.mz3co.fleet.dataaccess.model.StockExample;
import com.mz3co.fleet.dataaccess.model.AccessoryExample.Criteria;
import com.mz3co.fleet.page.Page;



@Service
public class AccessoryServiceImpl implements AccessoryService {
    
	
	@Autowired
	private AccessoryMapper accessoryMapper;
	@Autowired
	private StockMapper stockMapper;
	@Override
	public BigDecimal insert(Accessory accessory) {
		accessory.setDelStatus((short)0);
		accessoryMapper.insertAndGetID(accessory);
//		AccessoryExample example=new AccessoryExample();
//		Criteria criteria=example.createCriteria();
//		criteria.andDelStatusNotEqualTo((short) 1);
//        criteria.andModelEqualTo(accessory.getModel());
//		criteria.andNameEqualTo(accessory.getName());
//		criteria.andNowNumEqualTo(accessory.getNowNum());
//		criteria.andRemarkEqualTo(accessory.getRemark());
//		criteria.andTypeEqualTo(accessory.getType());
//		List<Accessory> acclist=accessoryMapper.selectByExample(example);
		return accessory.getId();
	}

	@Override
	public Accessory delete(Accessory accessory) {
		accessory.setDelStatus((short)1);
		accessoryMapper.updateByPrimaryKeySelective(accessory);
		return accessory;
	}

	@Override
	public BigDecimal update(Accessory accessory) {
		accessoryMapper.updateByPrimaryKeySelective(accessory);
		return accessory.getId();
	}

	@Override
	public Map<String, Object> getAccessoryByPage(Accessory accessory,
			Integer pageSize, Integer pageNow) {
		AccessoryExample example=new AccessoryExample();
		Criteria criteria=example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1);
		
		
		if(!StringUtils.isEmpty(accessory.getName())){
			criteria.andNameLike("%"+accessory.getName()+"%");
		}
		if(!StringUtils.isEmpty(accessory.getType())){
			String[] accTs=accessory.getType().split(",");
			List<String> list = new ArrayList<String>();
			for(String accT: accTs){
				list.add(accT);
			}
			criteria.andTypeIn(list);
		}
		
		
		int totalRecords = accessoryMapper.countByExample(example);
		if(pageNow!=null||pageSize!=null)
		{
		Page page=new Page();
		page.setBegin((pageNow-1)*pageSize);
		page.setEnd(pageNow*pageSize);
		example.setPage(page);
		}
		JsonConfig config = new JsonConfig();  
	    config.setIgnoreDefaultExcludes(false);  
	    config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));
	    List<Accessory> accessoryList=accessoryMapper.selectByExample(example);
	    Map<String,Object> map=new HashMap<String,Object>();
	    JSONArray resultArray=JSONArray.fromObject(accessoryList, config);
	    map.put("rows", resultArray);
		map.put("total", totalRecords);
		return map;
	}

	@Override
	public Accessory getByPrimaryKey(BigDecimal Id) {
		
		return accessoryMapper.selectByPrimaryKey(Id);
	}

	
}
