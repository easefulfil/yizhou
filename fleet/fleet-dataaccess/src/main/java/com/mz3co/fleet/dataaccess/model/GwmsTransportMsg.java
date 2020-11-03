package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class GwmsTransportMsg implements Serializable {
    private BigDecimal msgId;

    private String bbType;

    private String gwmsMsgId;

    private String sendTime;

    private String senderSys;

    private String receiverSys;

    private Date receiverTime;

    private String isSuccess;

    private String message;

    private static final long serialVersionUID = 1L;

    public BigDecimal getMsgId() {
        return msgId;
    }

    public void setMsgId(BigDecimal msgId) {
        this.msgId = msgId;
    }

    public String getBbType() {
        return bbType;
    }

    public void setBbType(String bbType) {
        this.bbType = bbType == null ? null : bbType.trim();
    }

    public String getGwmsMsgId() {
        return gwmsMsgId;
    }

    public void setGwmsMsgId(String gwmsMsgId) {
        this.gwmsMsgId = gwmsMsgId == null ? null : gwmsMsgId.trim();
    }

    public String getSendTime() {
        return sendTime;
    }

    public void setSendTime(String sendTime) {
        this.sendTime = sendTime == null ? null : sendTime.trim();
    }

    public String getSenderSys() {
        return senderSys;
    }

    public void setSenderSys(String senderSys) {
        this.senderSys = senderSys == null ? null : senderSys.trim();
    }

    public String getReceiverSys() {
        return receiverSys;
    }

    public void setReceiverSys(String receiverSys) {
        this.receiverSys = receiverSys == null ? null : receiverSys.trim();
    }

    public Date getReceiverTime() {
        return receiverTime;
    }

    public void setReceiverTime(Date receiverTime) {
        this.receiverTime = receiverTime;
    }

    public String getIsSuccess() {
        return isSuccess;
    }

    public void setIsSuccess(String isSuccess) {
        this.isSuccess = isSuccess == null ? null : isSuccess.trim();
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message == null ? null : message.trim();
    }
}