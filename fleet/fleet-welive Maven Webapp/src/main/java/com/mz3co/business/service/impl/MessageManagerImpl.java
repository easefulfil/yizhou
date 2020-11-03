package com.mz3co.business.service.impl;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

import net.sf.json.JSONObject;

import org.springframework.stereotype.Service;

import com.mz3co.business.util.HttpRequest;
import com.mz3co.service.MessageManager;
import com.mz3co.util.CommonUtil;

@Service
public class MessageManagerImpl implements MessageManager {

	/**
	 * 发送短信
	 */
	@Override
	public JSONObject sendMessage(String phone, String content) {

		// 用户名密码都为传信网的注册账号提供的账号密码
		String username = CommonUtil.SMS_USERNAME;
		String password = CommonUtil.SMS_PASSWORD;
		
		JSONObject jo = new JSONObject();	
		jo.put("phone", phone);
		try {
			content = URLEncoder.encode("您好!您本次操作的验证码为:"+content+"。", "utf8").toString();
			
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
			jo.put("result","编码转换异常");
		}

		String param="username="+username+"&"+"Password="+password+"&"+"Phones="+phone+"&"+"Content="+content;
		param=param.replaceAll("%0D%0A", "");//去掉回车
		param=param.replaceAll("%09", "");//去掉tab-%9
		System.out.println(param);
		
		String returnvalue ="";
	    try {
	    	returnvalue = HttpRequest.sendGet(CommonUtil.SMS_SENDURL, param);
			jo.put("result", this.setSendStatus(returnvalue));
		} catch (Exception e) {
			jo.put("result", "短信调用异常");
		}
		return jo;

	}
	
	
	private String setSendStatus(String returnvalue){
		switch(Integer.parseInt(returnvalue)){
        case   0: return "其他系统错误";
		case  -1: return "短信余额不足";
		case  -2: return "资金账户被锁定";
		case  -3: return "用户被锁定";
		case  -4: return "号码在黑名单内";
		case  -5: return "用户名或者密码不正确，请联系管理员";
		case  -6: return "号码不正确";
		case  -7: return "接口连接失败";
		case  -8: return "电话号码格式不正确";
		case  -9: return "通道编号错误";
		case  -12: return "短信内容超出长度限制";
		case  -18: return "短信内容没有签名，请联系管理员设置签名";
		case  -15: return "内容含非法关键字";
		case  -30: return "账户未认证，请联系管理员";
		case   1 : return "短信发送成功";
		default : return "短信发送失败";
		}	
	}

}
