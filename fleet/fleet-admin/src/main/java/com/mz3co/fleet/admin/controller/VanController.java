package com.mz3co.fleet.admin.controller;
import com.mz3co.fleet.admin.httpModel.HttpJson;
import com.mz3co.fleet.admin.httpModel.HttpVanSearchForm;
import com.mz3co.fleet.admin.service.ContainerService;
import com.mz3co.fleet.admin.service.EmployeeService;
import com.mz3co.fleet.admin.service.VanService;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.admin.util.UserLoginSessionUtil;
import com.mz3co.fleet.dataaccess.model.Van;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.util.JSONUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
@Controller
@RequestMapping(value = "/van")
public class VanController {
	@Autowired
	private VanService vanService;
	@Autowired
	private ContainerService containerService;
	@Autowired
	private EmployeeService employeeService;
	@RequestMapping(value = "/list.do")
	public @ResponseBody
	Object list(HttpServletRequest req,
			HttpVanSearchForm vanSearchForm) {
		String queryOption = (String) req.getParameter("queryOption");
		Integer pageSize = Integer.parseInt(req.getParameter("rows"));
		Integer pageNow = Integer.parseInt(req.getParameter("page"));
		vanSearchForm.setQueryOption(queryOption);
		Map<String, Object> map = vanService.getVanByPage(
				vanSearchForm, pageSize, pageNow);
		return JSONObject.fromObject(map);
	}
	@RequestMapping(value = "/insert.do")
	public @ResponseBody
	HttpJson insertNullVan(HttpServletRequest req) {
		String employeeName = UserLoginSessionUtil.getLoginEmployee(req, employeeService).geteCname();
		Van van = vanService
				.insertNullVan(employeeName);

		HttpJson j = new HttpJson();
		j.setSuccess(true);
		j.setObj(van.getId());
		j.setMsg("插入失败");
		return j;
	}
	
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/save.do")
	public @ResponseBody
	String save(HttpServletRequest req) {
		String updated = req.getParameter("updated");
		String inserted = req.getParameter("inserted");

		String employeeName = UserLoginSessionUtil.getLoginEmployee(req, employeeService).geteCname();

		JSONUtils.getMorpherRegistry().registerMorpher(
				new DateMorpherEx(new String[]{"yyyy-MM-dd"}, (Date) null));

		JSONArray jsonArray = null;

		if (updated != null)
			jsonArray = JSONArray.fromObject(updated);

		if (inserted != null)
			jsonArray = JSONArray.fromObject(inserted);

		if (jsonArray == null || jsonArray.size() == 0)
			return "";

		List<Van> vanList = (List<Van>) JSONArray.toCollection(
				jsonArray, Van.class);

		return this.saveVanList(vanList, employeeName) == true ? "success"
				: "error";
	}

	private boolean saveVanList(List<Van> vanList, String employeeName) {
		boolean flag = false;
		for (Van van : vanList) {
			// by the end of minute
			/*if (!StringUtils.isEmpty(van.getLeaveTime())) {
				String leaveTime = van.getLeaveTime().substring(0, 16);
				van.setLeaveTime(leaveTime);
			}*/

			if(van.getId() == null )
				flag = vanService.insert(van, employeeName);
				
			else
				flag = vanService.update(van, employeeName);
				
		}
		return flag;
	}
	
	@RequestMapping(value = "/delete.do")
	public @ResponseBody
	String delete(HttpServletRequest req) {
		String idStr = req.getParameter("ids");
		String[] ids = idStr.split(",");
		return vanService.delete(Arrays.asList(ids)) ? "success" : "error";
	}

    @RequestMapping(value = "/checkBill.do")
    public @ResponseBody
    String checkBill(HttpServletRequest req) {

        String idStr = req.getParameter("ids");
		String employeeName = UserLoginSessionUtil.getLoginEmployee(req, employeeService).geteCname();

		String ids[] = idStr.split(",");
		 if (ids.length == 0)
	            return "success";
		 return this.checkByIds(ids, employeeName) == true ? "success" : "error";
    }
    private boolean checkByIds(String[] ids, String employeeName) {
        for (String id : ids) {
            vanService.updateOfCheckBy(id, employeeName);
        }
        return true;
    }

    
	@RequestMapping(value = "/auditCheck.do")
	public @ResponseBody
	Object auditCheck(HttpServletRequest req) {
		String option = req.getParameter("option");
		String businessType = req.getParameter("businessType");
		Map<String, Integer> map = vanService.auditCheck(option,businessType);
		return JSONObject.fromObject(map);
	}
}
