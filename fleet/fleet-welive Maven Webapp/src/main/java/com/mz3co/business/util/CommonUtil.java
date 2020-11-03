package com.mz3co.business.util;

import com.mz3co.pojo.AccessToken;

public class CommonUtil {
	
	public static String IP_OR_DNS = "60.190.26.162/fleet-welive";
	
	//任务接收的最大时间间隔
	public static long INTERVAL_TIME_OF_RECEIVE_TASK = 1000 * 60 *60;//1小时
	
	//回复箱单最大时间间隔
	public static long INTERVAL_TIME_OF_REPLY_CONTAINERNO = 1000 * 60 *60 *24;//1天
	
	//发送模板消息URL
	public static String POST_URL = "https://api.weixin.qq.com/cgi-bin/message/template/send?access_token=ACCESS_TOKEN";

	//任务接收的URL
	public static String RECEIVE_TASK_URL = "http://60.190.26.162/fleet-welive/container/receiveTask.do?sendTimeStamp=TIME_STAMP&phone=PHONE&businessId=BUSINESS_ID";

	//任务模板消息ID 司机接单提醒
	public static String DRIVER_TASK_TEMPLATEMESSAGE_ID = "PyRZciAp0nIGSNE2H1U97ju2AmR596MKra4g3n-XO2M";

	//任务模板消息ID 车辆年检提醒
	public static String VEHICLE_YEARLY_INSPECTION_ID = "SFc1wOLoNA3PLPGCrfEtbxrqnm6q5VUnBuUNrNQyCrw";
	
	//任务模板消息ID 司机驾驶证到期提醒
	public static String QUALIFICATION_INSPRCTION_ID = "OIu84RZe4drAFDoHiH83qtbQun_f1r9bwf9VKx5ObLc";
	
	//任务模板消息ID 司机从业资格证到期提醒
	public static String LICENSE_INSPRCTION_ID = "vRDnXsB8sFHhHUR4goRtd3Y7fsecnsg9I4d21AfQe2o";
	
	public static String  appid ="wx525aa2cfa9344820";
	
	public static String appsecret ="18058a2a7c99614b8ab5926a7983e591";

	public static AccessToken accessToken = null;
	
	public static String[] VEHICLE_STATUS = { "空车", "装货中", "运输中", "卸货中", "返程" };

}
