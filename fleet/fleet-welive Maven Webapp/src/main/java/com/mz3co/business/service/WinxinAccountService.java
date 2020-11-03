package com.mz3co.business.service;

import java.util.Map;

public interface WinxinAccountService {
	
	/**
	 * 
	 * @author chengxl@cst.zju.edu.cn at 2014年10月29日 
	 * map 参数：String phoneNumber,String openId,String password
	 * @return
	 */
	public String bandingWXOpendIdByPhone(Map<String,String> map);
	
	public String getPhoneByWXOpenId(String wxOpenId);
	
	public boolean delWXOpendIdByPhone(String phoneNumber,String openId,String password);


}
