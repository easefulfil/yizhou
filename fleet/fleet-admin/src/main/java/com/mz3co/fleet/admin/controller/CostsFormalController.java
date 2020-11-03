package com.mz3co.fleet.admin.controller;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;
import net.sf.json.util.JSONUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.fleet.admin.service.CostsFormalService;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.dataaccess.model.CostsFormal;

@Controller
@RequestMapping(value="/costsFormal")
public class CostsFormalController {

	@Autowired
	private CostsFormalService costsFormalService;
	
//	@Autowired
//	private CodeLibraryService codeLibraryService;
	
	@RequestMapping(value = "/list.do")
	
	public @ResponseBody Object list(HttpServletRequest req){ 
		String bIdStr=(String)req.getSession().getAttribute("formal-businessId");
		BigDecimal businessId=new BigDecimal(bIdStr);
		List<CostsFormal> list=costsFormalService.getCostsByBusinessId(businessId);
		JsonConfig config = new JsonConfig();  
	    config.setIgnoreDefaultExcludes(false);  
	    config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));
		return JSONArray.fromObject(list, config);
	}
	
	
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/save.do")
	public @ResponseBody String save(HttpServletRequest req){ 
		String updated = req.getParameter("updated");
		String inserted = req.getParameter("inserted");

		JSONUtils.getMorpherRegistry().registerMorpher(  
	               new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));
		if(updated != null){
		 //��json�ַ�ת���ɶ���
		 JSONArray jsonArray=JSONArray.fromObject(updated);
		 List<CostsFormal> listUpdated = (List<CostsFormal>)JSONArray.toCollection(jsonArray, CostsFormal.class);
		 for(CostsFormal costs: listUpdated){
			 costsFormalService.update(costs);
		 }
		}
		
		if(inserted != null){
			 //��json�ַ�ת���ɶ���
			 JSONArray jsonArray=JSONArray.fromObject(inserted);
			 List<CostsFormal> listInserted = (List<CostsFormal>)JSONArray.toCollection(jsonArray, CostsFormal.class);
			 for(CostsFormal costs: listInserted){
				 costsFormalService.insert(costs);
			 }
			}
		return "success";
	}
	
	@RequestMapping(value = "/delete.do")
	public @ResponseBody String delete(HttpServletRequest req){ 
		String idStr=req.getParameter("ids");
		String ids[]=idStr.split(",");
		for(String id: ids){
			CostsFormal costsFormal=costsFormalService.getByPrimaryKey(new BigDecimal(id));
			costsFormalService.delete(costsFormal);
		}
		return "success";
	}
//	@RequestMapping(value = "/getCostName.do")
//	public @ResponseBody Object getCostName(){ 
//		List<HttpCodeLibraryCombox> list=codeLibraryService.getCodeLibraryCombox(CodeLibraryConst_del.COST_NAME);
//		return JSONArray.fromObject(list);
//	}
}
