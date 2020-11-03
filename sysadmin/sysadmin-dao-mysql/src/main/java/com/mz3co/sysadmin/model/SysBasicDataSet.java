package com.mz3co.sysadmin.model;

import java.io.Serializable;

public class SysBasicDataSet implements Serializable {
    private Integer basicDataId;

    private String chineseName;

    private String englishName;

    private Integer parentNodeId;

    private String basicDataType;

    private String basicDataStatus;

    private String basicDataRemark;

    private Integer basicDataPopularity;

    private static final long serialVersionUID = 1L;

    public Integer getBasicDataId() {
        return basicDataId;
    }

    public void setBasicDataId(Integer basicDataId) {
        this.basicDataId = basicDataId;
    }

    public String getChineseName() {
        return chineseName;
    }

    public void setChineseName(String chineseName) {
        this.chineseName = chineseName == null ? null : chineseName.trim();
    }

    public String getEnglishName() {
        return englishName;
    }

    public void setEnglishName(String englishName) {
        this.englishName = englishName == null ? null : englishName.trim();
    }

    public Integer getParentNodeId() {
        return parentNodeId;
    }

    public void setParentNodeId(Integer parentNodeId) {
        this.parentNodeId = parentNodeId;
    }

    public String getBasicDataType() {
        return basicDataType;
    }

    public void setBasicDataType(String basicDataType) {
        this.basicDataType = basicDataType == null ? null : basicDataType.trim();
    }

    public String getBasicDataStatus() {
        return basicDataStatus;
    }

    public void setBasicDataStatus(String basicDataStatus) {
        this.basicDataStatus = basicDataStatus == null ? null : basicDataStatus.trim();
    }

    public String getBasicDataRemark() {
        return basicDataRemark;
    }

    public void setBasicDataRemark(String basicDataRemark) {
        this.basicDataRemark = basicDataRemark == null ? null : basicDataRemark.trim();
    }

    public Integer getBasicDataPopularity() {
        return basicDataPopularity;
    }

    public void setBasicDataPopularity(Integer basicDataPopularity) {
        this.basicDataPopularity = basicDataPopularity;
    }
}