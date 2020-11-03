package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.Smenu;
import com.mz3co.fleet.dataaccess.model.SmenuExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface SmenuMapper {
    int countByExample(SmenuExample example);

    int deleteByExample(SmenuExample example);

    int deleteByPrimaryKey(String id);

    int insert(Smenu record);

    int insertSelective(Smenu record);

    List<Smenu> selectByExample(SmenuExample example);

    Smenu selectByPrimaryKey(String id);

    int updateByExampleSelective(@Param("record") Smenu record, @Param("example") SmenuExample example);

    int updateByExample(@Param("record") Smenu record, @Param("example") SmenuExample example);

    int updateByPrimaryKeySelective(Smenu record);

    int updateByPrimaryKey(Smenu record);
}