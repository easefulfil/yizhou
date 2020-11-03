package com.mz3co.business.util;

import java.text.SimpleDateFormat;
import java.util.Date;

import net.sf.json.JSONObject;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		System.out.println(System.currentTimeMillis() );//- new Long("1415682339235")
//		WinxinTemplateMessageService  winxinTemplateMessageManager = new WinxinTemplateMessageServiceImpl();
//		
//		String content = "手机号码:18657499022;businessId:201411110009;车队:外部车队;司机姓名:张三;箱单号：xd1111;提箱地点:北仑;装箱时间:2014-10-31 10:12:00;\r\n" +
//		 "手机号码:18657499022;businessId:201411110011;车队:外部车队;司机姓名:李四;箱单号：xd2222;提箱地点:北仑;装箱时间:2014-10-31 10:14:00;\r\n";
////		 "手机号码:13157426151;车队:外部车队;司机姓名:张三;箱单号：xd1111;提箱地点:北仑;装箱时间:2014-10-31 10:12:00;\r\n";
//
//		winxinTemplateMessageManager.sendTaskToDriver(content,"xuelin");
		
SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");  
		
		System.out.println(sdf.format(new Date()));
		
		System.out.println(Long.parseLong("2014111700001")+ 2);
		JSONObject jsonObject = new JSONObject();
		System.out.println(CommonUtil.POST_URL.replace("=ACCESS_TOKEN", "="
				+"bbb"));
		System.out.println(CommonUtil.POST_URL.replace("=ACCESS_TOKEN", "="
				+"bbb"));
		
		
		
	}

}
