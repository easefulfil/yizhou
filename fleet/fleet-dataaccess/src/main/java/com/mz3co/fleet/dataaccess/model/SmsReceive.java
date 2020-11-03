package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;

public class SmsReceive implements Serializable {
    private Integer id;

    private String eventName;

    private String receiveDay;

    private String receiveTime;

    private String incomingNum;

    private String receiveContent;

    private Short checkStatus;

    private static final long serialVersionUID = 1L;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName == null ? null : eventName.trim();
    }

    public String getReceiveDay() {
        return receiveDay;
    }

    public void setReceiveDay(String receiveDay) {
        this.receiveDay = receiveDay == null ? null : receiveDay.trim();
    }

    public String getReceiveTime() {
        return receiveTime;
    }

    public void setReceiveTime(String receiveTime) {
        this.receiveTime = receiveTime == null ? null : receiveTime.trim();
    }

    public String getIncomingNum() {
        return incomingNum;
    }

    public void setIncomingNum(String incomingNum) {
        this.incomingNum = incomingNum == null ? null : incomingNum.trim();
    }

    public String getReceiveContent() {
        return receiveContent;
    }

    public void setReceiveContent(String receiveContent) {
        this.receiveContent = receiveContent == null ? null : receiveContent.trim();
    }

    public Short getCheckStatus() {
        return checkStatus;
    }

    public void setCheckStatus(Short checkStatus) {
        this.checkStatus = checkStatus;
    }
}