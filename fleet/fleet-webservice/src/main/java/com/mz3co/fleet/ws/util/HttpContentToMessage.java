package com.mz3co.fleet.ws.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HttpContentToMessage {
	
	public static List<String> getBusinessIds(String messageContent) {
		
		if(messageContent == null || "".equals(messageContent))
			return null;
		
		List<String> businessList = new ArrayList();
		
		System.out.println(messageContent);
		
		//messageContent = "业务号:123456;内容:examplecontent1;## 业务号:654321;内容:examplecontent2;"
		String []contents = messageContent.split("##");
		
		for(String content :contents){
			
			String Bid[] = content.split(";",2);
			
			String Bid2[]= Bid[0].split(":",2);
			
			businessList.add(Bid2[1]);
			
		}
		
		return businessList;
		
	}
	
	/**
	 * 根据发送的表单,生存待发送的 message map,同一个手机号的内容进行合并
	 * @param httpContent
	 * @return Map<String,String> messageMap  key = phone number ,value = message content
	 */

	public static Map<String,String> contentToDriverTaskMessageMap(String httpContent) {
		
		String toMessageArrary [] = httpContent.split("\r\n"); // 按回车换行分隔，相当于每一行保存到一个tos数组中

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
	 * @param content
	 * @return noBusinessIdcontent
	 */
	public static String DeleteContentBusinessId(String content){
		String []contents = content.split("##");
		String content2= "";
		for(int i = 0;i<contents.length;i++)
		{
			String content1[] = contents[i].split(";",2);
			
			
			
			content2 += content1[1]+"\r\n";
			
			System.out.println(content);
		}
		return content2;
		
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
