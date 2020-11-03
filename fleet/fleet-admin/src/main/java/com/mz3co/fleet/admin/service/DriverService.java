package com.mz3co.fleet.admin.service;


import java.util.List;
import java.util.Map;

import com.mz3co.fleet.admin.httpModel.HttpDriverCombox;
import com.mz3co.fleet.admin.httpModel.HttpDriverSearchForm;
import com.mz3co.fleet.admin.httpModel.HttpVehicleSearchForm;
import com.mz3co.fleet.dataaccess.model.Driver;



public interface DriverService {
	/**
	 * ��ҳ��ѯ
	 * @param employee  ��ѯ����
	 * @param pageSize ÿҳ��С
	 * @param pageNow ��ǰҳ
	 * @return �ܼ�¼��͸�ҳ��Ա����Ϣ
	 */

	/**
	 * ���棺���Ӻ͸���
	 * @param employee
	 * @return
	 */
	public Driver insert(Driver driver);
	public Driver update(Driver driver);
	public Driver delete(Driver driver);
	
	public Driver getByPrimaryKey(Long eId);
	public Map<String,Object> getDriverByPage(HttpDriverSearchForm driverSearchForm, Integer pageSize,Integer pageNow);
	public  List<HttpDriverCombox> getDriverCombox(String type);
}
