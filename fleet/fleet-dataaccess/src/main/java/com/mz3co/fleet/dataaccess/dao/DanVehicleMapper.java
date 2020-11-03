package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.DanVehicle;
import com.mz3co.fleet.dataaccess.model.DanVehicleExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface DanVehicleMapper {
    int countByExample(DanVehicleExample example);

    int deleteByExample(DanVehicleExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(DanVehicle record);

    int insertSelective(DanVehicle record);

    List<DanVehicle> selectByExample(DanVehicleExample example);

    DanVehicle selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") DanVehicle record, @Param("example") DanVehicleExample example);

    int updateByExample(@Param("record") DanVehicle record, @Param("example") DanVehicleExample example);

    int updateByPrimaryKeySelective(DanVehicle record);

    int updateByPrimaryKey(DanVehicle record);

    BigDecimal selectMaxId();
}