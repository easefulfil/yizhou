package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.VendorRepfactory;
import com.mz3co.fleet.dataaccess.model.VendorRepfactoryExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface VendorRepfactoryMapper {
    int countByExample(VendorRepfactoryExample example);

    int deleteByExample(VendorRepfactoryExample example);

    int deleteByPrimaryKey(BigDecimal id);

    int insert(VendorRepfactory record);

    int insertSelective(VendorRepfactory record);

    List<VendorRepfactory> selectByExample(VendorRepfactoryExample example);

    VendorRepfactory selectByPrimaryKey(BigDecimal id);

    int updateByExampleSelective(@Param("record") VendorRepfactory record, @Param("example") VendorRepfactoryExample example);

    int updateByExample(@Param("record") VendorRepfactory record, @Param("example") VendorRepfactoryExample example);

    int updateByPrimaryKeySelective(VendorRepfactory record);

    int updateByPrimaryKey(VendorRepfactory record);
}