package com.mz3co.fleet.admin.controller;

import java.math.BigDecimal;
import java.util.List;

import net.sf.json.JSONArray;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.fleet.admin.httpModel.HttpCodeLibrary;
import com.mz3co.fleet.admin.httpModel.HttpCodeLibraryCombox;
import com.mz3co.fleet.admin.httpModel.HttpJson;
import com.mz3co.fleet.admin.service.CodeLibraryService;
import com.mz3co.fleet.admin.util.EasyuiTreeNode;
import com.mz3co.fleet.dataaccess.model.CodeLibrary;

@Controller
@RequestMapping(value="/codeLibrary")

public class CodeLibraryController {
	@Autowired
	private CodeLibraryService codeLibraryService;
	
	@RequestMapping(value = "/getTreegrid.do")
	public @ResponseBody List<HttpCodeLibrary> getTreegrid(String id){ 
		List<HttpCodeLibrary> list=codeLibraryService.getTreegrid(id);
		return list;//JSONObject.fromObject(map);
	}
	
	/**
	 * 获取资源管理树
	 * 
	 * @param codeId
	 * @return
	 */
	@RequestMapping(value = "/getTree.do")
	@ResponseBody
	public List<EasyuiTreeNode> tree(String id) {
		return codeLibraryService.getTree(id);
	}
	
	@RequestMapping(value = "/insert.do")
	public @ResponseBody HttpJson add(HttpCodeLibrary code){ 
		HttpJson j = new HttpJson();
		CodeLibrary codeLib=codeLibraryService.insert(code);
		j.setSuccess(true);
		j.setObj(codeLib.getCodeId());
		j.setMsg("添加成功!");
		return j;
	}
	
	@RequestMapping(value = "/save.do")
	public @ResponseBody HttpJson edit(HttpCodeLibrary code){ 
		HttpJson j = new HttpJson();
		codeLibraryService.update(code);
		j.setSuccess(true);
		j.setMsg("保存成功!");
		return j;
	}
	
	@RequestMapping(value = "/delete.do")
	public @ResponseBody HttpJson del(HttpCodeLibrary code){ 
		HttpJson j = new HttpJson();
		if(this.codeLibraryService.getSubCatalog(code.getCodeId()).size()==0)
		{
			codeLibraryService.delete(code);
			j.setSuccess(true);
			j.setMsg("删除成功!");
		}
		else
		{
			j.setSuccess(false);
			j.setMsg("该目录含有子目录，请先删除子目录!");
		}
		return j;
	}
	
	@RequestMapping(value = "/getCodeLibraryCombox.do")
	public @ResponseBody Object getCodeLibraryCombox(@RequestParam("pId") int pId){
		
		List<HttpCodeLibraryCombox> list=codeLibraryService.getCodeLibraryCombox(new BigDecimal(pId));
		
		return JSONArray.fromObject(list);
	}
}
