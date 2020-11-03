package com.mz3co.fleet.admin.service;

import net.sf.json.JSONArray;

public interface XmlService {
	 /**  
     * 建立XML文档  
     * @param fileName 文件全路径名称  
     */ 
     public void createXml(String fileName);  
     /**  
     * 解析XML文档  
     * @param fileName 文件全路径名称  
     */ 
     public JSONArray parserXml(String fileName);  
     /**  
      * 添加数据到XML文档  
      * @param fileName 文件全路径名称  
      * @param table 表名称
      * @param code 字段  
      */ 
     
     public void addDataToXml(String fileName,String table,String tableName,String code,String excelname
    		 ,String tablesub,String tableNamesub,String codesub,String excelnamesub);
} 

