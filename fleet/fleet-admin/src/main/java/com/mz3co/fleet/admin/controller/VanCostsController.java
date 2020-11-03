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

import com.mz3co.fleet.admin.service.VanCostsService;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.dataaccess.model.VanCosts;

@Controller
@RequestMapping(value="/vancosts")
public class VanCostsController {

	@Autowired
	private VanCostsService vanCostsService;
	

	
	@RequestMapping(value = "/list.do")
	
	public @ResponseBody Object list(HttpServletRequest req){ 
		String bIdStr=(String)req.getParameter("businessId");
		//String carryIdStr=(String)req.getParameter("carryId");	
		BigDecimal businessId=new BigDecimal(bIdStr);
		//BigDecimal carryId=new BigDecimal(carryIdStr);	
		List<VanCosts> list=vanCostsService.getCostsByBusinessId(businessId);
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

		 JSONArray jsonArray=JSONArray.fromObject(updated);
		 List<VanCosts> listUpdated = (List<VanCosts>)JSONArray.toCollection(jsonArray, VanCosts.class);
		 for(VanCosts vancosts: listUpdated){
			 vanCostsService.update(vancosts);
		 }
		}
		
		if(inserted != null){

			 JSONArray jsonArray=JSONArray.fromObject(inserted);
			 List<VanCosts> listInserted = (List<VanCosts>)JSONArray.toCollection(jsonArray, VanCosts.class);
			 for(VanCosts vancosts: listInserted){
				 vanCostsService.insert(vancosts);
			 }
			}
		return "success";
	}
	
	@RequestMapping(value = "/delete.do")
	public @ResponseBody String delete(HttpServletRequest req){ 
		String idStr=req.getParameter("ids");
		String ids[]=idStr.split(",");
		for(String id: ids){
			VanCosts vancosts=vanCostsService.getByPrimaryKey(new BigDecimal(id));
			vanCostsService.delete(vancosts);
		}
		return "success";
	}
}
