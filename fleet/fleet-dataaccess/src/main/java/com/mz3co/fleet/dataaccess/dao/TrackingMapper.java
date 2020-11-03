package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.Tracking;
import com.mz3co.fleet.dataaccess.model.TrackingExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface TrackingMapper {
    int countByExample(TrackingExample example);

    int deleteByExample(TrackingExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(Tracking record);

    int insertSelective(Tracking record);

    List<Tracking> selectByExample(TrackingExample example);

    Tracking selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") Tracking record, @Param("example") TrackingExample example);

    int updateByExample(@Param("record") Tracking record, @Param("example") TrackingExample example);

    int updateByPrimaryKeySelective(Tracking record);

    int updateByPrimaryKey(Tracking record);
}