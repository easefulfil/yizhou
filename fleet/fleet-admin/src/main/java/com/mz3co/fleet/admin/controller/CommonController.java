package com.mz3co.fleet.admin.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.util.JSONUtils;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.mz3co.fleet.admin.httpModel.HttpJson;
import com.mz3co.fleet.admin.httpModel.HttpSearchForm;
import com.mz3co.fleet.admin.service.CommonService;
import com.mz3co.fleet.admin.service.EmployeeService;
import com.mz3co.fleet.admin.service.TrackingLogService;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.admin.util.ExcelReader;
import com.mz3co.fleet.admin.util.UserLoginSessionUtil;
import com.mz3co.fleet.dataaccess.model.Employee;
/**
 * @author Best_
 * 2015年11月27日 下午2:15:44
 */
@SuppressWarnings("unchecked")
public class CommonController<T> {
    private CommonService<T> commonService;
    private EmployeeService employeeService;
    private TrackingLogService trackingLogService;
    
    public void setCommonService(CommonService<T> commonService) {
        this.commonService = commonService;
    }

    public void setEmployeeService(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    public void setTrackingLogService(TrackingLogService trackingLogService) {
        this.trackingLogService = trackingLogService;
    }

    private Class<T> clazz;

    public CommonController() {
        ParameterizedType type = (ParameterizedType) this.getClass()
                .getGenericSuperclass();
        clazz = (Class<T>) type.getActualTypeArguments()[0];
    }
    
    private Object invoke(String method, T t, Class<?> clz, Object arg) {
        try {
            return clazz.getDeclaredMethod(method, clz).invoke(t, arg);
        } catch (IllegalAccessException | IllegalArgumentException
                | InvocationTargetException | NoSuchMethodException
                | SecurityException e) {
            e.printStackTrace();
        }
        return null;
    }

    private Object invoke(String method, T t) {
        try {
            return clazz.getDeclaredMethod(method,null).invoke(t,null);
        } catch (IllegalAccessException | IllegalArgumentException
                | InvocationTargetException | NoSuchMethodException
                | SecurityException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void DataInsert(MultipartFile clientFile,
            HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("text/html;charset=utf-8");
        PrintWriter out = response.getWriter();

        if (clientFile.isEmpty()) {

            out.println("文件为空，提交失败");
            out.flush();
            out.close();
        }

        Employee employee = UserLoginSessionUtil.getLoginEmployee(request,
                employeeService);
        String employeeName = employee == null ? "" : employee.geteCname();

        List<T> list = this.excelData(clientFile, request.getParameter("type"));

        try {
            if (this.saveList(list, employeeName) == true)
                out.println("提交成功");
            out.flush();
            out.close();
        } catch (Exception e) {
            out.println("提交失败");
            out.flush();
            out.close();
        }
    }

    @SuppressWarnings({ "unused", "resource" })
    private List<T> excelData(MultipartFile clientFile, String tbName)
            throws IOException {

        ExcelReader excelReader = new ExcelReader();
        java.io.InputStream is = clientFile.getInputStream();

        XSSFWorkbook wb = new XSSFWorkbook(is);
        XSSFSheet sheet = wb.getSheetAt(0);
        int rowNum = sheet.getLastRowNum();
        XSSFRow row = sheet.getRow(0);
        int colNum = row.getPhysicalNumberOfCells();

        String[] column = { "billNo", "boxType", "loadAddr", "remark",
                "itemsNumber", "ton", "cube", "vessel", "voy" };
        List<T> list = new ArrayList<T>();

        for (int i = 1; i <= rowNum; i++) {
            JSONObject json = new JSONObject();

            row = sheet.getRow(i);
            int j = 0;
            while (j < colNum) {
                String temp = String.valueOf(row.getCell(j)).trim();
                if (j == 4 || j == 8) {
                    temp = temp.substring(0, temp.length() - 2);
                }
                json.put(column[j], temp);
                j++;
            }
            T t = (T) JSONObject.toBean(json, clazz);
            list.add(t);
        }
        return list;
    }

    private boolean saveList(List<T> list, String employeeName) {
        boolean flag = false;
        for (T t : list) {
            if (!StringUtils.isEmpty((String) (invoke("getLeaveTime", t)))) {
                String leaveTime = ((String) (invoke("getLeaveTime", t)))
                        .substring(0, 16);
                invoke("setLeaveTime", t, String.class, leaveTime);
            }

            if (invoke("getId", t) == null)
                flag = commonService.insert(t, employeeName);
            else
                flag = commonService.update(t, employeeName);

        }
        return flag;
    }

    public Object list(HttpServletRequest req, HttpSearchForm searchForm) {
        String queryOption = req.getParameter("queryOption");
        String timeQueryOption = req.getParameter("timeQueryOption");
        Integer pageSize = null;
        Integer pageNow = null;
        if ("NaN".equals(req.getParameter("rows"))) {
            pageSize = 0;
            pageNow = 0;
        } else {
            pageSize = Integer.parseInt(req.getParameter("rows"));
            pageNow = Integer.parseInt(req.getParameter("page"));
        }
        searchForm.setQueryOption(queryOption);
        searchForm.setTimeQueryOption(timeQueryOption);
        Map<String, Object> map = commonService.getByPage(searchForm, pageSize,
                pageNow);
        return JSONObject.fromObject(map);
    }

    public HttpJson insertNull(HttpServletRequest req) {
        Employee employee = UserLoginSessionUtil.getLoginEmployee(req,
                employeeService);
        String employeeName = employee.geteCname();
        String businessType = req.getParameter("businessType");
        T t = commonService.insertNull(employeeName, businessType);
        HttpJson j = new HttpJson();
        j.setSuccess(true);
        j.setObj(invoke("getId", t) + "&&" + invoke("getStartTime", t) + "&&"
                + invoke("getEditTime", t));
        j.setMsg("插入成功");
        return j;
    }

    public String save(HttpServletRequest req) {
        String updated = req.getParameter("updated");
        String inserted = req.getParameter("inserted");
        String employeeName = UserLoginSessionUtil.getLoginEmployee(req,
                employeeService).geteCname();

        JSONUtils.getMorpherRegistry().registerMorpher(
                new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));

        JSONArray jsonArray = null;

        if (updated != null)
            jsonArray = JSONArray.fromObject(updated);

        if (inserted != null)
            jsonArray = JSONArray.fromObject(inserted);

        if (jsonArray == null || jsonArray.size() == 0)
            return "";

        List<T> list = (List<T>) JSONArray.toCollection(jsonArray, clazz);

        return this.saveList(list, employeeName) ? "success" : "error";
    }

    public String popSave(HttpServletRequest req) {
        String employeeName = UserLoginSessionUtil.getLoginEmployee(req,
                employeeService).geteCname();

        String popUpdated = req.getParameter("popUpdated");

        JSONUtils.getMorpherRegistry().registerMorpher(
                new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));

        if (popUpdated == null)
            return "";
        T t = (T) JSONObject.toBean(JSONObject.fromObject(popUpdated), clazz);

        return commonService.update(t, employeeName) == true ? "success"
                : "error";
    }

    public String delete(HttpServletRequest req) {
        String idStr = req.getParameter("ids");
        String ids[] = idStr.split(",");

        return this.delete(ids) == true ? "success" : "error";
    }

    private boolean delete(String[] ids) {
        T t = null;
        try {
            t = clazz.newInstance();
        } catch (InstantiationException | IllegalAccessException e) {
            e.printStackTrace();
        }
        for (String id : ids) {
            invoke("setId", t, BigDecimal.class, new BigDecimal(id));

            // 删除单证追踪表的记录
            BigDecimal businessId = commonService
                    .convertIdtoBusinessId(new BigDecimal(id));
            if (businessId != null) {
                trackingLogService.delete(businessId);
            }

            if (!commonService.delete(t))
                return false;
        }
        return true;
    }

    public String checkBill(HttpServletRequest req) {
        String idStr = req.getParameter("ids");
        String employeeName = UserLoginSessionUtil.getLoginEmployee(req,
                employeeService).geteCname();
        String ids[] = idStr.split(",");

        if (ids.length == 0)
            return "success";
        return this.checkByIds(ids, employeeName) == true ? "success" : "error";
    }

    private boolean checkByIds(String[] ids, String employeeName) {
        for (String id : ids) {
            commonService.updateOfCheckBy(id, employeeName);
        }
        return true;
    }

    public Object auditCheck(HttpServletRequest req) {
        String option = (String) req.getParameter("option");
        String businessType = req.getParameter("businessType");
        Map<String, Integer> map = commonService.auditCheck(option,
                businessType);
        return JSONObject.fromObject(map);
    }

    public Object getCosts(HttpServletRequest req) {
        String businessIds = req.getParameter("businessIds");
        JSONArray ja = commonService.getCosts(businessIds);
        return ja;
    }
    
	public @ResponseBody Object autoCalculateCost(HttpServletRequest req,@RequestBody BigDecimal ids[]) {// 根据出发地点,目的地点取得公里数，级联
    	return commonService.autoCalculateCost(ids);
//  	return 
	}
}
