package com.mz3co.fleet.dataaccess.model;

import java.io.Serializable;

public class MileageDictionary implements Serializable {
    private Long id;

    private String startAddr;

    private String transferAddr;

    private Long mileageId;

    private String vehicleType;

    private static final long serialVersionUID = 1L;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStartAddr() {
        return startAddr;
    }

    public void setStartAddr(String startAddr) {
        this.startAddr = startAddr == null ? null : startAddr.trim();
    }

    public String getTransferAddr() {
        return transferAddr;
    }

    public void setTransferAddr(String transferAddr) {
        this.transferAddr = transferAddr == null ? null : transferAddr.trim();
    }

    public Long getMileageId() {
        return mileageId;
    }

    public void setMileageId(Long mileageId) {
        this.mileageId = mileageId;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType == null ? null : vehicleType.trim();
    }

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        MileageDictionary other = (MileageDictionary) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getStartAddr() == null ? other.getStartAddr() == null : this.getStartAddr().equals(other.getStartAddr()))
            && (this.getTransferAddr() == null ? other.getTransferAddr() == null : this.getTransferAddr().equals(other.getTransferAddr()))
            && (this.getMileageId() == null ? other.getMileageId() == null : this.getMileageId().equals(other.getMileageId()))
            && (this.getVehicleType() == null ? other.getVehicleType() == null : this.getVehicleType().equals(other.getVehicleType()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getStartAddr() == null) ? 0 : getStartAddr().hashCode());
        result = prime * result + ((getTransferAddr() == null) ? 0 : getTransferAddr().hashCode());
        result = prime * result + ((getMileageId() == null) ? 0 : getMileageId().hashCode());
        result = prime * result + ((getVehicleType() == null) ? 0 : getVehicleType().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", startAddr=").append(startAddr);
        sb.append(", transferAddr=").append(transferAddr);
        sb.append(", mileageId=").append(mileageId);
        sb.append(", vehicleType=").append(vehicleType);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}