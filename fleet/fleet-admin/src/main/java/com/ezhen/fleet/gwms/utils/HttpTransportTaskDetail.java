package com.ezhen.fleet.gwms.utils;

import com.mz3co.fleet.dataaccess.model.GwmsTransportTaskDetail;

import java.math.BigDecimal;

public class HttpTransportTaskDetail extends GwmsTransportTaskDetail {

    //发货单位名称
    private String fromCorpSid;
    //收货单位名称
    private  String toCorpSid;
    //发货单位名称
    private String fromCorpName;
    //收货单位名称
    private  String toCorpName;
    //计划派车数量
    private Double toInvQuantity;
    //计划派车辅助数量
    private  Double toInvQuantity2;
    private BigDecimal invId;

    public BigDecimal getInvId () {
        return invId;
    }

    public void setInvId ( BigDecimal invId ) {
        this.invId = invId;
    }

    public String getFromCorpSid () {
        return fromCorpSid;
    }

    public void setFromCorpSid ( String fromCorpSid ) {
        this.fromCorpSid = fromCorpSid;
    }

    public String getToCorpSid () {
        return toCorpSid;
    }

    public void setToCorpSid ( String toCorpSid ) {
        this.toCorpSid = toCorpSid;
    }
    public Double getToInvQuantity () {
        return toInvQuantity;
    }

    public void setToInvQuantity ( Double toInvQuantity ) {
        this.toInvQuantity = toInvQuantity;
    }

    public Double getToInvQuantity2 () {
        return toInvQuantity2;
    }

    public void setToInvQuantity2 ( Double toInvQuantity2 ) {
        this.toInvQuantity2 = toInvQuantity2;
    }
    public String getFromCorpName() {
        return fromCorpName;
    }

    public void setFromCorpName(String fromCorpName) {
        this.fromCorpName = fromCorpName;
    }

    public String getToCorpName() {
        return toCorpName;
    }

    public void setToCorpName(String toCorpName) {
        this.toCorpName = toCorpName;
    }





}
