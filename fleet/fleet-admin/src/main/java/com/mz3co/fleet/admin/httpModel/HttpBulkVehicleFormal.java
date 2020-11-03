package com.mz3co.fleet.admin.httpModel;
import com.mz3co.fleet.dataaccess.model.BulkVehicleFormal;
/**
 * Created by liu on 2015/7/30.
 */
public class HttpBulkVehicleFormal extends BulkVehicleFormal
{
    private String fleetNameTxt;

    private String vehicleNoTxt;

    private String clientNameTxt;
    
    private String isDhy;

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
