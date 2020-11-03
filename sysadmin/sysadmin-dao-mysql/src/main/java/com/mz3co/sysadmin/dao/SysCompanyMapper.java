package com.mz3co.sysadmin.dao;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.mz3co.sysadmin.model.SysCompany;
import com.mz3co.sysadmin.model.SysCompanyExample;

public interface SysCompanyMapper {

	int insertSelectiveAndGetId(SysCompany company);
	
    int countByExample(SysCompanyExample example);

    int deleteByExample(SysCompanyExample example);

    int deleteByPrimaryKey(Integer companyId);

    int insert(SysCompany record);

    int insertSelective(SysCompany record);

    List<SysCompany> selectByExample(SysCompanyExample example);

    SysCompany selectByPrimaryKey(Integer companyId);

    int updateByExampleSelective(@Param("record") SysCompany record, @Param("example") SysCompanyExample example);

    int updateByExample(@Param("record") SysCompany record, @Param("example") SysCompanyExample example);

    int updateByPrimaryKeySelective(SysCompany record);

    int updateByPrimaryKey(SysCompany record);
}