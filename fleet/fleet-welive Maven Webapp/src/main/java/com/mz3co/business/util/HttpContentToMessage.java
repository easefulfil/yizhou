package com.mz3co.business.util;

import java.util.HashMap;
import java.util.Map;

import net.sf.json.JSONObject;

public class HttpContentToMessage {
	
	
	/**
	 * 根据发送的表单,生存待发送的 message map,同一个手机号的内容进行合并
	 * @param httpContent
	 * @return Map<String,String> messageMap  key = phone number ,value = message content
	 */

	public static Map<String,String> contentToDriverTaskMessageMap(String httpContent) {
		
		String toMessageArrary [] = httpContent.split("\n"); // 按回车换行分隔，相当于每一行保存到一个tos数组中

		Map<String,String> messageMap = new HashMap();
		/*
		 * for循环将表单中的电话和信息分割，并且存到对应的数组中
		 */
		for(String toMessage:toMessageArrary){
			
			//返回内容  message[0]为包含描述信息的手机内容, message[1]为包含描述信息的待发送内容
			String message[] = toMessage.split(";",2);
			
			
			String phone = message[0].split(":")[1];
			
			
			String  messageConent =  message[1];
			
			//合并map中已经存在的该电话号码的内容,并重新付给map,并以||分割
			if(messageMap.containsKey(phone))
				messageConent += "##" +messageMap.get(phone) ;
			
			messageMap.put(phone, messageConent);

		}
		return messageMap;

	}

	/**
	 * 
	 * @param content
	 * @return
	 */
	private static Object contentToWinxinTemplateBean() {

		return null;

	}

}
