package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.Cdresources;
import com.mz3co.fleet.dataaccess.model.CdresourcesExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface CdresourcesMapper {
    int countByExample(CdresourcesExample example);

    int deleteByExample(CdresourcesExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(Cdresources record);

    int insertSelective(Cdresources record);

    List<Cdresources> selectByExample(CdresourcesExample example);

    Cdresources selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") Cdresources record, @Param("example") CdresourcesExample example);

    int updateByExample(@Param("record") Cdresources record, @Param("example") CdresourcesExample example);

    int updateByPrimaryKeySelective(Cdresources record);

    int updateByPrimaryKey(Cdresources record);
}