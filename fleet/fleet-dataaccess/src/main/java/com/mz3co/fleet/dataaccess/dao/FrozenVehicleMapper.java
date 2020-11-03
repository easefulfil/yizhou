package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.FrozenVehicle;
import com.mz3co.fleet.dataaccess.model.FrozenVehicleExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface FrozenVehicleMapper {
    int countByExample(FrozenVehicleExample example);

    int deleteByExample(FrozenVehicleExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(FrozenVehicle record);

    int insertSelective(FrozenVehicle record);

    List<FrozenVehicle> selectByExample(FrozenVehicleExample example);

    FrozenVehicle selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") FrozenVehicle record, @Param("example") FrozenVehicleExample example);

    int updateByExample(@Param("record") FrozenVehicle record, @Param("example") FrozenVehicleExample example);

    int updateByPrimaryKeySelective(FrozenVehicle record);

    int updateByPrimaryKey(FrozenVehicle record);

    BigDecimal selectMaxBusinessId();

    BigDecimal selectMaxId();
}