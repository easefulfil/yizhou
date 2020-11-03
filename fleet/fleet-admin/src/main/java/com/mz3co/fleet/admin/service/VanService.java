package com.mz3co.fleet.admin.service;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import net.sf.json.JSONArray;

import org.springframework.web.multipart.MultipartFile;

import com.mz3co.fleet.admin.httpModel.HttpVanSearchForm;
import com.mz3co.fleet.dataaccess.model.Van;
public interface VanService {
	public BigDecimal getNextBusinessId();
	Map<String, Object> getVanByPage(HttpVanSearchForm vanSearchForm,
			Integer pageSize, Integer pageNow);
	public boolean update(Van van,String employeeName);
	public Van getByPrimaryKey(BigDecimal id);
	public Map<String,Integer> auditCheck(String option, String businessType);
	public Van getByBusinessKey(BigDecimal businessId);

	public Van insertNullVan(String employeeName);
	
	public boolean updateOfCheckBy(BigDecimal id,String employeeName, boolean isCheckSigned);

    public boolean updateOfCheckBy(List<BigDecimal> ids,String employeeName, boolean isCheckSigned);
	
	public boolean delete(Van van);

    public boolean delete(List<String > ids);
	
	public boolean insert(Van van,String employeeName) ;
	
	public BigDecimal convertIdtoBusinessId(BigDecimal id);
	
	public JSONArray getVanCosts(String businessIds);
	
	 public JSONArray listExcelName(MultipartFile clientFile)throws IOException ;
	 public Properties converse(String filePath);

	List<?> importExcel(MultipartFile clientFile, String tbName,String template
			)
			throws IOException;

    /**
     * 账单审核service方法，employeeName根据学长方法暂无用处
     * @param ids 厢车记录的待审核id数组
     * @param employeeName 暂无用处
     * @return true: 成功
     *         false: 失败
     */
    boolean checkBill(String[] ids, String employeeName);
	boolean update(Van van, String employeeName, boolean isReject);
	public boolean updateOfCheckBy(String id, String employeeName);
}
