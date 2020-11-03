package com.mz3co.fleet.admin.service.impl;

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

import com.mz3co.fleet.admin.httpModel.HttpReturnWeightAndPrice;
import com.mz3co.fleet.admin.service.MileagePriceService;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.dataaccess.dao.MileagePriceMapper;
import com.mz3co.fleet.dataaccess.model.MileagePriceExample;
import com.mz3co.fleet.dataaccess.model.MileagePriceExample.Criteria;
import com.mz3co.fleet.dataaccess.model.MileagePrice;
import com.mz3co.fleet.page.Page;

@Service
public class MileagePriceServiceImpl implements MileagePriceService {

	@Autowired
	private MileagePriceMapper mileagePriceMapper;
	 
	@Override
	public MileagePrice getByPrimaryKey(Long id) {
		return mileagePriceMapper.selectByPrimaryKey(id);
	}


	@Override
	public Map<String, Object> getMileagePriceByPage(MileagePrice mileagePrice, Integer pageSize,
			Integer pageNow) {
		MileagePriceExample example = new MileagePriceExample();
		//example.setOrderByClause(" id desc");
		Criteria criteria = example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1);
		if(mileagePrice.getMileageId()==null)
			 return null;
		if(mileagePrice.getMileageId()!=null)
			 criteria.andMileageIdEqualTo(mileagePrice.getMileageId());
		int totalRecords = mileagePriceMapper.countByExample(example);
		if(pageNow!=null||pageSize!=null){//分页
			Page page = new Page();
			page.setBegin((pageNow - 1) * pageSize);
			page.setEnd(pageNow * pageSize);
			example.setPage(page);
		}

		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		config.registerJsonValueProcessor(Date.class,
				new DateJsonValueProcessor("yyyy-MM-dd HH:mm:ss"));
		List<MileagePrice> mileagePriceList = mileagePriceMapper
				.selectByExample(example);
		Map<String, Object> map = new HashMap<String, Object>();
		JSONArray resultArray = JSONArray.fromObject(mileagePriceList, config);
		map.put("rows", resultArray);
		map.put("total", totalRecords);
		return map;
	}
	
	@Override
	public MileagePrice insert(MileagePrice mileagePrice) {
		mileagePrice.setDelStatus((short) 0); 
		mileagePriceMapper.insertSelective(mileagePrice);
		return mileagePrice;
	}
	
	@Override
	public MileagePrice update(MileagePrice mileagePrice) {
		mileagePriceMapper.updateByPrimaryKeySelective(mileagePrice);
		return mileagePrice;
	}
	
	@Override
	public MileagePrice delete(MileagePrice mileagePrice) {
		mileagePrice.setDelStatus((short) 1); 
		mileagePriceMapper.updateByPrimaryKeySelective(mileagePrice);
		return mileagePrice;
	}
	@Override
	public List<HttpReturnWeightAndPrice> getMileagePrice(Date startTime,
			Long id, String priceType) 
	{
		MileagePriceExample example = new MileagePriceExample();
		Criteria criteria = example.createCriteria();
		criteria.andDelStatusEqualTo((short) 0);
		criteria.andStartTimeLessThanOrEqualTo(startTime); 
		criteria.andEndTimeGreaterThanOrEqualTo(startTime);
		criteria.andPriceTypeLike("%" + priceType + "%");
		criteria.andMileageIdEqualTo(id); 
		List<MileagePrice> list = mileagePriceMapper.selectByExample(example);
		List<HttpReturnWeightAndPrice> httpList = new ArrayList<HttpReturnWeightAndPrice>();

		for (MileagePrice v : list) 
		{
			HttpReturnWeightAndPrice hv = new HttpReturnWeightAndPrice();
			BeanUtils.copyProperties(v, hv);
			httpList.add(hv);
		}

		    return httpList;
		}	
	@Override
	public List<HttpReturnWeightAndPrice> getMileagePrice(Date startTime, Long id) {
		MileagePriceExample example = new MileagePriceExample();
		Criteria criteria = example.createCriteria();
		criteria.andDelStatusEqualTo((short) 0);
		criteria.andStartTimeLessThanOrEqualTo(startTime); 
		criteria.andEndTimeGreaterThanOrEqualTo(startTime);
		criteria.andMileageIdEqualTo(id); 
		List<MileagePrice> list = mileagePriceMapper.selectByExample(example);
		List<HttpReturnWeightAndPrice> httpList = new ArrayList<HttpReturnWeightAndPrice>();

		for (MileagePrice v : list) 
		{
			HttpReturnWeightAndPrice hv = new HttpReturnWeightAndPrice();
			BeanUtils.copyProperties(v, hv);
			httpList.add(hv);
		}

		    return httpList;
		}


	@Override
	public List<MileagePrice> getMileagePriceByMileageId(Date startTime, Long id) {
		// TODO Auto-generated method stub
		
		MileagePriceExample example = new MileagePriceExample();
		Criteria criteria = example.createCriteria();
		criteria.andDelStatusEqualTo((short) 0);
		criteria.andStartTimeLessThanOrEqualTo(startTime); 
		criteria.andEndTimeGreaterThanOrEqualTo(startTime);
		criteria.andMileageIdEqualTo(id); 
//		List<MileagePrice> list = ;
		return mileagePriceMapper.selectByExample(example);
	}

}

