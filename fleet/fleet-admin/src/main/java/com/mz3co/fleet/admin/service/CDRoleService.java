package com.mz3co.fleet.admin.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.httpModel.HttpRole;
import com.mz3co.fleet.admin.httpModel.HttpRoleCombox;
import com.mz3co.fleet.admin.util.EasyuiTreeNode;
import com.mz3co.fleet.dataaccess.model.Cdrole;

@Service
public interface CDRoleService {
	
	public List<HttpRole> getTreegrid(String pid);
	
	public List<EasyuiTreeNode> getTree(String id);
	
	public List<Cdrole> getSubCatalog(BigDecimal pid);
	
	public Cdrole insert(HttpRole httpRole);
	
	public HttpRole update(HttpRole httpRole);
	
	public void delete(HttpRole httpRole);
	
	public List<HttpRoleCombox>getRoleCombox();
}
