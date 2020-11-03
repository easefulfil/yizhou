package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.AccessoryOther;
import com.mz3co.fleet.dataaccess.model.AccessoryOtherExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface AccessoryOtherMapper {
    int countByExample(AccessoryOtherExample example);

    int deleteByExample(AccessoryOtherExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(AccessoryOther record);

    int insertSelective(AccessoryOther record);

    List<AccessoryOther> selectByExample(AccessoryOtherExample example);

    AccessoryOther selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") AccessoryOther record, @Param("example") AccessoryOtherExample example);

    int updateByExample(@Param("record") AccessoryOther record, @Param("example") AccessoryOtherExample example);

    int updateByPrimaryKeySelective(AccessoryOther record);

    int updateByPrimaryKey(AccessoryOther record);
}