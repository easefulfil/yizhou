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

import com.mz3co.fleet.admin.httpModel.HttpContactCombox;
import com.mz3co.fleet.admin.httpModel.HttpContactSearchForm;
import com.mz3co.fleet.admin.service.ContactService;
import com.mz3co.fleet.admin.service.SetService;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.dataaccess.model.Contact;
@Controller
@RequestMapping(value="/contact")
public class ContactController 
{
	@Autowired
	private ContactService contactService;
	@Autowired
	private SetService setService;
    @RequestMapping(value = "/list.do")
	public @ResponseBody
	JSONObject list(HttpServletRequest req,
			HttpContactSearchForm contactSearchForm) {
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
		contactSearchForm.setQueryOption(queryOption);
		Map<String, Object> map = contactService.getContactByPage(
				contactSearchForm, pageSize, pageNow);
		return JSONObject.fromObject(map);

	}	
    @SuppressWarnings("deprecation")
    @RequestMapping(value = "/listremain.do")
	public @ResponseBody
	JSONObject listremain(HttpServletRequest req,
			HttpContactSearchForm contactSearchForm) {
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
		contactSearchForm.setTimeStart(timeStart);
		if(req.getParameter("queryOption").equals("qualificationExaminationDate"))
				contactSearchForm.setTimeEnd(DateHandler.addDay(timeStart, j.getInt("driverQualificationExam")));
		if(req.getParameter("queryOption").equals("licenseExaminationDate"))
			contactSearchForm.setTimeEnd(DateHandler.addDay(timeStart, j.getInt("driverLicenseExam")));
		Map<String, Object> map = contactService.getContactByPage(
				contactSearchForm, pageSize, pageNow);
		return JSONObject.fromObject(map);

	}
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/save.do")
	public @ResponseBody String save(HttpServletRequest req){ 
		String inserted = req.getParameter("inserted");
		String updated = req.getParameter("updated");
		JSONUtils.getMorpherRegistry().registerMorpher(  
	               new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));
		if(inserted != null)
		{
		 JSONArray jsonArray=JSONArray.fromObject(inserted);
		 List<Contact> listInserted = (List<Contact>)JSONArray.toCollection(jsonArray, Contact.class);
		 for(Contact contact: listInserted)
		 {
			 contact.setEditTime(new Date());
			 Contact con = contactService.insert(contact);
			 if(con == null) return "fail";
		 }
		}

		if(updated != null)
		{
		
		 JSONArray jsonArray=JSONArray.fromObject(updated);
		 //jsonArray转化成List
		 List<Contact> listUpdated = (List<Contact>)JSONArray.toCollection(jsonArray, Contact.class);
		 for(Contact contact: listUpdated)
		 {
			 contact.setEditTime(new Date());
			 Contact con = contactService.update(contact);
			 if(con == null) return "fail";
		 }
		}
		return "success";
	}
	
	@RequestMapping(value = "/delete.do")
	public @ResponseBody String delete(HttpServletRequest req){ 
		String ids=req.getParameter("ids");
		String Ids[]=ids.split(",");
		for(String id: Ids){
			Long Id=Long.parseLong(id);
			Contact contact=contactService.getByPrimaryKey(Id);
			contactService.delete(contact);
		}
		return "success";
}
	@RequestMapping(value = "/getContactCombox.do")
	public @ResponseBody
	Object getContactCombox(@RequestParam(value = "type", required = false) String type, @RequestParam(value = "businessType", required = false) String businessType) {
		//type = MyUtil.toUTF8(type);
		List<HttpContactCombox> list = contactService.getContactCombox(type, businessType);
		return JSONArray.fromObject(list);
	}
	
}
