package com.mz3co.fleet.admin.controller;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONObject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.fleet.admin.service.SystemLogService;
import com.mz3co.fleet.dataaccess.model.Logs;

@Controller
@RequestMapping(value = "/systemLog")
public class SystemLogController {
	@Autowired
	private SystemLogService systemLogService;

	@RequestMapping(value = "/list.do")
	public @ResponseBody
	JSONObject list(HttpServletRequest req,
		Logs systemLog) {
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
		//String queryOption = (String) req.getParameter("queryOption")

		//vehicleSearchForm.setQueryOption(queryOption);
		Map<String, Object> map = systemLogService.getSystemLogByPage(
				systemLog, pageSize, pageNow);
		return JSONObject.fromObject(map);

	}
}