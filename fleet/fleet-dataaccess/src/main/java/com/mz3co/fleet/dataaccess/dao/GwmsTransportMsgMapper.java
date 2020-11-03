package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.GwmsTransportMsg;
import com.mz3co.fleet.dataaccess.model.GwmsTransportMsgExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface GwmsTransportMsgMapper {
    int countByExample(GwmsTransportMsgExample example);

    int deleteByExample(GwmsTransportMsgExample example);

    int deleteByPrimaryKey(BigDecimal msgId);

    int insert(GwmsTransportMsg record);

    int insertSelective(GwmsTransportMsg record);

    List<GwmsTransportMsg> selectByExample(GwmsTransportMsgExample example);

    GwmsTransportMsg selectByPrimaryKey(BigDecimal msgId);

    int updateByExampleSelective(@Param("record") GwmsTransportMsg record, @Param("example") GwmsTransportMsgExample example);

    int updateByExample(@Param("record") GwmsTransportMsg record, @Param("example") GwmsTransportMsgExample example);

    int updateByPrimaryKeySelective(GwmsTransportMsg record);

    int updateByPrimaryKey(GwmsTransportMsg record);
}