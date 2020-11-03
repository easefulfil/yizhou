package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.CdroleCdresources;
import com.mz3co.fleet.dataaccess.model.CdroleCdresourcesExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface CdroleCdresourcesMapper {
    int countByExample(CdroleCdresourcesExample example);

    int deleteByExample(CdroleCdresourcesExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(CdroleCdresources record);

    int insertSelective(CdroleCdresources record);

    List<CdroleCdresources> selectByExample(CdroleCdresourcesExample example);

    CdroleCdresources selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") CdroleCdresources record, @Param("example") CdroleCdresourcesExample example);

    int updateByExample(@Param("record") CdroleCdresources record, @Param("example") CdroleCdresourcesExample example);

    int updateByPrimaryKeySelective(CdroleCdresources record);

    int updateByPrimaryKey(CdroleCdresources record);
    List<CdroleCdresources> getResourceByRole(CdroleCdresourcesExample example);
}