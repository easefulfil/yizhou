package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.MileageDictionary;
import com.mz3co.fleet.dataaccess.model.MileageDictionaryExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface MileageDictionaryMapper {
    int countByExample(MileageDictionaryExample example);

    int deleteByExample(MileageDictionaryExample example);

    int deleteByPrimaryKey(Long id);

    int insert(MileageDictionary record);

    int insertSelective(MileageDictionary record);

    List<MileageDictionary> selectByExample(MileageDictionaryExample example);

    MileageDictionary selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("record") MileageDictionary record, @Param("example") MileageDictionaryExample example);

    int updateByExample(@Param("record") MileageDictionary record, @Param("example") MileageDictionaryExample example);

    int updateByPrimaryKeySelective(MileageDictionary record);

    int updateByPrimaryKey(MileageDictionary record);
}