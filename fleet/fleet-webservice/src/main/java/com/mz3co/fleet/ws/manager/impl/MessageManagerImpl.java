package com.mz3co.fleet.ws.manager.impl;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JsonConfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.dataaccess.dao.SmsReceiveMapper;
import com.mz3co.fleet.dataaccess.model.SmsReceive;
import com.mz3co.fleet.dataaccess.model.SmsReceiveExample;
import com.mz3co.fleet.dataaccess.model.SmsReceiveExample.Criteria;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.page.Page;
import com.mz3co.fleet.util.TrackingLogCode;
/*import com.mz3co.fleet.ws.bean.HistoryMessageBean;*/
import com.mz3co.fleet.ws.bean.MessageSendBean;
import com.mz3co.fleet.ws.manager.MessageManager;
import com.mz3co.fleet.ws.manager.TrackingLogManager;
import com.mz3co.fleet.ws.util.CommonUtil;
import com.mz3co.fleet.ws.util.HttpContentToMessage;
import com.mz3co.fleet.ws.util.HttpRequest;

@Service
public class MessageManagerImpl implements MessageManager {

	@Autowired
	private SmsReceiveMapper smsReceiveMapper;
	
	@Autowired
	TrackingLogManager trackingLogManager;
	

	/**
	 * 发送短信
	 */
	@Override
	public JSONObject sendMessage(MessageSendBean message) {
		// TODO Auto-generated method stub

		// 用户名密码都为传信网的注册账号提供的账号密码
		String username = CommonUtil.SMS_USERNAME;
		String password = CommonUtil.SMS_PASSWORD;
		String phone = message.getPhone();
		String content = message.getContent();
		//String content = transferChinese(message.getContent());
		
		/*
		 * 处理发送内容 
		 */
		content = HttpContentToMessage.DeleteContentBusinessId(content);
		
		JSONObject jo = new JSONObject();	
		jo.put("phone", phone);
		try {
			
			content = URLEncoder.encode(content, "utf8").toString();
			
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			jo.put("result","编码转换异常");
		}

		String param="username="+username+"&"+"Password="+password+"&"+"Phones="+phone+"&"+"Content="+content;
		param=param.replaceAll("%0D%0A", "");//去掉回车
		param=param.replaceAll("%09", "");//去掉tab-%9
		System.out.println(param);
		
		TrackingLog trackingLog = new TrackingLog();
		/*trackingLog.setEmployeeName("zy");*/
		String empName = message.getEmployeeName();
		/*try {
			if (empName != null)
				empName = new String(empName.getBytes("ISO-8859-1"),
						"UTF-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/
		trackingLog.setEmployeeName(empName);	
		trackingLog.setType(TrackingLogCode.TYPE[0]);
		trackingLog.setOprate(TrackingLogCode.CONTAINER_OPRATE[9]);
		
		String returnvalue ="";
	    try {
	    	returnvalue = HttpRequest.sendGet(CommonUtil.SMS_SENDURL, param);
	
	    	String sendStatus = this.setSendStatus(returnvalue);
			trackingLog.setRemark(sendStatus);
			trackingLog.setStatus(TrackingLogCode.STATUS[0]);
			jo.put("result", this.setSendStatus(returnvalue));
		} catch (Exception e) {
			// TODO: handle exception
			jo.put("result", "短信调用异常");
			trackingLog.setRemark("短信调用异常");
			trackingLog.setType(TrackingLogCode.STATUS[1]);
		}
	    
	    //根据businessid 记录日志
		for(String businessId: HttpContentToMessage.getBusinessIds(message.getContent())){
			
			trackingLog.setBusinessId(new BigDecimal(businessId));

			trackingLogManager.insertTrackLog(trackingLog);
		}

		return jo;

	}
	public JSONObject sendMessageCommon(MessageSendBean message) {
		// TODO Auto-generated method stub

		// 用户名密码都为传信网的注册账号提供的账号密码
		String username = CommonUtil.SMS_USERNAME;
		String password = CommonUtil.SMS_PASSWORD;
		String phone = message.getPhone();
		//String content = transferChinese(message.getContent());
		String content = message.getContent();
		
		/*
		 * 处理发送内容 
		 */
//		content = HttpContentToMessage.DeleteContentBusinessId(content);
		
		JSONObject jo = new JSONObject();	
		jo.put("phone", phone);
		try {
			
			content = URLEncoder.encode(content, "utf8").toString();
			
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			jo.put("result","编码转换异常");
		}

		String param="username="+username+"&"+"Password="+password+"&"+"Phones="+phone+"&"+"Content="+content;
		param=param.replaceAll("%0D%0A", "");//去掉回车
		param=param.replaceAll("%09", "");//去掉tab-%9
		System.out.println(param);
		
		/*TrackingLog trackingLog = new TrackingLog();
		trackingLog.setEmployeeName("zy");
		trackingLog.setEmployeeName(message.getEmployeeName());	
		trackingLog.setType(TrackingLogCode.TYPE[0]);
		trackingLog.setOprate(TrackingLogCode.CONTAINER_OPRATE[9]);*/
		
		String returnvalue ="";
	    try {
	    	returnvalue = HttpRequest.sendGet(CommonUtil.SMS_SENDURL, param);
	
	    	String sendStatus = this.setSendStatus(returnvalue);
			/*trackingLog.setRemark(sendStatus);
			trackingLog.setStatus(TrackingLogCode.STATUS[0]);*/
			jo.put("result", this.setSendStatus(returnvalue));
		} catch (Exception e) {
			// TODO: handle exception
			jo.put("result", "短信调用异常");
			/*trackingLog.setRemark("短信调用异常");
			trackingLog.setType(TrackingLogCode.STATUS[1]);*/
		}
	    
	    //根据businessid 记录日志
		/*for(String businessId: HttpContentToMessage.getBusinessIds(message.getContent())){
			
			trackingLog.setBusinessId(new BigDecimal(businessId));

			trackingLogManager.insertTrackLog(trackingLog);
		}*/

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
	
	/*public String transferChinese(String strText) {
		try {
			strText = new String(strText.getBytes("ISO-8859-1"), "UTF-8");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return strText;
	}*/

	public boolean receiveMessage(SmsReceive smsReceive) {

		return smsReceiveMapper.insert(smsReceive) == 1 ? true : false;
	}

	public Map<String, Object> getReceiveMessageByPage(SmsReceive smsReceive,
			Integer pageSize, Integer pageNow) {

		SmsReceiveExample example = new SmsReceiveExample();
		Criteria criteria = example.createCriteria();
		
		int totalRecords = smsReceiveMapper.countByExample(example);
		Page page = new Page();
		page.setBegin((pageNow - 1) * pageSize);
		page.setEnd(pageNow * pageSize);
		example.setPage(page);

		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		// config.registerJsonValueProcessor(Date.class, new
		// DateJsonValueProcessor("yyyy-MM-dd"));

		List<SmsReceive> smsReceiveList = smsReceiveMapper
				.selectByExample(example);
		
		Map<String, Object> map = new HashMap<String, Object>();
		JSONArray resultArray = JSONArray.fromObject(smsReceiveList, config);

		map.put("rows", resultArray);
		map.put("total", totalRecords);
		return map;
	}
	public Map<String, Object> getTimeMessageByPage(SmsReceive smsReceive,
			String startTime, String endTime, String incomingNum,
			Integer pageSize, Integer pageNow){
		SmsReceiveExample example = new SmsReceiveExample();
		Criteria criteria = example.createCriteria();
		/*if(startTime != null && !startTime.equals("")){
			criteria.andReceiveTimeGreaterThanOrEqualTo(startTime);
		}
		if(endTime != null && !endTime.equals("")){
			criteria.andReceiveTimeLessThanOrEqualTo(endTime);
		}*/
		if(startTime != null && !startTime.equals("") && endTime != null && !endTime.equals("")){
			criteria.andReceiveDayBetween(startTime, endTime);
		}
		if(incomingNum != null && !incomingNum.equals("")){
			criteria.andIncomingNumEqualTo(incomingNum);
		}
		example.setOrderByClause("ID desc"); 
		int totalRecords = smsReceiveMapper.countByExample(example);
		Page page = new Page();
		page.setBegin((pageNow - 1) * pageSize);
		page.setEnd(pageNow * pageSize);
		example.setPage(page);

		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		// config.registerJsonValueProcessor(Date.class, new
		// DateJsonValueProcessor("yyyy-MM-dd"));

		List<SmsReceive> smsReceiveList = smsReceiveMapper
				.selectByExample(example);
		Map<String, Object> map = new HashMap<String, Object>();
		JSONArray resultArray = JSONArray.fromObject(smsReceiveList, config);

		map.put("rows", resultArray);
		map.put("total", totalRecords);
		return map;
	}

}
