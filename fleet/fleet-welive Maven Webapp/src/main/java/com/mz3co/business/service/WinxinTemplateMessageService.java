package com.mz3co.business.service;

import net.sf.json.JSONArray;

public interface WinxinTemplateMessageService {
	
	
	public JSONArray sendTaskToDriver(String content,String employeeName);
	public JSONArray sendVehicleYearlyInspection(String content);
	public JSONArray sendLicenseInspection(String content);
	public JSONArray sendQualificationInspection(String content);
}
