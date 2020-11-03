package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.MileagePrice;
import com.mz3co.fleet.dataaccess.model.MileagePriceExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface MileagePriceMapper {
    int countByExample(MileagePriceExample example);

    int deleteByExample(MileagePriceExample example);

    int deleteByPrimaryKey(Long id);

    int insert(MileagePrice record);

    int insertSelective(MileagePrice record);

    List<MileagePrice> selectByExample(MileagePriceExample example);

    MileagePrice selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("record") MileagePrice record, @Param("example") MileagePriceExample example);

    int updateByExample(@Param("record") MileagePrice record, @Param("example") MileagePriceExample example);

    int updateByPrimaryKeySelective(MileagePrice record);

    int updateByPrimaryKey(MileagePrice record);
}