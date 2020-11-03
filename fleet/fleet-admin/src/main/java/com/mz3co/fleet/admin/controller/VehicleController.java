package com.mz3co.fleet.admin.controller;
import com.mz3co.fleet.admin.httpModel.HttpVehicleNoCombox;
import com.mz3co.fleet.admin.httpModel.HttpVehicleSearchForm;
import com.mz3co.fleet.admin.service.CodeLibraryService;
import com.mz3co.fleet.admin.service.SetService;
import com.mz3co.fleet.admin.service.VehicleSevice;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.admin.util.EasyuiTreeNode;
import com.mz3co.fleet.admin.util.MyUtil;
import com.mz3co.fleet.dataaccess.model.Vehicle;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.util.JSONUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;

import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
@Controller
@RequestMapping(value = "/vehicle")
public class VehicleController {
    @Autowired
    private VehicleSevice vehicleSevice;
    @Autowired
    private CodeLibraryService codeLibraryService;
    @Autowired
    private SetService setService;
    @RequestMapping(value = "/list.do")
    public @ResponseBody
    JSONObject list(HttpServletRequest req,
                    HttpVehicleSearchForm vehicleSearchForm) {
        Integer pageSize;
        Integer pageNow;
        if (req.getParameter("rows") == null
                || req.getParameter("page") == null) {
            pageSize = null;
            pageNow = null;
        } else {
            pageSize = Integer.parseInt(req.getParameter("rows"));
            pageNow = Integer.parseInt(req.getParameter("page"));
        }
        String queryOption = (String) req.getParameter("queryOption");
        String statusQueryOption = (String) req.getParameter("statusQueryOption");
        vehicleSearchForm.setQueryOption(queryOption);
        Map<String, Object> map = vehicleSevice.getVehicleByPage(
                vehicleSearchForm, pageSize, pageNow);
        return JSONObject.fromObject(map);
    }
    //车辆季检 年检 保险提
    @RequestMapping(value = "/listremain.do")
    public @ResponseBody
    JSONObject listremain(HttpServletRequest req,
                          HttpVehicleSearchForm vehicleSearchForm) {
        Integer pageSize;
        Integer pageNow;
        if (req.getParameter("rows") == null
                || req.getParameter("page") == null) {
            pageSize = null;
            pageNow = null;
        } else {
            pageSize = Integer.parseInt(req.getParameter("rows"));
            pageNow = Integer.parseInt(req.getParameter("page"));
        }
        String fileName =  req.getRealPath("/")+"/WEB-INF/classes/SystemSetting.properties";
        JSONObject j = new JSONObject();
        j = setService.getSystemConfig(fileName);
        String timeStart=new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        vehicleSearchForm.setTimeStart(timeStart);//检测提醒时间从当前日期开始，年检、季检等时间需进行月份、日期的处理
        if(req.getParameter("queryOption").equals("serviceExamineDate")){//年检提醒默认当前月
            vehicleSearchForm.setTimeStart(new SimpleDateFormat("MM").format(new Date()));
            //vehicleSearchForm.setTimeEnd(DateHandler.addDay(timeStart, j.getInt("vehicleYearPlan")));
            vehicleSearchForm.setTimeEnd(new SimpleDateFormat("MM").format(new Date()));
        }
        if(req.getParameter("queryOption").equals("examineSeasonDate")){//季检提醒起始日期默认今天，截止日期为今天加上系统设置里面的时间
            vehicleSearchForm.setTimeStart(new SimpleDateFormat("MM-dd").format(new Date()));
            String timeEndTemp = DateHandler.addDay(timeStart, j.getInt("vehicleSeasonPlan"));
            Date timeEnd = DateHandler.strToDate(timeEndTemp, "yyyy-MM-dd");
            vehicleSearchForm.setTimeEnd(new SimpleDateFormat("MM-dd").format(timeEnd));
        }
        if(req.getParameter("queryOption").equals("oilRemind"))
            vehicleSearchForm.setTimeEnd(DateHandler.addDay(timeStart, j.getInt("oilRemind")));
        if(req.getParameter("queryOption").equals("hubRemind"))
            vehicleSearchForm.setTimeEnd(DateHandler.addDay(timeStart, j.getInt("hubRemind")));
        if(req.getParameter("queryOption").equals("compulsoryInsuranceTime"))
            vehicleSearchForm.setTimeEnd(DateHandler.addDay(timeStart, j.getInt("compulsoryInsuranceTime")));
        if(req.getParameter("queryOption").equals("businessInsuranceTime"))
            vehicleSearchForm.setTimeEnd(DateHandler.addDay(timeStart, j.getInt("businessInsuranceTime")));
        if(req.getParameter("queryOption").equals("carrierInsuranceTime"))
            vehicleSearchForm.setTimeEnd(DateHandler.addDay(timeStart, j.getInt("carrierInsuranceTime")));
        //	vehicleSearchForm.setQueryOption(queryOption);
        Map<String, Object> map = vehicleSevice.getVehicleByPage(
                vehicleSearchForm, pageSize, pageNow);
        return JSONObject.fromObject(map);
    }
    @SuppressWarnings("unchecked")
    @RequestMapping(value = "/save.do")
    public @ResponseBody
    String save(HttpServletRequest req) {
        // String inserted=vehicle.toString();

        String inserted = req.getParameter("inserted");
        // String inserted = req.getParameter("inserted");
        String updated = req.getParameter("updated");

        JSONUtils.getMorpherRegistry().registerMorpher(
                new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));
        if (inserted != null) {
            inserted = "[" + inserted + "]";

            JSONArray jsonArray = JSONArray.fromObject(inserted);
            List<Vehicle> listInserted = (List<Vehicle>) JSONArray
                    .toCollection(jsonArray, Vehicle.class);
            for (Vehicle vehicles : listInserted) {
                // vehicle.setEditTime(new Date());
            	vehicles.setStatusEdittime(new Date());
                Vehicle v = vehicleSevice.insert(vehicles);
                if(v == null) {
                    
                    throw new RuntimeException("车辆信息已存在!");
                }
            }
        }
        if (updated != null) {
            updated = "[" + updated + "]";
            JSONArray jsonArray = JSONArray.fromObject(updated);
            List<Vehicle> listupdated = (List<Vehicle>) JSONArray.toCollection(
                    jsonArray, Vehicle.class);
            for (Vehicle vehicle : listupdated) {
                // vehicle.setEditTime(new Date());
            	Vehicle v = vehicleSevice.getByPrimaryKey(vehicle.getId());
            	if((v.getStatus()!= null && !(v.getStatus().equals(vehicle.getStatus())))||(v.getStatus() == null && vehicle.getStatus() != null)){
            		vehicle.setStatusEdittime(new Date());
            	}
                vehicleSevice.update(vehicle);
            }
        }
        return "success";
    }
    @SuppressWarnings("unchecked")
    @RequestMapping(value = "/remindSave.do")
    public @ResponseBody String saveRemind(HttpServletRequest req){ //保存修改后的提醒时间
        String updated = req.getParameter("updated");
        JSONUtils.getMorpherRegistry().registerMorpher(
                new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));
        if(updated != null){
            JSONArray jsonArray=JSONArray.fromObject(updated);
            List<Vehicle> listUpdated = (List<Vehicle>)JSONArray.toCollection(jsonArray, Vehicle.class);
            for(Vehicle vehicle: listUpdated){
                vehicleSevice.update(vehicle);
            }
        }
        return "success";
    }
    @RequestMapping(value = "/delete.do")
    public @ResponseBody
    String delete(HttpServletRequest req) {
        String ids = req.getParameter("ids");
        String Id[] = ids.split(",");
        for (String id : Id) {
            // Long Id=Long.parseLong(id);
            BigDecimal Ids = new BigDecimal(id);
            Vehicle vehicle = vehicleSevice.getByPrimaryKey(Ids);
            vehicleSevice.delete(vehicle);
        }
        return "success";
    }
    @RequestMapping(value = "/getVehicleNoCombox.do")
    public @ResponseBody
    Object getVehicleNoCombox(
            @RequestParam(value = "vehicleType", required = false) String vehicleType, @RequestParam(value = "fleetName", required = false) String fleetName) {
        //vehicleType = MyUtil.toUTF8(vehicleType);
        List<HttpVehicleNoCombox> list = vehicleSevice.getVehicleNoCombox(vehicleType, fleetName);
        if (list == null) return "";
        return JSONArray.fromObject(list);
    }
    
    
    @RequestMapping(value = "/getDriverCombox.do")
    public @ResponseBody
    Object getDriverCombox(@RequestParam(value = "Id", required = false) BigDecimal Id) {//根据id取得司机以及下面的电话，便于级联
        Vehicle driver= vehicleSevice.getByPrimaryKey(Id);
        String drinername="[{driver:'" + driver.getDriver()+"'}]";
        JSONArray jsonArray=JSONArray.fromObject(drinername);
        return jsonArray;
    }
    
    
    @RequestMapping(value = "/getDriverTelCombox.do")
    public  @ResponseBody
    Object getDriverTel(@RequestParam(value = "Id", required = false) BigDecimal Id) {
        Vehicle driver= vehicleSevice.getByPrimaryKey(Id);
        String drinertel="[{driverTel:'" + driver.getDriverTel()+"'}]";
        JSONArray jsonArray=JSONArray.fromObject(drinertel);
        return jsonArray;
    }
    @RequestMapping(value = "/getTree.do")
    @ResponseBody
    public List<EasyuiTreeNode> tree(String id,HttpServletRequest req,Vehicle vehicle) {
        String vehicleNo=req.getParameter("vehicleNo");
        return vehicleSevice.getTree(id,vehicle);
    }
}
