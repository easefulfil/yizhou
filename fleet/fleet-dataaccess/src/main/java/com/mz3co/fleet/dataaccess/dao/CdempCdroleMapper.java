package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.CdempCdrole;
import com.mz3co.fleet.dataaccess.model.CdempCdroleExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface CdempCdroleMapper {
    int countByExample(CdempCdroleExample example);

    int deleteByExample(CdempCdroleExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(CdempCdrole record);

    int insertSelective(CdempCdrole record);

    List<CdempCdrole> selectByExample(CdempCdroleExample example);

    CdempCdrole selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") CdempCdrole record, @Param("example") CdempCdroleExample example);

    int updateByExample(@Param("record") CdempCdrole record, @Param("example") CdempCdroleExample example);

    int updateByPrimaryKeySelective(CdempCdrole record);

    int updateByPrimaryKey(CdempCdrole record);
}