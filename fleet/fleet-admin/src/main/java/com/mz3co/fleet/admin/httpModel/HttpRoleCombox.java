package com.mz3co.fleet.admin.httpModel;

import java.math.BigDecimal;

@SuppressWarnings("serial")
public class HttpRoleCombox implements java.io.Serializable {
	
    private BigDecimal roleId;
    
    private String roleName;

	public BigDecimal getRoleId() {
		return roleId;
	}

	public void setRoleId(BigDecimal roleId) {
		this.roleId = roleId;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

}
