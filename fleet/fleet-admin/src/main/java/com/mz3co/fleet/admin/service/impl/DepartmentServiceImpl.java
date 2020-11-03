package com.mz3co.fleet.admin.service.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.service.DepartmentService;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.dataaccess.dao.DepartmentMapper;
import com.mz3co.fleet.dataaccess.model.Department;
import com.mz3co.fleet.dataaccess.model.DepartmentExample;
import com.mz3co.fleet.dataaccess.model.DepartmentExample.Criteria;
import com.mz3co.fleet.page.Page;

@Service
public class DepartmentServiceImpl implements DepartmentService{

	@Autowired
	private DepartmentMapper departmentMapper;
	
	@Override
	public Map<String, Object> getDepartmentByPage(Department department,
			Integer pageSize, Integer pageNow) {
		DepartmentExample example = new DepartmentExample();
		Criteria criteria = example.createCriteria(); 
		criteria.andDelStatusNotEqualTo((short) 1); //没有被删除的
		int totalRecords = departmentMapper.countByExample(example);
		Page page=new Page();
		page.setBegin((pageNow-1)*pageSize);
		page.setEnd(pageNow*pageSize);
		example.setPage(page);
		
		JsonConfig config = new JsonConfig();  
	    config.setIgnoreDefaultExcludes(false);  
	    config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));
	    
		List<Department> departmentList=departmentMapper.selectByExample(example);
		JSONArray resultArray  = JSONArray.fromObject(departmentList,config);
		
		Map<String,Object> map=new HashMap<String,Object>();
		map.put("rows", resultArray);
		map.put("total", totalRecords);
		
		return map;
	}

	@Override
	public Department insert(Department department) {
		department.setDelStatus((short) 0); //
		departmentMapper.insertSelective(department);
		return department;
	}
	
	@Override
	public Department update(Department department) {
		departmentMapper.updateByPrimaryKeySelective(department);
		return department;
	}
	
	@Override
	public Department delete(Department department) {
		department.setDelStatus((short) 1); //
		departmentMapper.updateByPrimaryKeySelective(department);
		return department;
	}

	@Override
	public Department getByPrimaryKey(Long deptId) {
		return departmentMapper.selectByPrimaryKey(deptId);
	}

	@Override
	public List<Department> getDeptCombox() {
		DepartmentExample example = new DepartmentExample();
		Criteria criteria = example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1); //没有被删除的
		List<Department> departmentList=departmentMapper.selectByExample(example);
		return departmentList;
	}

	@Override
	public List<Department> getByDeptCode(String deptCode) {
		DepartmentExample example = new DepartmentExample();
		Criteria criteria = example.createCriteria();
		criteria.andDptCodeEqualTo(deptCode);
		criteria.andDelStatusNotEqualTo((short) 1); //没有被删除的
		List<Department> departmentList=departmentMapper.selectByExample(example);
		return departmentList;
	}

}
