package com.mz3co.fleet.admin.service;

import java.util.List;
import java.util.Map;

import com.mz3co.fleet.dataaccess.model.Department;



/**
 * 
 * @author wzw
 */
public interface DepartmentService {
	
	/**
	 * 分页查询
	 * @param department  查询条件
	 * @param pageSize 每页大小
	 * @param pageNow 当前页
	 * @return 总记录数和该页的部门信息
	 */
	public Map<String,Object> getDepartmentByPage(Department department, Integer pageSize,
                                                  Integer pageNow);
	/**
	 * 增加
	 * @param employee
	 * @return
	 */
	public Department insert(Department department);
	/**
	 * 更新
	 * @param employee
	 * @return
	 */
	public Department update(Department department);
	/**
	 * 删除
	 * @param employee
	 * @return
	 */
	public Department delete(Department department);
	
	public Department getByPrimaryKey(Long deptId);
	
	public List<Department> getDeptCombox();
	
	public List<Department> getByDeptCode(String deptCode); 

}
