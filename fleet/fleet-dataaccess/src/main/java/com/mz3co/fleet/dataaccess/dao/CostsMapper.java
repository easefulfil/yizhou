package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.Costs;
import com.mz3co.fleet.dataaccess.model.CostsExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface CostsMapper {
    int countByExample(CostsExample example);

    int deleteByExample(CostsExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(Costs record);

    int insertSelective(Costs record);

    List<Costs> selectByExample(CostsExample example);

    Costs selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") Costs record, @Param("example") CostsExample example);

    int updateByExample(@Param("record") Costs record, @Param("example") CostsExample example);

    int updateByPrimaryKeySelective(Costs record);

    int updateByPrimaryKey(Costs record);
}