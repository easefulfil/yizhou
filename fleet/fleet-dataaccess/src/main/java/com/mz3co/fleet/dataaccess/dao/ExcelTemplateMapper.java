package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.ExcelTemplate;
import com.mz3co.fleet.dataaccess.model.ExcelTemplateExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface ExcelTemplateMapper {
    int countByExample(ExcelTemplateExample example);

    int deleteByExample(ExcelTemplateExample example);

    int deleteByPrimaryKey(Long id);

    int insert(ExcelTemplate record);

    int insertSelective(ExcelTemplate record);

    List<ExcelTemplate> selectByExample(ExcelTemplateExample example);

    ExcelTemplate selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("record") ExcelTemplate record, @Param("example") ExcelTemplateExample example);

    int updateByExample(@Param("record") ExcelTemplate record, @Param("example") ExcelTemplateExample example);

    int updateByPrimaryKeySelective(ExcelTemplate record);

    int updateByPrimaryKey(ExcelTemplate record);
}