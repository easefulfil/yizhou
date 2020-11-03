package com.mz3co.fleet.admin.servlet;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.Reader;
import java.util.Properties;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.mz3co.fleet.admin.util.CommonUtil;
public class InitServlet extends HttpServlet {
	
	

	    
	     public InitServlet() {
	          super();
	     }
	     public void destroy() {
	          super.destroy();
	     }
	     public void doGet(HttpServletRequest request, HttpServletResponse response)
	               throws ServletException, IOException {
	     }
	     public void doPost(HttpServletRequest request, HttpServletResponse response)
	               throws ServletException, IOException {
	     }
	     public void init() throws ServletException {
	          this.setInit();
	     }

	/**
	*定义一个方法读取配置文件，并给静态常量赋值
	*/ 
	public void setInit(){ 
	    //根据路径读取配置文件 
	    InputStream in = this.getServletContext().getResourceAsStream("/WEB-INF/classes/SystemSetting.properties"); 
	    Properties pro = new Properties(); 
	    Reader reader = null; 
	    try { 
		        //由于配置文件格式为"UTF-8"，因此显示指明读取文件所使用的编码 
		        reader = new InputStreamReader(in, "UTF-8"); 
		        pro.load(reader); 
		         
		        //给常量类的属性赋值 
		        CommonUtil.sys_ChineseName=pro.getProperty("sys_ChineseName"); 
		        CommonUtil.sys_EnglishName=pro.getProperty("sys_EnglishName"); 
		        CommonUtil.companyCode=pro.getProperty("companyCode"); 
		        CommonUtil.sentCode_EDI=pro.getProperty("sentCode_EDI"); 
		        CommonUtil.portCode=pro.getProperty("portCode"); 
		        CommonUtil.billSentLocation=pro.getProperty("billSentLocation");
		        CommonUtil.dollarAccount_Bank=pro.getProperty("dollarAccount_Bank"); 
		        CommonUtil.dollarAccount=pro.getProperty("dollarAccount"); 
		        CommonUtil.chineseAccount_Bank=pro.getProperty("chineseAccount_Bank");
		        CommonUtil.chineseAccount=pro.getProperty("chineseAccount");
		        CommonUtil.serviceNumberCompileScheme=pro.getProperty("serviceNumberCompileScheme");
		        CommonUtil.serviceNumberPrefix=pro.getProperty("serviceNumberPrefix");
		        CommonUtil.stampTax=pro.getProperty("stampTax");
		        CommonUtil.exchangeRate=pro.getProperty("exchangeRate");
		        CommonUtil.businessLicenseNumber=pro.getProperty("businessLicenseNumber");
		        CommonUtil.taxRegistrationNumber=pro.getProperty("taxRegistrationNumber");
		        
		        CommonUtil.vehicleSeasonPlan=pro.getProperty("vehicleSeasonPlan");
		        CommonUtil.vehicleYearPlan=pro.getProperty("vehicleYearPlan");
		        CommonUtil.oilRemind=pro.getProperty("oilRemind");
		        CommonUtil.hubRemind=pro.getProperty("hubRemind");
		        CommonUtil.compulsoryInsuranceTime=pro.getProperty("compulsoryInsuranceTime");
		        CommonUtil.businessInsuranceTime=pro.getProperty("businessInsuranceTime");
		        CommonUtil.carrierInsuranceTime=pro.getProperty("carrierInsuranceTime");
		        CommonUtil.driverQualificationExam=pro.getProperty("driverQualificationExam");
		        CommonUtil.driverLicenseExam=pro.getProperty("driverLicenseExam");
	        
	    	} catch (IOException e) { 
	            // TODO Auto-generated catch block 
	            e.printStackTrace(); 
	          } 
	        }
	}
