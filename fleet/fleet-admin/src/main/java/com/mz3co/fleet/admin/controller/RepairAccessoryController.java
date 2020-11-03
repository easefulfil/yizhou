package com.mz3co.fleet.admin.controller;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.util.JSONUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.fleet.admin.service.RepairAccessoryService;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.dataaccess.model.AccessoryOther;
import com.mz3co.fleet.dataaccess.model.RepairAccessory;

@Controller
@RequestMapping(value="/RepairAccessory")
public class RepairAccessoryController {
	@Autowired
	private RepairAccessoryService repairAccessoryService;
	@RequestMapping(value="/list.do")
	public @ResponseBody
	Object list(HttpServletRequest req,RepairAccessory repairAccessory){
		Integer pageSize;
		Integer pageNow;
		 String repId=req.getParameter("repId");
		 if (req.getParameter("rows") == null
					|| req.getParameter("page") == null) {
				pageSize = null;
				pageNow = null;
			} else {
				pageSize=Integer.parseInt(req.getParameter("rows"));
	 pageNow=Integer.parseInt(req.getParameter("page"));
			}
		repairAccessory.setRepId(new BigDecimal(repId));
		Map<String, Object> map =repairAccessoryService.getRepairAccessoryByPage(repairAccessory, pageSize, pageNow);
		return JSONObject.fromObject(map);
	}
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/save.do")
	public @ResponseBody
	String save(HttpServletRequest req) {
		String inserted = req.getParameter("inserted");
		String updated = req.getParameter("updated");

		JSONUtils.getMorpherRegistry().registerMorpher(
				new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));
		JSONArray jsonArray = null;

		if (updated != null)
			jsonArray = JSONArray.fromObject(updated);

		if (inserted != null)
			jsonArray = JSONArray.fromObject(inserted);

		if (jsonArray == null || jsonArray.size() == 0)
			return "";
	List<RepairAccessory>	repairAccessoryList=(List<RepairAccessory>) JSONArray.toCollection(jsonArray, RepairAccessory.class);

	if(this.saveRepairAccessoryList(repairAccessoryList)==true) 
		return "success" ;
	else
		return "error";
	}
	private boolean saveRepairAccessoryList(
			List<RepairAccessory> repairAccessoryList) {
		boolean flag = false;
		for(RepairAccessory repairAccessory:repairAccessoryList) {
			if(repairAccessory.getId()==null){
			
				
				flag = repairAccessoryService.insert(repairAccessory);
			}
			else
				flag = repairAccessoryService.update(repairAccessory);
		}
		return flag;
	}
	
	@RequestMapping(value="/delete.do")
	public @ResponseBody
	String delete(HttpServletRequest req) {
		String idStr = req.getParameter("ids");
		String ids[] = idStr.split(",");

		return this.delete(ids) == true ? "success" : "error";
	 }
	private boolean delete(String[] ids) {
		for (String id : ids) {
			RepairAccessory repacc=	repairAccessoryService.getByPrimaryKey(new BigDecimal(id));
			repairAccessoryService.delete(repacc);
		}
		return true;
	}
}
