package com.mz3co.fleet.admin.controller;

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

import com.mz3co.fleet.admin.service.AccessoryOtherService;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.dataaccess.model.AccessoryOther;

@Controller
@RequestMapping(value = "/accessoryOther")
public class AccessoryOtherController {
	@Autowired
	private AccessoryOtherService accessoryOtherService;

	@RequestMapping(value = "/list.do")
	public @ResponseBody
	JSONObject list(HttpServletRequest req, AccessoryOther accessoryOther) {
		Integer pageSize;
		Integer pageNow;
		if (req.getParameter("rows") == null
				|| req.getParameter("page") == null) {
			pageSize = null;
			pageNow = null;
		} else if("NaN".equals(req.getParameter("rows"))){
			pageSize = 0;
			pageNow = 0;
		}
		else {
			pageSize = Integer.parseInt(req.getParameter("rows"));
			pageNow = Integer.parseInt(req.getParameter("page"));
		}
		Map<String, Object> map = accessoryOtherService
				.getAccessoryOtherByPage(accessoryOther, pageSize, pageNow);
		return JSONObject.fromObject(map);
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/save.do")
	public @ResponseBody
	String save(HttpServletRequest req) {
		String inserted = req.getParameter("inserted");
		JSONUtils.getMorpherRegistry().registerMorpher(
				new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));
		JSONArray jsonArray = null;
		if (inserted != null)
			jsonArray = JSONArray.fromObject(inserted);

		if (jsonArray == null || jsonArray.size() == 0)
			return "";
		List<AccessoryOther> AccOtherList = (List<AccessoryOther>) JSONArray
				.toCollection(jsonArray, AccessoryOther.class);
		if (this.saveAccOtherList(AccOtherList) == true)
			return "success";
		else
			return "error";
	}

	private boolean saveAccOtherList(List<AccessoryOther> accOtherList) {
		boolean flag = false;
		for (AccessoryOther accessoryOther : accOtherList) {
			if (accessoryOther.getId() == null)
				flag = accessoryOtherService.insert(accessoryOther);
		}
		return flag;
	}
}
