package com.mz3co.fleet.admin.httpModel;

import com.mz3co.fleet.dataaccess.model.Costs;

public class HttpCosts extends Costs {

	    
	    private String fleetNameTxt;
	    
	    private String vehicleNoTxt;
	    
	    private String selfCode;//中烟自编号

	    
		public String getFleetNameTxt() {
			return fleetNameTxt;
		}

		public void setFleetNameTxt(String fleetNameTxt) {
			this.fleetNameTxt = fleetNameTxt;
		}

		public String getVehicleNoTxt() {
			return vehicleNoTxt;
		}

		public void setVehicleNoTxt(String vehicleNoTxt) {
			this.vehicleNoTxt = vehicleNoTxt;
		}

		public String getSelfCode() {
			return selfCode;
		}

		public void setSelfCode(String selfCode) {
			this.selfCode = selfCode;
		}
}
