package com.mz3co.fleet.admin.excelMapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.mz3co.fleet.admin.excelModel.ContainerEProfitDTO;

public interface ContainerEProfitMapper {

    List<ContainerEProfitDTO> getContainerEProfit(@Param("startDate") String startDate,
            @Param("endDate") String endDate,
            @Param("check") String check,
            @Param("clientId") String clientId,
            @Param("businessType") String businessType);
    
    
    List<ContainerEProfitDTO> getContainerEProfit_Carry(@Param("startDate") String startDate,
            @Param("endDate") String endDate,
            @Param("check") String check,
            @Param("clientId") String clientId,
            @Param("businessType") String businessType);
}
