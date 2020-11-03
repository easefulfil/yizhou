package com.mz3co.business.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Properties;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.mz3co.util.WeixinUtil;

/**
 * 查询 重置微信token
 * @author Apple
 *
 */

public class TokenServlet extends HttpServlet {

	/**
	 * Constructor of the object.
	 */
	public TokenServlet() {
		super();
	}

	/**
	 * Initialization of the servlet. <br>
	 * 
	 * @throws ServletException
	 *             if an error occurs
	 */
	public void init() throws ServletException {
		// Put your code here
		
		
	//this.setInitConf();
		
	//通过线程定时获取access tocken
	//	new Thread(new TokenThread()).start();

	}
	
	//初始化配置
	private void setInitConf(){
		 //读取配置文件信息，其中配置文件为Properties  
        InputStream in = this.getServletContext().getResourceAsStream("/WEB-INF/classes/init.properties");  
        
        Properties pro = new Properties();  
        try {
			pro.load(in);
			
			CommonUtil.IP_OR_DNS = pro.getProperty("IP_OR_DNS");
			CommonUtil.INTERVAL_TIME_OF_RECEIVE_TASK = Long.parseLong(pro.getProperty("INTERVAL_TIME_OF_RECEIVE_TASK"));
			CommonUtil.INTERVAL_TIME_OF_REPLY_CONTAINERNO = Long.parseLong(pro.getProperty("INTERVAL_TIME_OF_REPLY_CONTAINERNO"));
			
			CommonUtil.POST_URL = pro.getProperty("POST_URL");
			
			CommonUtil.appid = pro.getProperty("appid");
			
			CommonUtil.appsecret = pro.getProperty("appsecret");
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}  
		
		
	}



	/**
	 * Destruction of the servlet. <br>
	 */
	public void destroy() {
		super.destroy(); // Just puts "destroy" string in log
		// Put your code here
	}

	/**
	 * The doGet method of the servlet. <br>
	 * 
	 * This method is called when a form has its tag value method equals to get.
	 * 
	 * @param request
	 *            the request send by the client to the server
	 * @param response
	 *            the response send by the server to the client
	 * @throws ServletException
	 *             if an error occurred
	 * @throws IOException
	 *             if an error occurred
	 */
	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		//resetToken = 1 重新获取tocken
		if("1".equals(request.getParameter("resetToken"))){
			
			CommonUtil.accessToken = WeixinUtil.getAccessToken(CommonUtil.appid, CommonUtil.appsecret);
		}
		
		SimpleDateFormat sf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		out.println("<!DOCTYPE HTML PUBLIC \"-//W3C//DTD HTML 4.01 Transitional//EN\">");
		out.println("<HTML>");
		out.println("  <HEAD><TITLE>A Servlet</TITLE></HEAD>");
		out.println("  <BODY>");

		out.println("weixin  access tocken is:" + CommonUtil.accessToken.getToken()+"</br>");
		out.println("get token time is:" + sf.format(CommonUtil.accessToken.getTimeOfGetToken())+"</br>");
		out.println("expired time is " +CommonUtil.accessToken.getExpiresIn());
		out.println("  </BODY>");
		out.println("</HTML>");
		out.flush();
		out.close();

	}

	/**
	 * The doPost method of the servlet. <br>
	 * 
	 * This method is called when a form has its tag value method equals to
	 * post.
	 * 
	 * @param request
	 *            the request send by the client to the server
	 * @param response
	 *            the response send by the server to the client
	 * @throws ServletException
	 *             if an error occurred
	 * @throws IOException
	 *             if an error occurred
	 */
	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		this.doGet(request, response);

	
	}

}
