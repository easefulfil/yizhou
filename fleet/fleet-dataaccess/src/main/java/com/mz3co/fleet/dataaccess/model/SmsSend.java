package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;

public class SmsSend implements Serializable {
    private Integer id;

    private String sendNo;

    private String sendContent;

    private Short sendLevel;

    private String startDay;

    private String startTime;

    private String endDay;

    private String endTime;

    private Short testTimes;

    private Short sendStatus;

    private String sendDay;

    private String sendTime;

    private String receiveDay;

    private String receiveTime;

    private Short agreeSend;

    private static final long serialVersionUID = 1L;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getSendNo() {
        return sendNo;
    }

    public void setSendNo(String sendNo) {
        this.sendNo = sendNo == null ? null : sendNo.trim();
    }

    public String getSendContent() {
        return sendContent;
    }

    public void setSendContent(String sendContent) {
        this.sendContent = sendContent == null ? null : sendContent.trim();
    }

    public Short getSendLevel() {
        return sendLevel;
    }

    public void setSendLevel(Short sendLevel) {
        this.sendLevel = sendLevel;
    }

    public String getStartDay() {
        return startDay;
    }

    public void setStartDay(String startDay) {
        this.startDay = startDay == null ? null : startDay.trim();
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime == null ? null : startTime.trim();
    }

    public String getEndDay() {
        return endDay;
    }

    public void setEndDay(String endDay) {
        this.endDay = endDay == null ? null : endDay.trim();
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime == null ? null : endTime.trim();
    }

    public Short getTestTimes() {
        return testTimes;
    }

    public void setTestTimes(Short testTimes) {
        this.testTimes = testTimes;
    }

    public Short getSendStatus() {
        return sendStatus;
    }

    public void setSendStatus(Short sendStatus) {
        this.sendStatus = sendStatus;
    }

    public String getSendDay() {
        return sendDay;
    }

    public void setSendDay(String sendDay) {
        this.sendDay = sendDay == null ? null : sendDay.trim();
    }

    public String getSendTime() {
        return sendTime;
    }

    public void setSendTime(String sendTime) {
        this.sendTime = sendTime == null ? null : sendTime.trim();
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

    public Short getAgreeSend() {
        return agreeSend;
    }

    public void setAgreeSend(Short agreeSend) {
        this.agreeSend = agreeSend;
    }
}