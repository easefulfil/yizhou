package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;
import java.util.Date;

public class ExcelTemplate implements Serializable {
    private Long id;

    private String code;

    private String name;

    private String dbTables;

    private String templateDetail;

    private String excelDetail;

    private Date createTime;

    private String creator;

    private Short usingStatus;

    private Short delStatus;

    private static final long serialVersionUID = 1L;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code == null ? null : code.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name == null ? null : name.trim();
    }

    public String getDbTables() {
        return dbTables;
    }

    public void setDbTables(String dbTables) {
        this.dbTables = dbTables == null ? null : dbTables.trim();
    }

    public String getTemplateDetail() {
        return templateDetail;
    }

    public void setTemplateDetail(String templateDetail) {
        this.templateDetail = templateDetail == null ? null : templateDetail.trim();
    }

    public String getExcelDetail() {
        return excelDetail;
    }

    public void setExcelDetail(String excelDetail) {
        this.excelDetail = excelDetail == null ? null : excelDetail.trim();
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator == null ? null : creator.trim();
    }

    public Short getUsingStatus() {
        return usingStatus;
    }

    public void setUsingStatus(Short usingStatus) {
        this.usingStatus = usingStatus;
    }

    public Short getDelStatus() {
        return delStatus;
    }

    public void setDelStatus(Short delStatus) {
        this.delStatus = delStatus;
    }
}