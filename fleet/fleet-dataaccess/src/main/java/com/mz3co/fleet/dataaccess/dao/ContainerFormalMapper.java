package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.ContainerFormal;
import com.mz3co.fleet.dataaccess.model.ContainerFormalExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface ContainerFormalMapper {
    int countByExample(ContainerFormalExample example);

    int deleteByExample(ContainerFormalExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(ContainerFormal record);

    int insertSelective(ContainerFormal record);

    List<ContainerFormal> selectByExample(ContainerFormalExample example);

    ContainerFormal selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") ContainerFormal record, @Param("example") ContainerFormalExample example);

    int updateByExample(@Param("record") ContainerFormal record, @Param("example") ContainerFormalExample example);

    int updateByPrimaryKeySelective(ContainerFormal record);

    int updateByPrimaryKey(ContainerFormal record);
    
    BigDecimal selectMaxId();
}