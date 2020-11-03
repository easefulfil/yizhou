package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.BulkVehicleFormal;
import com.mz3co.fleet.dataaccess.model.BulkVehicleFormalExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface BulkVehicleFormalMapper {
    int countByExample(BulkVehicleFormalExample example);

    int deleteByExample(BulkVehicleFormalExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(BulkVehicleFormal record);

    int insertSelective(BulkVehicleFormal record);

    List<BulkVehicleFormal> selectByExample(BulkVehicleFormalExample example);

    BulkVehicleFormal selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") BulkVehicleFormal record, @Param("example") BulkVehicleFormalExample example);

    int updateByExample(@Param("record") BulkVehicleFormal record, @Param("example") BulkVehicleFormalExample example);

    int updateByPrimaryKeySelective(BulkVehicleFormal record);

    int updateByPrimaryKey(BulkVehicleFormal record);

    BigDecimal selectMaxId();
}