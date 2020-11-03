package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.GwmsTransportInvLog;
import com.mz3co.fleet.dataaccess.model.GwmsTransportInvLogExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface GwmsTransportInvLogMapper {
    int countByExample(GwmsTransportInvLogExample example);

    int deleteByExample(GwmsTransportInvLogExample example);

    int insert(GwmsTransportInvLog record);

    int insertSelective(GwmsTransportInvLog record);

    List<GwmsTransportInvLog> selectByExample(GwmsTransportInvLogExample example);

    int updateByExampleSelective(@Param("record") GwmsTransportInvLog record, @Param("example") GwmsTransportInvLogExample example);

    int updateByExample(@Param("record") GwmsTransportInvLog record, @Param("example") GwmsTransportInvLogExample example);
}