package com.mz3co.fleet.admin.controller;


import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONObject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.fleet.admin.service.SetService;


@Controller
@RequestMapping(value = "/SystemSet")
public class SystemSettingController {
	
		@Autowired
		private SetService setService;
		
		@RequestMapping(value = "/get.do")
		public @ResponseBody JSONObject getSystemConfig(HttpServletRequest req){
			
		String fileName =  req.getRealPath("/")+"/WEB-INF/classes/SystemSetting.properties";
		System.out.println(req.getContextPath());
		JSONObject j = new JSONObject();
		
		j = setService.getSystemConfig(fileName);
		
		return j;
		
		}
		
		@RequestMapping(value = "/set.do")
		public @ResponseBody String setSystemConfig(HttpServletRequest req){
		

//		InputStream in = servletContext.getResourceAsStream("/WEB-INF/classes/SystemSetting.properties"); 
		
		String fileName =  req.getRealPath("/")+"/WEB-INF/classes/SystemSetting.properties";
		
//		req.getContextPath();		
//		Object[] b=Setting.keySet().toArray();
//		for(int i=0;i<b.length;i++)
//		{
//		   System.out.println(b[i]);
//		   System.out.println(Setting.get(b[i]));
//		}
		
//		JSONObject j = new JSONObject();
		
		return setService.setSystemConfig(this.paramsToMap(req),fileName) == true ? "success":"error";
	
	}
	
		private Map paramsToMap(HttpServletRequest req){
			
			Map<String,String> setting=new HashMap<String,String>();
			setting.put("sys_ChineseName", req.getParameter("sys_ChineseName"));
			setting.put("sys_EnglishName", req.getParameter("sys_EnglishName"));
			setting.put("companyCode", req.getParameter("companyCode"));
			setting.put("sentCode_EDI", req.getParameter("sentCode_EDI"));
			setting.put("portCode", req.getParameter("portCode"));
			setting.put("billSentLocation", req.getParameter("billSentLocation"));
			setting.put("dollarAccount_Bank", req.getParameter("dollarAccount_Bank"));
			setting.put("dollarAccount", req.getParameter("dollarAccount"));
			setting.put("chineseAccount_Bank", req.getParameter("chineseAccount_Bank"));
			setting.put("chineseAccount", req.getParameter("chineseAccount"));
			setting.put("serviceNumberCompileScheme", req.getParameter("serviceNumberCompileScheme"));
			setting.put("serviceNumberPrefix", req.getParameter("serviceNumberPrefix"));
			setting.put("stampTax", req.getParameter("stampTax"));
			setting.put("exchangeRate", req.getParameter("exchangeRate"));
			setting.put("businessLicenseNumber", req.getParameter("businessLicenseNumber"));
			setting.put("taxRegistrationNumber", req.getParameter("taxRegistrationNumber"));
			
			setting.put("vehicleSeasonPlan", req.getParameter("vehicleSeasonPlan"));
			setting.put("vehicleYearPlan", req.getParameter("vehicleYearPlan"));
			setting.put("oilRemind", req.getParameter("oilRemind"));
			setting.put("hubRemind", req.getParameter("hubRemind"));
			setting.put("compulsoryInsuranceTime", req.getParameter("compulsoryInsuranceTime"));
			setting.put("businessInsuranceTime", req.getParameter("businessInsuranceTime"));
			setting.put("carrierInsuranceTime", req.getParameter("carrierInsuranceTime"));
			setting.put("driverQualificationExam", req.getParameter("driverQualificationExam"));
			setting.put("driverLicenseExam", req.getParameter("driverLicenseExam"));
			return setting;	
		}
}
