package com.mz3co.sysadmin.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.mz3co.sysadmin.model.SysEmployee;
import com.mz3co.sysadmin.model.SysEmployeeExample;

public interface SysEmployeeMapper {
	int insertSelectiveAndGetId(SysEmployee employee);
	
    int countByExample(SysEmployeeExample example);

    int deleteByExample(SysEmployeeExample example);

    int deleteByPrimaryKey(Integer employeeId);

    int insert(SysEmployee record);

    int insertSelective(SysEmployee record);

    List<SysEmployee> selectByExample(SysEmployeeExample example);

    SysEmployee selectByPrimaryKey(Integer employeeId);

    int updateByExampleSelective(@Param("record") SysEmployee record, @Param("example") SysEmployeeExample example);

    int updateByExample(@Param("record") SysEmployee record, @Param("example") SysEmployeeExample example);

    int updateByPrimaryKeySelective(SysEmployee record);

    int updateByPrimaryKey(SysEmployee record);
}