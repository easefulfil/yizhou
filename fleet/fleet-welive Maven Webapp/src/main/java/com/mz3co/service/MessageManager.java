package com.mz3co.service;

import net.sf.json.JSONObject;

public interface MessageManager {
	
	public JSONObject sendMessage(String phone, String content);
}
