package com.mz3co.fleet.admin.controller;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.fleet.admin.service.ExcelTemplateService;
import com.mz3co.fleet.dataaccess.model.ExcelTemplate;



@Controller
@RequestMapping(value = "/excelTemplate")
public class ExcelTemplateController {
	@Autowired
	private ExcelTemplateService excelTemplateService;
	
	@RequestMapping(value = "/list.do")
	public @ResponseBody
	Object list(HttpServletRequest req, ExcelTemplate excelTemplate) {

		Integer pageSize;
		Integer pageNow;
		if (req.getParameter("rows") == null
				|| req.getParameter("page") == null) {
			pageSize = null;
			pageNow = null;
		} else {
		 pageSize=Integer.parseInt(req.getParameter("rows"));
		 pageNow=Integer.parseInt(req.getParameter("page"));
		}
		Map<String, Object> map =excelTemplateService.getExcelTemplateByPage(excelTemplate, pageSize, pageNow);		
		return JSONObject.fromObject(map);
	}

	@RequestMapping(value = "/delete.do")
	public @ResponseBody
	String delete(HttpServletRequest req) {
		String idStr = req.getParameter("ids");
		String ids[] = idStr.split(",");

		return this.delete(ids) == true ? "success" : "error";
	 }

	private boolean delete(String[] ids) {
		// TODO Auto-generated method stub
		for (String id : ids) {
			ExcelTemplate excelTemplate=excelTemplateService.getByPrimaryKey(Long.parseLong(id)); 
			excelTemplateService.delete(excelTemplate);
		}
		return true;
	}

}
