package com.mz3co.fleet.admin.httpModel;

import com.mz3co.fleet.dataaccess.model.Van;
import com.mz3co.fleet.dataaccess.model.VanFormal;

/**
 * Created by Apple on 7/31/15.
 */
public class HttpVanFormal extends VanFormal{
    private String transportCompanyTxt;

    private String vehicleNoTxt;

    private String clientNameTxt;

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
}
