package com.mz3co.fleet.admin.util;

import com.mz3co.fleet.admin.httpModel.HttpCodeLibraryCombox;
import com.mz3co.fleet.admin.httpModel.HttpContactCombox;
import com.mz3co.fleet.admin.httpModel.HttpVehicleNoCombox;
import com.mz3co.fleet.dataaccess.model.Contact;
import com.mz3co.fleet.dataaccess.model.Vehicle;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.codehaus.plexus.util.StringUtils;

public abstract class FleetConst {
	/**
	 * key:CODE_PID value:所对应的包含CODE_ID等信息的HttpCodeLibraryCombox
	 */
	public static Map<Integer, List<HttpCodeLibraryCombox>> CODE_LIBRARY_MAP = null;

	/**
	 * key:VEHICAL_TYPE value:所对应的包含VEHICAL_TYPE等信息的HttpVehicleNoCombox
	 */
	public static Map<String, Map<String, List<HttpVehicleNoCombox>>> VEHICAL_MAP = null;

	/**
	 * key:TYPE value:所对应的包含TYPE等信息的HttpContactCombox
	 */
	public static Map<String, List<HttpContactCombox>> CONTACT_MAP = null;

	/**
	 * key:CONTACT_ID（主键） value:所对应的Contact信息
	 */
	public static Map<Long, Contact> CONTACT_ID_MAP = null;
	
	/**
	 * key:客户、运输公司、车队的名称，value 对应ID，
	 */
	public static Map<String, Long> CONTACT_NAME_MAP_UNINCLUD_DRIVER = null;

	/**
	 * key:VEHICLE_ID（主键） value:所对应的Vehicle信息
	 */
	public static Map<BigDecimal, Vehicle> VEHICLE_ID_MAP = null;
	
	/**
	 * key:VEHICLE_NAME（主键） value:所对应的ID信息
	 */
	public static Map<String, BigDecimal> VEHICLE_NAME_MAP = null;
	
	
	
	/**
	 * @param pId parentId
	 * @param Id
	 * @return
	 */
	public static String getCodeLibraryText(Integer pId, BigDecimal Id) {

		List<HttpCodeLibraryCombox> hcList = CODE_LIBRARY_MAP.get(pId);

		for (HttpCodeLibraryCombox hc : hcList) {

			if ( hc.getCodeId().compareTo(Id) == 0 )
				return hc.getText();

		}
		return "";
	}

	// 根据往来户类型和Cname 获取对应的ID
	public static Long getContact(String type, String name) {

		if (StringUtils.isEmpty(type) || StringUtils.isEmpty(name))
			return null;

		List<HttpContactCombox> httpContactList = CONTACT_MAP.get(type);

		for (HttpContactCombox hc : httpContactList) {

			if (name.equals(hc.getCname()))
				return hc.getId();

		}

		return null;
	}
	
	
	//根据名称返回车辆的ID
	public static BigDecimal getVehicleId(String vehicleNo){
		
		return VEHICLE_NAME_MAP.get(vehicleNo);
		
		
	} 
	
	
	
	
}
