package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.RepairAccessory;
import com.mz3co.fleet.dataaccess.model.RepairAccessoryExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface RepairAccessoryMapper {
    int countByExample(RepairAccessoryExample example);

    int deleteByExample(RepairAccessoryExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(RepairAccessory record);

    int insertSelective(RepairAccessory record);

    List<RepairAccessory> selectByExample(RepairAccessoryExample example);

    RepairAccessory selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") RepairAccessory record, @Param("example") RepairAccessoryExample example);

    int updateByExample(@Param("record") RepairAccessory record, @Param("example") RepairAccessoryExample example);

    int updateByPrimaryKeySelective(RepairAccessory record);

    int updateByPrimaryKey(RepairAccessory record);
}