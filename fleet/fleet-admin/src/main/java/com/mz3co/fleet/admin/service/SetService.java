package com.mz3co.fleet.admin.service;

import java.util.Map;

import net.sf.json.JSONObject;

public interface SetService {

	public boolean setSystemConfig(Map setting,String fileName);
	public JSONObject getSystemConfig(String fileName);
}
