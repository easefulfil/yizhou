package com.mz3co.sysadmin.dao;

import com.mz3co.sysadmin.model.SysOrganizationStructure;
import com.mz3co.sysadmin.model.SysOrganizationStructureExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface SysOrganizationStructureMapper {
    int countByExample(SysOrganizationStructureExample example);

    int deleteByExample(SysOrganizationStructureExample example);

    int deleteByPrimaryKey(BigDecimal osId);

    int insert(SysOrganizationStructure record);

    int insertSelective(SysOrganizationStructure record);

    List<SysOrganizationStructure> selectByExample(SysOrganizationStructureExample example);

    SysOrganizationStructure selectByPrimaryKey(BigDecimal osId);

    int updateByExampleSelective(@Param("record") SysOrganizationStructure record, @Param("example") SysOrganizationStructureExample example);

    int updateByExample(@Param("record") SysOrganizationStructure record, @Param("example") SysOrganizationStructureExample example);

    int updateByPrimaryKeySelective(SysOrganizationStructure record);

    int updateByPrimaryKey(SysOrganizationStructure record);
}