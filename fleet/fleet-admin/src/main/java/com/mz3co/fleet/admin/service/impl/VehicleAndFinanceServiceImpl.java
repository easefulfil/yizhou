package com.mz3co.fleet.admin.service.impl;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.service.VehicleAndFinanceService;
import com.mz3co.fleet.admin.util.EasyuiTreeNode;
import com.mz3co.fleet.dataaccess.dao.VehicleMapper;
import com.mz3co.fleet.dataaccess.model.Vehicle;
import com.mz3co.fleet.dataaccess.model.VehicleExample;
import com.mz3co.fleet.dataaccess.model.VehicleExample.Criteria;
@Service
public class VehicleAndFinanceServiceImpl implements VehicleAndFinanceService
{
   @Autowired
    private VehicleMapper vehicleMapper;
   
    public List<EasyuiTreeNode> getTree(String id,String queryText,Vehicle vehicle) 
    {
		VehicleExample example=new  VehicleExample();
		Criteria criteria=example.createCriteria();
		List<Vehicle> vehlist=new ArrayList<Vehicle>();
		if(!StringUtils.isEmpty(id))
			criteria.andIdEqualTo(new BigDecimal(id));
		else
			criteria.andIdIsNotNull();
		criteria.andDelStatusNotEqualTo((short) 1);
		if(!StringUtils.isEmpty(queryText)){
			//criteria.andVehicleNoLike("%"+queryText+"%");
			VehicleExample e1 = new VehicleExample();
			e1.or().andSelfCodeLike("%" + queryText + "%");//按自编号匹配
			e1.or().andVehicleNoLike("%"+queryText+"%");	
			List<Vehicle> list = vehicleMapper.selectByExample(e1);
			List<BigDecimal> ids = new ArrayList<BigDecimal>();
			for (Vehicle v : list)
				ids.add(v.getId());
			if (ids.size() != 0)
				criteria.andIdIn(ids);
		}
		
		example.setOrderByClause("id");
		vehlist= vehicleMapper.selectByExample(example);
		 List<String> list = new ArrayList<String>();
		/*for (Vehicle veh : vehlist) {
		  String type= veh.getVehicleType();
		  if(type!=null)
		  list.add(type);
		 
		}*/
		 //按照车辆归属分类显示车辆信息
		 for(Vehicle veh : vehlist){
			 String vehicleBelong = veh.getVehicleBelong();
			 if(vehicleBelong!=null)
				 list.add(vehicleBelong);
		 }
		 HashSet h = new HashSet(list);
	      list.clear();
	      list.addAll(h);
		List<EasyuiTreeNode> tree = new ArrayList<EasyuiTreeNode>();
	for(int i=0;i<list.size();i++){	
		for (Vehicle veh : vehlist) {
			if(veh.getVehicleBelong()==list.get(i)){
			EasyuiTreeNode node=new EasyuiTreeNode();
			node.setId(veh.getId().toString());
			node.setType(veh.getVehicleBelong());
			node.setIconCls("icon-lorryadd");
			if(!StringUtils.isEmpty(veh.getVehicleNo()))
				node.setChildren(getSubCatalog(veh.getVehicleBelong(),queryText));
			tree.add(node);
		 }
		}
	}
		System.out.println(tree);
		return tree;
	}
	private List<EasyuiTreeNode> getSubCatalog(String vehicleBelong,String queryText) {
		VehicleExample example=new  VehicleExample();
		Criteria criteria=example.createCriteria();
		List<Vehicle> vehlist=new ArrayList<Vehicle>();
		if(vehicleBelong!=null)
			//criteria.andVehicleTypeEqualTo(type);
			criteria.andVehicleBelongEqualTo(vehicleBelong);
		else
			criteria.andVehicleBelongIsNull();
		List<EasyuiTreeNode> tree = new ArrayList<EasyuiTreeNode>();
		criteria.andDelStatusNotEqualTo((short) 1);
		if(!StringUtils.isEmpty(queryText)){
			//criteria.andVehicleNoLike("%"+queryText+"%");
			VehicleExample e1 = new VehicleExample();
			e1.or().andSelfCodeLike("%" + queryText + "%");//按自编号匹配
			e1.or().andVehicleNoLike("%"+queryText+"%");	
			List<Vehicle> list = vehicleMapper.selectByExample(e1);
			List<String> ids = new ArrayList<String>();
			for (Vehicle v : list)
				ids.add(v.getVehicleNo());
			if (ids.size() != 0)
				criteria.andVehicleNoIn(ids);
		}
		vehlist= vehicleMapper.selectByExample(example);
		for (Vehicle veh : vehlist) 
		{
		EasyuiTreeNode node=new EasyuiTreeNode();
		node.setId(veh.getId().toString());
    	node.setText(veh.getVehicleNo());
   	    node.setType(veh.getVehicleBelong());
   	    node.setIconCls("icon-search");
   	    node.setSelfCode(veh.getSelfCode());
   	    tree.add(node);
   	    //按车牌号排序（字母、数字升序）
   	    Collections.sort(tree, new Comparator<EasyuiTreeNode>()   {
         public int compare(EasyuiTreeNode o1, EasyuiTreeNode o2) {
             return o1.getText().toString().compareTo(o2.getText().toString());
         }
   	    });
		}
		
		return tree;
	}

}
