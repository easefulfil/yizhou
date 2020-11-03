package com.ezhen.fleet.gwms.utils;

import com.mz3co.fleet.dataaccess.model.GwmsTransportInv;
import com.mz3co.fleet.dataaccess.model.GwmsTransportInvItem;

public class HttpTransportInvItem extends GwmsTransportInvItem {

   private String vehicleMark;

    public String getVehicleMark () {
        return vehicleMark;
    }

    public void setVehicleMark ( String vehicleMark ) {
        this.vehicleMark = vehicleMark;
    }
}
