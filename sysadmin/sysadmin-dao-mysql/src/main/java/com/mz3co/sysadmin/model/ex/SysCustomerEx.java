package com.mz3co.sysadmin.model.ex;

import com.mz3co.sysadmin.model.SysCustomer;

public class SysCustomerEx extends SysCustomer {
	
	private String cuonterManName;
	
	private String creatorName;
	
	private String password;
	

	public String getCuonterManName() {
		return cuonterManName;
	}

	public void setCuonterManName(String cuonterManName) {
		this.cuonterManName = cuonterManName;
	}

	public String getCreatorName() {
		return creatorName;
	}

	public void setCreatorName(String creatorName) {
		this.creatorName = creatorName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

}
