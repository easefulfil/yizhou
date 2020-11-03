package com.mz3co.fleet.admin.controller;

import java.io.IOException;
import java.math.BigDecimal;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.mz3co.fleet.admin.httpModel.HttpBulkVehicleSearchForm;
import com.mz3co.fleet.admin.httpModel.HttpJson;
import com.mz3co.fleet.admin.service.CommonService;
import com.mz3co.fleet.admin.service.EmployeeService;
import com.mz3co.fleet.admin.service.TrackingLogService;
import com.mz3co.fleet.dataaccess.model.BulkVehicle;


/**
 * @author Best_
 * 2015年11月27日 下午1:23:53
 */
@Controller
@RequestMapping(value = "/BulkVehicle")
public class BulkVehicleController extends CommonController<BulkVehicle> {
	
//	private BulkVehicleService bulkVehicleService;
    
    @Resource(name="bulkVehicleServiceImpl")
    @Override
    public void setCommonService(CommonService<BulkVehicle> commonService) {
        super.setCommonService(commonService);
    }
    
    @Resource(name="employeeServiceImpl")
    @Override
    public void setEmployeeService(EmployeeService employeeService) {
        super.setEmployeeService(employeeService);
    }

    @Resource(name="trackingLogServiceImpl")
    @Override
    public void setTrackingLogService(TrackingLogService trackingLogService) {
        super.setTrackingLogService(trackingLogService);
    }
    
    @RequestMapping(value = "/autoCalculateCost.do")
	public @ResponseBody Object autoCalculateCost(HttpServletRequest req,@RequestBody BigDecimal ids[]) {// 根据出发地点,目的地点取得公里数，级联
    	return super.autoCalculateCost(req,ids);
//  	return 
	}
  

    @RequestMapping(value = "/importExcel.do", method = RequestMethod.POST)
    public void DataInsert(
            @RequestParam("clientFile") MultipartFile clientFile,
            HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        super.DataInsert(clientFile, request, response);
    }

    @RequestMapping(value = "/list.do")
    public @ResponseBody Object list(HttpServletRequest req,
            HttpBulkVehicleSearchForm bulkVehicleSearchForm) {
        return super.list(req, bulkVehicleSearchForm);
    }

    @RequestMapping(value = "/insert.do")
    public @ResponseBody HttpJson insertNullBulkVehicle(HttpServletRequest req) {
        return super.insertNull(req);
    }

    @RequestMapping(value = "/save.do")
    public @ResponseBody String save(HttpServletRequest req) {
        return super.save(req);
    }

    @RequestMapping(value = "/popSave.do")
    public @ResponseBody String popSave_REF(HttpServletRequest req) {
        return super.popSave(req);
    }

    @RequestMapping(value = "/delete.do")
    public @ResponseBody String delete(HttpServletRequest req) {
        return super.delete(req);
    }

    @RequestMapping(value = "/checkBill.do")
    public @ResponseBody String checkBill_REF(HttpServletRequest req) {
        return super.checkBill(req);
    }

    @RequestMapping(value = "/auditCheck.do")
    public @ResponseBody Object auditCheck(HttpServletRequest req) {
        return super.auditCheck(req);
    }

    @RequestMapping(value = "/getBulkVehicleCosts.do")
    public @ResponseBody Object getBulkVehicleCosts(HttpServletRequest req) {
        return super.getCosts(req);
    }
}
