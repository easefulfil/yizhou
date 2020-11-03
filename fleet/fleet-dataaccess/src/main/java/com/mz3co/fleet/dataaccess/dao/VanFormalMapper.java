package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.VanFormal;
import com.mz3co.fleet.dataaccess.model.VanFormalExample;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

public interface VanFormalMapper extends FleetBaseMapper{
    int countByExample(VanFormalExample example);

    int deleteByExample(VanFormalExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(VanFormal record);

    int insertSelective(VanFormal record);

    List<VanFormal> selectByExample(VanFormalExample example);

    VanFormal selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") VanFormal record, @Param("example") VanFormalExample example);

    int updateByExample(@Param("record") VanFormal record, @Param("example") VanFormalExample example);

    int updateByPrimaryKeySelective(VanFormal record);

    int updateByPrimaryKey(VanFormal record);
}