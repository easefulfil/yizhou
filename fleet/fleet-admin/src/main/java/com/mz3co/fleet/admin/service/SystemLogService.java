package com.mz3co.fleet.admin.service;

import java.util.Map;

import com.mz3co.fleet.dataaccess.model.Logs;

public interface SystemLogService {
	public Logs getByPrimaryKey(Long Id);
	public Map<String, Object> getSystemLogByPage(Logs systemLog, Integer pageSize,
			Integer pageNow);

}
