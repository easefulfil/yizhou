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

import com.mz3co.fleet.admin.service.VendorRepfactoryService;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.dataaccess.model.VendorRepfactory;

@Controller
@RequestMapping(value = "/vendorRepfactory")
public class VendorRepfactoryController {
	@Autowired
	private VendorRepfactoryService vendorRepfactoryService;

	@RequestMapping(value = "/list.do")
	public @ResponseBody
	Object list(HttpServletRequest req, VendorRepfactory vendorRepfactory) {
		Integer pageSize = Integer.parseInt(req.getParameter("rows"));
		Integer pageNow = Integer.parseInt(req.getParameter("page"));
		Map<String, Object> map = vendorRepfactoryService
				.getVendorRepfactoryByPage(vendorRepfactory, pageSize, pageNow);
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
		List<VendorRepfactory> vendorRepList = (List<VendorRepfactory>) JSONArray
				.toCollection(jsonArray, VendorRepfactory.class);
		return this.saveVendorRepList(vendorRepList) == true ? "success"
				: "error";
	}

	private boolean saveVendorRepList(List<VendorRepfactory> vendorRepList) {
		boolean flag = false;
		for (VendorRepfactory vendorRepfactory : vendorRepList) {
			if (vendorRepfactory.getId() == null)
				flag=vendorRepfactoryService.insert(vendorRepfactory);
			else
				flag=vendorRepfactoryService.update(vendorRepfactory);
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
			VendorRepfactory ven = vendorRepfactoryService
					.getByPrimaryKey(new BigDecimal(id));
			vendorRepfactoryService.delete(ven);
		}
		return true;
	}
}
