package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.FrozenVehicleTask;
import com.mz3co.fleet.dataaccess.model.FrozenVehicleTaskExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface FrozenVehicleTaskMapper {
    int countByExample(FrozenVehicleTaskExample example);

    int deleteByExample(FrozenVehicleTaskExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(FrozenVehicleTask record);

    int insertSelective(FrozenVehicleTask record);

    List<FrozenVehicleTask> selectByExample(FrozenVehicleTaskExample example);

    FrozenVehicleTask selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") FrozenVehicleTask record, @Param("example") FrozenVehicleTaskExample example);

    int updateByExample(@Param("record") FrozenVehicleTask record, @Param("example") FrozenVehicleTaskExample example);

    int updateByPrimaryKeySelective(FrozenVehicleTask record);

    int updateByPrimaryKey(FrozenVehicleTask record);
}