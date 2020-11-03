package com.mz3co.fleet.ws.manager;

public interface DriverManager {
	
	public boolean bandingWXOpendIdByPhone(String phoneNumber,String openId);
	
	public boolean delWXOpendIdByPhone(String phoneNumber,String openId);

}
