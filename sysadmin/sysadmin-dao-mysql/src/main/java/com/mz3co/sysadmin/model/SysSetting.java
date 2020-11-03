package com.mz3co.sysadmin.model;

import java.io.Serializable;

public class SysSetting implements Serializable {
    private String stKey;

    private String stValue;

    private String decription;

    private static final long serialVersionUID = 1L;

    public String getStKey() {
        return stKey;
    }

    public void setStKey(String stKey) {
        this.stKey = stKey == null ? null : stKey.trim();
    }

    public String getStValue() {
        return stValue;
    }

    public void setStValue(String stValue) {
        this.stValue = stValue == null ? null : stValue.trim();
    }

    public String getDecription() {
        return decription;
    }

    public void setDecription(String decription) {
        this.decription = decription == null ? null : decription.trim();
    }
}