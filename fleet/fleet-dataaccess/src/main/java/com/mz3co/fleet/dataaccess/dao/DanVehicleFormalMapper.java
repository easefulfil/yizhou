package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.DanVehicleFormal;
import com.mz3co.fleet.dataaccess.model.DanVehicleFormalExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface DanVehicleFormalMapper {
    int countByExample(DanVehicleFormalExample example);

    int deleteByExample(DanVehicleFormalExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(DanVehicleFormal record);

    int insertSelective(DanVehicleFormal record);

    List<DanVehicleFormal> selectByExample(DanVehicleFormalExample example);

    DanVehicleFormal selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") DanVehicleFormal record, @Param("example") DanVehicleFormalExample example);

    int updateByExample(@Param("record") DanVehicleFormal record, @Param("example") DanVehicleFormalExample example);

    int updateByPrimaryKeySelective(DanVehicleFormal record);

    int updateByPrimaryKey(DanVehicleFormal record);

    BigDecimal selectMaxId();
}