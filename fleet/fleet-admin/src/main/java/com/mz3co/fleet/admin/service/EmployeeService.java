package com.mz3co.fleet.admin.service;

import java.util.List;
import java.util.Map;

import com.mz3co.fleet.admin.httpModel.HttpEmployeeCombox;
import com.mz3co.fleet.dataaccess.model.Employee;

/**
 * 
 * @author wzw
 */
public interface EmployeeService {

	/**
	 * ��ҳ��ѯ
	 * 
	 * @param employee
	 *            ��ѯ����
	 * @param pageSize
	 *            ÿҳ��С
	 * @param pageNow
	 *            ��ǰҳ
	 * @return �ܼ�¼��͸�ҳ��Ա����Ϣ
	 */
	public Map<String, Object> getEmployeeByPage(Employee employee, Integer pageSize, Integer pageNow);

	/**
	 * ����
	 * 
	 * @param employee
	 * @return
	 */
	public Employee update(Employee employee);

	/**
	 * ����
	 * 
	 * @param employee
	 * @return
	 */
	public Employee insert(Employee employee);

	/**
	 * ɾ��
	 * 
	 * @param employee
	 * @return
	 */
	public Employee delete(Employee employee);

	public Employee getByPrimaryKey(Long eId);

	public List<HttpEmployeeCombox> getEmployeeCombox(String employeeType);

	public boolean checkSame(Employee employee);
}
