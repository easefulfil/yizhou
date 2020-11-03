package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.ContainerCarry;
import com.mz3co.fleet.dataaccess.model.ContainerCarryExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface ContainerCarryMapper {
    int countByExample(ContainerCarryExample example);

    int deleteByExample(ContainerCarryExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(ContainerCarry record);

    int insertSelective(ContainerCarry record);

    List<ContainerCarry> selectByExample(ContainerCarryExample example);

    ContainerCarry selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") ContainerCarry record, @Param("example") ContainerCarryExample example);

    int updateByExample(@Param("record") ContainerCarry record, @Param("example") ContainerCarryExample example);

    int updateByPrimaryKeySelective(ContainerCarry record);

    int updateByPrimaryKey(ContainerCarry record);
}