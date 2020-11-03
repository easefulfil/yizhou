package com.mz3co.fleet.admin.sec;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import net.sf.json.JSONObject;

import org.apache.commons.beanutils.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;

import com.mz3co.fleet.admin.service.EmployeeService;
import com.mz3co.fleet.admin.util.AuthencationResult;
import com.mz3co.fleet.dataaccess.model.Employee;
//import com.mz3co.sysadmin.model.SysCustomer;
//import com.mz3co.sysadmin.model.SysEmployee;
import com.mz3co.sysadmin.model.SysUsers;
import com.mz3co.sysadmin.model.SysUsersRoles;
import com.mz3co.sysadmin.model.ex.SysUsersEx;
//import com.mz3co.sysadmin.security.utils.LoginingCustomer;
//import com.mz3co.sysadmin.service.SysCustomerService;
//import com.mz3co.sysadmin.service.SysEmployeeService;
import com.mz3co.sysadmin.service.SysRolesResourcesService;
import com.mz3co.sysadmin.service.SysUsersRolesService;
import com.mz3co.sysadmin.service.utils.SysConst;

public class MySimpleUrlAuthenticationSuccessHandler extends
		SimpleUrlAuthenticationSuccessHandler {

	@Autowired
	private SysRolesResourcesService rolesResourcesService;

	@Autowired
	private SysUsersRolesService usersRolesService;
	
	@Autowired
	private EmployeeService employeeService;

	@Override
	public void onAuthenticationSuccess(HttpServletRequest request,
			HttpServletResponse response, Authentication authentication)
			throws IOException, ServletException {

		this.dispatcher(request, response);
	}

	/**
	 * 根据登陆的用户类型进行跳转
	 * 
	 * @param response
	 * @param sysUser
	 * @throws IOException
	 * @throws ServletException
	 */
	private void dispatcher(HttpServletRequest request,
			HttpServletResponse response) throws IOException, ServletException {

		response.setCharacterEncoding("UTF-8");
		response.sendRedirect("index.jsp");
	}
}
