package com.mz3co.fleet.admin.service.impl;
import com.mz3co.fleet.admin.service.EstaticService;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.export.*;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.j2ee.servlets.ImageServlet;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.context.ContextLoader;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;
import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@SuppressWarnings("deprecation")
@Service
public class EstaticServiceImpl implements EstaticService {
	public Connection getConnection()throws Exception {
		WebApplicationContext webApplicationContext = ContextLoader.getCurrentWebApplicationContext(); 
		ServletContext context = webApplicationContext.getServletContext();
		WebApplicationContext wac = WebApplicationContextUtils.getRequiredWebApplicationContext(context);
		DataSource ds=(DataSource)wac.getBean("dataSource") ;
		return DataSourceUtils.getConnection(ds );
	}
	public void exportHtml(HttpServletRequest request, HttpServletResponse response, Connection conn) {
		
		try {
			response.setCharacterEncoding("UTF-8");  
			//�õ�jasper�ļ�
			 String type=request.getParameter("type");
			 File  jasperFile =new File(request.getRealPath("/")+"/jasper/"+type+".jasper");
			JasperReport jasperReport =(JasperReport)JRLoader.loadObjectFromFile(jasperFile.getPath());
			JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null,conn);
			JRHtmlExporter exporter = new JRHtmlExporter();	
            request.getSession().setAttribute(ImageServlet.DEFAULT_JASPER_PRINT_SESSION_ATTRIBUTE, jasperPrint);
			exporter.setParameter(JRHtmlExporterParameter.JASPER_PRINT, jasperPrint);
			exporter.setParameter(JRHtmlExporterParameter.OUTPUT_WRITER,response.getWriter());
			exporter.setParameter(JRHtmlExporterParameter.IMAGES_URI, "../servlets/image?image=");
			exporter.setParameter(JRHtmlExporterParameter.IS_USING_IMAGES_TO_ALIGN,Boolean.FALSE);			
			exporter.setParameter(JRExporterParameter.CHARACTER_ENCODING, "utf-8");
			exporter.exportReport();
		} catch (JRException e) {
			e.printStackTrace();
		} catch (IOException e){
			e.printStackTrace();
		}
	}
	/**
	 * 导出为excel文件
	 * @param request
	 * @param response
	 */
	public boolean exportExcel(HttpServletRequest request, HttpServletResponse response,Connection conn){
		try {
			response.setCharacterEncoding("UTF-8");  
			//得到jasper文件					
			String type=request.getParameter("type");
			Map<String,Object>  params = new HashMap<String,Object>();
			String name = request.getParameter("Id") ;
			params.put("field",name);
			File  jasperFile =new File(request.getSession().getServletContext().getRealPath("/")+"/jasper/"+type+".jasper");
			JasperReport jasperReport= (JasperReport)JRLoader.loadObjectFromFile(jasperFile.getPath());			
			JasperPrint jasperPrint=JasperFillManager.fillReport(jasperReport,params,conn);
			List<JRPrintPage> list=jasperPrint.getPages();
			    if(list.size()==0){
			    	return false;
			    }
			JRXlsExporter exporter=new JRXlsExporter();
			exporter.setParameter(JRXlsExporterParameter.JASPER_PRINT, jasperPrint);
			exporter.setParameter(JRXlsExporterParameter.OUTPUT_STREAM, response.getOutputStream());
			exporter.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.FALSE);
			exporter.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE);
			exporter.setParameter(JRXlsExporterParameter.IGNORE_PAGE_MARGINS, Boolean.TRUE);
			exporter.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS,Boolean.TRUE);
			
			response.setHeader("Content-Disposition", "attachment;filename="+type+".xls");
			response.setContentType("application/vnd_ms-excel");
			exporter.exportReport();
		} catch (JRException e) {
			e.printStackTrace();
		} catch (IOException e){
			e.printStackTrace();
		}
		return true; 
	}
	/**
	 * 导出为pdf文件
	 * @param response
	 * @param conn
	 */
	public void exportPdf(HttpServletRequest request,HttpServletResponse response, Connection conn) {
		try {
			//得到jasper文件
			 String type=request.getParameter("type");
			 File  jasperFile =new File(request.getRealPath("/")+"/jasper/"+type+".jasper");
			JasperReport jasperReport= (JasperReport)JRLoader.loadObjectFromFile(jasperFile.getPath());
			JasperPrint jasperPrint=JasperFillManager.fillReport(jasperReport,null,conn);
			JRPdfExporter exporter = new JRPdfExporter();  
			exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
			exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
			response.setHeader("Content-Disposition", "attachment;filename="+type+".pdf");
			response.setContentType("application/pdf");
			response.setCharacterEncoding("UTF-8");  
			exporter.exportReport();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

	
		
	
	
	
	



