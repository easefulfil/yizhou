package com.mz3co.fleet.admin.controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectOutputStream.PutField;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.util.JSONUtils;

import org.apache.commons.lang.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.fleet.admin.httpModel.HttpCostsSearchForm;
import com.mz3co.fleet.admin.httpModel.HttpVanSearchForm;
import com.mz3co.fleet.admin.service.CostsService;
import com.mz3co.fleet.admin.service.EmployeeService;
import com.mz3co.fleet.admin.service.ExcelJson;
import com.mz3co.fleet.admin.service.ExcelJson2;
import com.mz3co.fleet.admin.service.impl.ExcelService;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.admin.util.FleetConst;
import com.mz3co.fleet.admin.util.FleetUtils;
import com.mz3co.fleet.admin.util.UserLoginSessionUtil;
import com.mz3co.fleet.dataaccess.model.Contact;
import com.mz3co.fleet.dataaccess.model.Costs;
import com.mz3co.fleet.dataaccess.model.Employee;

@Controller
@RequestMapping(value = "/costs")
public class CostsController {

	@Autowired
	private CostsService costsService;

	@Autowired
	private EmployeeService employeeService;

	@Autowired
	private ExcelService excelService;

	// @Autowired
	// private CodeLibraryService codeLibraryService;

	@RequestMapping(value = "/list.do")
	@Transactional
	public @ResponseBody Object list(HttpServletRequest req) {
		String bIdStr = (String) req.getParameter("businessId");
		String isFormal = (String) req.getParameter("isFormal");
		String businessType = (String) req.getParameter("businessType");
		String vehicleIdStr = (String) req.getParameter("vehicleId");
		String contactIdStr = (String) req.getParameter("contactId");
		String timeStartStr = req.getParameter("timeStart");
		String timeEndStr = req.getParameter("timeEnd");
		Integer pageSize = Integer.parseInt(req.getParameter("rows"));
		Integer pageNow = Integer.parseInt(req.getParameter("page"));
		BigDecimal businessId = null;
		if (bIdStr != null)
			businessId = new BigDecimal(bIdStr);
		List<BigDecimal> vehicleIds = null;
		if (!FleetUtils.isEmptyStr(vehicleIdStr)) {
			String[] vehicleIdStrs = vehicleIdStr.split(",");
			vehicleIds = new ArrayList<>();
			for (String vids : vehicleIdStrs) {
				vehicleIds.add(new BigDecimal(vids));
			}
		}
		Long contactId = null;
		if (!FleetUtils.isEmptyStr(contactIdStr))
			contactId = new Long(contactIdStr);
		Date timeStart = null;
		if (!FleetUtils.isEmptyStr(timeStartStr)) {
			try {
				timeStart = FleetUtils.formatDate(timeStartStr);
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		Date timeEnd = null;
		if (!FleetUtils.isEmptyStr(timeEndStr)) {
			try {
				timeEnd = FleetUtils.formatDate(timeEndStr);
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}

		Map<String, Object> map = costsService.getCostsByBusinessId(businessId, businessType, isFormal, vehicleIds,
				contactId, timeStart, timeEnd, pageSize, pageNow);
		return map;
	}

	@RequestMapping(value = "/specialFeeList.do") // 特殊费用查询-fqm add
	public @ResponseBody Object list(HttpServletRequest req, HttpCostsSearchForm costsSearchForm) {
		String queryOption = (String) req.getParameter("queryOption");
		Integer pageSize;
		Integer pageNow;
		if (req.getParameter("rows") == null) {
			pageSize = Integer.MAX_VALUE;
		} else {
			pageSize = Integer.parseInt(req.getParameter("rows"));
		}
		if (req.getParameter("page") == null) {
			pageNow = new Integer(1);
		} else {
			pageNow = Integer.parseInt(req.getParameter("page"));
		}
		costsSearchForm.setQueryOption(queryOption);
		Map<String, Object> map = costsService.getVanByPage(costsSearchForm, pageSize, pageNow);
		return JSONObject.fromObject(map);
	}

	private boolean isValidCost(Costs cost) {
		return !FleetUtils.isEmptyStr(cost.getFleetName()) && cost.getVehicleId() != null
				&& !FleetUtils.isEmptyStr(cost.getBusinessType());
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/save.do")
	@Transactional
	public @ResponseBody String save(HttpServletRequest req) {
		String updated = req.getParameter("updated");
		String inserted = req.getParameter("inserted");

		JSONUtils.getMorpherRegistry().registerMorpher(new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));
		if (updated != null) {
			try {
				JSONArray jsonArray = JSONArray.fromObject(updated);
				List<Costs> listUpdated = (List<Costs>) JSONArray.toCollection(jsonArray, Costs.class);
				for (Costs costs : listUpdated) {
					if (!isValidCost(costs)) {
						return "error";
					}
				}

				Employee employee = UserLoginSessionUtil.getLoginEmployee(req, employeeService);
				String employeeName = employee.geteCname();
				costsService.update(listUpdated, employeeName);
			} catch (Exception e) {
				e.printStackTrace();
				return "error";
			}
		}

		if (inserted != null) {
			try {
				JSONArray jsonArray = JSONArray.fromObject(inserted);
				List<Costs> listInserted = (List<Costs>) JSONArray.toCollection(jsonArray, Costs.class);
				for (Costs costs : listInserted) {
					if (!isValidCost(costs)) {
						return "error";
					}
				}
				Employee employee = UserLoginSessionUtil.getLoginEmployee(req, employeeService);
				String employeeName = employee.geteCname();
				costsService.insert(listInserted, employeeName);
			} catch (Exception e) {
				e.printStackTrace();
				return "error";
			}
		}
		return "success";
	}

	@RequestMapping(value = "/uncheckbill.do")
	public @ResponseBody String uncheckbill(HttpServletRequest req) {
		String idStr = req.getParameter("ids");
		String ids[] = idStr.split(",");
		for (String id : ids) {
			Costs costs = costsService.getByPrimaryKey(new BigDecimal(id));
			Employee employee = UserLoginSessionUtil.getLoginEmployee(req, employeeService);
			String employeeName = employee.geteCname();
			costsService.delete(costs, employeeName);
		}
		return "success";
	}

	@RequestMapping(value = "/delete.do")
	public @ResponseBody String delete(HttpServletRequest req) {
		String idStr = req.getParameter("ids");
		String ids[] = idStr.split(",");
		for (String id : ids) {
			Costs costs = costsService.getByPrimaryKey(new BigDecimal(id));
			Employee employee = UserLoginSessionUtil.getLoginEmployee(req, employeeService);
			String employeeName = employee.geteCname();
			costsService.delete(costs, employeeName, true);
		}
		return "success";
	}

	// @RequestMapping(value = "/test.do")
	// public @ResponseBody String test(HttpServletRequest req) {
	//
	// excelService.test();
	//
	// return "success";
	// }

	@RequestMapping("/containerExcel.do")
	public @ResponseBody String excelExport(String businessType, // 拖卡/带货
			String io, // 收/付
			String clientId, // 客户
			String check, // 是否审核，“已审核”，“未审核”
			String timeStart, String timeEnd, HttpServletResponse response) throws UnsupportedEncodingException {

		// 验证数据
		// boolean isExist;

		// if (StringUtils.isEmpty(client)) {
		// System.out.println("客户为空");
		// response.setHeader("Content-Disposition", "attachment;fileName=" +
		// URLEncoder.encode("记录不存在", "UTF-8") + ".txt");
		// return "记录不存在";
		// }

		//

		response.setCharacterEncoding("utf-8");
		response.setContentType("multipart/form-data");
		HSSFWorkbook wb = null;
		String filename = "";

		if (StringUtils.isEmpty(timeStart))
			timeStart = DateHandler.dateToStr(new Date(0), "yyyy-MM-dd");

		if (StringUtils.isEmpty(timeEnd))
			timeEnd = DateHandler.dateToStr(new Date(), "yyyy-MM-dd");

		String clientName = ((Contact) FleetConst.CONTACT_ID_MAP.get(Long.parseLong(clientId))).getCname();

		if (businessType.equals("拖卡") && io.equals("收")) {
			filename = clientName + "客户-" + check + "应收拖卡（" + timeStart + "至" + timeEnd + "）";
			wb = excelService.getContainer(clientId, timeStart, timeEnd, io, check, filename, "container",
					"excelTpls/containerE_I");
		}
		if (businessType.equals("拖卡") && io.equals("付")) {
			filename = clientName + "客户-" + check + "应付拖卡（" + timeStart + "至" + timeEnd + "）";
			wb = excelService.getContainer(clientId, timeStart, timeEnd, io, check, filename, "container",
					"excelTpls/containerE_O");
		}
		if (businessType.equals("带货") && io.equals("收")) {
			filename = clientName + "客户-" + check + "应收带货（" + timeStart + "至" + timeEnd + "）";
			wb = excelService.getContainerC(clientId, timeStart, timeEnd, io, check, filename, "containerCarry",
					"excelTpls/containerEC_I");
		}
		if (businessType.equals("带货") && io.equals("付")) {
			filename = clientName + "客户-" + check + "应付带货（" + timeStart + "至" + timeEnd + " ）";
			wb = excelService.getContainerC(clientId, timeStart, timeEnd, io, check, filename, "containerCarry",
					"excelTpls/containerEC_O");
		}

		if (wb == null) {
			System.out.println("记录不存在");
			response.setHeader("Content-Disposition",
					"attachment;fileName=" + URLEncoder.encode("记录不存在", "UTF-8") + ".txt");
			return "记录不存在";
		}
		response.setHeader("Content-Disposition",
				"attachment;fileName=" + URLEncoder.encode(filename, "UTF-8") + ".xls");
		try {

			OutputStream os = response.getOutputStream();
			wb.write(os);
			os.flush();
			// 这里主要关闭。
			os.close();

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		// 返回值要注意，要不然就出现下面这句错误！
		// java+getOutputStream() has already been called for this response
		return "生成成功";
	}
	

	@RequestMapping("/containerExcelA.do")
	public @ResponseBody String excelExportA(String businessType, // 拖卡/带货
			String io, // 收/付
			String clientId, // 客户
			String check, // 是否审核，“已审核”，“未审核”
			String timeStart, String timeEnd, HttpServletResponse response) throws UnsupportedEncodingException { // 核算利润

		//
		response.setCharacterEncoding("utf-8");
		response.setContentType("multipart/form-data");
		HSSFWorkbook wb = null;

		if (StringUtils.isEmpty(timeStart))
			timeStart = DateHandler.dateToStr(new Date(0), "yyyy-MM-dd");

		if (StringUtils.isEmpty(timeEnd))
			timeEnd = DateHandler.dateToStr(new Date(), "yyyy-MM-dd");

		String clientName = ((Contact) FleetConst.CONTACT_ID_MAP.get(Long.parseLong(clientId))).getCname();

		String filename = clientName + "客户-" + check + "核算利润（" + timeStart + "至" + timeEnd + "）";

		wb = excelService.getContainerProfit(clientId, timeStart, timeEnd, check, businessType, filename);

		if (wb == null) {
			System.out.println("记录不存在");
			response.setHeader("Content-Disposition",
					"attachment;fileName=" + URLEncoder.encode("记录不存在", "UTF-8") + ".txt");
			return "记录不存在";
		}
		response.setHeader("Content-Disposition",
				"attachment;fileName=" + URLEncoder.encode(filename, "UTF-8") + ".xls");
		try {

			OutputStream os = response.getOutputStream();
			wb.write(os);
			os.flush();
			// 这里主要关闭。
			os.close();

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		// 返回值要注意，要不然就出现下面这句错误！
		// java+getOutputStream() has already been called for this response
		return "生成成功";
	}

	@RequestMapping("/vehicleExport.do")
	public @ResponseBody String vehicleExport(String vehicleBelong, // 拖卡/带货
			String business, // 业务类型，“container”，“van”，“bulkvehicle”，“frozenvehicle”，“danvehicle”
			String check, // 是否审核，“已审核”，“未审核”
			String timeStart, String timeEnd, HttpServletResponse response) throws UnsupportedEncodingException { // 核算利润

		// 验证数据
		// boolean isExist;
		//
		// if (StringUtils.isEmpty(client)) {
		// System.out.println("客户为空");
		// response.setHeader("Content-Disposition", "attachment;fileName=" +
		// URLEncoder.encode("记录不存在", "UTF-8") + ".txt");
		// return "记录不存在";
		// }

		//
		System.out.println(vehicleBelong);
		response.setCharacterEncoding("utf-8");
		response.setContentType("multipart/form-data");
		HSSFWorkbook wb = null;
		String filename = null;

		if (StringUtils.isEmpty(timeStart))
			timeStart = DateHandler.dateToStr(new Date(0), "yyyy-MM-dd");

		if (StringUtils.isEmpty(timeEnd))
			timeEnd = DateHandler.dateToStr(new Date(), "yyyy-MM-dd");

		filename = vehicleBelong + "收支明细表-" + check + "（" + timeStart + "至" + timeEnd + "）";
		// vehicleType = "danVehicle";
		wb = excelService.getVehicle(vehicleBelong, timeStart, timeEnd, check, business, filename,
				"excelTpls/vehicleE");

		if (wb == null) {
			System.out.println("记录不存在");
			response.setHeader("Content-Disposition",
					"attachment;fileName=" + URLEncoder.encode("记录不存在", "UTF-8") + ".txt");
			return "记录不存在";
		}
		response.setHeader("Content-Disposition",
				"attachment;fileName=" + URLEncoder.encode(filename, "UTF-8") + ".xls");
		try {

			OutputStream os = response.getOutputStream();
			wb.write(os);
			os.flush();
			// 这里主要关闭。
			os.close();

		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		// 返回值要注意，要不然就出现下面这句错误！
		// java+getOutputStream() has already been called for this response
		return "生成成功";
	}

	@RequestMapping(value = "/exportExcel.do")
	public  void exportExcel(String timeStart, String timeEnd ,String vehicleBelong,String business,String check,String clientId, HttpServletRequest request,
			HttpServletResponse response) {
		JSONObject json = new JSONObject();
		String excelFileName;
		String clientIdField;
		String businessType = "";
		String costsBusiness_Type=null;
		String vehicleBelongTable = null;
		String checkStatus;
		String vehicleModel="车型:";
		String clientName = ((Contact) FleetConst.CONTACT_ID_MAP.get(Long.parseLong(clientId))).getCname();
		if (business!=null){
		if (business.contains("container")){

		businessType=businessType+"and isjk='是'";
		vehicleModel=vehicleModel+" 集卡";
		}
		if (business.contains("van")){
			businessType=businessType+"and isxc='是'";
		vehicleModel=vehicleModel+" 厢车";}
		if (business.contains("bulkvehicle")){
		businessType=businessType+"and issh='是'";
		vehicleModel=vehicleModel+" 散货";}
		if (business.contains("frozenvehicle")){
		businessType=businessType+"and islc='是'";
		vehicleModel=vehicleModel+" 冷藏";}
		if (business.contains("danvehicle")){
		businessType=businessType+"and iswhp='是'";
		vehicleModel=vehicleModel+" 危化品车";
		}
		}
		else{
			businessType=null;
		}
		String filename = clientName +"-"+vehicleBelong+"驾驶员"+ "产值核算表-"+"（" + vehicleModel + "）" +"-"+check + "（" + timeStart + "至" + timeEnd + "）";
		if (StringUtils.isEmpty(timeStart))
			timeStart = DateHandler.dateToStr(new Date(0), "yyyy-MM-dd");

		if (StringUtils.isEmpty(timeEnd))
			timeEnd = DateHandler.dateToStr(new Date(), "yyyy-MM-dd");
		if(vehicleBelong.equals("厢车")){
			clientIdField="client_code";
			
		}else{
			clientIdField="client_name";
		}
		if(vehicleBelong.equals("集卡")){
			vehicleBelongTable="container";
			costsBusiness_Type="container";
		}else if(vehicleBelong.equals("厢车")){
			vehicleBelongTable="van";
			costsBusiness_Type="van";
		}else if(vehicleBelong.equals("散货")){
			vehicleBelongTable="bulk_vehicle";
			costsBusiness_Type="bulkVehicle";
		}else if(vehicleBelong.equals("危化")){
			vehicleBelongTable="dan_vehicle";
			costsBusiness_Type="danVehicle";
		}else if(vehicleBelong.equals("冷藏")){
			vehicleBelongTable="frozen_vehicle";
			costsBusiness_Type="frozenVehicle";
		}


			if(check.equals("未审核")){
				checkStatus="0";
			}else{
				checkStatus="0,1,9";
			}
			
		JSONArray Ids = excelService.test(timeStart,timeEnd,businessType,costsBusiness_Type,vehicleBelong,vehicleBelongTable,clientIdField,clientId,checkStatus);
		JSONObject obj2 = new JSONObject();
		if(Ids != null){
			obj2.put("data", Ids);
		/*
		 * Object obj1 = Ids.toArray()[0]; JSONObject obj2 = (JSONObject) obj1;
		 */

		try {
			excelFileName = new String(("集卡带货、厢车、冷藏车驾驶员产值核算表收支明细表.xls").getBytes("gb2312"), "ISO8859-1");
			response.setContentType("octets/stream");
			response.addHeader("Content-Disposition", "attachment;filename=" + excelFileName);
		} catch (UnsupportedEncodingException e1) {
			e1.printStackTrace();
		}
		JSONUtils.getMorpherRegistry()
				.registerMorpher(new DateMorpherEx(new String[] { "yyyy-MM-dd HH:mm:ss" }, (Date) null));
		try {
			OutputStream out = response.getOutputStream();
			// scheduleEmployeeService.exportExcel(scheduleMonth,osId, out);
			ExcelJson excelJson = new ExcelJson();
			excelJson.createExcel(out, obj2,filename);
			out.close();
			System.out.println("excel out");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		}else{
			try {
				response.setHeader("Content-Disposition",
						"attachment;fileName=" + URLEncoder.encode("记录不存在", "UTF-8") + ".txt");
			} catch (UnsupportedEncodingException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	@RequestMapping("/containerExcel2.do")
	public @ResponseBody void excelExport2(String businessType, // 拖卡/带货
			String io, // 收/付
			String clientId, // 客户
			String check, // 是否审核，“已审核”，“未审核”
			String timeStart, String timeEnd, HttpServletResponse response) throws UnsupportedEncodingException {
		
		// 验证数据
		// boolean isExist;
		
		// if (StringUtils.isEmpty(client)) {
		// System.out.println("客户为空");
		// response.setHeader("Content-Disposition", "attachment;fileName=" +
		// URLEncoder.encode("记录不存在", "UTF-8") + ".txt");
		// return "记录不存在";
		// }
		
		//
		if(clientId.equals("")){
			clientId=null;
		}
		String clientName = "";
		response.setCharacterEncoding("utf-8");
		response.setContentType("multipart/form-data");
		HSSFWorkbook wb = null;
		String filename = "";
		JSONObject json = new JSONObject();
		if (StringUtils.isEmpty(timeStart))
			timeStart = DateHandler.dateToStr(new Date(0), "yyyy-MM-dd");
		
		if (StringUtils.isEmpty(timeEnd))
			timeEnd = DateHandler.dateToStr(new Date(), "yyyy-MM-dd");
		if(clientId!=null){
		clientName = ((Contact) FleetConst.CONTACT_ID_MAP.get(Long.parseLong(clientId))).getCname();
		}
		filename=clientName +"  "+ "集卡带货分类型产值核算表-" +"-"+ "（" + timeStart + "至" + timeEnd + "）";
		JSONArray Ids = excelService.getContainer2( clientId,  timeStart,  timeEnd);
		JSONObject obj2 = new JSONObject();
		if(Ids != null){
			obj2.put("data", Ids);
		/*
		 * Object obj1 = Ids.toArray()[0]; JSONObject obj2 = (JSONObject) obj1;
		 */

		try {
			String excelFileName = new String(("集卡带货分类型产值核算表.xls").getBytes("gb2312"), "ISO8859-1");
			response.setContentType("octets/stream");
			response.addHeader("Content-Disposition", "attachment;filename=" + excelFileName);
		} catch (UnsupportedEncodingException e1) {
			e1.printStackTrace();
		}
		JSONUtils.getMorpherRegistry()
				.registerMorpher(new DateMorpherEx(new String[] { "yyyy-MM-dd HH:mm:ss" }, (Date) null));
		try {
			OutputStream out = response.getOutputStream();
			// scheduleEmployeeService.exportExcel(scheduleMonth,osId, out);
			ExcelJson2 excelJson = new ExcelJson2();
			excelJson.createExcel(out, obj2,filename);
			out.close();
			System.out.println("excel out");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		}else{
			try {
				response.setHeader("Content-Disposition",
						"attachment;fileName=" + URLEncoder.encode("记录不存在", "UTF-8") + ".txt");
			} catch (UnsupportedEncodingException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
	
	}
}
