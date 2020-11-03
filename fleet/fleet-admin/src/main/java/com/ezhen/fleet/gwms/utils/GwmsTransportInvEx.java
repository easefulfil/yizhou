package com.ezhen.fleet.gwms.utils;

import com.mz3co.fleet.dataaccess.model.GwmsTransportInv;
import com.mz3co.fleet.dataaccess.model.GwmsTransportInvItem;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

public class GwmsTransportInvEx extends GwmsTransportInv implements Serializable {


    //新加
    public List<GwmsTransportInvItem> dlvitems;

    public List<GwmsTransportInvItem> getDlvitems() {
        return dlvitems;
    }

    public void setDlvitems(List<GwmsTransportInvItem> dlvitems) {
        this.dlvitems = dlvitems;
    }

    private static final long serialVersionUID = 1L;


}