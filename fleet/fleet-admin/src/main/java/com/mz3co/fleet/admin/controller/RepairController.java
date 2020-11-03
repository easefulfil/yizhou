package com.mz3co.fleet.admin.controller;

import java.io.IOException;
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
import com.mz3co.fleet.admin.service.RepairService;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.admin.util.EasyuiTreeNode;
import com.mz3co.fleet.dataaccess.model.Repair;
import com.mz3co.fleet.dataaccess.model.RepairAccessory;

@Controller
@RequestMapping(value = "/repair")

public class RepairController {
	@Autowired
	private RepairService repairService;
	@Autowired
	private RepairAccessoryService repairAccessoryService;
	
	@RequestMapping(value = "/list.do")
	public @ResponseBody
	Object list(HttpServletRequest req, Repair repair) {
		String vehicleNos = (String) req.getParameter("vehicleNos");

		if (vehicleNos == null || vehicleNos == "undefined"
				|| "".equals(vehicleNos))
			return null;

		/*try {
			vehicleNos = new String(vehicleNos.getBytes("ISO-8859-1"), "UTF-8");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/
		Integer pageSize;
		Integer pageNow;
		if (req.getParameter("rows") == null
				|| req.getParameter("page") == null) {
			pageSize = null;
			pageNow = null;
		} else {
			pageSize = Integer.parseInt(req.getParameter("rows"));
			pageNow = Integer.parseInt(req.getParameter("page"));
		}
		
		 String productCode=req.getParameter("productCode")==""?"undefined":req.getParameter("productCode");
		 repair.setRemark(productCode);
		
		Map<String, Object> map = repairService.getRepairByPage(repair,
				pageSize, pageNow, vehicleNos);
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
		List<Repair> repairlist = (List<Repair>) JSONArray.toCollection(
				jsonArray, Repair.class);
		return this.saveRepairList(repairlist) == true ? "success" : "error";
	}

	private boolean saveRepairList(List<Repair> repairlist) {
		boolean flag = false;
		for (Repair repair : repairlist) {
			if (repair.getId() == null)
				flag = repairService.insert(repair);
			else
				flag = repairService.update(repair);
		}
		return flag;
	}

	@RequestMapping(value = "/delete.do")
	public @ResponseBody
	String delete(HttpServletRequest req) {
		String idStr = req.getParameter("ids");
		String ids[] = idStr.split(",");

		return this.delete(ids) == true ? "success" : "error";
	}

	private boolean delete(String[] ids) {
		for (String id : ids) {
			Repair rep = repairService.getByPrimaryKey(new BigDecimal(id));
			//级联删除对应的维修配件明细
			List<RepairAccessory> list=repairAccessoryService.getByRepId(new BigDecimal(id));
			for(RepairAccessory repairAccessory : list){
				repairAccessoryService.delete(repairAccessory);
			}
			repairService.delete(rep);
		}
		return true;
	}
}
