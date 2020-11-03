
package com.mz3co.business.controler;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import net.sf.json.JSONArray;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.business.service.WinxinAccountService;
import com.mz3co.service.MessageManager;
import com.mz3co.util.PasswordUtil;

/**
 * 处理来自微信移动web页面请求
 * @author chengxl@cst.zju.edu.cn
 * @Date: 2014年10月4日
 * 
 */

@Controller
@RequestMapping(value = "/driver")
public class DriverControler {
	
	@Autowired
	private WinxinAccountService winxinAccountService;
	
	@Autowired
	private MessageManager messageManager;

	/**
	 * 
	 */
	public DriverControler() {
		// TODO Auto-generated constructor stub
	}
	
	@RequestMapping(value = "/bandingWXOpenIdByPhone.do")
	public @ResponseBody Object bandingWXOpenIdByPhone(HttpServletRequest req){ 
		
		Map<String,String> requestMap = new HashMap<String,String>();
		requestMap.put("phoneNumber",req.getParameter("phoneNumber"));
		String password = req.getParameter("password");
		requestMap.put("openId",req.getParameter("openId"));
		String responseMSG = null;
		if(password != null && password.equals(req.getSession().getAttribute("identifyCode"))){
			responseMSG = winxinAccountService.bandingWXOpendIdByPhone(requestMap);
		}
		else responseMSG = "验证失败，请确认手机号和验证码!";
		return responseMSG;
	}

	@RequestMapping(value = "/sendIdentifyCode.do",method=RequestMethod.POST)
	@Produces(MediaType.APPLICATION_JSON)
	public Response sendIdentifyCode(HttpServletRequest req, String phoneNumber){ 
		System.out.println(phoneNumber);
		String identifyCode = PasswordUtil.generateIdentifyCode(6);
		req.getSession().setAttribute("identifyCode", identifyCode);
		
		JSONArray ja = new JSONArray();
		ja.add(messageManager.sendMessage(phoneNumber, identifyCode));
		
		return Response.status(Response.Status.OK).entity(ja).build();
	}
}
