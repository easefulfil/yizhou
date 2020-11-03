package com.mz3co.fleet.admin.util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import com.mz3co.fleet.admin.service.EmployeeService;
import com.mz3co.fleet.dataaccess.model.Employee;
import com.mz3co.sysadmin.model.SysUsers;

public class UserLoginSessionUtil {
	public static Employee getLoginEmployee(HttpServletRequest req, EmployeeService employeeService) {
		SysUsers login_user = (SysUsers)req.getSession().getAttribute("user_login");
		return employeeService.getByPrimaryKey(login_user.getUserDetailId().longValue());
	}
	
	
	public static String getLoginEmployeeName(HttpSession session , EmployeeService employeeService) {
		SysUsers login_user = (SysUsers)session.getAttribute("user_login");
		
		Employee employee = employeeService.getByPrimaryKey(login_user.getUserDetailId().longValue());
		
		
		return employee ==null?"":employee.geteCname();
	}
}
