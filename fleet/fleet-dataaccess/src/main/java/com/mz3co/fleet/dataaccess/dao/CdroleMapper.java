package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.Cdrole;
import com.mz3co.fleet.dataaccess.model.CdroleExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface CdroleMapper {
    int countByExample(CdroleExample example);

    int deleteByExample(CdroleExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(Cdrole record);

    int insertSelective(Cdrole record);

    List<Cdrole> selectByExample(CdroleExample example);

    Cdrole selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") Cdrole record, @Param("example") CdroleExample example);

    int updateByExample(@Param("record") Cdrole record, @Param("example") CdroleExample example);

    int updateByPrimaryKeySelective(Cdrole record);

    int updateByPrimaryKey(Cdrole record);
}