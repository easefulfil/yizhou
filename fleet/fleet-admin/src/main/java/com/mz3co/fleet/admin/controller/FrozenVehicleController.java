package com.mz3co.fleet.admin.controller;
import com.mz3co.fleet.admin.httpModel.HttpFrozenVehicleSearchForm;
import com.mz3co.fleet.admin.httpModel.HttpJson;
import com.mz3co.fleet.admin.service.EmployeeService;
import com.mz3co.fleet.admin.service.FrozenVehicleService;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.admin.util.UserLoginSessionUtil;
import com.mz3co.fleet.dataaccess.model.FrozenVehicle;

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
/**
 * Created by liu on 2015/7/29.
 */
@Controller
@RequestMapping(value="/FrozenVehicle")
public class FrozenVehicleController
{
    @Autowired
    private FrozenVehicleService frozenVehicleService;

    @Autowired
    private EmployeeService employeeService;
    @RequestMapping(value = "/list.do")
    public @ResponseBody
    Object list(HttpServletRequest req,
                HttpFrozenVehicleSearchForm frozenVehicleSearchForm) {
        String queryOption = req.getParameter("queryOption");
        Integer pageSize = null;
        if(!req.getParameter("rows").equals("NaN")){
        	pageSize = Integer.parseInt(req.getParameter("rows"));
        }
        else pageSize = 0;
        Integer pageNow = Integer.parseInt(req.getParameter("page"));
        frozenVehicleSearchForm.setQueryOption(queryOption);
        Map<String, Object> map = frozenVehicleService.getFrozenVehicleByPage(
                frozenVehicleSearchForm, pageSize, pageNow);
        return JSONObject.fromObject(map);
    }
    @RequestMapping(value = "/insert.do")
    public @ResponseBody
    HttpJson insertNullFrozenVehicle(HttpServletRequest req) {
        String employeeName = UserLoginSessionUtil.getLoginEmployee(req, employeeService).geteCname();

        FrozenVehicle frozenVehicle = frozenVehicleService
                .insertNullFrozenVehicle(employeeName);

        HttpJson j = new HttpJson();
        j.setSuccess(true);
        j.setObj(frozenVehicle.getId());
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

        List<FrozenVehicle> frozenVehicleList = (List<FrozenVehicle>) JSONArray.toCollection(
                jsonArray, FrozenVehicle.class);

        return this.saveFrozenVehicleList(frozenVehicleList, employeeName) == true ? "success"
                : "error";
    }

    private boolean saveFrozenVehicleList(List<FrozenVehicle> frozenVehicleList, String employeeName) {
        boolean flag = false;
        for (FrozenVehicle frozenVehicle : frozenVehicleList) {
            if(frozenVehicle.getId() == null )
                flag = frozenVehicleService.insert(frozenVehicle, employeeName);

            else
                flag = frozenVehicleService.update(frozenVehicle, employeeName);

        }
        return flag;
    }

    @RequestMapping(value = "/delete.do")
    public @ResponseBody
    String delete(HttpServletRequest req) {
        String idStr = req.getParameter("ids");
        String[] ids = idStr.split(",");
        return frozenVehicleService.delete(Arrays.asList(ids)) ? "success" : "error";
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
            frozenVehicleService.updateOfCheckBy(id, employeeName);
        }
        return true;
    }

    
    @RequestMapping(value = "/auditCheck.do")
	public @ResponseBody
	Object auditCheck(HttpServletRequest req) {
		String option = req.getParameter("option");
		String businessType = req.getParameter("businessType");
		Map<String, Integer> map = frozenVehicleService.auditCheck(option,businessType);
		return JSONObject.fromObject(map);
	}
}
