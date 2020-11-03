package com.mz3co.fleet.admin.controller;

import java.util.Date;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
/*
 * 
 * [{title:"车号：浙A12456 运输途中",content:"位置：宁波市江南路1689号 司机电话：15212356986",point:"121.640645|29.897037",isOpen:0,icon:{w:32,h:32,l:0,t:0,x:6,lb:5}}
 ,{title:"车号：浙A78456 运输途中",content:"位置：奉化市溪口镇 司机电话：18785693562",point:"121.288975|29.695611",isOpen:0,icon:{w:32,h:32,l:0,t:0,x:6,lb:5}}
 ,{title:"车号：浙B12453 正在装货",content:"位置：北仑区进港路 司机电话：15012458978",point:"121.860022|29.9237",isOpen:0,icon:{w:32,h:32,l:0,t:0,x:6,lb:5}}
 ,{title:"车号：浙745895 已卸货",content:"位置：杭州市余杭站 司机电话：15845698524",point:"120.302474|30.386519",isOpen:0,icon:{w:32,h:32,l:0,t:0,x:6,lb:5}}
 ,{title:"车号：浙A4586F 已卸货",content:"位置：杭州市杭州北站 司机电话：15212356985",point:"120.119262|30.323202",isOpen:0,icon:{w:32,h:32,l:0,t:0,x:6,lb:5}}
 ,{title:"车号：浙A48569 运输途中",content:"位置：杭州市浙江大学玉泉校区 司机电话：18785699563",point:"120.129649|30.270067",isOpen:0,icon:{w:32,h:32,l:0,t:0,x:6,lb:5}}
 ,{title:"车号：浙A48569 运输途中",content:"位置：宁波市政府 司机电话：15985662569",point:"121.551924|29.885014",isOpen:0,icon:{w:32,h:32,l:0,t:0,x:6,lb:5}}
 ,{title:"车号：浙B41256 返回途中",content:"位置：上海市上海博物馆 司机电话：18798012587",point:"121.482|31.2343",isOpen:0,icon:{w:32,h:32,l:0,t:0,x:6,lb:5}}
 ]
 */




import com.mz3co.fleet.admin.service.VehicleGpsService;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.dataaccess.model.Vehicle;

@Controller
@RequestMapping(value = "/vehiclegps")
public class VehicleGpsController {
	@Autowired
	VehicleGpsService vehicleGpsService;

	@RequestMapping(value = "/list.do")
	public @ResponseBody JSONArray list(String businessType,String vehicleNo,String status) {
		List<Vehicle> list=vehicleGpsService.list(businessType, vehicleNo, status);
		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		// 此处有修改
		config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd HH:mm:ss"));
//		config.registerJsonValueProcessor(Object.class, new DateJsonValueProcessor("MM-dd"));
		return JSONArray.fromObject(list,config);
	}
	/*
	 * public @ResponseBody JSONArray list(HttpServletRequest req, String
	 * timeStart, String timeEnd) { List<VehicleGps> list =
	 * vehicleGpsService.list(timeStart, timeEnd); List<HttpVehicleGps> httplist
	 * = new ArrayList<HttpVehicleGps>(); if (list != null) { for (VehicleGps
	 * vehicleGps : list) { httplist.add(new HttpVehicleGps(vehicleGps)); }
	 * //httplist.add(new HttpVehicleGps(list.get(0))); } return
	 * JSONArray.fromObject(httplist); }
	 */
	@RequestMapping(value = "/list1.do")
	public @ResponseBody JSONArray list() {
		List<Map> list=vehicleGpsService.mapProvinceAndCity();
		return JSONArray.fromObject(list);
	}
}
