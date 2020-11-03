package com.mz3co.sysadmin.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class SysUsers implements Serializable {
    private BigDecimal id;

    private String username;

    private Date createtime;

    private String status;

    private Date lastLoginTime;

    private String lastLoginIp;

    private String type;

    private BigDecimal userDetailId;

    private static final long serialVersionUID = 1L;

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username == null ? null : username.trim();
    }

    public Date getCreatetime() {
        return createtime;
    }

    public void setCreatetime(Date createtime) {
        this.createtime = createtime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }

    public Date getLastLoginTime() {
        return lastLoginTime;
    }

    public void setLastLoginTime(Date lastLoginTime) {
        this.lastLoginTime = lastLoginTime;
    }

    public String getLastLoginIp() {
        return lastLoginIp;
    }

    public void setLastLoginIp(String lastLoginIp) {
        this.lastLoginIp = lastLoginIp == null ? null : lastLoginIp.trim();
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type == null ? null : type.trim();
    }

    public BigDecimal getUserDetailId() {
        return userDetailId;
    }

    public void setUserDetailId(BigDecimal userDetailId) {
        this.userDetailId = userDetailId;
    }
}