package com.mz3co.fleet.admin.service;

import java.util.Map;

import com.mz3co.fleet.dataaccess.model.AccessoryOther;

public interface AccessoryOtherService {
	public Boolean insert(AccessoryOther accessoryOther);

	public Map<String, Object> getAccessoryOtherByPage(
			AccessoryOther accessoryOther, Integer pageSize, Integer pageNow);
}
