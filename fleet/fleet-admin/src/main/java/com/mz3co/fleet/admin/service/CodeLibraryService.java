package com.mz3co.fleet.admin.service;

import java.math.BigDecimal;
import java.util.List;

import com.mz3co.fleet.admin.httpModel.HttpCodeLibrary;
import com.mz3co.fleet.admin.httpModel.HttpCodeLibraryCombox;
import com.mz3co.fleet.admin.util.EasyuiTreeNode;
import com.mz3co.fleet.dataaccess.model.CodeLibrary;

public interface CodeLibraryService extends InitResourcesService{

	public List<HttpCodeLibrary> getTreegrid(String id);
    
	public List<EasyuiTreeNode> getTree(String id);
 	
	public CodeLibrary insert(HttpCodeLibrary code);
	
	public void update(HttpCodeLibrary code);
	
	public void delete(HttpCodeLibrary code);
	
	public List<CodeLibrary> getSubCatalog(BigDecimal codePid);
	
	public List<HttpCodeLibraryCombox> getCodeLibraryCombox(BigDecimal codePid);

}
