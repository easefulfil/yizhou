package com.mz3co.fleet.admin.httpModel;

import com.mz3co.fleet.dataaccess.model.FrozenVehicleFormal;

/**
 * Created by Apple on 8/3/15.
 */
public class HttpFrozenVehicleFormal extends FrozenVehicleFormal{
    private String transportCompanyTxt;

    private String vehicleNoTxt;

    private String clientNameTxt;
    
    private String isDhy;

    public String getTransportCompanyTxt() {
        return transportCompanyTxt;
    }

    public void setTransportCompanyTxt(String transportCompanyTxt) {
        this.transportCompanyTxt = transportCompanyTxt;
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

	public String getIsDhy() {
		return isDhy;
	}

	public void setIsDhy(String isDhy) {
		this.isDhy = isDhy;
	}

}
