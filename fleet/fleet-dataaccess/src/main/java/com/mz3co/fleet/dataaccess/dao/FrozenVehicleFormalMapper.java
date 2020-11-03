package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.FrozenVehicleFormal;
import com.mz3co.fleet.dataaccess.model.FrozenVehicleFormalExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface FrozenVehicleFormalMapper {
    int countByExample(FrozenVehicleFormalExample example);

    int deleteByExample(FrozenVehicleFormalExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(FrozenVehicleFormal record);

    int insertSelective(FrozenVehicleFormal record);

    List<FrozenVehicleFormal> selectByExample(FrozenVehicleFormalExample example);

    FrozenVehicleFormal selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") FrozenVehicleFormal record, @Param("example") FrozenVehicleFormalExample example);

    int updateByExample(@Param("record") FrozenVehicleFormal record, @Param("example") FrozenVehicleFormalExample example);

    int updateByPrimaryKeySelective(FrozenVehicleFormal record);

    int updateByPrimaryKey(FrozenVehicleFormal record);
}