package com.ezhen.fleet.gwms.utils;

import com.mz3co.fleet.dataaccess.model.GwmsTransportInv;

public class HttpTransportInv extends GwmsTransportInv {


    private String confirmTypeName;

    public String getConfirmTypeName () {
        return confirmTypeName;
    }

    public void setConfirmTypeName ( String confirmTypeName ) {
        this.confirmTypeName = confirmTypeName;
    }
}
