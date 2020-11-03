package com.mz3co.fleet.dataaccess.dao;

import java.math.BigDecimal;
import java.util.List;

import com.mz3co.fleet.dataaccess.model.Container;

public interface CustomContainerMapper {
	
	List<Container> selectByDriverTel(BigDecimal tel);
	
	
	List<Container> selectByBillNo(String billNo);

}
