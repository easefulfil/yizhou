package com.mz3co.fleet.admin.controller;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.fleet.admin.httpModel.HttpBulkVehicleSearchForm;
import com.mz3co.fleet.admin.httpModel.HttpJson;
import com.mz3co.fleet.admin.service.CommonFormalService;
import com.mz3co.fleet.admin.service.CommonService;
import com.mz3co.fleet.admin.service.EmployeeService;
import com.mz3co.fleet.dataaccess.model.BulkVehicle;
import com.mz3co.fleet.dataaccess.model.BulkVehicleFormal;


/**
 * @author Best_
 * 2015年11月27日 下午2:15:27
 */
@Controller
@RequestMapping(value = "/BulkVehicleFormal")
public class BulkVehicleFormalController extends
        CommonFormalController<BulkVehicleFormal, BulkVehicle> {

    @Resource(name="bulkVehicleServiceImpl")
    @Override
    public void setCommonService(CommonService<BulkVehicle> commonService) {
        super.setCommonService(commonService);
    }
    @Resource(name="bulkVehicleFormalServiceImpl")
    @Override
    public void setCommonFormalService(
            CommonFormalService<BulkVehicleFormal> commonFormalService) {
        super.setCommonFormalService(commonFormalService);
    }
    @Resource(name="employeeServiceImpl")
    @Override
    public void setEmployeeService(EmployeeService employeeService) {
        super.setEmployeeService(employeeService);
    }

    @RequestMapping(value = "/list.do")
    public @ResponseBody Object list(HttpServletRequest req,
            HttpBulkVehicleSearchForm bulkVehicleSearchForm) {
        return super.lists(req, bulkVehicleSearchForm);
    }

    @RequestMapping(value = "/insert.do")
    public @ResponseBody HttpJson insertNullContainer(HttpServletRequest req) {
        return super.insertNull(req);
    }

    @RequestMapping(value = "/save.do")
    public @ResponseBody String save(HttpServletRequest req) {
        return super.save(req);
    }

    @RequestMapping(value = "/popSave.do")
    public @ResponseBody String popSave(HttpServletRequest req) {
        return super.popSave(req);
    }

    @RequestMapping(value = "/delete.do")
    public @ResponseBody String delete(HttpServletRequest req) {
        return super.delete(req);
    }

    @RequestMapping(value = "/getContainerCosts.do")
    public @ResponseBody Object getContainerCosts(HttpServletRequest req) {
        return super.getCosts(req);
    }
}
