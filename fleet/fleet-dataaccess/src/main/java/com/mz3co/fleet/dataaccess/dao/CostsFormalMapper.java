package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.CostsFormal;
import com.mz3co.fleet.dataaccess.model.CostsFormalExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface CostsFormalMapper {
    int countByExample(CostsFormalExample example);

    int deleteByExample(CostsFormalExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(CostsFormal record);

    int insertSelective(CostsFormal record);

    List<CostsFormal> selectByExample(CostsFormalExample example);

    CostsFormal selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") CostsFormal record, @Param("example") CostsFormalExample example);

    int updateByExample(@Param("record") CostsFormal record, @Param("example") CostsFormalExample example);

    int updateByPrimaryKeySelective(CostsFormal record);

    int updateByPrimaryKey(CostsFormal record);
}