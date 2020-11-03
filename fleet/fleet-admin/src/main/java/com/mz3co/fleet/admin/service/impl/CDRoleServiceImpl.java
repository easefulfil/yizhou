package com.mz3co.fleet.admin.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.httpModel.HttpRole;
import com.mz3co.fleet.admin.httpModel.HttpRoleCombox;
import com.mz3co.fleet.admin.service.CDRoleService;
import com.mz3co.fleet.admin.util.EasyuiTreeNode;
import com.mz3co.fleet.admin.util.SequenceGenerator;
import com.mz3co.fleet.dataaccess.dao.CdroleCdresourcesMapper;
import com.mz3co.fleet.dataaccess.dao.CdroleMapper;
import com.mz3co.fleet.dataaccess.model.Cdrole;
import com.mz3co.fleet.dataaccess.model.CdroleCdresources;
import com.mz3co.fleet.dataaccess.model.CdroleCdresourcesExample;
import com.mz3co.fleet.dataaccess.model.CdroleExample;
import com.mz3co.fleet.dataaccess.model.CdroleExample.Criteria;

@Service
public class CDRoleServiceImpl implements CDRoleService{
 
	@Autowired
	private CdroleMapper cdRoleMapper;
	
	@Autowired
	private CdroleCdresourcesMapper cdroleCdresourcesMapper;
	
	@Autowired
	public SequenceGenerator sequenceGenerator;
	
	@Override
	public List<HttpRole> getTreegrid(String pid) {
		CdroleExample example=new CdroleExample();
		Criteria criteria=example.createCriteria();
		if(!StringUtils.isEmpty(pid))
			criteria.andPidEqualTo(new BigDecimal(pid));
		else
			criteria.andPidIsNull();
		criteria.andDelStatusNotEqualTo((short) 1);
		example.setOrderByClause(" seq");
		List<Cdrole> roleList=cdRoleMapper.selectByExample(example); //pid��ɫ�µ��ӽ�ɫ
		List<HttpRole> httpRoleList = new ArrayList<HttpRole>();
		
		String pText="";
		if(!StringUtils.isEmpty(pid)) //����ɫ���
		{
			Cdrole pRole=cdRoleMapper.selectByPrimaryKey(new BigDecimal(pid));
			pText=pRole.getText();
		}
		for (Cdrole cdrole : roleList) {
			HttpRole hRole = new HttpRole();
			BeanUtils.copyProperties(cdrole, hRole);
			hRole.setpText(pText);
			//�Ƿ����ӽ�ɫ
			if (getSubCatalog(cdrole.getId()).size()>0) {
				hRole.setState("closed");
			}
			
			//�����Դid����Դ���
			CdroleCdresourcesExample example2=new CdroleCdresourcesExample();
			com.mz3co.fleet.dataaccess.model.CdroleCdresourcesExample.Criteria cri2=example2.createCriteria();
			cri2.andRoleIdEqualTo(cdrole.getId());
			cri2.andT1DelStatusNotEqualTo((short) 1);
			
			List<CdroleCdresources> roleReses=cdroleCdresourcesMapper.getResourceByRole(example2);
			
			
			if (roleReses != null && roleReses.size() > 0) {
				String resourcesTextList = "";
				String resourcesIdList = "";
				boolean b = false;
				for (CdroleCdresources roleRes : roleReses) {
					if (!b) {
						b = true;
					} else {
						resourcesTextList += ",";
						resourcesIdList += ",";
					}
					resourcesTextList += roleRes.getResources().getText() ;
					resourcesIdList += roleRes.getResourcesId();
				}
				hRole.setResourcesId(resourcesIdList);
				hRole.setResourcesText(resourcesTextList);
			}
			httpRoleList.add(hRole);
		}
		return httpRoleList;
	}
	
	public List<Cdrole> getSubCatalog(BigDecimal pid)
	{
		CdroleExample example=new CdroleExample();
		Criteria criteria=example.createCriteria();
		List<Cdrole> resList = new ArrayList<Cdrole>();
		if(pid!=null)
			criteria.andPidEqualTo(pid);
		else
			criteria.andPidIsNull();
		criteria.andDelStatusNotEqualTo((short) 1);
		resList=cdRoleMapper.selectByExample(example);
		
		return resList;
	}

	@Override
	public Cdrole insert(HttpRole httpRole) {
		Cdrole cdRole=new Cdrole();
		BeanUtils.copyProperties(httpRole,cdRole);
		String newIdStr=this.sequenceGenerator.nextRechargeOrderSeq("seq_cdresources");
		Integer newId=Integer.parseInt(newIdStr)+1;
		cdRole.setId(new BigDecimal(newId));
		cdRole.setDelStatus((short) 0);
		cdRoleMapper.insert(cdRole);
		System.out.println();
		return cdRole;
	}

	@Override
	public HttpRole update(HttpRole httpRole) {
		Cdrole cdrole=new Cdrole();
		BeanUtils.copyProperties(httpRole, cdrole);
		cdrole.setDelStatus((short) 0);
		cdRoleMapper.updateByPrimaryKey(cdrole);
		//�ҵ��ý�ɫԭ��ӵ�е���Դ��ɾ����ɫ��Դ��ϵ
		CdroleCdresourcesExample example=new CdroleCdresourcesExample();
		com.mz3co.fleet.dataaccess.model.CdroleCdresourcesExample.Criteria criteria=example.createCriteria();
		criteria.andRoleIdEqualTo(cdrole.getId());
		List<CdroleCdresources> roleResources=cdroleCdresourcesMapper.selectByExample(example);
		for(CdroleCdresources value:roleResources){
			value.setDelStatus((short) 1);
			cdroleCdresourcesMapper.updateByPrimaryKeySelective(value);
		}
		
		if(httpRole.getResourcesId()!=null && !httpRole.getResourcesId().equals("")){
			String[] resourceIds=httpRole.getResourcesId().split(",");
			for (String resourceId : resourceIds) {
				CdroleCdresources roleRes = new CdroleCdresources();// ��ϵ
				roleRes.setResourcesId(new BigDecimal(resourceId));
				roleRes.setRoleId(cdrole.getId());
				roleRes.setDelStatus((short) 0);
				cdroleCdresourcesMapper.insert(roleRes);
			}
		}
		
		return httpRole;
	}

	@Override
	public List<EasyuiTreeNode> getTree(String id) {
		CdroleExample example=new CdroleExample();
		Criteria criteria=example.createCriteria();
		List<Cdrole> roleList = new ArrayList<Cdrole>();
		if(!StringUtils.isEmpty(id))
			criteria.andPidEqualTo(new BigDecimal(id));
		else
			criteria.andPidIsNull();
		criteria.andDelStatusNotEqualTo((short) 1);
		example.setOrderByClause(" seq");
		roleList=cdRoleMapper.selectByExample(example);
		
		List<EasyuiTreeNode> tree = new ArrayList<EasyuiTreeNode>();
		for(Cdrole role:roleList)
		{
			EasyuiTreeNode node=new EasyuiTreeNode();
			node.setId(role.getId().toString());
			node.setText(role.getText());
			if(getSubCatalog(role.getId()).size()>0)
				node.setState("closed");
			tree.add(node);
		}
		return tree;
	}

	@Override
	public void delete(HttpRole httpRole) {
		Cdrole cdRole=new Cdrole();
		BeanUtils.copyProperties(httpRole,cdRole);
		cdRole.setDelStatus((short) 1);
		this.cdRoleMapper.updateByPrimaryKeySelective(cdRole);
		
		//ɾ��ý�ɫӵ�е���Դ��ϵ
		CdroleCdresourcesExample example2=new CdroleCdresourcesExample();
		com.mz3co.fleet.dataaccess.model.CdroleCdresourcesExample.Criteria cri2=example2.createCriteria();
		cri2.andRoleIdEqualTo(cdRole.getId());
		cri2.andT1DelStatusNotEqualTo((short) 1);
		
		List<CdroleCdresources> roleReses=cdroleCdresourcesMapper.getResourceByRole(example2);
		
		if (roleReses != null && roleReses.size() > 0) {
			for (CdroleCdresources roleRes : roleReses) {
				roleRes.setDelStatus((short) 1);
				cdroleCdresourcesMapper.updateByPrimaryKey(roleRes);
			}
		}
	}

	@Override
	public List<HttpRoleCombox> getRoleCombox() {
		CdroleExample example=new CdroleExample();
		Criteria criteria=example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1);
		List<Cdrole> roleList=cdRoleMapper.selectByExample(example);
		List<HttpRoleCombox> httpRoleComboxList=new ArrayList<HttpRoleCombox>();
		for(Cdrole role:roleList){
			HttpRoleCombox roleCombox=new HttpRoleCombox();
			roleCombox.setRoleId(role.getId());
			roleCombox.setRoleName(role.getText());
			httpRoleComboxList.add(roleCombox);
		}
		return httpRoleComboxList;
	}

}
