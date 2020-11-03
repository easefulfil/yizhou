package com.mz3co.fleet.admin.controller;

import com.mz3co.fleet.admin.httpModel.HttpJson;
import com.mz3co.fleet.admin.httpModel.HttpVanSearchForm;
import com.mz3co.fleet.admin.service.EmployeeService;
import com.mz3co.fleet.admin.service.VanFormalService;
import com.mz3co.fleet.admin.service.VanService;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.admin.util.UserLoginSessionUtil;
import com.mz3co.fleet.dataaccess.model.Employee;
import com.mz3co.fleet.dataaccess.model.Van;
import com.mz3co.fleet.dataaccess.model.VanFormal;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.util.JSONUtils;

import org.apache.commons.lang.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;

import java.math.BigDecimal;
import java.util.*;


@Controller
@RequestMapping(value = "/vanFormal")
public class VanFormalController {
	@Autowired
	private VanFormalService vanFormalService;

    @Autowired
    private VanService vanService;
	
	@Autowired
	private EmployeeService employeeService;
	
	@RequestMapping(value = "/list.do")
	public @ResponseBody
	Object list(HttpServletRequest req,
			HttpVanSearchForm vanSearchForm) {
		String queryOption = req.getParameter("queryOption");
		Integer pageSize = Integer.parseInt(req.getParameter("rows"));
		Integer pageNow = Integer.parseInt(req.getParameter("page"));
		vanSearchForm.setQueryOption(queryOption);
		Map<String, Object> map = vanFormalService.getVanFormalByPage(
                vanSearchForm, pageSize, pageNow);
		return JSONObject.fromObject(map);
	}
	
	@RequestMapping(value = "/insert.do")
	public @ResponseBody
	HttpJson insertNullVanFormal(HttpServletRequest req) {
		String employeeName = UserLoginSessionUtil.getLoginEmployee(req, employeeService).geteCname();
		VanFormal van = vanFormalService.insertNullVanFormal(employeeName);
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
				new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));

		JSONArray jsonArray = null;

		if (updated != null)
			jsonArray = JSONArray.fromObject(updated);

		if (inserted != null)
			jsonArray = JSONArray.fromObject(inserted);

		if (jsonArray == null || jsonArray.size() == 0)
			return "";

		List<VanFormal> vanFormalList = (List<VanFormal>) JSONArray.toCollection(
				jsonArray, VanFormal.class);

		return vanFormalService.insertOrUpdate(vanFormalList, employeeName) ? "success"
				: "error";
	}
	
	@RequestMapping(value = "/delete.do")
	public @ResponseBody
	String delete(HttpServletRequest req) {
        String idStr = req.getParameter("ids");
        String[] ids = idStr.split(",");
        int number = 0;
        List<BigDecimal> businessIds = new ArrayList<>();
        String employeeName = UserLoginSessionUtil.getLoginEmployee(req, employeeService).geteCname();
        for (String eachId : ids) {
            VanFormal vanFormal = vanFormalService.getByPrimaryKey(new BigDecimal(eachId));
            //businessIds.add(vanFormal.getBusinessId());
            BigDecimal businessId=vanFormal.getBusinessId();
            if(businessId!=null&&vanFormalService.isCostChecked(businessId.toString())){
            	number++;
            }else{
            	vanFormalService.delete(vanFormal);
            	if(businessId!=null){
            		Van van= vanService.getByPrimaryKey(businessId);
            		van.setCheckSign("");
            		vanService.update(van, employeeName,true);
            	}
            }
        }
        return String.valueOf(number);
	}	
}
