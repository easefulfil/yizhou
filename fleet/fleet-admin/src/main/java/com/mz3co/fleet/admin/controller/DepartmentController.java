package com.mz3co.fleet.admin.controller;

import com.mz3co.fleet.admin.service.DepartmentService;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.dataaccess.model.Department;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.util.JSONUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;
import java.util.Map;


/**
 * 
 * @author wzw
 */
@Controller
@RequestMapping(value = "/department")
public class DepartmentController {

	@Autowired
	private DepartmentService departmentService;
	
	@RequestMapping(value = "/list.do")
	public @ResponseBody Object list(HttpServletRequest req,HttpServletResponse response){ 
		//Integer pageSize=Integer.parseInt(req.getParameter("rows"));
		//Integer pageNow=Integer.parseInt(req.getParameter("page"));
		
		Department department=new Department();
		Map<String,Object> map=departmentService.getDepartmentByPage(department, 20, 1);
		return JSONObject.fromObject(map);
	}
	
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/save.do")
	public @ResponseBody String save(HttpServletRequest req){ 
		String inserted = req.getParameter("inserted");
		String updated = req.getParameter("updated");

		JSONUtils.getMorpherRegistry().registerMorpher(  
	               new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));
		if(inserted != null){
		 //把json字符串转换成对象
		 JSONArray jsonArray=JSONArray.fromObject(inserted);
		 List<Department> listInserted = (List<Department>)JSONArray.toCollection(jsonArray, Department.class);
		 for(Department department: listInserted){
			 department.setEditTime(new Date());
			 departmentService.insert(department);
		 }
		}

		if(updated != null){
		 //把json字符串转换成对象
		 JSONArray jsonArray=JSONArray.fromObject(updated);
		 List<Department> listUpdated = (List<Department>)JSONArray.toCollection(jsonArray, Department.class);
		 for(Department department: listUpdated){
			 department.setEditTime(new Date());
			 departmentService.update(department);
		 }
		}
		return "success";
	}
	
	@RequestMapping(value = "/delete.do")
	public @ResponseBody String delete(HttpServletRequest req){ 
		String ids=req.getParameter("ids");
		String depIds[]=ids.split(",");
		for(String id: depIds){
			Long depId=Long.parseLong(id);
			Department department=departmentService.getByPrimaryKey(depId);
			departmentService.delete(department);
		}
		return "success";
	}
	
	@RequestMapping(value = "/getDeptCombox.do")
	public @ResponseBody Object getDeptCombox(){ 
		List<Department> list=this.departmentService.getDeptCombox();
		return JSONArray.fromObject(list);
	}
	
}
