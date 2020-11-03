package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.MonthAccount;
import com.mz3co.fleet.dataaccess.model.MonthAccountExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface MonthAccountMapper {
    int countByExample(MonthAccountExample example);

    int deleteByExample(MonthAccountExample example);

    int deleteByPrimaryKey(Long id);

    int insert(MonthAccount record);

    int insertSelective(MonthAccount record);

    List<MonthAccount> selectByExample(MonthAccountExample example);

    MonthAccount selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("record") MonthAccount record, @Param("example") MonthAccountExample example);

    int updateByExample(@Param("record") MonthAccount record, @Param("example") MonthAccountExample example);

    int updateByPrimaryKeySelective(MonthAccount record);

    int updateByPrimaryKey(MonthAccount record);
}