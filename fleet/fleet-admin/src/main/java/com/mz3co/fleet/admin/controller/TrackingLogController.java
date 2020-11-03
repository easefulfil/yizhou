package com.mz3co.fleet.admin.controller;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JsonConfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.fleet.admin.httpModel.HttpRole;
import com.mz3co.fleet.admin.service.CDRoleService;
import com.mz3co.fleet.admin.service.TrackingLogService;

import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.dataaccess.model.ContainerFormal;
import com.mz3co.fleet.dataaccess.model.Tracking;
import com.mz3co.fleet.dataaccess.model.TrackingLog;

@Controller
@RequestMapping(value = "/test")

public class TrackingLogController {
	
	@Autowired
	private TrackingLogService trackingLogService;
	
	/*@RequestMapping(value = "/insertTracking.do")
	@ResponseBody
	public void getTreegrid(String id) {
		trackingService.insert_trackingInfo(12,"DFDF33", 344, 2341, 3434, "EFGFG");
	}
	
	@RequestMapping(value = "/getTracking.do")
	public @ResponseBody String delete(HttpServletRequest req){ 
		return JSONArray.fromObject(trackingService.getTracking(12)).toString();
	}*/

@RequestMapping(value = "/list.do")
	
	public @ResponseBody Object list(HttpServletRequest req){
//	Integer pageSize=Integer.parseInt(req.getParameter("rows"));
//	Integer pageNow=Integer.parseInt(req.getParameter("page"));
	String bIdStr=(String)req.getParameter("businessId");
	String type=(String)req.getParameter("type");
	BigDecimal businessId=new BigDecimal(bIdStr);
	List<TrackingLog> list=trackingLogService.getTracking(businessId,type);
	/*Map<String, Object> map = trackingService.getTrackingByPage(tracking,
			pageSize, pageNow);*/
	//return JSONObject.fromObject(list);
	/*JsonConfig config = new JsonConfig();  
    config.setIgnoreDefaultExcludes(false); 	 
    config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));*/
	return JSONArray.fromObject(list);

             }
}
