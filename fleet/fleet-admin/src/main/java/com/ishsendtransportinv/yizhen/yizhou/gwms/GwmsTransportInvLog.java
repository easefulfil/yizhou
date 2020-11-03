package com.ishsendtransportinv.yizhen.yizhou.gwms;

import java.io.Serializable;
import java.math.BigDecimal;

public class GwmsTransportInvLog implements Serializable {
    private BigDecimal nvLogId;

    private String tmsInvSid;

    private String dlvCorpSid;

    private String divCorpName;

    private String confirmType;

    private String confirmDate;

    private String remark1;

    private String remark2;

    private String remark3;

    private static final long serialVersionUID = 1L;

    public BigDecimal getNvLogId() {
        return nvLogId;
    }

    public void setNvLogId(BigDecimal nvLogId) {
        this.nvLogId = nvLogId;
    }

    public String getTmsInvSid() {
        return tmsInvSid;
    }

    public void setTmsInvSid(String tmsInvSid) {
        this.tmsInvSid = tmsInvSid == null ? null : tmsInvSid.trim();
    }

    public String getDlvCorpSid() {
        return dlvCorpSid;
    }

    public void setDlvCorpSid(String dlvCorpSid) {
        this.dlvCorpSid = dlvCorpSid == null ? null : dlvCorpSid.trim();
    }

    public String getDivCorpName() {
        return divCorpName;
    }

    public void setDivCorpName(String divCorpName) {
        this.divCorpName = divCorpName == null ? null : divCorpName.trim();
    }

    public String getConfirmType() {
        return confirmType;
    }

    public void setConfirmType(String confirmType) {
        this.confirmType = confirmType == null ? null : confirmType.trim();
    }

    public String getConfirmDate() {
        return confirmDate;
    }

    public void setConfirmDate(String confirmDate) {
        this.confirmDate = confirmDate == null ? null : confirmDate.trim();
    }

    public String getRemark1() {
        return remark1;
    }

    public void setRemark1(String remark1) {
        this.remark1 = remark1 == null ? null : remark1.trim();
    }

    public String getRemark2() {
        return remark2;
    }

    public void setRemark2(String remark2) {
        this.remark2 = remark2 == null ? null : remark2.trim();
    }

    public String getRemark3() {
        return remark3;
    }

    public void setRemark3(String remark3) {
        this.remark3 = remark3 == null ? null : remark3.trim();
    }
}