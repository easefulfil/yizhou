package com.mz3co.fleet.admin.httpModel;

import com.mz3co.fleet.dataaccess.model.Container;

public class HttpContainer extends Container {

	    
	    private String fleetNameTxt;

	    private String vehicleNoTxt; 
	    
	    private String clientNameTxt;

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

		public String getClientNameTxt() {
			return clientNameTxt;
		}

		public void setClientNameTxt(String clientNameTxt) {
			this.clientNameTxt = clientNameTxt;
		} 



	
	
}
