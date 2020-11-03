package com.mz3co.fleet.admin.controller;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;
import net.sf.json.util.JSONUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.fleet.admin.service.TrackingLogService;
import com.mz3co.fleet.admin.service.VanFormalService;
import com.mz3co.fleet.admin.service.VanTaskService;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.dataaccess.model.VanFormal;
import com.mz3co.fleet.dataaccess.model.VanTask;

@Controller
@RequestMapping(value="/vanTask")
public class VanTaskController {
	@Autowired
	private VanTaskService vanTaskService;
	
	@Autowired
	private TrackingLogService trackingLogService;
	
//	@Autowired
//	private EmployeeService employeeService;

    @Autowired
    private VanFormalService vanFormalService;
    
    
    @RequestMapping(value = "/autoCalculateCost.do")
//    @RequestMapping(value = "/vanAutoCal.do")
	public @ResponseBody Object autoCalculateCost(HttpServletRequest req,@RequestBody BigDecimal ids[]) {// 根据出发地点,目的地点取得公里数，级联
    	
    	return vanTaskService.autoCalculateCost(ids);
	}
    
    
	@RequestMapping(value = "/list.do")
	public @ResponseBody Object list(HttpServletRequest req){ 
		String bIdStr= req.getParameter("businessId");
		BigDecimal businessId=new BigDecimal(bIdStr);
		List<VanTask> list=vanTaskService.getVanTaskByBusinessId(businessId);
		JsonConfig config = new JsonConfig();  
	    config.setIgnoreDefaultExcludes(false);  
	    config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));
		return JSONArray.fromObject(list, config);
		
	}
	
	
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/save.do")
	public @ResponseBody
	String save(HttpServletRequest req) {
		String updated = req.getParameter("updated");
		String inserted = req.getParameter("inserted");
		
//		Employee employee =  UserLoginSessionUtil.getLoginEmployee(req, employeeService);
//		String employeeName = employee == null?"":employee.geteCname();
		// BigDecimal empId= new BigDecimal( user.geteId());

		JSONUtils.getMorpherRegistry().registerMorpher(
				new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));

		JSONArray jsonArray = null;

		if (updated != null)
			jsonArray = JSONArray.fromObject(updated);

		if (inserted != null) 
			jsonArray = JSONArray.fromObject(inserted);

		if (jsonArray == null || jsonArray.size() == 0)
			return "";

		List<VanTask> vanTaskList = (List<VanTask>) JSONArray.toCollection(
				jsonArray, VanTask.class);

        if (vanTaskList.size() > 0) {
            try {
                VanFormal vanFormal = vanFormalService.getByBussinessId(vanTaskList.get(0).getBusinessId());
                StringBuilder builder = new StringBuilder();
                for (VanTask task : vanTaskList) {
                    builder.append(task.getUnloadName())
                            .append(",");
                }
                vanFormal.setTask(builder.toString().substring(0, builder.toString().length() - 1));
                vanFormalService.update(vanFormal);
            } catch (Exception e) {}
        }

		return this.saveVanTaskList(vanTaskList) == true?"success":"error";
	}

	private boolean saveVanTaskList(List<VanTask> vanTaskList
			) {

		for (VanTask vanTask : vanTaskList) {

			if (vanTask.getId() == null) {

				if (vanTaskService.insert(vanTask))
					return false;
			}

			else {
				if (!vanTaskService.update(vanTask))
					return false;
			}

		}

		return true;

	}
	
	@RequestMapping(value = "/delete.do")
	public @ResponseBody String delete(HttpServletRequest req){ 
		String idStr=req.getParameter("ids");
		
//		Employee employee = UserLoginSessionUtil.getLoginEmployee(req, employeeService);
//		String employeeName = employee == null?"":employee.geteCname();
		
		String ids[]=idStr.split(",");
//		for(String id: ids){
//			ContainerCarry containerCarry=containerCarryService.getByPrimaryKey(new BigDecimal(id));
//			containerCarryService.delete(containerCarry);
//		}
		return this.delete(ids) ?"success":"error";
	}
	
	
	
	private boolean delete(String[] ids) {
		// TODO Auto-generated method stub
		
		VanTask vanTask = new VanTask();
		
		for(String id:ids){
			
			vanTask.setId(new BigDecimal(id));
			
			if (!vanTaskService.delete(vanTask))
				return false;
		}
		
		return true;
	}
}
