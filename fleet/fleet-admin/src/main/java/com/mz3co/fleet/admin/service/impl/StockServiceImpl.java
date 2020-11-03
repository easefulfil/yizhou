package com.mz3co.fleet.admin.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.service.StockService;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.dataaccess.dao.AccessoryMapper;
import com.mz3co.fleet.dataaccess.dao.StockMapper;
import com.mz3co.fleet.dataaccess.dao.VendorRepfactoryMapper;
import com.mz3co.fleet.dataaccess.model.Accessory;
import com.mz3co.fleet.dataaccess.model.AccessoryExample;
import com.mz3co.fleet.dataaccess.model.Stock;
import com.mz3co.fleet.dataaccess.model.StockExample;
import com.mz3co.fleet.dataaccess.model.VendorRepfactory;
import com.mz3co.fleet.dataaccess.model.VendorRepfactoryExample;
import com.mz3co.fleet.dataaccess.model.StockExample.Criteria;
import com.mz3co.fleet.page.Page;

@Service
public class StockServiceImpl implements StockService {
	@Autowired
	private StockMapper stockMapper;
	@Autowired
	private VendorRepfactoryMapper vendorRepfactoryMapper;
	@Autowired
	private AccessoryMapper accessoryMapper;
	@Override
	public Boolean insert(Stock stock) {
		VendorRepfactoryExample example = new VendorRepfactoryExample();
		 VendorRepfactoryExample.Criteria criteria =example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1);
		stock.setDelStatus((short) 0);
		criteria.andNameEqualTo(stock.getRemark());
		List<VendorRepfactory> list=vendorRepfactoryMapper.selectByExample(example);
		stock.setVenRepId(list.get(0).getId());
		stockMapper.insertSelective(stock);
		AccessoryExample exampleacc=new AccessoryExample();
		AccessoryExample.Criteria  criteriaacc=exampleacc.createCriteria();
		criteriaacc.andIdEqualTo(stock.getAccId());
		criteriaacc.andDelStatusNotEqualTo((short) 1);
		List<Accessory> listacc=accessoryMapper.selectByExample(exampleacc);
		Integer nownum=0;
	/*	Integer lastnum=0;
		if(listacc.get(0).getNowNum()!=null){
		 nownum=Integer.parseInt(listacc.get(0).getNowNum());
		 lastnum=Integer.parseInt(stock.getNowNum());
		nownum+=lastnum;
		}else
			nownum=Integer.parseInt(stock.getNowNum());*/
		
		nownum=EstaticNowNum(stock.getAccId());
		
		listacc.get(0).setNowNum(nownum+"");
		accessoryMapper.updateByPrimaryKey(listacc.get(0));
		
		return true;
	}

	@Override
	public Stock delete(Stock stock) {
		stock.setDelStatus((short) 1);
		AccessoryExample exampleacc=new AccessoryExample();
		AccessoryExample.Criteria  criteriaacc=exampleacc.createCriteria();
		criteriaacc.andIdEqualTo(stock.getAccId());
		criteriaacc.andDelStatusNotEqualTo((short) 1);
		List<Accessory> listacc=accessoryMapper.selectByExample(exampleacc);
		
		stockMapper.updateByPrimaryKeySelective(stock);
		Integer nownum=0;
		/*Integer lastnum=0;
		if(listacc.get(0).getNowNum()!=null){
		 nownum=Integer.parseInt(listacc.get(0).getNowNum());
		 lastnum=Integer.parseInt(stock.getNowNum());
		nownum-=lastnum;
		}*/
		nownum=EstaticNowNum(stock.getAccId());
		listacc.get(0).setNowNum(nownum+"");
		accessoryMapper.updateByPrimaryKey(listacc.get(0));
	//	stockMapper.updateByPrimaryKeySelective(stock);
		return stock;
	}

	@Override
	public Stock getByPrimaryKey(BigDecimal Id) {
		// TODO Auto-generated method stub
		return stockMapper.selectByPrimaryKey(Id);
	}

	@Override
	public Boolean update(Stock stock) {
		
		stockMapper.updateByPrimaryKeySelective(stock);
		AccessoryExample exampleacc=new AccessoryExample();
		AccessoryExample.Criteria  criteriaacc=exampleacc.createCriteria();
		criteriaacc.andIdEqualTo(stock.getAccId());
		criteriaacc.andDelStatusNotEqualTo((short) 1);
		List<Accessory> listacc=accessoryMapper.selectByExample(exampleacc);
		Integer accnownum=0;

	    accnownum=EstaticNowNum(stock.getAccId());
		listacc.get(0).setNowNum(accnownum+"");
		accessoryMapper.updateByPrimaryKey(listacc.get(0));
		return true;
	}

	@Override
	public Map<String, Object> getStockByPage(Stock stock, Integer pageSize,
			Integer pageNow) {
		StockExample example = new StockExample();
		Criteria criteria = example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1);
		if(stock.getAccId()==null)
		 criteria.andNowNumNotEqualTo(0+"");
		if(stock.getAccId()!=null)
		     criteria.andAccIdEqualTo(stock.getAccId());
		if(stock.getAccType()!=null&&stock.getAccType()!=""){
			String[] types=stock.getAccType().split(",");
			List<String> list = new ArrayList<String>();
			for(String type:types){
				list.add(type);
			}
			criteria.andAccTypeIn(list);
		}
		
		if(stock.getRemark()!=null&&stock.getRemark()!=""){
			criteria.andRemarkEqualTo(stock.getRemark());
		}
		int totalRecords = stockMapper.countByExample(example);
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
		List<Stock> stockList = stockMapper.selectByExample(example);
		Map<String, Object> map = new HashMap<String, Object>();
		JSONArray resultArray = JSONArray.fromObject(stockList, config);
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

	@Override
	public Stock getAccessoryToStock(Accessory accessory,Stock stock) {
		stock.setAccName(accessory.getName());
		stock.setAccType(accessory.getType());
		stock.setModel(accessory.getModel());
		return stock;
	}

	@Override
	public List<Stock> getByAccId(BigDecimal AccId) {
		StockExample example = new StockExample();
		Criteria criteria = example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1);
		criteria.andAccIdEqualTo(AccId);
		List<Stock> list=stockMapper.selectByExample(example);
		return list;
	}

}
