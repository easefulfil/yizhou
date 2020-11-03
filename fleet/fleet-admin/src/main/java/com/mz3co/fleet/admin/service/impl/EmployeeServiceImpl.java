package com.mz3co.fleet.admin.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;

import org.apache.commons.lang3.StringUtils;
import org.apache.maven.wagon.authentication.AuthenticationInfo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mz3co.fleet.admin.httpModel.HttpEmployee;
import com.mz3co.fleet.admin.httpModel.HttpEmployeeCombox;
import com.mz3co.fleet.admin.service.EmployeeService;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.dataaccess.dao.CdroleMapper;
import com.mz3co.fleet.dataaccess.dao.DepartmentMapper;
import com.mz3co.fleet.dataaccess.dao.EmployeeMapper;
import com.mz3co.fleet.dataaccess.dao.EmployeeMapperEx;
import com.mz3co.fleet.dataaccess.model.Cdrole;
import com.mz3co.fleet.dataaccess.model.Department;
import com.mz3co.fleet.dataaccess.model.DepartmentExample;
import com.mz3co.fleet.dataaccess.model.Employee;
import com.mz3co.fleet.dataaccess.model.EmployeeExample;
import com.mz3co.fleet.dataaccess.model.EmployeeExample.Criteria;
import com.mz3co.fleet.page.Page;
import com.mz3co.sysadmin.dao.SysAuthenticationInfoMapper;
import com.mz3co.sysadmin.dao.SysUsersExMapper;
import com.mz3co.sysadmin.dao.SysUsersMapper;
import com.mz3co.sysadmin.model.SysAuthenticationInfo;
import com.mz3co.sysadmin.model.SysUsers;
import com.mz3co.sysadmin.service.SysUsersService;

/**
 * 
 * @author wzw
 */
@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeMapper employeeMapper;

	@Autowired
	private EmployeeMapperEx employeeMapperEx;

	@Autowired
	private CdroleMapper cdroleMapper;

	@Autowired
	private DepartmentMapper departmentMapper;

	@Autowired
	private SysUsersExMapper usersExMapper;

	@Autowired
	private SysAuthenticationInfoMapper authenticationInfoMapper;

	@Transactional
	@Override
	public Employee insert(Employee employee) {
		employee.setDelStatus((short) 0);
		employeeMapperEx.insertSelectiveAndGetId(employee);
		SysUsers users = insertUser(employee);
		insertAuthenticationInfo(users, employee);
		return employee;
	}

	/**
	 * 确认员工姓名是否重复 是true 否false
	 */
	@Override
	public boolean checkSame(Employee employee) {
		EmployeeExample employeeExample = new EmployeeExample();
		employeeExample.or().andECnameEqualTo(employee.geteCname()).andDelStatusEqualTo((short) 0);
		if (employee.geteId() == null) {
			List<Employee> employees = employeeMapper.selectByExample(employeeExample);
			if (employees.isEmpty())
				return false;
		} else {// update确认员工姓名重复的方式
			Employee ep = employeeMapper.selectByPrimaryKey(employee.geteId());
			if (ep.geteCname().equals(employee.geteCname()))
				return false;
			else {
				List<Employee> employees = employeeMapper.selectByExample(employeeExample);
				if (employees.isEmpty())
					return false;
			}
		}
		return true;
	}

	private SysUsers insertUser(Employee employee) {
		SysUsers users = new SysUsers();
		users.setUsername(employee.geteCname());
		users.setCreatetime(new Date());
		users.setType("员工");
		users.setUserDetailId(new BigDecimal(employee.geteId()));
		usersExMapper.insertSelectiveAndGetId(users);
		return users;
	}

	private int insertAuthenticationInfo(SysUsers users, Employee employee) {
		SysAuthenticationInfo authenticationInfo = new SysAuthenticationInfo();
		authenticationInfo.setUid(users.getId());
		authenticationInfo.setAccount(users.getUsername());
		authenticationInfo.setPassword("111222");
		// authenticationInfo.setPassword(employee.getPassword());
		authenticationInfo.setType("账号");
		authenticationInfo.setStatus("启用");
		return authenticationInfoMapper.insert(authenticationInfo);
	}

	@Override
	public Employee update(Employee employee) {
		employee.setRoleId(employee.getRoleId() == 0 ? null : employee.getRoleId());
		employeeMapper.updateByPrimaryKeySelective(employee);
		return employee;
	}

	@Override
	public Employee delete(Employee employee) {
		employee.setDelStatus((short) 1);
		employeeMapper.updateByPrimaryKeySelective(employee);
		return employee;
	}

	@Override
	public Employee getByPrimaryKey(Long eId) {
		// Auto-generated method stub
		return employeeMapper.selectByPrimaryKey(eId);
	}

	@Override
	public Map<String, Object> getEmployeeByPage(Employee employee, Integer pageSize, Integer pageNow) {
		EmployeeExample example = new EmployeeExample();
		Criteria criteria = example.createCriteria();
		if (!StringUtils.isEmpty(employee.geteCname())) {
			criteria.andECnameLike("%" + employee.geteCname() + "%");
		}
		if (!StringUtils.isEmpty(employee.getDptCode())) {
			if (!employee.getDptCode().equals("ALL"))
				criteria.andDptCodeEqualTo(employee.getDptCode());
		}
		criteria.andDelStatusNotEqualTo((short) 1); // 删除标志
		int totalRecords = employeeMapper.countByExample(example);
		Page page = new Page();
		page.setBegin((pageNow - 1) * pageSize);
		page.setEnd(pageNow * pageSize);
		example.setPage(page);

		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));

		List<Employee> employeeList = employeeMapper.selectByExample(example);
		List<HttpEmployee> httpEmployeeList = new ArrayList<HttpEmployee>();
		for (Employee emp : employeeList) {
			HttpEmployee httpEmp = new HttpEmployee();
			BeanUtils.copyProperties(emp, httpEmp);
			if (emp.getRoleId() != null) {
				Cdrole role = cdroleMapper.selectByPrimaryKey(new BigDecimal(emp.getRoleId().toString()));

				httpEmp.setRoleName(role.getText());
			}
			if (emp.getDptCode() != null) {
				Department dept = getDepartmentByDeptCode(emp.getDptCode());
				httpEmp.setDptName(dept.getDptName());
			}

			// httpEmp.setStrTel(emp.getTel() == null
			// ?"":emp.getTel().toString());

			httpEmployeeList.add(httpEmp);
		}
		Map<String, Object> map = new HashMap<String, Object>();
		JSONArray resultArray = JSONArray.fromObject(httpEmployeeList, config);
		map.put("rows", resultArray);
		map.put("total", totalRecords);
		return map;
	}

	private Department getDepartmentByDeptCode(String deptCode) {
		DepartmentExample deptExample = new DepartmentExample();
		com.mz3co.fleet.dataaccess.model.DepartmentExample.Criteria deptCriteria = deptExample.createCriteria();
		deptCriteria.andDptCodeEqualTo(deptCode);
		deptCriteria.andDelStatusNotEqualTo((short) 1); // not deleted
		List<Department> deptList = this.departmentMapper.selectByExample(deptExample);
		if (deptList != null && deptList.size() > 0)
			return deptList.get(0);
		else
			return null;
	}

	@Override
	public List<HttpEmployeeCombox> getEmployeeCombox(String employeeType) {
		// TODO Auto-generated method stub

		EmployeeExample example = new EmployeeExample();
		Criteria criteria = example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1); // not deleted

		if (employeeType != null && !"".equals(employeeType))
			criteria.andEmployeeTypeEqualTo(employeeType);

		List<Employee> list = employeeMapper.selectByExample(example);
		List<HttpEmployeeCombox> hebList = new ArrayList();

		for (Employee e : list) {
			HttpEmployeeCombox heb = new HttpEmployeeCombox();
			BeanUtils.copyProperties(e, heb);

			hebList.add(heb);
		}

		return hebList;
	}

}
