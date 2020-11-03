package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;

public class Logs implements Serializable {
    private Long id;

    private String logLevel;

    private String logType;

    private String empCname;

    private String pcIp;

    private Object logTime;

    private String logMsg;

    private static final long serialVersionUID = 1L;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLogLevel() {
        return logLevel;
    }

    public void setLogLevel(String logLevel) {
        this.logLevel = logLevel == null ? null : logLevel.trim();
    }

    public String getLogType() {
        return logType;
    }

    public void setLogType(String logType) {
        this.logType = logType == null ? null : logType.trim();
    }

    public String getEmpCname() {
        return empCname;
    }

    public void setEmpCname(String empCname) {
        this.empCname = empCname == null ? null : empCname.trim();
    }

    public String getPcIp() {
        return pcIp;
    }

    public void setPcIp(String pcIp) {
        this.pcIp = pcIp == null ? null : pcIp.trim();
    }

    public Object getLogTime() {
        return logTime;
    }

    public void setLogTime(Object logTime) {
        this.logTime = logTime;
    }

    public String getLogMsg() {
        return logMsg;
    }

    public void setLogMsg(String logMsg) {
        this.logMsg = logMsg == null ? null : logMsg.trim();
    }
}