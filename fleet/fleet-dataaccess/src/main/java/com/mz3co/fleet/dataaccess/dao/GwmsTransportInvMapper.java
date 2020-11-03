package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.GwmsTransportInv;
import com.mz3co.fleet.dataaccess.model.GwmsTransportInvExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface GwmsTransportInvMapper {
    int countByExample(GwmsTransportInvExample example);

    int deleteByExample(GwmsTransportInvExample example);

    int deleteByPrimaryKey(BigDecimal invId);

    int insert(GwmsTransportInv record);

    int insertSelective(GwmsTransportInv record);

    List<GwmsTransportInv> selectByExample(GwmsTransportInvExample example);

    GwmsTransportInv selectByPrimaryKey(BigDecimal invId);

    int updateByExampleSelective(@Param("record") GwmsTransportInv record, @Param("example") GwmsTransportInvExample example);

    int updateByExample(@Param("record") GwmsTransportInv record, @Param("example") GwmsTransportInvExample example);

    int updateByPrimaryKeySelective(GwmsTransportInv record);

    int updateByPrimaryKey(GwmsTransportInv record);
}