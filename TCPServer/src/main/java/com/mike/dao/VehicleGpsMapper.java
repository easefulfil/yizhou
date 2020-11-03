package com.mike.dao;

import com.mike.model.VehicleGps;
import com.mike.model.VehicleGpsExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface VehicleGpsMapper {
    int countByExample(VehicleGpsExample example);

    int deleteByExample(VehicleGpsExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(VehicleGps record);

    int insertSelective(VehicleGps record);

    List<VehicleGps> selectByExample(VehicleGpsExample example);

    VehicleGps selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") VehicleGps record, @Param("example") VehicleGpsExample example);

    int updateByExample(@Param("record") VehicleGps record, @Param("example") VehicleGpsExample example);

    int updateByPrimaryKeySelective(VehicleGps record);

    int updateByPrimaryKey(VehicleGps record);
}