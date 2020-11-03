package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.BulkVehicle;
import com.mz3co.fleet.dataaccess.model.BulkVehicleExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface BulkVehicleMapper {
    int countByExample(BulkVehicleExample example);

    int deleteByExample(BulkVehicleExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(BulkVehicle record);

    int insertSelective(BulkVehicle record);

    List<BulkVehicle> selectByExample(BulkVehicleExample example);

    BulkVehicle selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") BulkVehicle record, @Param("example") BulkVehicleExample example);

    int updateByExample(@Param("record") BulkVehicle record, @Param("example") BulkVehicleExample example);

    int updateByPrimaryKeySelective(BulkVehicle record);

    int updateByPrimaryKey(BulkVehicle record);

    BigDecimal selectMaxId();
}