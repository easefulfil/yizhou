package com.mz3co.fleet.admin.controller;

import com.mz3co.fleet.admin.service.EmployeeService;
import com.mz3co.fleet.admin.service.TrackingLogService;
import com.mz3co.fleet.admin.service.VanFormalService;
import com.mz3co.fleet.admin.service.FrozenVehicleTaskService;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.admin.util.UserLoginSessionUtil;
import com.mz3co.fleet.dataaccess.model.Employee;
import com.mz3co.fleet.dataaccess.model.VanFormal;
import com.mz3co.fleet.dataaccess.model.FrozenVehicleTask;
import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;
import net.sf.json.util.JSONUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Controller
@RequestMapping(value="/frozenVehicleTask")
public class FrozenVehicleTaskController {
	@Autowired
	private FrozenVehicleTaskService frozenVehicleTaskService;
	
	@Autowired
	private TrackingLogService trackingLogService;
	
	@Autowired
	private EmployeeService employeeService;

    @Autowired
    private VanFormalService vanFormalService;
	
	@RequestMapping(value = "/list.do")
	
	public @ResponseBody Object list(HttpServletRequest req){ 
		String bIdStr=(String)req.getParameter("businessId");
		BigDecimal businessId=new BigDecimal(bIdStr);
		List<FrozenVehicleTask> list=frozenVehicleTaskService.getFrozenVehicleTaskByBusinessId(businessId);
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
		
		Employee employee =  UserLoginSessionUtil.getLoginEmployee(req, employeeService);
		String employeeName = employee == null?"":employee.geteCname();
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

		List<FrozenVehicleTask> frozenVehicleTaskList = (List<FrozenVehicleTask>) JSONArray.toCollection(
				jsonArray, FrozenVehicleTask.class);

        if (frozenVehicleTaskList.size() > 0) {
            try {
                VanFormal vanFormal = vanFormalService.getByBussinessId(frozenVehicleTaskList.get(0).getBusinessId());
                StringBuilder builder = new StringBuilder();
                for (FrozenVehicleTask task : frozenVehicleTaskList) {
                    builder.append(task.getUnloadName())
                            .append(",");
                }
                vanFormal.setTask(builder.toString().substring(0, builder.toString().length() - 1));
                vanFormalService.update(vanFormal);
            } catch (Exception e) {}
        }

		return this.saveFrozenVehicleTaskList(frozenVehicleTaskList,employeeName) == true?"success":"error";
	}

	private boolean saveFrozenVehicleTaskList(List<FrozenVehicleTask> frozenVehicleTaskList,
			String employeeName) {

		for (FrozenVehicleTask frozenVehicleTask : frozenVehicleTaskList) {

			if (frozenVehicleTask.getId() == null) {

				if (frozenVehicleTaskService.insert(frozenVehicleTask, employeeName))
					return false;
			}

			else {
				if (!frozenVehicleTaskService.update(frozenVehicleTask, employeeName))
					return false;
			}

		}

		return true;

	}
	
	@RequestMapping(value = "/delete.do")
	public @ResponseBody String delete(HttpServletRequest req){ 
		String idStr=req.getParameter("ids");
		
		Employee employee = UserLoginSessionUtil.getLoginEmployee(req, employeeService);
		String employeeName = employee == null?"":employee.geteCname();
		
		String ids[]=idStr.split(",");
//		for(String id: ids){
//			ContainerCarry containerCarry=containerCarryService.getByPrimaryKey(new BigDecimal(id));
//			containerCarryService.delete(containerCarry);
//		}
		return this.delete(ids) ?"success":"error";
	}
	
	
	
	private boolean delete(String[] ids) {
		// TODO Auto-generated method stub
		
		FrozenVehicleTask frozenVehicleTask = new FrozenVehicleTask();
		
		for(String id:ids){
			
			frozenVehicleTask.setId(new BigDecimal(id));
			
			if (!frozenVehicleTaskService.delete(frozenVehicleTask))
				return false;
		}
		
		return true;
	}
}
