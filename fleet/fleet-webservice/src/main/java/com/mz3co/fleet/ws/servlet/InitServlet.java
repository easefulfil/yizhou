package com.mz3co.fleet.ws.servlet;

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

import com.mz3co.fleet.ws.util.CommonUtil;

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
    InputStream in = this.getServletContext().getResourceAsStream("/WEB-INF/classes/init.properties");  
    Properties pro = new Properties();  
    Reader reader = null;  
    try {  
        //由于配置文件格式为"UTF-8"，因此显示指明读取文件所使用的编码  
        reader = new InputStreamReader(in, "UTF-8");  
        pro.load(reader);  
          
        //给常量类的属性赋值  
        CommonUtil.SMS_SENDURL=pro.getProperty("sms.sendurl");  
        CommonUtil.SMS_USERNAME=pro.getProperty("sms.username");  
        CommonUtil.SMS_PASSWORD=pro.getProperty("sms.password");  
          
		    } catch (IOException e) {  
		        // TODO Auto-generated catch block  
		        e.printStackTrace();  
		    }  
		}
}
