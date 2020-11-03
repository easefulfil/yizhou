package com.mz3co.sysadmin.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.mz3co.sysadmin.model.SysCustomer;
import com.mz3co.sysadmin.model.SysCustomerExample;

public interface SysCustomerMapper {
	
	int insertSelectiveAndGetId(SysCustomer customer);
	
    int countByExample(SysCustomerExample example);

    int deleteByExample(SysCustomerExample example);

    int deleteByPrimaryKey(Integer customerId);

    int insert(SysCustomer record);

    int insertSelective(SysCustomer record);

    List<SysCustomer> selectByExample(SysCustomerExample example);

    SysCustomer selectByPrimaryKey(Integer customerId);

    int updateByExampleSelective(@Param("record") SysCustomer record, @Param("example") SysCustomerExample example);

    int updateByExample(@Param("record") SysCustomer record, @Param("example") SysCustomerExample example);

    int updateByPrimaryKeySelective(SysCustomer record);

    int updateByPrimaryKey(SysCustomer record);
}