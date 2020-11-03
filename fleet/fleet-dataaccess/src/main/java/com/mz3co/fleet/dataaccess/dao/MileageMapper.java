package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.Mileage;
import com.mz3co.fleet.dataaccess.model.MileageExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface MileageMapper {
    int countByExample(MileageExample example);

    int deleteByExample(MileageExample example);

    int deleteByPrimaryKey(Long id);

    int insert(Mileage record);

    int insertSelective(Mileage record);

    List<Mileage> selectByExample(MileageExample example);

    Mileage selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("record") Mileage record, @Param("example") MileageExample example);

    int updateByExample(@Param("record") Mileage record, @Param("example") MileageExample example);

    int updateByPrimaryKeySelective(Mileage record);

    int updateByPrimaryKey(Mileage record);
}