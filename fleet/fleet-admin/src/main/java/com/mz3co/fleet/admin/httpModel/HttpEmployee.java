package com.mz3co.fleet.admin.httpModel;

import java.math.BigDecimal;
import java.util.Date;

import com.mz3co.fleet.dataaccess.model.Employee;

public class HttpEmployee extends Employee {

	    
	    private String dptName;

	    private String roleName; //used to show


		public String getDptName() {
			return dptName;
		}

		public void setDptName(String dptName) {
			this.dptName = dptName;
		}

		public String getRoleName() {
			return roleName;
		}

		public void setRoleName(String roleName) {
			this.roleName = roleName;
		}


	
	
}
