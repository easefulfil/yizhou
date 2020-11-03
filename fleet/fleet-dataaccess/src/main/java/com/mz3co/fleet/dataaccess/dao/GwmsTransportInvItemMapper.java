package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.GwmsTransportInvItem;
import com.mz3co.fleet.dataaccess.model.GwmsTransportInvItemExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface GwmsTransportInvItemMapper {
    int countByExample(GwmsTransportInvItemExample example);

    int deleteByExample(GwmsTransportInvItemExample example);

    int deleteByPrimaryKey(BigDecimal invItemId);

    int insert(GwmsTransportInvItem record);

    int insertSelective(GwmsTransportInvItem record);

    List<GwmsTransportInvItem> selectByExample(GwmsTransportInvItemExample example);

    GwmsTransportInvItem selectByPrimaryKey(BigDecimal invItemId);

    int updateByExampleSelective(@Param("record") GwmsTransportInvItem record, @Param("example") GwmsTransportInvItemExample example);

    int updateByExample(@Param("record") GwmsTransportInvItem record, @Param("example") GwmsTransportInvItemExample example);

    int updateByPrimaryKeySelective(GwmsTransportInvItem record);

    int updateByPrimaryKey(GwmsTransportInvItem record);
}