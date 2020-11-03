package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.Van;
import com.mz3co.fleet.dataaccess.model.VanExample;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

public interface VanMapper {
    int countByExample(VanExample example);

    int deleteByExample(VanExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(Van record);

    int insertSelective(Van record);

    List<Van> selectByExample(VanExample example);

    Van selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") Van record, @Param("example") VanExample example);

    int updateByExample(@Param("record") Van record, @Param("example") VanExample example);

    int updateByPrimaryKeySelective(Van record);

    int updateByPrimaryKey(Van record);

    BigDecimal selectMaxBusinessId();

    BigDecimal selectMaxId();
}