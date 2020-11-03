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

import com.mz3co.fleet.admin.service.RepairService;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.admin.util.EasyuiTreeNode;
import com.mz3co.fleet.dataaccess.dao.RepairAccessoryMapper;
import com.mz3co.fleet.dataaccess.dao.RepairMapper;
import com.mz3co.fleet.dataaccess.dao.VehicleMapper;
import com.mz3co.fleet.dataaccess.dao.VendorRepfactoryMapper;
import com.mz3co.fleet.dataaccess.model.Repair;
import com.mz3co.fleet.dataaccess.model.RepairAccessory;
import com.mz3co.fleet.dataaccess.model.RepairAccessoryExample;
import com.mz3co.fleet.dataaccess.model.RepairExample;
import com.mz3co.fleet.dataaccess.model.VendorRepfactory;
import com.mz3co.fleet.dataaccess.model.VendorRepfactoryExample;
import com.mz3co.fleet.dataaccess.model.RepairExample.Criteria;
import com.mz3co.fleet.dataaccess.model.Vehicle;
import com.mz3co.fleet.dataaccess.model.VehicleExample;
import com.mz3co.fleet.page.Page;


@Service
public class RepairServiceImpl implements RepairService {
	
	@Autowired
	private RepairMapper repairMapper;
	
	@Autowired
	private VehicleMapper vehicleMapper;
	@Autowired
	private VendorRepfactoryMapper vendorRepfactoryMapper;
	@Autowired
	private RepairAccessoryMapper repairAccessoryMapper;
	@Override
	public Boolean insert(Repair repair) {
		VendorRepfactoryExample example = new VendorRepfactoryExample();
		 VendorRepfactoryExample.Criteria criteria =example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1);
		repair.setDelStatus((short)0);
		criteria.andNameEqualTo(repair.getFactory());
		List<VendorRepfactory> list=vendorRepfactoryMapper.selectByExample(example);
		repair.setVenRepId(list.get(0).getId());
		
		repairMapper.insertSelective(repair);
		return true;
	}

	@Override
	public Repair delete(Repair repair) {
		repair.setDelStatus((short)1);
		repairMapper.updateByPrimaryKeySelective(repair);
		return repair;
	}

	@Override
	public Repair getByPrimaryKey(BigDecimal Id) {
		
		return repairMapper.selectByPrimaryKey(Id);
	}

	@Override
	public Boolean update(Repair repair) {
		// TODO Auto-generated method stub
       repairMapper.updateByPrimaryKeySelective(repair);
       return true;
	}

	private List<String> stringsToMap(String vehicleNos){
		
	
		
		List <String>list =  new ArrayList<String>();
		
		String [] nos= vehicleNos.split(",");
		for(String no:nos){
			
			list.add(no);
		}
		return list;
	}
	@Override
	public Map<String, Object> getRepairByPage(Repair repair, Integer pageSize,
			Integer pageNow,String vehicleNos) {
		// TODO Auto-generated method stub

		RepairExample example=new RepairExample();
		Criteria criteria=example.createCriteria();

		criteria.andVehicleNoIn(this.stringsToMap(vehicleNos));
		
		criteria.andDelStatusNotEqualTo((short) 1);
		
		//根据轮胎编号查询维修信息
		String productCode=repair.getRemark();
		List<BigDecimal> ids=typeToRepId(productCode);
		if (ids.size()>0)
		criteria.andIdIn(ids);
		
		
		
		int totalRecords=repairMapper.countByExample(example);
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
	    List<Repair> repairList= repairMapper.selectByExample(example);
	    Map<String,Object> map=new HashMap<String,Object>();
	    JSONArray resultArray=JSONArray.fromObject(repairList, config);
	    map.put("rows", resultArray);
		map.put("total", totalRecords);
		return map;
	}

	    //根据轮胎编号查询 维修配件明细表的数据，返回记录的维修Id
	    private List<BigDecimal>  typeToRepId (String productCode){
	    	RepairAccessoryExample example = new RepairAccessoryExample();
	    	RepairAccessoryExample.Criteria criteria=example.createCriteria();
	    	criteria.andDelStatusEqualTo((short)0);
	    	criteria.andProductCodeLike("%"+productCode+"%");
	    	List<RepairAccessory> list=repairAccessoryMapper.selectByExample(example);
	    	List<BigDecimal> ids=new ArrayList<BigDecimal>();
	    	for(RepairAccessory repairAccessory : list){
	    		BigDecimal	id=repairAccessory.getRepId();
	    		ids.add(id);
	    	}
			return ids;
	    	
	    }
	
	
}
