package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.CodeLibrary;
import com.mz3co.fleet.dataaccess.model.CodeLibraryExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface CodeLibraryMapper {
    int countByExample(CodeLibraryExample example);

    int deleteByExample(CodeLibraryExample example);

    int deleteByPrimaryKey(BigDecimal codeId);

    int insert(CodeLibrary record);

    int insertSelective(CodeLibrary record);

    List<CodeLibrary> selectByExample(CodeLibraryExample example);

    CodeLibrary selectByPrimaryKey(BigDecimal codeId);

    int updateByExampleSelective(@Param("record") CodeLibrary record, @Param("example") CodeLibraryExample example);

    int updateByExample(@Param("record") CodeLibrary record, @Param("example") CodeLibraryExample example);

    int updateByPrimaryKeySelective(CodeLibrary record);

    int updateByPrimaryKey(CodeLibrary record);
}