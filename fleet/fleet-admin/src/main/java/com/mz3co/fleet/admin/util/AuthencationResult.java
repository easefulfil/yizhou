/**
 * ����Ϊ��Ȩ���ҳ�棬������Ȩ�ɹ��󣬷�װ�����ص�ǰ�˵����
 */

package com.mz3co.fleet.admin.util;

import net.sf.json.JSONObject;


import com.mz3co.fleet.dataaccess.model.Employee;
//import com.mz3co.sysadmin.model.SysCustomer;
//import com.mz3co.sysadmin.model.SysEmployee;
import com.mz3co.sysadmin.model.SysUsers;

public class AuthencationResult {
	
	private String loginingAccount;
	
	private JSONObject menuJSON;
	
	private boolean status;
	
	private String msg;
	
	private SysUsers user;
	
	private Employee employee;
	
//	private SysCustomer customer;

	

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	/*
	public SysCustomer getCustomer() {
		return customer;
	}

	public void setCustomer(SysCustomer customer) {
		this.customer = customer;
	}*/

	public SysUsers getUser() {
		return user;
	}

	public void setUser(SysUsers user) {
		this.user = user;
	}

	public String getLoginingAccount() {
		return loginingAccount;
	}

	public void setLoginingAccount(String loginingAccount) {
		this.loginingAccount = loginingAccount;
	}

	public JSONObject getMenuJSON() {
		return menuJSON;
	}

	public void setMenuJSON(JSONObject menuJSON) {
		this.menuJSON = menuJSON;
	}

	
}
