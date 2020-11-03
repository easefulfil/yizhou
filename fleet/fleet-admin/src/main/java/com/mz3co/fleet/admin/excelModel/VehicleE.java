package com.mz3co.fleet.admin.excelModel;

import java.math.BigDecimal;

/**
 * 修改时注意字段定义的顺序，顺序对生成excel报表字段值得顺序有关
 * @author cxlin
 *
 */
public class VehicleE {
	public static BigDecimal sum = new BigDecimal(0);
	public static String head = "";
	String vehicleNo;
	Double tuokafee;
	Double daohuofee;
	Double huihuoFee;
	Double qitaInFee;
	
	Double gongzifee;
	Double guoluofee;
	Double youfee;
	Double peijianfee;
	Double weixiufee;
	Double luntaifee;
	Double baoxianfee;
	Double qitafee;
	Double allin;
	Double allout;
	Double profit;
    public VehicleE() {
        super();
    }
    public VehicleE(String vehicleNo, Double tuokafee,Double daohuofee, Double huihuoFee,
    		Double qitaInFee,
            Double gongzifee, Double guoluofee, Double youfee,
            Double peijianfee, Double weixiufee, Double luntaifee,
            Double baoxianfee, Double qitafee, Double allin, Double allout,
            Double profit) {
        super();
        this.vehicleNo = vehicleNo;
        this.tuokafee = tuokafee;
        this.daohuofee = daohuofee;
        this.huihuoFee = huihuoFee;
        this.qitaInFee = qitaInFee;
        this.gongzifee = gongzifee;
        this.guoluofee = guoluofee;
        this.youfee = youfee;
        this.peijianfee = peijianfee;
        this.weixiufee = weixiufee;
        this.luntaifee = luntaifee;
        this.baoxianfee = baoxianfee;
        this.qitafee = qitafee;
        this.allin = allin;
        this.allout = allout;
        this.profit = profit;
    }
    public String getVehicleNo() {
        return vehicleNo;
    }
    public void setVehicleNo(String vehicleNo) {
        this.vehicleNo = vehicleNo;
    }
    public Double getTuokafee() {
        return tuokafee;
    }
    public void setTuokafee(Double tuokafee) {
        this.tuokafee = tuokafee;
    }
    public Double getDaohuofee() {
        return daohuofee;
    }
    public void setDaohuofee(Double daohuofee) {
        this.daohuofee = daohuofee;
    }
    public Double getGongzifee() {
        return gongzifee;
    }
    public void setGongzifee(Double gongzifee) {
        this.gongzifee = gongzifee;
    }
    public Double getGuoluofee() {
        return guoluofee;
    }
    public void setGuoluofee(Double guoluofee) {
        this.guoluofee = guoluofee;
    }
    public Double getYoufee() {
        return youfee;
    }
    public void setYoufee(Double youfee) {
        this.youfee = youfee;
    }
    public Double getPeijianfee() {
        return peijianfee;
    }
    public void setPeijianfee(Double peijianfee) {
        this.peijianfee = peijianfee;
    }
    public Double getWeixiufee() {
        return weixiufee;
    }
    public void setWeixiufee(Double weixiufee) {
        this.weixiufee = weixiufee;
    }
    public Double getLuntaifee() {
        return luntaifee;
    }
    public void setLuntaifee(Double luntaifee) {
        this.luntaifee = luntaifee;
    }
    public Double getBaoxianfee() {
        return baoxianfee;
    }
    public void setBaoxianfee(Double baoxianfee) {
        this.baoxianfee = baoxianfee;
    }
    public Double getQitafee() {
        return qitafee;
    }
    public void setQitafee(Double qitafee) {
        this.qitafee = qitafee;
    }
    public Double getAllin() {
        return allin;
    }
    public void setAllin(Double allin) {
        this.allin = allin;
    }
    public Double getAllout() {
        return allout;
    }
    public void setAllout(Double allout) {
        this.allout = allout;
    }
    public Double getProfit() {
        return profit;
    }
    public void setProfit(Double profit) {
        this.profit = profit;
    }
	@Override
	public String toString() {
		return "VehicleE [vehicleNo=" + vehicleNo + ", tuokafee=" + tuokafee
				+ ", daohuofee=" + daohuofee +", huihuoFee=" + huihuoFee +", qitaInFee=" + qitaInFee 
				+ ", gongzifee=" + gongzifee
				+ ", guoluofee=" + guoluofee + ", youfee=" + youfee
				+ ", peijianfee=" + peijianfee + ", weixiufee=" + weixiufee
				+ ", luntaifee=" + luntaifee + ", baoxianfee=" + baoxianfee
				+ ", qitafee=" + qitafee + ", allin=" + allin + ", allout="
				+ allout + ", profit=" + profit + "]";
	}
	public Double getHuihuoFee() {
		return huihuoFee;
	}
	public void setHuihuoFee(Double huihuoFee) {
		this.huihuoFee = huihuoFee;
	}
	public Double getQitaInFee() {
		return qitaInFee;
	}
	public void setQitaInFee(Double qitaInFee) {
		this.qitaInFee = qitaInFee;
	}
    
}
