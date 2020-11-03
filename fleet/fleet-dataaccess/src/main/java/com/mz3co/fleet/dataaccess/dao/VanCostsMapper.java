package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.Costs;
import com.mz3co.fleet.dataaccess.model.VanCosts;
import com.mz3co.fleet.dataaccess.model.VanCostsExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface VanCostsMapper {
    int countByExample(VanCostsExample example);

    int deleteByExample(VanCostsExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(VanCosts record);

    int insertSelective(VanCosts record);

    List<VanCosts> selectByExample(VanCostsExample example);

    VanCosts selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") VanCosts record, @Param("example") VanCostsExample example);

    int updateByExample(@Param("record") VanCosts record, @Param("example") VanCostsExample example);

    int updateByPrimaryKeySelective(VanCosts costs);

    int updateByPrimaryKey(VanCosts record);
}