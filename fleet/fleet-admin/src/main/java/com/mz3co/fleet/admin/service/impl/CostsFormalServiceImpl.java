package com.mz3co.fleet.admin.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.service.CostsFormalService;
import com.mz3co.fleet.dataaccess.dao.CostsFormalMapper;
import com.mz3co.fleet.dataaccess.model.CostsFormal;
import com.mz3co.fleet.dataaccess.model.CostsFormalExample;
import com.mz3co.fleet.dataaccess.model.CostsFormalExample.Criteria;

@Service
public class CostsFormalServiceImpl implements CostsFormalService{

	@Autowired
	private CostsFormalMapper costsFormalMapper;

	@Override
	public CostsFormal insert(CostsFormal costsFormal) {
		costsFormal.setDelStatus((short) 0);//新增
		costsFormalMapper.insert(costsFormal);
		return costsFormal;
	}
	
	@Override
	public CostsFormal update(CostsFormal costsFormal) {
		costsFormalMapper.updateByPrimaryKeySelective(costsFormal);
		return costsFormal;
	}
	
	@Override
	public CostsFormal delete(CostsFormal costsFormal) {
		costsFormal.setDelStatus((short) 1); 
		costsFormalMapper.updateByPrimaryKeySelective(costsFormal);
		return costsFormal;
	}

	@Override
	public List<CostsFormal> getCostsByBusinessId(BigDecimal businessId) {

        CostsFormalExample example=new CostsFormalExample();
        Criteria criteria=example.createCriteria();
        criteria.andBusinessIdEqualTo(businessId);
        criteria.andDelStatusNotEqualTo((short) 1);
        List<CostsFormal> list=costsFormalMapper.selectByExample(example);
		return list;
	}

	@Override
	public CostsFormal getByPrimaryKey(BigDecimal id) {
		// TODO Auto-generated method stub
		return costsFormalMapper.selectByPrimaryKey(id);
	}

}
