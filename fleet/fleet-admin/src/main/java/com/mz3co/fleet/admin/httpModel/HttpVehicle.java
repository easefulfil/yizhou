package com.mz3co.fleet.admin.httpModel;

import com.mz3co.fleet.dataaccess.model.Vehicle;

//车辆的http传输包装对象，主要为了实现所属公司的文本和编号同时传输。

//传输对象，先不用
public class HttpVehicle extends Vehicle{

	String transportCompanyTxt;
	
	String strGPSTime;

	String strStatusEditTime;

	public String getTransportCompanyTxt() {
		return transportCompanyTxt;
	}

	public void setTransportCompanyTxt(String transportCompanyTxt) {
		this.transportCompanyTxt = transportCompanyTxt;
	}

	public String getStrGPSTime() {
		return strGPSTime;
	}

	public void setStrGPSTime(String strGPSTime) {
		this.strGPSTime = strGPSTime;
	}

	public String getStrStatusEditTime() {
		return strStatusEditTime;
	}

	public void setStrStatusEditTime(String strStatusEditTime) {
		this.strStatusEditTime = strStatusEditTime;
	}


	


}
