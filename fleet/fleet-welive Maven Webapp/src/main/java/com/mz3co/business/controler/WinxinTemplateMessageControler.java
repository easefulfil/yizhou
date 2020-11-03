package com.mz3co.business.controler;


/**
 * 微信模板消息控制器
 */

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONObject;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.business.service.WinxinTemplateMessageService;

@Controller
@RequestMapping(value = "/weixinTemplateMessage")
//@Path("/weixinTemplateMessage")
public class WinxinTemplateMessageControler {

	@Autowired
	private WinxinTemplateMessageService winxinTemplateMessageService;

	
	/**
	 * 返回结果
	 * 由  {"errcode":0,"errmsg":"ok","msgid":200228332,"phone":13157426151} json组成的JSONArray
	 * "errcode":0  success    "errcode":1 error
	 */
	/**
	 * 司机任务
	 * @param req
	 * @return
	 */
	@RequestMapping(value = "/sendTaskToDriver.do")
	
	// 以下输出格式限制这句话不能少，否则前端无法解析
	//	@Produces(MediaType.APPLICATION_JSON)
	//	public Response sendTaskToDriver(HttpServletRequest req) {
	public @ResponseBody Object sendTaskToDriver(HttpServletRequest req) {
//		request.setCharacterEncoding("UTF-8"); 
		String callback = req.getParameter("callback");
		String 	content = req.getParameter("content");
		//判断是否跨域请求
//		if(req.getRemoteAddr().equals(req.getLocalAddr()) && req.getLocalPort() == req.getRemotePort())
//			
//			content = req.getParameter("content");//transferChinese 
//		else
//		 	content = transferChinese(req.getParameter("content"));
		
		String employeeName = req.getParameter("employeeName") == null?"":req.getParameter("employeeName");
//		String content = "手机号码:18657499022;businessId:201411110009;车队:外部车队;司机姓名:张三;箱单号：xd1111;提箱地点:北仑;装箱时间:2014-10-31 10:12:00;\r\n" +
//		 "手机号码:18657499022;businessId:201411110011;车队:外部车队;司机姓名:李四;箱单号：xd2222;提箱地点:北仑;装箱时间:2014-10-31 10:14:00;\r\n";
//		 "手机号码:13157426151;车队:外部车队;司机姓名:张三;箱单号：xd1111;提箱地点:北仑;装箱时间:2014-10-31 10:12:00;\r\n";

		if(StringUtils.isEmpty(content))
			return JSONObject.fromObject("{\"result\":\"发送内容为空\"}");
			
		Map<String,String> map = new HashMap();
		map.put("result","aaabbbc");
		
		//return 
		//return "wxSendCallback('aa');";

		return winxinTemplateMessageService.sendTaskToDriver(content, employeeName);
		//跨越返回
//		return new JSONPObject(callback,winxinTemplateMessageService.sendTaskToDriver(content,employeeName));
	}

@RequestMapping(value = "/sendVehicleYearlyInspection.do")

// 以下输出格式限制这句话不能少，否则前端无法解析
//	@Produces(MediaType.APPLICATION_JSON)
//	public Response sendTaskToDriver(HttpServletRequest req) {
public @ResponseBody Object sendVehicleYearlyInspection(HttpServletRequest req) {

	String callback = req.getParameter("callback");
	String content = req.getParameter("content");
	//判断是否跨域请求
//	if(req.getRemoteAddr().equals(req.getLocalAddr()) && req.getLocalPort() == req.getRemotePort())
//		
//		content = transferChinese(req.getParameter("content"));//transferChinese
//	else
//	 	content = transferChinese(req.getParameter("content"));
	
//	String employeeName = req.getParameter("employeeName") == null?"":req.getParameter("employeeName");
//	content = "车主联系电话:18395877691;司机姓名:田文清;司机联系电话:18798007074;车牌号:浙B99666;年检时间:2014-12-20;\r\n"+
//	"车主联系电话:15058180969;司机姓名:田文清;司机联系电话:15058180969;车牌号:浙B12312;年检时间:2014-12-22;";
	if(StringUtils.isEmpty(content))
		return JSONObject.fromObject("{\"result\":\"发送内容为空\"}");
		
//	Map<String,String> map = new HashMap();
//	map.put("result","aaabbbc");
	
	//return 
	//return "wxSendCallback('aa');";

	return winxinTemplateMessageService.sendVehicleYearlyInspection(content);
	//跨越返回
//	return new JSONPObject(callback,winxinTemplateMessageService.sendVehicleYearlyInspection(content));

}
/**
 * 司机驾驶证年检	
 * @param req
 * @return
 */
@RequestMapping(value = "/sendLicenseInspection.do")
	
	// 以下输出格式限制这句话不能少，否则前端无法解析
	//	@Produces(MediaType.APPLICATION_JSON)
	//	public Response sendTaskToDriver(HttpServletRequest req) {
	public @ResponseBody Object sendLicenseInspection(HttpServletRequest req) {
	
		String callback = req.getParameter("callback");
		String content = req.getParameter("content");
		//判断是否跨域请求
//		if(req.getRemoteAddr().equals(req.getLocalAddr()) && req.getLocalPort() == req.getRemotePort())
//			
//			content = transferChinese(req.getParameter("content"));//transferChinese
//		else
//		 	content = transferChinese(req.getParameter("content"));
		
//		String employeeName = req.getParameter("employeeName") == null?"":req.getParameter("employeeName");
//		content = "车主联系电话:18395877691;司机姓名:田文清;司机联系电话:18798007074;车牌号:浙B99666;年检时间:2014-12-20;\r\n"+
//		"车主联系电话:15058180969;司机姓名:田文清;司机联系电话:15058180969;车牌号:浙B12312;年检时间:2014-12-22;";
		if(StringUtils.isEmpty(content))
			return JSONObject.fromObject("{\"result\":\"发送内容为空\"}");
			
		Map<String,String> map = new HashMap();
		map.put("result","aaabbbc");
		
		//return 
		//return "wxSendCallback('aa');";
		
		return winxinTemplateMessageService.sendLicenseInspection(content);
		//跨越返回
//		return new JSONPObject(callback,winxinTemplateMessageService.sendLicenseInspection(content));
	}
/**
 * 司机从业资格证年检	
 * @param req
 * @return
 */
@RequestMapping(value = "/sendQualificationInspection.do")
	
	// 以下输出格式限制这句话不能少，否则前端无法解析
	//	@Produces(MediaType.APPLICATION_JSON)
	//	public Response sendTaskToDriver(HttpServletRequest req) {
	public @ResponseBody Object sendQualificationInspection(HttpServletRequest req) {
	
		String callback = req.getParameter("callback");
		String content = req.getParameter("content");
		//判断是否跨域请求
//		if(req.getRemoteAddr().equals(req.getLocalAddr()) && req.getLocalPort() == req.getRemotePort())
//			
//			content = transferChinese(req.getParameter("content"));//transferChinese
//		else
//		 	content = transferChinese(req.getParameter("content"));
		
		if(StringUtils.isEmpty(content))
			return JSONObject.fromObject("{\"result\":\"发送内容为空\"}");
			
		Map<String,String> map = new HashMap();
		map.put("result","aaabbbc");
		
		//return 
		//return "wxSendCallback('aa');";
		
		return winxinTemplateMessageService.sendQualificationInspection(content);
		//跨越返回
//		return new JSONPObject(callback,winxinTemplateMessageService.sendQualificationInspection(content));
	}
	/* public String transferChinese(String strText){
	        try{
	            strText = new String (strText.getBytes("ISO-8859-1"),"UTF-8");
	        }
	        catch(Exception e){
	            e.printStackTrace();
	        }
	        return strText;
	    }*/

}
