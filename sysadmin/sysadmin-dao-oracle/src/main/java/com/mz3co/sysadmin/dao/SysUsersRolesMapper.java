package com.mz3co.sysadmin.dao;

import com.mz3co.sysadmin.model.SysUsersRoles;
import com.mz3co.sysadmin.model.SysUsersRolesExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface SysUsersRolesMapper {
    int countByExample(SysUsersRolesExample example);

    int deleteByExample(SysUsersRolesExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(SysUsersRoles record);

    int insertSelective(SysUsersRoles record);

    List<SysUsersRoles> selectByExample(SysUsersRolesExample example);

    SysUsersRoles selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") SysUsersRoles record, @Param("example") SysUsersRolesExample example);

    int updateByExample(@Param("record") SysUsersRoles record, @Param("example") SysUsersRolesExample example);

    int updateByPrimaryKeySelective(SysUsersRoles record);

    int updateByPrimaryKey(SysUsersRoles record);
}