package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.VanTask;
import com.mz3co.fleet.dataaccess.model.VanTaskExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface VanTaskMapper {
    int countByExample(VanTaskExample example);

    int deleteByExample(VanTaskExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(VanTask record);

    int insertSelective(VanTask record);

    List<VanTask> selectByExample(VanTaskExample example);

    VanTask selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") VanTask record, @Param("example") VanTaskExample example);

    int updateByExample(@Param("record") VanTask record, @Param("example") VanTaskExample example);

    int updateByPrimaryKeySelective(VanTask record);

    int updateByPrimaryKey(VanTask record);
}