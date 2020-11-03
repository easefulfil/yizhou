package com.mz3co.sysadmin.model;

import java.io.Serializable;
import java.util.Date;

public class SysLog implements Serializable {
    private Integer logId;

    private Date logTime;

    private String logType;

    private Integer logUserId;

    private String logUserIp;

    private String logClass;

    private String logFunction;

    private String logParameters;

    private String logReturn;

    private String logMessage;

    private String logStatus;

    private static final long serialVersionUID = 1L;

    public Integer getLogId() {
        return logId;
    }

    public void setLogId(Integer logId) {
        this.logId = logId;
    }

    public Date getLogTime() {
        return logTime;
    }

    public void setLogTime(Date logTime) {
        this.logTime = logTime;
    }

    public String getLogType() {
        return logType;
    }

    public void setLogType(String logType) {
        this.logType = logType == null ? null : logType.trim();
    }

    public Integer getLogUserId() {
        return logUserId;
    }

    public void setLogUserId(Integer logUserId) {
        this.logUserId = logUserId;
    }

    public String getLogUserIp() {
        return logUserIp;
    }

    public void setLogUserIp(String logUserIp) {
        this.logUserIp = logUserIp == null ? null : logUserIp.trim();
    }

    public String getLogClass() {
        return logClass;
    }

    public void setLogClass(String logClass) {
        this.logClass = logClass == null ? null : logClass.trim();
    }

    public String getLogFunction() {
        return logFunction;
    }

    public void setLogFunction(String logFunction) {
        this.logFunction = logFunction == null ? null : logFunction.trim();
    }

    public String getLogParameters() {
        return logParameters;
    }

    public void setLogParameters(String logParameters) {
        this.logParameters = logParameters == null ? null : logParameters.trim();
    }

    public String getLogReturn() {
        return logReturn;
    }

    public void setLogReturn(String logReturn) {
        this.logReturn = logReturn == null ? null : logReturn.trim();
    }

    public String getLogMessage() {
        return logMessage;
    }

    public void setLogMessage(String logMessage) {
        this.logMessage = logMessage == null ? null : logMessage.trim();
    }

    public String getLogStatus() {
        return logStatus;
    }

    public void setLogStatus(String logStatus) {
        this.logStatus = logStatus == null ? null : logStatus.trim();
    }
}