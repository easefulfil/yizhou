package com.mz3co.fleet.admin.httpModel;

import java.io.Serializable;

import net.sf.json.JSONObject;

import com.mz3co.fleet.dataaccess.model.VehicleGps;


/**
 * [{title:'',content:'',point:'121.640645|29.897037',isOpen:0,icon:{w:32,h:32,l:0,t:0,x:6,lb:5}}]
 * @author Mike
 *
 */
public class HttpVehicleGps implements Serializable {
	String title;
	String content;
	String point;
	int isOpen ;
	JSONObject icon;
	
	public JSONObject getIcon() {
		return icon;
	}

	public void setIcon(JSONObject icon) {
		this.icon = icon;
	}

	public HttpVehicleGps(VehicleGps vehicleGps){
		title=vehicleGps.getCode();
		content=vehicleGps.getGpstime().toString();
		point=vehicleGps.getLng()+"|"+vehicleGps.getLat();
		isOpen=0;
		icon=new JSONObject();
		icon.put("w", 32);
		icon.put("h", 32);
		icon.put("l", 0);
		icon.put("t", 0);
		icon.put("x", 6);
		icon.put("lb", 5);
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getPoint() {
		return point;
	}

	public void setPoint(String point) {
		this.point = point;
	}

	public int getIsOpen() {
		return isOpen;
	}

	public void setIsOpen(int isOpen) {
		this.isOpen = isOpen;
	}


}
