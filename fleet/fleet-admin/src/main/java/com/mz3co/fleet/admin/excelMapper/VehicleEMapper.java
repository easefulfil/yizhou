package com.mz3co.fleet.admin.excelMapper;

import java.util.List;

import org.apache.ibatis.annotations.Param;

import com.mz3co.fleet.admin.excelModel.VehicleE;

public interface VehicleEMapper {
/*    List<VehicleEDTO> getContainerVehicleE(@Param("startDate") String startDate,
            @Param("endDate") String endDate,
            @Param("clientName") String clientName);*/
    
    List<VehicleE> getVehicleE(@Param("startDate") String startDate,
            @Param("endDate") String endDate,
            @Param("vehicleBelong") String vehicleBelong,
            @Param("check") String check,
            @Param("business") String business,
            @Param("jk") String jk,
            @Param("xc") String xc,
            @Param("sh") String sh,
            @Param("lc") String lc,
            @Param("whp") String whp  );
//    List<VehicleEDTO> getVanVehicleE(@Param("startDate") String startDate,
//            @Param("endDate") String endDate,
//            @Param("clientName") String clientName);
//
//    List<VehicleEDTO> getBulkVehicleVehicleE(@Param("startDate") String startDate,
//            @Param("endDate") String endDate,
//            @Param("clientName") String clientName);
//
//    List<VehicleEDTO> getFrozenVehicleVehicleE(
//            @Param("startDate") String startDate,
//            @Param("endDate") String endDate,
//            @Param("clientName") String clientName);
//
//    List<VehicleEDTO> getDanVehicleVehicleE(@Param("startDate") String startDate,
//            @Param("endDate") String endDate,
//            @Param("clientName") String clientName);
}
