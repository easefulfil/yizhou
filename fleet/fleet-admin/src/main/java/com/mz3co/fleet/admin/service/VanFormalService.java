package com.mz3co.fleet.admin.service;

import com.mz3co.fleet.admin.httpModel.HttpVanSearchForm;
import com.mz3co.fleet.dataaccess.model.Container;
import com.mz3co.fleet.dataaccess.model.VanFormal;

import net.sf.json.JSONArray;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface VanFormalService {

	Map<String, Object> getVanFormalByPage(HttpVanSearchForm vanSearchForm, Integer pageSize, Integer pageNow);

	boolean update(List<VanFormal> vanFormalList);

	boolean update(VanFormal vanFormal);

	VanFormal getByPrimaryKey(BigDecimal id);

	VanFormal getByBussinessId(BigDecimal id);

	VanFormal insertNullVanFormal(String employeeName);

	boolean delete(VanFormal vanFormal);

	boolean delete(List<String> ids);

	boolean insert(VanFormal vanFormal, String employeeName);

	boolean insert(List<VanFormal> vanFormalList, String employeeName);

	boolean insertOrUpdate(List<VanFormal> vanFormalList, String employeeName);

	JSONArray listExcelName(MultipartFile clientFile) throws IOException;

	List<?> importExcel(MultipartFile clientFile, String tbName, String template) throws IOException;

	public boolean isCostChecked(String businessId);

	void insertVanAndCosts(VanFormal vanFormal);
}
