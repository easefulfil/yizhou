package com.mz3co.fleet.admin.service;
import com.mz3co.fleet.admin.httpModel.HttpFrozenVehicleSearchForm;
import com.mz3co.fleet.dataaccess.model.FrozenVehicleFormal;

import net.sf.json.JSONArray;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
/**
 * Created by liu on 2015/7/29.
 */
public interface FrozenVehicleFormalService
{
    Map<String, Object> getFrozenVehicleFormalByPage(HttpFrozenVehicleSearchForm frozenVehicleSearchForm,
                                           Integer pageSize, Integer pageNow);

    boolean update(List<FrozenVehicleFormal> frozenVehicleFormalList, String employeeName) ;

    boolean update(FrozenVehicleFormal frozenVehicleFormal, String employeeName);

    FrozenVehicleFormal getByPrimaryKey(BigDecimal id);

    FrozenVehicleFormal insertNullFrozenVehicleFormal(String employeeName);

    boolean delete(FrozenVehicleFormal frozenVehicleFormal);

    boolean delete(List<String> ids);

    boolean insert(FrozenVehicleFormal frozenVehicleFormal, String employeeName) ;

    boolean insert(List<FrozenVehicleFormal> frozenVehicleFormalList, String employeeName);

    boolean insertOrUpdate(List<FrozenVehicleFormal> frozenVehicleFormalList, String employeeName) ;

    JSONArray listExcelName(MultipartFile clientFile)throws IOException;

    List<?> importExcel(MultipartFile clientFile, String tbName, String template) throws IOException;

    FrozenVehicleFormal getByBussinessId(BigDecimal id);

	boolean isCostChecked(String businessId);

	void insertVanAndCosts(FrozenVehicleFormal frozenVehicleFormal);


}
