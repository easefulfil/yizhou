package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.WinxinAccount;
import com.mz3co.fleet.dataaccess.model.WinxinAccountExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface WinxinAccountMapper {
    int countByExample(WinxinAccountExample example);

    int deleteByExample(WinxinAccountExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(WinxinAccount record);

    int insertSelective(WinxinAccount record);

    List<WinxinAccount> selectByExample(WinxinAccountExample example);

    WinxinAccount selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") WinxinAccount record, @Param("example") WinxinAccountExample example);

    int updateByExample(@Param("record") WinxinAccount record, @Param("example") WinxinAccountExample example);

    int updateByPrimaryKeySelective(WinxinAccount record);

    int updateByPrimaryKey(WinxinAccount record);
}