package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.dataaccess.model.TrackingLogExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface TrackingLogMapper {
    int countByExample(TrackingLogExample example);

    int deleteByExample(TrackingLogExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(TrackingLog record);

    int insertSelective(TrackingLog record);

    List<TrackingLog> selectByExample(TrackingLogExample example);

    TrackingLog selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") TrackingLog record, @Param("example") TrackingLogExample example);

    int updateByExample(@Param("record") TrackingLog record, @Param("example") TrackingLogExample example);

    int updateByPrimaryKeySelective(TrackingLog record);

    int updateByPrimaryKey(TrackingLog record);
}