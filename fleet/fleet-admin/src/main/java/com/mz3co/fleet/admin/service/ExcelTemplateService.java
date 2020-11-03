package com.mz3co.fleet.admin.service;

import java.util.Map;

import com.mz3co.fleet.dataaccess.model.ExcelTemplate;

public interface ExcelTemplateService {
   public ExcelTemplate delete(ExcelTemplate excelTemplate);
   
   public ExcelTemplate insert(ExcelTemplate excelTemplate);
    
	public ExcelTemplate update(ExcelTemplate excelTemplate);

	public ExcelTemplate getByPrimaryKey(Long id);

	public Map<String, Object> getExcelTemplateByPage(
			ExcelTemplate excelTemplate, Integer pageSize, Integer pageNow);

}
