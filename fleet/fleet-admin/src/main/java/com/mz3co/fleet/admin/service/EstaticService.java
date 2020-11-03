package com.mz3co.fleet.admin.service;

import java.sql.Connection;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public interface EstaticService {

	public Connection getConnection() throws Exception;
	
	public void exportHtml(HttpServletRequest request,HttpServletResponse response,Connection conn );
	public boolean exportExcel( HttpServletRequest request,HttpServletResponse response,Connection conn); 
	public void exportPdf(HttpServletRequest request,HttpServletResponse response, Connection conn);
}
