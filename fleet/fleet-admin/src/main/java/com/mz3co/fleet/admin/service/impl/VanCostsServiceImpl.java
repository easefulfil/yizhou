package com.mz3co.fleet.admin.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.service.VanCostsService;
import com.mz3co.fleet.dataaccess.dao.VanCostsMapper;
import com.mz3co.fleet.dataaccess.model.VanCostsExample.Criteria;
import com.mz3co.fleet.dataaccess.model.VanCosts;
import com.mz3co.fleet.dataaccess.model.VanCostsExample;

@Service
public class VanCostsServiceImpl implements VanCostsService{

	@Autowired
	private VanCostsMapper costsMapper;

	@Override
	public VanCosts update(VanCosts costs) {
		costsMapper.updateByPrimaryKeySelective(costs);
		return costs;
	}
	
	@Override
	public VanCosts insert(VanCosts costs) {
		costs.setDelStatus((short) 0); 
		costsMapper.insert(costs);
		return costs;
	}
	
	@Override
	public VanCosts delete(VanCosts costs) {
		costs.setDelStatus((short) 1); 
		costsMapper.updateByPrimaryKeySelective(costs);
		return costs;
	}

	@Override
	public List<VanCosts> getCostsByBusinessId(BigDecimal businessId) {

        VanCostsExample example=new VanCostsExample();
        Criteria criteria=example.createCriteria();
        criteria.andBusinessIdEqualTo(businessId);
        criteria.andDelStatusNotEqualTo((short) 1);
        List<VanCosts> list=costsMapper.selectByExample(example);
		return list;
	}

	@Override
	public VanCosts getByPrimaryKey(BigDecimal id) {
		return costsMapper.selectByPrimaryKey(id);
	}	
}
