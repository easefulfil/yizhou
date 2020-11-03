package com.mz3co.sysadmin.dao;

import com.mz3co.sysadmin.model.SysRolesResources;
import com.mz3co.sysadmin.model.SysRolesResourcesExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface SysRolesResourcesMapper {
    int countByExample(SysRolesResourcesExample example);

    int deleteByExample(SysRolesResourcesExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(SysRolesResources record);

    int insertSelective(SysRolesResources record);

    List<SysRolesResources> selectByExample(SysRolesResourcesExample example);

    SysRolesResources selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") SysRolesResources record, @Param("example") SysRolesResourcesExample example);

    int updateByExample(@Param("record") SysRolesResources record, @Param("example") SysRolesResourcesExample example);

    int updateByPrimaryKeySelective(SysRolesResources record);

    int updateByPrimaryKey(SysRolesResources record);
}