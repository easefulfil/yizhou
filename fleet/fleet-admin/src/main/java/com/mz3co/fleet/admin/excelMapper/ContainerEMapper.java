package com.mz3co.fleet.admin.excelMapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.mz3co.fleet.admin.excelModel.ContainerE;
import com.mz3co.fleet.admin.excelModel.ContainerE2;

public interface ContainerEMapper {

    List<ContainerE> getContainerE(@Param("startDate") String startDate,
            @Param("endDate") String endDate,
            @Param("clientId") String clientId,
            @Param("inOrOut") String inOrOut,
            @Param("check") String check,
            @Param("businessType") String businessType);
    List<ContainerE2> getContainerE2(@Param("startDate") String startDate,
            @Param("endDate") String endDate,
    		@Param("clientId") String clientId);
}
