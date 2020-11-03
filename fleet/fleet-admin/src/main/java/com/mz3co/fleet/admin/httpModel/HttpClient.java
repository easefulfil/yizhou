package com.mz3co.fleet.admin.httpModel;

import com.mz3co.fleet.dataaccess.model.Client;

import java.io.Serializable;

public class HttpClient extends Client implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String employeeName;

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}



}
