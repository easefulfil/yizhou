package com.mz3co.sysadmin.service;

import java.util.List;
import java.util.Map;

import com.mz3co.sysadmin.model.SysLog;

public interface SysLogService {
	
	public List<SysLog> getLogs(String keys);
	
	public Map<String, Object>getLogsByPage(String keys,Integer pageSize,Integer pageIndex);
	

}

	

