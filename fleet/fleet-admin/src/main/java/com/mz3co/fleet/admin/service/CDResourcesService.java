package com.mz3co.fleet.admin.service;

import java.math.BigDecimal;
import java.util.List;


import com.mz3co.fleet.admin.httpModel.HttpResource;
import com.mz3co.fleet.admin.util.EasyuiTreeNode;
import com.mz3co.fleet.dataaccess.model.Cdresources;


public interface CDResourcesService {
	
	public List<HttpResource> getTreegrid(String id);
	
	public List<EasyuiTreeNode> getTree(String id);
	
	public Cdresources insert(HttpResource res);
	
	public void update(HttpResource res);
	
	public void delete(HttpResource res);
	
	public List<Cdresources> getSubCatalog(BigDecimal pid);

}
