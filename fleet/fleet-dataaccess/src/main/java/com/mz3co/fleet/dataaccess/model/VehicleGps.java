package com.mz3co.fleet.dataaccess.model;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Map;

import com.mz3co.fleet.util.DateUtils;


public class VehicleGps {
	private BigDecimal id;

	private String code;

	private Date gpstime;

	private BigDecimal lng;

	private BigDecimal lat;

	public VehicleGps() {
	}

	public VehicleGps(String code, Date gpstime, BigDecimal lng, BigDecimal lat) {
		this.gpstime = gpstime;
		this.lng = lng;
		this.lat = lat;
		this.code = code;
	}

	public VehicleGps(Map map) {
		this.code = "" + map.get("code");
		this.gpstime = DateUtils.parse("" + map.get("gpstime"));
		this.lng = new BigDecimal("" + map.get("lng"));
		this.lat = new BigDecimal("" + map.get("lat"));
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