package com.mike.model;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Map;

import com.mike.utils.DateUtils;

public class VehicleGps {
	private BigDecimal id;

	private Date gpstime;

	private BigDecimal lng;

	private BigDecimal lat;

	private String code;

	public VehicleGps() {
	}

	public VehicleGps(String code, Date gpstime, BigDecimal lng, BigDecimal lat) {
		this.gpstime = gpstime;
		this.lng = lng;
		this.lat = lat;
		this.code = code;
	}



	public VehicleGps(Map map) {
		this.code = ""+map.get("code");
		String gpstm = map.get("gpstime").toString();
		if(!gpstm.substring(10, 11).trim().equals("")){
			gpstm = gpstm.substring(0, 10)+" "+gpstm.substring(10);
		}
		this.gpstime = DateUtils.parse(""+gpstm);
		this.lng = new BigDecimal(""+map.get("lng"));
		this.lat = new BigDecimal(""+map.get("lat"));
	}

	public BigDecimal getId() {
		return id;
	}

	public void setId(BigDecimal id) {
		this.id = id;
	}

	public Date getGpstime() {
		return gpstime;
	}

	public void setGpstime(Date gpstime) {
		this.gpstime = gpstime;
	}

	public BigDecimal getLng() {
		return lng;
	}

	public void setLng(BigDecimal lng) {
		this.lng = lng;
	}

	public BigDecimal getLat() {
		return lat;
	}

	public void setLat(BigDecimal lat) {
		this.lat = lat;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code == null ? null : code.trim();
	}
}