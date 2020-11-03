package com.mz3co.fleet.admin.controller;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.util.JSONUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.fleet.admin.httpModel.HttpFrozenVehicleSearchForm;
import com.mz3co.fleet.admin.httpModel.HttpJson;
import com.mz3co.fleet.admin.service.EmployeeService;
import com.mz3co.fleet.admin.service.FrozenVehicleFormalService;
import com.mz3co.fleet.admin.service.FrozenVehicleService;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.admin.util.UserLoginSessionUtil;
import com.mz3co.fleet.dataaccess.model.FrozenVehicle;
import com.mz3co.fleet.dataaccess.model.FrozenVehicleFormal;

/**
 * Created by liu on 2015/7/29.
 */
@Controller
@RequestMapping(value="/FrozenVehicleFormal")
public class FrozenVehicleFormalController
{
    @Autowired
    private FrozenVehicleFormalService frozenVehicleFormalService;
    @Autowired
    private FrozenVehicleService frozenVehicleService;
    @Autowired
    private EmployeeService employeeService;
    @RequestMapping(value = "/list.do")
    public @ResponseBody
    Object list(HttpServletRequest req,
                HttpFrozenVehicleSearchForm frozenVehicleSearchForm) {
        String queryOption = req.getParameter("queryOption");
        Integer pageSize = Integer.parseInt(req.getParameter("rows"));
        Integer pageNow = Integer.parseInt(req.getParameter("page"));
        frozenVehicleSearchForm.setQueryOption(queryOption);
        Map<String, Object> map = frozenVehicleFormalService.getFrozenVehicleFormalByPage(
                frozenVehicleSearchForm, pageSize, pageNow);
        return JSONObject.fromObject(map);
    }

    @RequestMapping(value = "/insert.do")
    public @ResponseBody
    HttpJson insertNullVanFormal(HttpServletRequest req) {
        String employeeName = UserLoginSessionUtil.getLoginEmployee(req, employeeService).geteCname();
        FrozenVehicleFormal frozenVehicleFormal = frozenVehicleFormalService.insertNullFrozenVehicleFormal(employeeName);
        HttpJson j = new HttpJson();
        j.setSuccess(true);
        j.setObj(frozenVehicleFormal.getId());
        j.setMsg("插入成功");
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

        List<FrozenVehicleFormal> vanFormalList = (List<FrozenVehicleFormal>) JSONArray.toCollection(
                jsonArray, FrozenVehicleFormal.class);

        return frozenVehicleFormalService.insertOrUpdate(vanFormalList, employeeName) ? "success"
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
            FrozenVehicleFormal frozenVehicleFormal = frozenVehicleFormalService.getByPrimaryKey(new BigDecimal(eachId));
            //businessIds.add(vanFormal.getBusinessId());
            BigDecimal businessId=frozenVehicleFormal.getBusinessId();
            if(businessId!=null&&frozenVehicleFormalService.isCostChecked(businessId.toString())){
            	number++;
            }else{
            	frozenVehicleFormalService.delete(frozenVehicleFormal);
            	if(businessId!=null){
            		FrozenVehicle van= frozenVehicleService.getByPrimaryKey(businessId);
            		van.setCheckSign("");
            		frozenVehicleService.update(van, employeeName,true);
            	}
            }
        }
        return String.valueOf(number);
	}	
}
