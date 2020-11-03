package com.mz3co.fleet.admin.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;













import com.mz3co.fleet.admin.service.RepairAccessoryService;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.dataaccess.dao.AccessoryMapper;
import com.mz3co.fleet.dataaccess.dao.AccessoryOtherMapper;
import com.mz3co.fleet.dataaccess.dao.RepairAccessoryMapper;
import com.mz3co.fleet.dataaccess.dao.RepairMapper;
import com.mz3co.fleet.dataaccess.dao.StockMapper;
import com.mz3co.fleet.dataaccess.model.Accessory;
import com.mz3co.fleet.dataaccess.model.AccessoryExample;
import com.mz3co.fleet.dataaccess.model.AccessoryOther;
import com.mz3co.fleet.dataaccess.model.AccessoryOtherExample;
import com.mz3co.fleet.dataaccess.model.Repair;
import com.mz3co.fleet.dataaccess.model.RepairAccessory;
import com.mz3co.fleet.dataaccess.model.RepairAccessoryExample;
import com.mz3co.fleet.dataaccess.model.RepairExample;
import com.mz3co.fleet.dataaccess.model.Stock;
import com.mz3co.fleet.dataaccess.model.StockExample;
import com.mz3co.fleet.dataaccess.model.RepairAccessoryExample.Criteria;
import com.mz3co.fleet.page.Page;

@Service
public class RepairAccessoryServiceImpl implements RepairAccessoryService {
	@Autowired
	private RepairAccessoryMapper repairAccessoryMapper;
	
	@Autowired
	private StockMapper stockMapper;
	@Autowired
	private AccessoryMapper accessoryMapper;
	@Autowired
	private RepairMapper repairMapper;
	@Override
	public Boolean insert(RepairAccessory repairAccessory) {
		repairAccessory.setDelStatus((short) 0);
		
		
	
	//	List<Stock> stockList = stockMapper.selectByExample(example);
	//	repairAccessory.setStockId(stockList.get(0).getId());
		
		repairAccessoryMapper.insertSelective(repairAccessory);
		if(repairAccessory.getAccFrom().equals("自有")){
		StockExample example = new StockExample();
		StockExample.Criteria criteria = example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1);
		StockExample examplesto = new StockExample();
		StockExample.Criteria criteriasto=examplesto.createCriteria();
		criteriasto.andDelStatusNotEqualTo((short) 1);
		criteriasto.andIdEqualTo(repairAccessory.getStockId());
		List<Stock> list=stockMapper.selectByExample(examplesto);
		Integer stocknownum=0;
		Integer repnum=0;
		if(list.get(0).getNowNum()!=null){
		 stocknownum=Integer.parseInt(list.get(0).getNowNum());
		 repnum=Integer.parseInt(repairAccessory.getNum());
		 stocknownum-=repnum;
		}
		list.get(0).setNowNum(stocknownum+"");
		stockMapper.updateByPrimaryKeySelective(list.get(0));
		//修改配件表的库存量
		AccessoryExample exampleacc=new AccessoryExample();
		AccessoryExample.Criteria  criteriaacc=exampleacc.createCriteria();
		criteriaacc.andIdEqualTo(list.get(0).getAccId());
		criteriaacc.andDelStatusNotEqualTo((short) 1);
		List<Accessory> listacc=accessoryMapper.selectByExample(exampleacc);
		Integer accnownum=0;

	    accnownum=EstaticNowNum(list.get(0).getAccId());
		listacc.get(0).setNowNum(accnownum+"");
		accessoryMapper.updateByPrimaryKey(listacc.get(0));
		}
		//修改维修表配件总额
		RepairExample example=new RepairExample();
		RepairExample.Criteria criteriarep=example.createCriteria();
		criteriarep.andDelStatusNotEqualTo((short) 1);
		criteriarep.andIdEqualTo(repairAccessory.getRepId());
		List<Repair>  listrep=repairMapper.selectByExample(example);
		listrep.get(0).setAccCost(totalToAcccost(repairAccessory.getRepId())+"");
		repairMapper.updateByPrimaryKey(listrep.get(0));
		return true;
	}

	@Override
	public Boolean update(RepairAccessory repairAccessory) {
		
		repairAccessoryMapper.updateByPrimaryKeySelective(repairAccessory);
		return true;
	}

	@Override
	public RepairAccessory delete(RepairAccessory repairAccessory) {
		repairAccessory.setDelStatus((short) 1);
		if(repairAccessory.getAccFrom().equals("自有")){
		//修改库存表的库存数
		StockExample examplesto = new StockExample();
		StockExample.Criteria criteriasto=examplesto.createCriteria();
		criteriasto.andDelStatusNotEqualTo((short) 1);
		criteriasto.andIdEqualTo(repairAccessory.getStockId());
		List<Stock> list=stockMapper.selectByExample(examplesto);
		if(list.size()!=0){
		Integer stocknownum=0;
		Integer repnum=0;
		if(list.get(0).getNowNum()!=null){
		 stocknownum=Integer.parseInt(list.get(0).getNowNum());
		 repnum=Integer.parseInt(repairAccessory.getNum());
		 stocknownum+=repnum;
		}
		list.get(0).setNowNum(stocknownum+"");
		stockMapper.updateByPrimaryKeySelective(list.get(0));
	
		//修改配件库存量
		AccessoryExample exampleacc=new AccessoryExample();
		AccessoryExample.Criteria  criteriaacc=exampleacc.createCriteria();
		criteriaacc.andIdEqualTo(list.get(0).getAccId());
		criteriaacc.andDelStatusNotEqualTo((short) 1);
		List<Accessory> listacc=accessoryMapper.selectByExample(exampleacc);
	    if(listacc.size()!=0) {
		Integer accnownum=0;

	    accnownum=EstaticNowNum(list.get(0).getAccId());
	 
		listacc.get(0).setNowNum(accnownum+"");
		accessoryMapper.updateByPrimaryKey(listacc.get(0));
	     }
		}
		}
		
		
		repairAccessoryMapper.updateByPrimaryKeySelective(repairAccessory);
		
		//修改维修表配件总额
				RepairExample example=new RepairExample();
				RepairExample.Criteria criteriarep=example.createCriteria();
				criteriarep.andDelStatusNotEqualTo((short) 1);
				criteriarep.andIdEqualTo(repairAccessory.getRepId());
				List<Repair>  listrep=repairMapper.selectByExample(example);
				listrep.get(0).setAccCost(totalToAcccost(repairAccessory.getRepId())+"");
				repairMapper.updateByPrimaryKey(listrep.get(0));
		
		return repairAccessory;
	}

	@Override
	public RepairAccessory getByPrimaryKey(BigDecimal Id) {
		return repairAccessoryMapper.selectByPrimaryKey(Id);
	}

	@Override
	public Map<String, Object> getRepairAccessoryByPage(
			RepairAccessory repairAccessory, Integer pageSize, Integer pageNow) {
		RepairAccessoryExample example = new RepairAccessoryExample();
		Criteria criteria = example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1);
		criteria.andRepIdEqualTo(repairAccessory.getRepId());
		int totalRecords = repairAccessoryMapper.countByExample(example);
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
		List<RepairAccessory> repairAccessoryList = repairAccessoryMapper
				.selectByExample(example);
		Map<String, Object> map = new HashMap<String, Object>();
		JSONArray resultArray = JSONArray.fromObject(repairAccessoryList,
				config);
		map.put("rows", resultArray);
		map.put("total", totalRecords);
		return map;
	}

	
	private int EstaticNowNum(BigDecimal accId) {
		StockExample examplesto = new StockExample();
		StockExample.Criteria criteriasto=examplesto.createCriteria();
		criteriasto.andDelStatusNotEqualTo((short) 1);
		criteriasto.andAccIdEqualTo(accId);
		List<Stock> list=stockMapper.selectByExample(examplesto);
		Integer accnownum=0;
		for(Stock stock:list){
			if(stock.getNowNum()!=null){
				int tmp=Integer.parseInt(stock.getNowNum());
				accnownum+=tmp;
			}
		}
		return accnownum;
	}

	private Float totalToAcccost (BigDecimal rid){
		RepairAccessoryExample example = new RepairAccessoryExample();
		Criteria criteria = example.createCriteria();
		criteria.andDelStatusNotEqualTo((short)1);
		if(rid!=null)
		criteria.andRepIdEqualTo(rid);
		List<RepairAccessory> rlist=repairAccessoryMapper.selectByExample(example);
		float total=0;
		float tot=0;
		for(RepairAccessory repairAccessory1:rlist){
		if(	repairAccessory1.getTotal().toString()!=null||!repairAccessory1.getTotal().toString().equals(""))
			total=Float.parseFloat(repairAccessory1.getTotal().toString());
			tot+=total;
		}
		return tot;
	}

	@Override
	public List<RepairAccessory> getByRepId(BigDecimal RepId) {
		RepairAccessoryExample example = new RepairAccessoryExample();
		Criteria criteria = example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1);
		criteria.andRepIdEqualTo(RepId);
		List<RepairAccessory> list=repairAccessoryMapper.selectByExample(example);
		return list;
	}

}
