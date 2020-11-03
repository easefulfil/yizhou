package com.mz3co.fleet.admin.httpModel;

import java.io.Serializable;

/**
 * Created by huangxin on 16/7/15.
 */
public class CostsSum implements Serializable{
    public String type;//audit:审核,non-audit:未审核
    public String inSum;
    public String outSum;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getInSum() {
        return inSum;
    }

    public void setInSum(String inSum) {
        this.inSum = inSum;
    }

    public String getOutSum() {
        return outSum;
    }

    public void setOutSum(String outSum) {
        this.outSum = outSum;
    }
}
