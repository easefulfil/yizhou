package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;
import java.math.BigDecimal;

public class Stock implements Serializable {
    private BigDecimal id;

    private String time;

    private String model;

    private BigDecimal price;

    private BigDecimal total;

    private String productCode;

    private String purchaseNum;

    private String nowNum;

    private String accName;

    private BigDecimal accId;

    private BigDecimal venRepId;

    private String operator;

    private String remark;

    private Short delStatus;

    private String accType;

    private static final long serialVersionUID = 1L;

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time == null ? null : time.trim();
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model == null ? null : model.trim();
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode == null ? null : productCode.trim();
    }

    public String getPurchaseNum() {
        return purchaseNum;
    }

    public void setPurchaseNum(String purchaseNum) {
        this.purchaseNum = purchaseNum == null ? null : purchaseNum.trim();
    }

    public String getNowNum() {
        return nowNum;
    }

    public void setNowNum(String nowNum) {
        this.nowNum = nowNum == null ? null : nowNum.trim();
    }

    public String getAccName() {
        return accName;
    }

    public void setAccName(String accName) {
        this.accName = accName == null ? null : accName.trim();
    }

    public BigDecimal getAccId() {
        return accId;
    }

    public void setAccId(BigDecimal accId) {
        this.accId = accId;
    }

    public BigDecimal getVenRepId() {
        return venRepId;
    }

    public void setVenRepId(BigDecimal venRepId) {
        this.venRepId = venRepId;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator == null ? null : operator.trim();
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    public Short getDelStatus() {
        return delStatus;
    }

    public void setDelStatus(Short delStatus) {
        this.delStatus = delStatus;
    }

    public String getAccType() {
        return accType;
    }

    public void setAccType(String accType) {
        this.accType = accType == null ? null : accType.trim();
    }
}