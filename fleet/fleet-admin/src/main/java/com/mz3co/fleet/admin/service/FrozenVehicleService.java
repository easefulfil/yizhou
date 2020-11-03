package com.mz3co.fleet.admin.service;

import com.mz3co.fleet.admin.httpModel.HttpFrozenVehicleSearchForm;
import com.mz3co.fleet.dataaccess.model.FrozenVehicle;
import com.mz3co.fleet.dataaccess.model.Van;

import net.sf.json.JSONArray;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * Created by liu on 2015/7/29.
 */
public interface FrozenVehicleService
{
    public BigDecimal getNextBusinessId();
    Map<String, Object> getFrozenVehicleByPage(HttpFrozenVehicleSearchForm frozenVehicleSearchForm,
                                     Integer pageSize, Integer pageNow);
    public boolean update(FrozenVehicle frozenVehicle,String employeeName);
    public FrozenVehicle getByPrimaryKey(BigDecimal id);
    public FrozenVehicle getByBusinessKey(BigDecimal businessId);

    public FrozenVehicle insertNullFrozenVehicle(String employeeName);

    public boolean updateOfCheckBy(BigDecimal id,String employeeName,boolean isCheckSigned);
    public boolean updateOfCheckBy(List<BigDecimal> ids,String employeeName, boolean isCheckSigned);

    public boolean delete(FrozenVehicle frozenVehicle);

    public boolean delete(List<String > ids);

    public boolean insert(FrozenVehicle frozenVehicle,String employeeName) ;

    public BigDecimal convertIdtoBusinessId(BigDecimal id);

    public JSONArray getFrozenVehicleCosts(String businessIds);

    public JSONArray listExcelName(MultipartFile clientFile)throws IOException;
    public String converse(String key,String filePath);

    List<?> importExcel(MultipartFile clientFile, String tbName,String template
    )
            throws IOException;

    boolean checkBill(String[] ids, String employeeName);
	boolean update(FrozenVehicle van, String employeeName, boolean isReject);
	Map<String, Integer> auditCheck(String option, String businessType);
	public boolean updateOfCheckBy(String id, String employeeName);
}
