package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.MonthAccount;

public interface MonthAccountMapperEx {
	
	int insertSelectiveAndGetId(MonthAccount record);

}
