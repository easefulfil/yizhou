package com.mz3co.fleet.admin.httpModel;

import com.mz3co.fleet.dataaccess.model.ContainerFormal;

/**
 * Created by huangxin on 20/7/15.
 */
public class HttpContainerFormal extends ContainerFormal{
    private String fleetNameTxt;

    private String vehicleNoTxt;

    private String clientNameTxt;
    
    private String isDhy;//是否自有车辆，自有车辆在车辆表里是isDhy字段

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

	public String getIsDhy() {
		return isDhy;
	}

	public void setIsDhy(String isDhy) {
		this.isDhy = isDhy;
	}
}
