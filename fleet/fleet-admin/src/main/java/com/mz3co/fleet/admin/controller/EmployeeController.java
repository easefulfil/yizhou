package com.mz3co.fleet.admin.controller;

import com.mz3co.fleet.admin.httpModel.HttpEmployeeCombox;
import com.mz3co.fleet.admin.service.ContainerService;
import com.mz3co.fleet.admin.service.EmployeeService;
import com.mz3co.fleet.admin.service.EstaticService;
import com.mz3co.fleet.admin.service.InsertDataService;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.admin.util.MyUtil;
import com.mz3co.fleet.dataaccess.model.Employee;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.util.JSONUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 
 * @author wzw
 */
@Controller
@RequestMapping(value = "/employee")
public class EmployeeController {
	@Autowired
	private EmployeeService employeeService;
	@Autowired
	private EstaticService estaticService;/* hx */
	@Autowired
	private InsertDataService insertdataService;/* hx */
	@Autowired
	private ContainerService containerService;

	@RequestMapping(value = "/list.do")
	public @ResponseBody Object list(HttpServletRequest req, Employee employee) {
		Integer pageSize = Integer.parseInt(req.getParameter("rows"));
		Integer pageNow = Integer.parseInt(req.getParameter("page"));
		Map<String, Object> map = employeeService.getEmployeeByPage(employee, pageSize, pageNow);
		return JSONObject.fromObject(map);
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/save.do")
	public @ResponseBody String save(HttpServletRequest req) {
		// String deleted = req.getParameter("deleted");
		String inserted = req.getParameter("inserted");
		String updated = req.getParameter("updated");

		JSONUtils.getMorpherRegistry().registerMorpher(new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));
		if (inserted != null) {
			JSONArray jsonArray = JSONArray.fromObject(inserted);
			List<Employee> listInserted = (List<Employee>) JSONArray.toCollection(jsonArray, Employee.class);
			for (Employee emp : listInserted) {
				if (employeeService.checkSame(emp))
					return "error";
				emp.setEditTime(new Date());
				employeeService.insert(emp);

			}
		}
		if (updated != null) {
			JSONArray jsonArray = JSONArray.fromObject(updated);
			List<Employee> listUpdated = (List<Employee>) JSONArray.toCollection(jsonArray, Employee.class);
			for (Employee emp : listUpdated) {
				if (employeeService.checkSame(emp))
					return "error";
				emp.setEditTime(new Date());
				employeeService.update(emp);
			}
		}
		return "success";
	}

	@RequestMapping(value = "/delete.do")
	public @ResponseBody String delete(HttpServletRequest req) {
		String ids = req.getParameter("ids");
		String eIds[] = ids.split(",");
		for (String id : eIds) {
			Long eId = Long.parseLong(id);
			Employee emp = employeeService.getByPrimaryKey(eId);
			employeeService.delete(emp);
		}
		return "success";
	}

	@RequestMapping(value = "/estatic.do", method = RequestMethod.GET)
	public void estatic(HttpServletRequest request, HttpServletResponse response) {
		try {
			estaticService.exportHtml(request, response, estaticService.getConnection());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@RequestMapping(value = "/estaticExcle.do", method = RequestMethod.GET)
	public @ResponseBody String estaticExcle(HttpServletRequest request, HttpServletResponse response) {
		Connection conn = null;
		try {
			conn = estaticService.getConnection();
			if (estaticService.exportExcel(request, response, conn) == false)
				return "error";
		} catch (Exception e) {
			e.printStackTrace();
			return "error";
		} finally {
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
				return "error";
			}
		}
		return null;
	}

	@RequestMapping(value = "/estaticPdf.do", method = RequestMethod.GET)
	public void estaticPdf(HttpServletRequest request, HttpServletResponse response) {
		try {
			estaticService.exportPdf(request, response, estaticService.getConnection());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@RequestMapping(value = "/getEmployeeCombox.do")
	public @ResponseBody Object getEmployeeCombox(@RequestParam(value = "employeeType", required = false) String employeeType) {
		// employeeType = MyUtil.toUTF8(employeeType);
		List<HttpEmployeeCombox> list = employeeService.getEmployeeCombox(employeeType);
		return JSONArray.fromObject(list);
	}

}
