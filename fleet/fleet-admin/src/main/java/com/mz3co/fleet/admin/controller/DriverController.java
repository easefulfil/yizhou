package com.mz3co.fleet.admin.controller;

import java.text.SimpleDateFormat;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.fleet.admin.httpModel.HttpDriverCombox;
import com.mz3co.fleet.admin.httpModel.HttpDriverSearchForm;
import com.mz3co.fleet.admin.httpModel.HttpVehicleSearchForm;
import com.mz3co.fleet.admin.service.DriverService;
import com.mz3co.fleet.admin.service.SetService;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.admin.util.MyUtil;
import com.mz3co.fleet.dataaccess.model.Driver;

@Controller
@RequestMapping(value = "/driver")
public class DriverController {
	@Autowired
	private DriverService driverService;
	
	@Autowired
	private SetService setService;
//	@Autowired
//	private CodeLibraryService codeLibraryService;
	
	@RequestMapping(value = "/list.do")
	
	/*public @ResponseBody Object list(HttpServletRequest req,Driver driver){ 
		
		Integer pageSize=Integer.parseInt(req.getParameter("rows"));
		Integer pageNow=Integer.parseInt(req.getParameter("page"));
		Map<String,Object> map=driverService.getDriverByPage(driver, pageSize, pageNow);
		return JSONObject.fromObject(map);
	}*/
	public @ResponseBody
	JSONObject list(HttpServletRequest req,
			HttpDriverSearchForm driverSearchForm) {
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
		String queryOption = (String) req.getParameter("queryOption");
		driverSearchForm.setQueryOption(queryOption);
		Map<String, Object> map = driverService.getDriverByPage(
				driverSearchForm, pageSize, pageNow);
		return JSONObject.fromObject(map);

	}
	
	
@RequestMapping(value = "/listremain.do")
	
	/*public @ResponseBody Object list(HttpServletRequest req,Driver driver){ 
		
		Integer pageSize=Integer.parseInt(req.getParameter("rows"));
		Integer pageNow=Integer.parseInt(req.getParameter("page"));
		Map<String,Object> map=driverService.getDriverByPage(driver, pageSize, pageNow);
		return JSONObject.fromObject(map);
	}*/
	public @ResponseBody
	JSONObject listremain(HttpServletRequest req,
			HttpDriverSearchForm driverSearchForm) {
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
		
		String fileName =  req.getRealPath("/")+"/WEB-INF/classes/SystemSetting.properties";
		JSONObject j = new JSONObject();
		j = setService.getSystemConfig(fileName);
		String timeStart=new SimpleDateFormat("yyyy-MM-dd").format(new Date());
		driverSearchForm.setTimeStart(timeStart);
		if(req.getParameter("queryOption").equals("qualificationExaminationDate"))
				driverSearchForm.setTimeEnd(DateHandler.addDay(timeStart, j.getInt("driverQualificationExam")));
		if(req.getParameter("queryOption").equals("licenseExaminationDate"))
			driverSearchForm.setTimeEnd(DateHandler.addDay(timeStart, j.getInt("driverLicenseExam")));
		
	//	String queryOption = (String) req.getParameter("queryOption");
	//	driverSearchForm.setQueryOption(queryOption);
		Map<String, Object> map = driverService.getDriverByPage(
				driverSearchForm, pageSize, pageNow);
		return JSONObject.fromObject(map);

	}
	
	
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/save.do")
	public @ResponseBody String save(HttpServletRequest req){ 
		//String deleted = req.getParameter("deleted");
		String inserted = req.getParameter("inserted");
		String updated = req.getParameter("updated");

		JSONUtils.getMorpherRegistry().registerMorpher(  
	               new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));
		if(inserted != null){
		 //��json�ַ�ת���ɶ���
		 JSONArray jsonArray=JSONArray.fromObject(inserted);
		 List<Driver> listInserted = (List<Driver>)JSONArray.toCollection(jsonArray, Driver.class);
		 for(Driver driver: listInserted){
			 driver.setEditTime(new Date());
			 driverService.insert(driver);
		 }
		}

		if(updated != null){
		 //��json�ַ�ת���ɶ���
		 JSONArray jsonArray=JSONArray.fromObject(updated);
		 List<Driver> listUpdated = (List<Driver>)JSONArray.toCollection(jsonArray, Driver.class);
		 for(Driver driver: listUpdated){
			 driver.setEditTime(new Date());
			 driverService.update(driver);
		 }
		}
		return "success";
	}
	
	@RequestMapping(value = "/delete.do")
	
	public @ResponseBody String delete(HttpServletRequest req){ 
		String ids=req.getParameter("ids");
		String eIds[]=ids.split(",");
		for(String id: eIds){
			Long eId=Long.parseLong(id);
			Driver driver=driverService.getByPrimaryKey(eId);
			driverService.delete(driver);
		}
		return "success";
}
//	@RequestMapping(value = "/getLicense.do")
//	public @ResponseBody Object getCodeLibraryCombox(HttpServletRequest req){
//		List<HttpCodeLibraryCombox> list=codeLibraryService.getCodeLibraryCombox(CodeLibraryConst_del.LICENSE_TYPE);
//		return JSONArray.fromObject(list);
//	}
	
	@RequestMapping(value = "/getDriverCombox.do")
	public @ResponseBody
	Object getDriverCombox(@RequestParam(value = "type", required = false) String type) {
		//type = MyUtil.toUTF8(type);
		List<HttpDriverCombox> list = driverService.getDriverCombox(type);
		return JSONArray.fromObject(list);
	}
}