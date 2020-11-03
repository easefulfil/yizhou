package com.mz3co.business.service.impl;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.business.service.TrackingLogService;
import com.mz3co.business.service.WinxinTemplateMessageService;
import com.mz3co.business.util.CommonUtil;
import com.mz3co.business.util.HttpContentToMessage;
import com.mz3co.business.util.HttpRequest;
import com.mz3co.fleet.dataaccess.dao.WinxinAccountMapper;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.dataaccess.model.WinxinAccount;
import com.mz3co.fleet.dataaccess.model.WinxinAccountExample;
import com.mz3co.fleet.util.TrackingLogCode;

@Service
public class WinxinTemplateMessageServiceImpl implements
		WinxinTemplateMessageService {

	@Autowired
	private WinxinAccountMapper winxinAccountMapper;
	
	@Autowired
	private TrackingLogService trackingLogService;
	
	@Override
	public JSONArray sendTaskToDriver(String content,String employeeName) {
		// TODO Auto-generated method stub

		// convert http content to map<phone,message>
		Map<String, String> messageMap = HttpContentToMessage
				.contentToDriverTaskMessageMap(content);

		
		JSONArray sendResultJSONArrary = new JSONArray();
		
		for (Object o : this.createDriverTaskTemplateMessage(messageMap)) {

			JSONObject jo = (JSONObject)o;
			
			String phone =  (String)jo.get("phone");
			JSONObject result = new JSONObject();
			// 在返回的结果中添加phone number
			result.put("phone",phone);
			
			TrackingLog trackingLog = new TrackingLog();
			
			JSONObject messageJSON = (JSONObject) jo.get("messageJSON");
			
			String businessId = (String) messageJSON.get("businessId");
			
			JSONObject templateMessage = (JSONObject) messageJSON.get("templateMessageJSON");
			
			try{
				
				trackingLog.setBusinessId(new BigDecimal(businessId));
				trackingLog.setEmployeeName(employeeName);
				trackingLog.setType(TrackingLogCode.TYPE[0]);
				trackingLog.setOprate(TrackingLogCode.CONTAINER_OPRATE[14]);
				trackingLog.setStatus(TrackingLogCode.STATUS[0]);
				
				if(templateMessage.get("touser") == null || "".equals((String)templateMessage.get("touser"))){
					result.put("result", "该手机未邦定微信共众号,发送失败");
					trackingLog.setRemark( "该手机未邦定微信共众号,发送失败");
					sendResultJSONArrary.add(result);
					continue;
				}
	
				/**
				 * success {"errcode":0,"errmsg":"ok","msgid":200228332} error -1
				 * 系统繁忙,40001 验证失败 ,详细信息参考微信模板文档
				 */
				// 通过线程定时获取access_tocken
			   // System.out.print(TokenThread.accessToken.getToken());
				String returnValue = HttpRequest.sendPost(
						CommonUtil.POST_URL.replace("=ACCESS_TOKEN", "="
								+ CommonUtil.accessToken.getToken()),
								templateMessage.toString());
				
				
				//for test 
//				String tocken = "pjr_CbjRZNJeC1p0_bm1d1CDu1cN36QUPr9DrWNhxcnAXbnFo6l7W2I5NQHoiF6q1OO2uV9g9pLdzjDsKVP4aw09Blhy4KePhySrXezlfss";
//				String returnValue = HttpRequest.sendPost(
//						CommonUtil.POST_URL.replace("=ACCESS_TOKEN", "="
//								+ tocken),
//								templateMessage.toString());
				
				
				if(returnValue == null ){
					trackingLog.setRemark("发送失败");
					result.put("result", "发送失败");
				}
					
				else{
					JSONObject joResult = JSONObject.fromObject(returnValue);
					String resultMessage = joResult.getInt("errcode") == 0?"发送成功":"发送失败,error code is " +joResult.getInt("errcode")
							+"\n token="+CommonUtil.accessToken.getToken()
							+"\n gettime="+CommonUtil.accessToken.getTimeOfGetToken();
					trackingLog.setRemark(resultMessage);
					result.put("result",resultMessage);
					
					//result.put("tocken",TokenThread.accessToken.getToken());
					
				}

			
			}catch(Exception e){
				e.printStackTrace();
				trackingLog.setRemark("程序异常或调用微信接口异常");
				// 在返回的结果中添加phone number
				trackingLog.setStatus(TrackingLogCode.STATUS[1]);
				result.put("result","程序异常或调用微信接口异常");

			}
			
			trackingLogService.insertTrackLog(trackingLog);
			
			sendResultJSONArrary.add(result);
		}

		return sendResultJSONArrary;
	}

	public JSONArray sendVehicleYearlyInspection(String content) {
			Map<String, String> messageMap = HttpContentToMessage
					.contentToDriverTaskMessageMap(content);
			
			// ##
			
			JSONArray sendResultJSONArrary = new JSONArray();
			
			for (Object o : this.createVehicleYearlyInspectionTemplateMessage(messageMap)) {
	
				JSONObject jo = (JSONObject)o;
				
				String phone =  (String)jo.get("phone");
				JSONObject result = new JSONObject();
				// 在返回的结果中添加phone number
				result.put("phone",phone);
				
	//			TrackingLog trackingLog = new TrackingLog();
				
				JSONObject messageJSON = (JSONObject) jo.get("messageJSON");
				
	//			String businessId = (String) messageJSON.get("businessId");
				
				JSONObject templateMessage = (JSONObject) messageJSON.get("templateMessageJSON");
				
		try{
	//				
	//				trackingLog.setBusinessId(new BigDecimal(businessId));
	//				trackingLog.setEmployeeName(employeeName);
	//				trackingLog.setType(TrackingLogCode.TYPE[0]);
	//				trackingLog.setOprate(TrackingLogCode.CONTAINER_OPRATE[14]);
	//				trackingLog.setStatus(TrackingLogCode.STATUS[0]);
					
					if(templateMessage.get("touser") == null || "".equals((String)templateMessage.get("touser"))){
						result.put("result", "该手机未邦定微信共众号,发送失败");
	//					trackingLog.setRemark( "该手机未邦定微信共众号,发送失败");
						sendResultJSONArrary.add(result);
						continue;
					}
		
					/**
					 * success {"errcode":0,"errmsg":"ok","msgid":200228332} error -1
					 * 系统繁忙,40001 验证失败 ,详细信息参考微信模板文档
					 */
					// 通过线程定时获取access_tocken
				   // System.out.print(TokenThread.accessToken.getToken());
					String returnValue = HttpRequest.sendPost(
							CommonUtil.POST_URL.replace("=ACCESS_TOKEN", "="
									+ CommonUtil.accessToken.getToken()),
									templateMessage.toString());
					
					
					//for test 
	//				String tocken = "pjr_CbjRZNJeC1p0_bm1d1CDu1cN36QUPr9DrWNhxcnAXbnFo6l7W2I5NQHoiF6q1OO2uV9g9pLdzjDsKVP4aw09Blhy4KePhySrXezlfss";
	//				String returnValue = HttpRequest.sendPost(
	//						CommonUtil.POST_URL.replace("=ACCESS_TOKEN", "="
	//								+ tocken),
	//								templateMessage.toString());
					
					
					if(returnValue == null ){
//						trackingLog.setRemark("发送失败");
						result.put("result", "发送失败");
					}
						
					else{
						JSONObject joResult = JSONObject.fromObject(returnValue);
						String resultMessage = joResult.getInt("errcode") == 0?"发送成功":"发送失败,error code is " +joResult.getInt("errcode")
								+"\n token="+CommonUtil.accessToken.getToken()
								+"\n gettime="+CommonUtil.accessToken.getTimeOfGetToken();
//						trackingLog.setRemark(resultMessage);
						result.put("result",resultMessage);
						
						//result.put("tocken",TokenThread.accessToken.getToken());
						
					}
	
	//			
			}catch(Exception e){
			e.printStackTrace();
	//				trackingLog.setRemark("程序异常或调用微信接口异常");
	//				// 在返回的结果中添加phone number
	//				trackingLog.setStatus(TrackingLogCode.STATUS[1]);
				result.put("result","程序异常或调用微信接口异常");
	
				}
				
	//			trackingLogService.insertTrackLog(trackingLog);
				
				sendResultJSONArrary.add(result);
			}
			return sendResultJSONArrary;
	}
	public JSONArray sendLicenseInspection(String content){
		Map<String, String> messageMap = HttpContentToMessage
				.contentToDriverTaskMessageMap(content);
		
		// ##
		
		JSONArray sendResultJSONArrary = new JSONArray();
		
		for (Object o : this.createLicenseInspectionTemplateMessage(messageMap)) {

			JSONObject jo = (JSONObject)o;
			
			String phone =  (String)jo.get("phone");
			JSONObject result = new JSONObject();
			// 在返回的结果中添加phone number
			result.put("phone",phone);
			
//			TrackingLog trackingLog = new TrackingLog();
			
			JSONObject messageJSON = (JSONObject) jo.get("messageJSON");
			
//			String businessId = (String) messageJSON.get("businessId");
			
			JSONObject templateMessage = (JSONObject) messageJSON.get("templateMessageJSON");
			
	try{
//				
//				trackingLog.setBusinessId(new BigDecimal(businessId));
//				trackingLog.setEmployeeName(employeeName);
//				trackingLog.setType(TrackingLogCode.TYPE[0]);
//				trackingLog.setOprate(TrackingLogCode.CONTAINER_OPRATE[14]);
//				trackingLog.setStatus(TrackingLogCode.STATUS[0]);
				
				if(templateMessage.get("touser") == null || "".equals((String)templateMessage.get("touser"))){
					result.put("result", "该手机未邦定微信共众号,发送失败");
//					trackingLog.setRemark( "该手机未邦定微信共众号,发送失败");
					sendResultJSONArrary.add(result);
					continue;
				}
	
				/**
				 * success {"errcode":0,"errmsg":"ok","msgid":200228332} error -1
				 * 系统繁忙,40001 验证失败 ,详细信息参考微信模板文档
				 */
				// 通过线程定时获取access_tocken
			   // System.out.print(TokenThread.accessToken.getToken());
				String returnValue = HttpRequest.sendPost(
						CommonUtil.POST_URL.replace("=ACCESS_TOKEN", "="
								+ CommonUtil.accessToken.getToken()),
								templateMessage.toString());
				
				
				//for test 
//				String tocken = "pjr_CbjRZNJeC1p0_bm1d1CDu1cN36QUPr9DrWNhxcnAXbnFo6l7W2I5NQHoiF6q1OO2uV9g9pLdzjDsKVP4aw09Blhy4KePhySrXezlfss";
//				String returnValue = HttpRequest.sendPost(
//						CommonUtil.POST_URL.replace("=ACCESS_TOKEN", "="
//								+ tocken),
//								templateMessage.toString());
				
				
				if(returnValue == null ){
//					trackingLog.setRemark("发送失败");
					result.put("result", "发送失败");
				}
					
				else{
					JSONObject joResult = JSONObject.fromObject(returnValue);
					String resultMessage = joResult.getInt("errcode") == 0?"发送成功":"发送失败,error code is " +joResult.getInt("errcode")
							+"\n token="+CommonUtil.accessToken.getToken()
							+"\n gettime="+CommonUtil.accessToken.getTimeOfGetToken();
//					trackingLog.setRemark(resultMessage);
					result.put("result",resultMessage);
					
					//result.put("tocken",TokenThread.accessToken.getToken());
					
				}

//			
		}catch(Exception e){
		e.printStackTrace();
//				trackingLog.setRemark("程序异常或调用微信接口异常");
//				// 在返回的结果中添加phone number
//				trackingLog.setStatus(TrackingLogCode.STATUS[1]);
			result.put("result","程序异常或调用微信接口异常");

			}
			
//			trackingLogService.insertTrackLog(trackingLog);
			
			sendResultJSONArrary.add(result);
		}
		return sendResultJSONArrary;
		
	}
	public JSONArray sendQualificationInspection(String content){
		Map<String, String> messageMap = HttpContentToMessage
				.contentToDriverTaskMessageMap(content);
		
		// ##
		
		JSONArray sendResultJSONArrary = new JSONArray();
		
		for (Object o : this.createQualificationInspectionTemplateMessage(messageMap)) {

			JSONObject jo = (JSONObject)o;
			
			String phone =  (String)jo.get("phone");
			JSONObject result = new JSONObject();
			// 在返回的结果中添加phone number
			result.put("phone",phone);
			
//			TrackingLog trackingLog = new TrackingLog();
			
			JSONObject messageJSON = (JSONObject) jo.get("messageJSON");
			
//			String businessId = (String) messageJSON.get("businessId");
			
			JSONObject templateMessage = (JSONObject) messageJSON.get("templateMessageJSON");
			
	try{
//				
//				trackingLog.setBusinessId(new BigDecimal(businessId));
//				trackingLog.setEmployeeName(employeeName);
//				trackingLog.setType(TrackingLogCode.TYPE[0]);
//				trackingLog.setOprate(TrackingLogCode.CONTAINER_OPRATE[14]);
//				trackingLog.setStatus(TrackingLogCode.STATUS[0]);
				
				if(templateMessage.get("touser") == null || "".equals((String)templateMessage.get("touser"))){
					result.put("result", "该手机未邦定微信共众号,发送失败");
//					trackingLog.setRemark( "该手机未邦定微信共众号,发送失败");
					sendResultJSONArrary.add(result);
					continue;
				}
	
				/**
				 * success {"errcode":0,"errmsg":"ok","msgid":200228332} error -1
				 * 系统繁忙,40001 验证失败 ,详细信息参考微信模板文档
				 */
				// 通过线程定时获取access_tocken
			   // System.out.print(TokenThread.accessToken.getToken());
				String returnValue = HttpRequest.sendPost(
						CommonUtil.POST_URL.replace("=ACCESS_TOKEN", "="
								+ CommonUtil.accessToken.getToken()),
								templateMessage.toString());
				
				
				//for test 
//				String tocken = "pjr_CbjRZNJeC1p0_bm1d1CDu1cN36QUPr9DrWNhxcnAXbnFo6l7W2I5NQHoiF6q1OO2uV9g9pLdzjDsKVP4aw09Blhy4KePhySrXezlfss";
//				String returnValue = HttpRequest.sendPost(
//						CommonUtil.POST_URL.replace("=ACCESS_TOKEN", "="
//								+ tocken),
//								templateMessage.toString());
				
				
				if(returnValue == null ){
//					trackingLog.setRemark("发送失败");
					result.put("result", "发送失败");
				}
					
				else{
					JSONObject joResult = JSONObject.fromObject(returnValue);
					String resultMessage = joResult.getInt("errcode") == 0?"发送成功":"发送失败,error code is " +joResult.getInt("errcode")
							+"\n token="+CommonUtil.accessToken.getToken()
							+"\n gettime="+CommonUtil.accessToken.getTimeOfGetToken();
//					trackingLog.setRemark(resultMessage);
					result.put("result",resultMessage);
					
					//result.put("tocken",TokenThread.accessToken.getToken());
					
				}

//			
		}catch(Exception e){
		e.printStackTrace();
//				trackingLog.setRemark("程序异常或调用微信接口异常");
//				// 在返回的结果中添加phone number
//				trackingLog.setStatus(TrackingLogCode.STATUS[1]);
			result.put("result","程序异常或调用微信接口异常");

			}
			
//			trackingLogService.insertTrackLog(trackingLog);
			
			sendResultJSONArrary.add(result);
		}
		return sendResultJSONArrary;
		
	}	
	/**
	 * 	JSONArray contain JSONObject ,JSONObject is template message JSON
	 *
	 * @param messageMap
	 * @return contain JSONObjects  {"businessId":121212,templateMessageJSON:{ 模板消息json数据} }
	 */
	private JSONArray createDriverTaskTemplateMessage(
			Map<String, String> messageMap) {

		Set<String> keys = messageMap.keySet();
		JSONArray contentJSONArrary = new JSONArray();

		for (String key : keys) {

			String[] contents = messageMap.get(key).split("##");

			for (String content : contents) {

				if (!"".equals(content)){
					JSONObject jo = new JSONObject();
					jo.put("phone", key);
					jo.put("messageJSON",this.createMessageJSON(key, content));
					contentJSONArrary.add(jo);
					
				} 
					

			}

		}

		return contentJSONArrary;
	}
	
	/*
	 * 分解出content里面的参数 
	 * 司机姓名 司机联系电话 车牌号 年检/季检时间
	 * OK 已测试
     */
	/**
	 * 	JSONArray contain JSONObject ,JSONObject is template message JSON
	 *
	 * @param messageMap
	 * @return contain JSONObjects  {"name":"田文清","phone":"18798007074","number":"浙B99666","time":"2014-12-20"}
	 */
	private JSONArray createVehicleYearlyInspectionTemplateMessage(
			Map<String, String> messageMap) {

//		String content="司机姓名:田文清;司机联系电话:18798007074;车牌号:浙B99666;年检时间:2014-12-20;##司机姓名:田文清;司机联系电话:15058180969;车牌号:浙B12312;年检时间:2014-12-22;";
//		Map<String,String> Setting=new HashMap<String,String>();
//		Setting.put("content", content);
		
		Set<String> keys = messageMap.keySet();
		JSONArray contentJSONArrary = new JSONArray();
		for (String key : keys) {

			String[] contents = messageMap.get(key).split("##");

			for (String content : contents) {

				if (!"".equals(content)){
					JSONObject jo = new JSONObject();
					jo.put("phone", key);
					jo.put("messageJSON",this.createMessageJSON2(key,content));
					contentJSONArrary.add(jo);
					
				} 
			}
		}
		
//		for (String key : keys) {
//
//			String[] contents = messageMap.get(key).split("##");
//
//			for (String content1 : contents) {
//				
//				
//				String parameters[] = content1.split(";",4);
//				
//				System.out.println(parameters[0]);
//				System.out.println(parameters[1]);
//				System.out.println(parameters[2]);
//				System.out.println(parameters[3]);
//				
//				for (int i=0;i<parameters.length;i++){
//					
//					String[] a ={"name","phone","number","time"};
//					String b[] = parameters[i].split(":",2);
//					JSONObject jo = new JSONObject();
//					jo.put(a[i], b[1]);	
//					jo.put("messageJSON",this.createMessageJSON2(key,contents));
//					contentJSONArrary.add(jo);
//				}
//						
//				}
//			} 
	
			System.out.println(contentJSONArrary);
			return contentJSONArrary;
		}
	private JSONArray createLicenseInspectionTemplateMessage(
			Map<String, String> messageMap) {

//		String content="司机姓名:田文清;司机联系电话:18798007074;车牌号:浙B99666;年检时间:2014-12-20;##司机姓名:田文清;司机联系电话:15058180969;车牌号:浙B12312;年检时间:2014-12-22;";
//		Map<String,String> Setting=new HashMap<String,String>();
//		Setting.put("content", content);
		
		Set<String> keys = messageMap.keySet();
		JSONArray contentJSONArrary = new JSONArray();
		for (String key : keys) {

			String[] contents = messageMap.get(key).split("##");

			for (String content : contents) {

				if (!"".equals(content)){
					JSONObject jo = new JSONObject();
					jo.put("phone", key);
					jo.put("messageJSON",this.createMessageJSON3(key,content));
					contentJSONArrary.add(jo);
					
				} 
			}
		}
		System.out.println(contentJSONArrary);
		return contentJSONArrary;
	}
	private JSONArray createQualificationInspectionTemplateMessage(
			Map<String, String> messageMap) {

//		String content="司机姓名:田文清;司机联系电话:18798007074;车牌号:浙B99666;年检时间:2014-12-20;##司机姓名:田文清;司机联系电话:15058180969;车牌号:浙B12312;年检时间:2014-12-22;";
//		Map<String,String> Setting=new HashMap<String,String>();
//		Setting.put("content", content);
		
		Set<String> keys = messageMap.keySet();
		JSONArray contentJSONArrary = new JSONArray();
		for (String key : keys) {

			String[] contents = messageMap.get(key).split("##");

			for (String content : contents) {

				if (!"".equals(content)){
					JSONObject jo = new JSONObject();
					jo.put("phone", key);
					jo.put("messageJSON",this.createMessageJSON4(key,content));
					contentJSONArrary.add(jo);
					
				} 
			}
		}
		System.out.println(contentJSONArrary);
		return contentJSONArrary;
	}
	private JSONObject createMessageJSON(String phone, String content) {

		JSONObject messageJSON = new JSONObject();
		JSONObject templateMessageJSON = new JSONObject();

		/*
		 * String openId = this.getOpenId(phone); if("".equals(openId)) return
		 * null;
		 */

		// for test String openId = "oSxlLuMapoms-QPNFjKyIVVBsckw";
//		templateMessageJSON.put("touser", "oSxlLuMapoms-QPNFjKyIVVBsckw");
		templateMessageJSON.put("touser", this.getOpenId(phone));
		templateMessageJSON.put("template_id", CommonUtil.DRIVER_TASK_TEMPLATEMESSAGE_ID);
		templateMessageJSON.put("topcolor", "#FF0000");
		JSONObject templateMessageDataJSON = new JSONObject();

		/**
		 * content sample =
		 * "businessId:12333;车队:外部车队;司机姓名:张三;箱单号：xd1111;提箱地点:北仑;装箱时间:2014-10-31 10:12:00;"
		 * ; messages数组内容根据前台的content来确定
		 */
		String[] messages = content.split(";");

		//messages[0] 为businessId:12333
		String businessId = messages[0].split(":")[1];
		messageJSON.put("businessId", businessId);
		
		// 设置任务接收的URL
		// to do 要考虑安全新
		String toURL = CommonUtil.RECEIVE_TASK_URL
				.replace("TIME_STAMP",
					Long.toString(System.currentTimeMillis()))
				.replace("=PHONE", "="+phone).replace("BUSINESS_ID",businessId);

		templateMessageJSON.put("url", toURL);

		JSONObject messageDatafirstJSON = new JSONObject();
		messageDatafirstJSON.put("value", "您好,您有新单了");
		messageDatafirstJSON.put("color", "#000000");

		JSONObject messageDataKeyword1JSON = new JSONObject();
		messageDataKeyword1JSON.put("value", messages[1] + " " + messages[2]);
		messageDataKeyword1JSON.put("color", "#000000");

		JSONObject messageDataKeyword2JSON = new JSONObject();
		messageDataKeyword2JSON.put("value", messages[3] + ";" + messages[4]
				+ ";");
		messageDataKeyword2JSON.put("color", "#000000");

		JSONObject messageDataKeyword3JSON = new JSONObject();
		messageDataKeyword3JSON.put("value", messages[5]);
		messageDataKeyword3JSON.put("color", "#000000");

		JSONObject messageDataKeyword4JSON = new JSONObject();
		messageDataKeyword4JSON.put("value", "备注信息:点击该链接接收任务");
		messageDataKeyword4JSON.put("color", "#000000");

		templateMessageDataJSON.put("first", messageDatafirstJSON);
		templateMessageDataJSON.put("keyword1", messageDataKeyword1JSON);
		templateMessageDataJSON.put("keyword2", messageDataKeyword2JSON);
		templateMessageDataJSON.put("keyword3", messageDataKeyword3JSON);
		templateMessageDataJSON.put("remark", messageDataKeyword4JSON);

		templateMessageJSON.put("data", templateMessageDataJSON);
		
		messageJSON.put("templateMessageJSON", templateMessageJSON);

		/*
		 * ////请求包为一个json： $msg_json= '{
		 * "touser":"oPLOfjqw1fKtdUQPk1vDXCf7K8s0",
		 * "template_id":"iZOHjFSa-Ax2UuDlzjJx6IrwUrSvdDhD4TQPnM8kFSY",
		 * "url":"'.$url.'", "topcolor":"#FF0000", "data":{ "first":{
		 * "value":"尊敬的先生:\n恭喜你模板接口调用成功了\n\n", "color":"#000000" }, "keyword1":{
		 * "value":"模板接口调用测试\n\n", "color":"#000000" }, "keyword2":{
		 * "value":"'.$time.'\n\n", "color":"#000000" }, "remark":{ "value":
		 * "\n\nThis message is intended only for the use of the individual or entity激活成功"
		 * , "color":"#0099FF" } } }' ;
		 */
		return messageJSON;

	}
	private JSONObject createMessageJSON2(String phone, String content) {

		JSONObject messageJSON = new JSONObject();
		JSONObject templateMessageJSON = new JSONObject();

		/*
		 * String openId = this.getOpenId(phone); if("".equals(openId)) return
		 * null;
		 */

		// for test String openId = "oSxlLuMapoms-QPNFjKyIVVBsckw";
//		templateMessageJSON.put("touser", "oSxlLuMapoms-QPNFjKyIVVBsckw");
		templateMessageJSON.put("touser", this.getOpenId(phone));
		templateMessageJSON.put("template_id", CommonUtil.VEHICLE_YEARLY_INSPECTION_ID);
		templateMessageJSON.put("topcolor", "#FF0000");
		JSONObject templateMessageDataJSON = new JSONObject();

		/**
		 * content sample =
		 * "司机姓名:田文清;司机联系电话:18798007074;车牌号:浙B99666;年检时间:2014-12-20;"
		 * messages数组内容根据前台的content来确定
		 */
		String[] messages = content.split(";");

		//messages[0] 为田文清, messages[1]为18798007074， messages[2]为浙B99666， messages[3]
		String car_name = messages[0].split(":")[1];
		messageJSON.put("name", car_name);
		String driver_phone = messages[1].split(":")[1];
		messageJSON.put("driver_phone", driver_phone);
		String car_number = messages[2].split(":")[1];
		messageJSON.put("car_number", car_number);
		String time = messages[3].split(":")[1];
		messageJSON.put("time", time);
		
//		
//		// 设置任务接收的URL
//		// to do 要考虑安全新
//		String toURL = CommonUtil.RECEIVE_TASK_URL
//				.replace("TIME_STAMP",
//					Long.toString(System.currentTimeMillis()))
//				.replace("=PHONE", "="+phone).replace("BUSINESS_ID",businessId);

//		templateMessageJSON.put("url", toURL);

		JSONObject messageDatafirstJSON = new JSONObject();
		messageDatafirstJSON.put("value", "您好，您的车辆即将年（季）检到期，请您核实以下内容。");
		messageDatafirstJSON.put("color", "#000000");

		JSONObject messageDataKeyword1JSON = new JSONObject();
		messageDataKeyword1JSON.put("value", car_number);
		messageDataKeyword1JSON.put("color", "#000000");

		JSONObject messageDataKeyword2JSON = new JSONObject();
		messageDataKeyword2JSON.put("value", car_name);
		messageDataKeyword2JSON.put("color", "#000000");

		JSONObject messageDataKeyword3JSON = new JSONObject();
		messageDataKeyword3JSON.put("value", driver_phone);
		messageDataKeyword3JSON.put("color", "#000000");

		JSONObject messageDataKeyword4JSON = new JSONObject();
		messageDataKeyword4JSON.put("value", time);
		messageDataKeyword4JSON.put("color", "#000000");
		
		JSONObject messageDataKeyword5JSON = new JSONObject();
		messageDataKeyword5JSON.put("value", "请您尽快安排相关人员进行年（季）检，感谢您的使用");
		messageDataKeyword5JSON.put("color", "#000000");

		templateMessageDataJSON.put("first", messageDatafirstJSON);
		templateMessageDataJSON.put("keyword1", messageDataKeyword1JSON);
		templateMessageDataJSON.put("keyword2", messageDataKeyword2JSON);
		templateMessageDataJSON.put("keyword3", messageDataKeyword3JSON);
		templateMessageDataJSON.put("keyword4", messageDataKeyword4JSON);
		templateMessageDataJSON.put("remark", messageDataKeyword5JSON);

		templateMessageJSON.put("data", templateMessageDataJSON);
		
		messageJSON.put("templateMessageJSON", templateMessageJSON);

		/*
		 * ////请求包为一个json： $msg_json= '{
		 * "touser":"oPLOfjqw1fKtdUQPk1vDXCf7K8s0",
		 * "template_id":"iZOHjFSa-Ax2UuDlzjJx6IrwUrSvdDhD4TQPnM8kFSY",
		 * "url":"'.$url.'", "topcolor":"#FF0000", "data":{ "first":{
		 * "value":"尊敬的先生:\n恭喜你模板接口调用成功了\n\n", "color":"#000000" }, "keyword1":{
		 * "value":"模板接口调用测试\n\n", "color":"#000000" }, "keyword2":{
		 * "value":"'.$time.'\n\n", "color":"#000000" }, "remark":{ "value":
		 * "\n\nThis message is intended only for the use of the individual or entity激活成功"
		 * , "color":"#0099FF" } } }' ;
		 */
		return messageJSON;

	}
	private JSONObject createMessageJSON3(String phone, String content) {

		JSONObject messageJSON = new JSONObject();
		JSONObject templateMessageJSON = new JSONObject();

		/*
		 * String openId = this.getOpenId(phone); if("".equals(openId)) return
		 * null;
		 */

		// for test String openId = "oSxlLuMapoms-QPNFjKyIVVBsckw";
//		templateMessageJSON.put("touser", "oSxlLuMapoms-QPNFjKyIVVBsckw");
		templateMessageJSON.put("touser", this.getOpenId(phone));
		templateMessageJSON.put("template_id", CommonUtil.QUALIFICATION_INSPRCTION_ID);
		templateMessageJSON.put("topcolor", "#FF0000");
		JSONObject templateMessageDataJSON = new JSONObject();

		String[] messages = content.split(";");

		String driver_name = messages[0].split(":")[1];
		messageJSON.put("driver_name", driver_name);
		String driver_phone = messages[1].split(":")[1];
		messageJSON.put("driver_phone", driver_phone);
		String time = messages[2].split(":")[1];
		messageJSON.put("time", time);
		
//		
//		// 设置任务接收的URL
//		// to do 要考虑安全新
//		String toURL = CommonUtil.RECEIVE_TASK_URL
//				.replace("TIME_STAMP",
//					Long.toString(System.currentTimeMillis()))
//				.replace("=PHONE", "="+phone).replace("BUSINESS_ID",businessId);

//		templateMessageJSON.put("url", toURL);

		JSONObject messageDatafirstJSON = new JSONObject();
		messageDatafirstJSON.put("value", "您好，以下司机的驾驶证即将到期。");
		messageDatafirstJSON.put("color", "#000000");

		JSONObject messageDataKeyword1JSON = new JSONObject();
		messageDataKeyword1JSON.put("value", driver_name);
		messageDataKeyword1JSON.put("color", "#000000");

		JSONObject messageDataKeyword2JSON = new JSONObject();
		messageDataKeyword2JSON.put("value", driver_phone);
		messageDataKeyword2JSON.put("color", "#000000");

		JSONObject messageDataKeyword3JSON = new JSONObject();
		messageDataKeyword3JSON.put("value", time);
		messageDataKeyword3JSON.put("color", "#000000");
		
		JSONObject messageDataKeyword4JSON = new JSONObject();
		messageDataKeyword4JSON.put("value", "请您尽快安排相关人员进行相关事宜，感谢您的使用");
		messageDataKeyword4JSON.put("color", "#000000");

		templateMessageDataJSON.put("first", messageDatafirstJSON);
		templateMessageDataJSON.put("keyword1", messageDataKeyword1JSON);
		templateMessageDataJSON.put("keyword2", messageDataKeyword2JSON);
		templateMessageDataJSON.put("keyword3", messageDataKeyword3JSON);
		templateMessageDataJSON.put("remark", messageDataKeyword4JSON);

		templateMessageJSON.put("data", templateMessageDataJSON);
		
		messageJSON.put("templateMessageJSON", templateMessageJSON);

		/*
		 * ////请求包为一个json： $msg_json= '{
		 * "touser":"oPLOfjqw1fKtdUQPk1vDXCf7K8s0",
		 * "template_id":"iZOHjFSa-Ax2UuDlzjJx6IrwUrSvdDhD4TQPnM8kFSY",
		 * "url":"'.$url.'", "topcolor":"#FF0000", "data":{ "first":{
		 * "value":"尊敬的先生:\n恭喜你模板接口调用成功了\n\n", "color":"#000000" }, "keyword1":{
		 * "value":"模板接口调用测试\n\n", "color":"#000000" }, "keyword2":{
		 * "value":"'.$time.'\n\n", "color":"#000000" }, "remark":{ "value":
		 * "\n\nThis message is intended only for the use of the individual or entity激活成功"
		 * , "color":"#0099FF" } } }' ;
		 */
		return messageJSON;

	}
	private JSONObject createMessageJSON4(String phone, String content) {

		JSONObject messageJSON = new JSONObject();
		JSONObject templateMessageJSON = new JSONObject();

		/*
		 * String openId = this.getOpenId(phone); if("".equals(openId)) return
		 * null;
		 */

		// for test String openId = "oSxlLuMapoms-QPNFjKyIVVBsckw";
//		templateMessageJSON.put("touser", "oSxlLuMapoms-QPNFjKyIVVBsckw");
		templateMessageJSON.put("touser", this.getOpenId(phone));
		templateMessageJSON.put("template_id", CommonUtil.LICENSE_INSPRCTION_ID);
		templateMessageJSON.put("topcolor", "#FF0000");
		JSONObject templateMessageDataJSON = new JSONObject();

		String[] messages = content.split(";");

		String driver_name = messages[0].split(":")[1];
		messageJSON.put("driver_name", driver_name);
		String driver_phone = messages[1].split(":")[1];
		messageJSON.put("driver_phone", driver_phone);
		String time = messages[2].split(":")[1];
		messageJSON.put("time", time);
		
//		
//		// 设置任务接收的URL
//		// to do 要考虑安全新
//		String toURL = CommonUtil.RECEIVE_TASK_URL
//				.replace("TIME_STAMP",
//					Long.toString(System.currentTimeMillis()))
//				.replace("=PHONE", "="+phone).replace("BUSINESS_ID",businessId);

//		templateMessageJSON.put("url", toURL);

		JSONObject messageDatafirstJSON = new JSONObject();
		messageDatafirstJSON.put("value", "您好，以下司机从业资格证即将到期。");
		messageDatafirstJSON.put("color", "#000000");

		JSONObject messageDataKeyword1JSON = new JSONObject();
		messageDataKeyword1JSON.put("value", driver_name);
		messageDataKeyword1JSON.put("color", "#000000");

		JSONObject messageDataKeyword2JSON = new JSONObject();
		messageDataKeyword2JSON.put("value", driver_phone);
		messageDataKeyword2JSON.put("color", "#000000");

		JSONObject messageDataKeyword3JSON = new JSONObject();
		messageDataKeyword3JSON.put("value", time);
		messageDataKeyword3JSON.put("color", "#000000");
		
		JSONObject messageDataKeyword4JSON = new JSONObject();
		messageDataKeyword4JSON.put("value", "请您尽快安排相关人员进行相关事宜，感谢您的使用");
		messageDataKeyword4JSON.put("color", "#000000");

		templateMessageDataJSON.put("first", messageDatafirstJSON);
		templateMessageDataJSON.put("keyword1", messageDataKeyword1JSON);
		templateMessageDataJSON.put("keyword2", messageDataKeyword2JSON);
		templateMessageDataJSON.put("keyword3", messageDataKeyword3JSON);
		templateMessageDataJSON.put("remark", messageDataKeyword4JSON);

		templateMessageJSON.put("data", templateMessageDataJSON);
		
		messageJSON.put("templateMessageJSON", templateMessageJSON);

		/*
		 * ////请求包为一个json： $msg_json= '{
		 * "touser":"oPLOfjqw1fKtdUQPk1vDXCf7K8s0",
		 * "template_id":"iZOHjFSa-Ax2UuDlzjJx6IrwUrSvdDhD4TQPnM8kFSY",
		 * "url":"'.$url.'", "topcolor":"#FF0000", "data":{ "first":{
		 * "value":"尊敬的先生:\n恭喜你模板接口调用成功了\n\n", "color":"#000000" }, "keyword1":{
		 * "value":"模板接口调用测试\n\n", "color":"#000000" }, "keyword2":{
		 * "value":"'.$time.'\n\n", "color":"#000000" }, "remark":{ "value":
		 * "\n\nThis message is intended only for the use of the individual or entity激活成功"
		 * , "color":"#0099FF" } } }' ;
		 */
		return messageJSON;

	}
	//根据手机获取OpenId
	private String getOpenId(String phone) {

		WinxinAccountExample example = new WinxinAccountExample();
		com.mz3co.fleet.dataaccess.model.WinxinAccountExample.Criteria criteria = example
				.createCriteria();

		criteria.andTelEqualTo(phone);

		List<WinxinAccount> winxinAccounts = winxinAccountMapper.selectByExample(example);

		if (winxinAccounts.size() > 0) {
			WinxinAccount winxinAccount = (WinxinAccount) winxinAccounts.get(0);
			
			return winxinAccount.getOpneId(); 
			
		}

		return "";

	}
}
