package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.GwmsTransportTaskDetail;
import com.mz3co.fleet.dataaccess.model.GwmsTransportTaskDetailExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface GwmsTransportTaskDetailMapper {
    int countByExample(GwmsTransportTaskDetailExample example);

    int deleteByExample(GwmsTransportTaskDetailExample example);

    int deleteByPrimaryKey(BigDecimal taskDetailId);

    int insert(GwmsTransportTaskDetail record);

    int insertSelective(GwmsTransportTaskDetail record);

    List<GwmsTransportTaskDetail> selectByExample(GwmsTransportTaskDetailExample example);

    GwmsTransportTaskDetail selectByPrimaryKey(BigDecimal taskDetailId);

    int updateByExampleSelective(@Param("record") GwmsTransportTaskDetail record, @Param("example") GwmsTransportTaskDetailExample example);

    int updateByExample(@Param("record") GwmsTransportTaskDetail record, @Param("example") GwmsTransportTaskDetailExample example);

    int updateByPrimaryKeySelective(GwmsTransportTaskDetail record);

    int updateByPrimaryKey(GwmsTransportTaskDetail record);
}