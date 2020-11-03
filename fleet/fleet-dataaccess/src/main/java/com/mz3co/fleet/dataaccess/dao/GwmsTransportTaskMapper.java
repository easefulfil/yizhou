package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.GwmsTransportTask;
import com.mz3co.fleet.dataaccess.model.GwmsTransportTaskExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface GwmsTransportTaskMapper {
    int countByExample(GwmsTransportTaskExample example);

    int deleteByExample(GwmsTransportTaskExample example);

    int deleteByPrimaryKey(BigDecimal taskId);

    int insert(GwmsTransportTask record);

    int insertSelective(GwmsTransportTask record);

    List<GwmsTransportTask> selectByExample(GwmsTransportTaskExample example);

    GwmsTransportTask selectByPrimaryKey(BigDecimal taskId);

    int updateByExampleSelective(@Param("record") GwmsTransportTask record, @Param("example") GwmsTransportTaskExample example);

    int updateByExample(@Param("record") GwmsTransportTask record, @Param("example") GwmsTransportTaskExample example);

    int updateByPrimaryKeySelective(GwmsTransportTask record);

    int updateByPrimaryKey(GwmsTransportTask record);
}