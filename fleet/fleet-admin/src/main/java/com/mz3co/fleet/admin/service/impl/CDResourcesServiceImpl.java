package com.mz3co.fleet.admin.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.httpModel.HttpResource;
import com.mz3co.fleet.admin.service.CDResourcesService;
import com.mz3co.fleet.admin.util.EasyuiTreeNode;
import com.mz3co.fleet.admin.util.SequenceGenerator;
import com.mz3co.fleet.dataaccess.dao.CdresourcesMapper;
import com.mz3co.fleet.dataaccess.model.Cdresources;
import com.mz3co.fleet.dataaccess.model.CdresourcesExample;
import com.mz3co.fleet.dataaccess.model.CdresourcesExample.Criteria;

@Service
public class CDResourcesServiceImpl implements CDResourcesService{

	@Autowired
	private CdresourcesMapper cdResourcesMapper;
	
	@Autowired
	public SequenceGenerator sequenceGenerator;
	
	@Override
	public List<HttpResource> getTreegrid(String pid) {
		CdresourcesExample example=new CdresourcesExample();
		Criteria criteria=example.createCriteria();
		List<Cdresources> resList = new ArrayList<Cdresources>();
		if(!StringUtils.isEmpty(pid))
			criteria.andPidEqualTo(new BigDecimal(pid));
		else
			criteria.andPidIsNull();
		criteria.andDelStatusNotEqualTo((short) 1); //未删锟斤拷锟�
		example.setOrderByClause(" seq");
		resList=cdResourcesMapper.selectByExample(example); //pid目录锟铰碉拷锟斤拷目录
		
		String pText="";
		if(!StringUtils.isEmpty(pid))
		{
			Cdresources pRes=cdResourcesMapper.selectByPrimaryKey(new BigDecimal(pid));
			pText=pRes.getText();
		}
		
		List<HttpResource> httpResList=new ArrayList<HttpResource>();
		for(Cdresources res:resList)
		{
			HttpResource httpRes=new HttpResource();
			BeanUtils.copyProperties(res, httpRes);
			httpRes.setpText(pText);
			httpRes.setIconCls(res.getIconcls());
			if(getSubCatalog(res.getId()).size()>0)
			{
				httpRes.setState("closed");
			}
			httpResList.add(httpRes);
		}
		return httpResList;
	}
	
	public List<Cdresources> getSubCatalog(BigDecimal pid)
	{
		CdresourcesExample example=new CdresourcesExample();
		Criteria criteria=example.createCriteria();
		List<Cdresources> resList = new ArrayList<Cdresources>();
		if(pid!=null)
			criteria.andPidEqualTo(pid);
		else
			criteria.andPidIsNull();
		criteria.andDelStatusNotEqualTo((short) 1);
		resList=cdResourcesMapper.selectByExample(example);
		
		return resList;
	}

	@Override
	public List<EasyuiTreeNode> getTree(String id) {
		CdresourcesExample example=new CdresourcesExample();
		Criteria criteria=example.createCriteria();
		List<Cdresources> resList = new ArrayList<Cdresources>();
		if(!StringUtils.isEmpty(id))
			criteria.andPidEqualTo(new BigDecimal(id));
		else
			criteria.andPidIsNull();
		criteria.andDelStatusNotEqualTo((short) 1);
		example.setOrderByClause(" seq");
		resList=cdResourcesMapper.selectByExample(example);
		
		List<EasyuiTreeNode> tree = new ArrayList<EasyuiTreeNode>();
		for(Cdresources res:resList)
		{
			EasyuiTreeNode node=new EasyuiTreeNode();
			node.setId(res.getId().toString());
			node.setText(res.getText());
			if(getSubCatalog(res.getId()).size()>0)
				node.setState("closed");
			tree.add(node);
		}
		return tree;
	}

	@Override
	public Cdresources insert(HttpResource httpRes) {
		Cdresources cdRes=new Cdresources();
		BeanUtils.copyProperties(httpRes,cdRes);
		cdRes.setIconcls(httpRes.getIconCls());
		String newIdStr=this.sequenceGenerator.nextRechargeOrderSeq("seq_cdresources");
		Integer newId=Integer.parseInt(newIdStr)+1;
		cdRes.setId(new BigDecimal(newId));
		cdRes.setDelStatus((short) 0);
		cdResourcesMapper.insert(cdRes);
		System.out.println();
		return cdRes;
	}

	@Override
	public void update(HttpResource httpRes) {
		Cdresources cdRes=new Cdresources();
		BeanUtils.copyProperties(httpRes,cdRes);
		cdRes.setIconcls(httpRes.getIconCls());
		cdRes.setDelStatus((short) 0);
		cdResourcesMapper.updateByPrimaryKey(cdRes);	
	}

	@Override
	public void delete(HttpResource httpRes) {
		Cdresources cdRes=new Cdresources();
		BeanUtils.copyProperties(httpRes,cdRes);
		cdRes.setDelStatus((short) 1);
		this.cdResourcesMapper.updateByPrimaryKeySelective(cdRes);
	}

}
