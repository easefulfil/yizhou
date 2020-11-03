package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;
import java.math.BigDecimal;

public class CodeLibrary implements Serializable {
    private BigDecimal codeId;

    private BigDecimal codePid;

    private String text;

    private String code;

    private String descript;

    private String iconcls;

    private String defaultValue;

    private String datatype;

    private BigDecimal seq;

    private Short codeStatus;

    private static final long serialVersionUID = 1L;

    public BigDecimal getCodeId() {
        return codeId;
    }

    public void setCodeId(BigDecimal codeId) {
        this.codeId = codeId;
    }

    public BigDecimal getCodePid() {
        return codePid;
    }

    public void setCodePid(BigDecimal codePid) {
        this.codePid = codePid;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text == null ? null : text.trim();
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code == null ? null : code.trim();
    }

    public String getDescript() {
        return descript;
    }

    public void setDescript(String descript) {
        this.descript = descript == null ? null : descript.trim();
    }

    public String getIconcls() {
        return iconcls;
    }

    public void setIconcls(String iconcls) {
        this.iconcls = iconcls == null ? null : iconcls.trim();
    }

    public String getDefaultValue() {
        return defaultValue;
    }

    public void setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue == null ? null : defaultValue.trim();
    }

    public String getDatatype() {
        return datatype;
    }

    public void setDatatype(String datatype) {
        this.datatype = datatype == null ? null : datatype.trim();
    }

    public BigDecimal getSeq() {
        return seq;
    }

    public void setSeq(BigDecimal seq) {
        this.seq = seq;
    }

    public Short getCodeStatus() {
        return codeStatus;
    }

    public void setCodeStatus(Short codeStatus) {
        this.codeStatus = codeStatus;
    }
}