package com.mz3co.fleet.admin.controller;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.util.JSONUtils;

import org.apache.commons.lang3.StringUtils;
import com.mz3co.fleet.admin.httpModel.HttpJson;
import com.mz3co.fleet.admin.httpModel.HttpSearchForm;
import com.mz3co.fleet.admin.service.CommonFormalService;
import com.mz3co.fleet.admin.service.CommonService;
import com.mz3co.fleet.admin.service.EmployeeService;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.admin.util.UserLoginSessionUtil;
import com.mz3co.fleet.dataaccess.model.Employee;
/**
 * @author Best_
 * 2015年11月27日 下午2:15:51
 */
@SuppressWarnings("unchecked")
public class CommonFormalController<T,E> {
    private CommonService<E> commonService;
    
    private CommonFormalService<T> commonFormalService;
    
    private EmployeeService employeeService;

    private Class<T> clazz;
    
    private Class<E> eclazz;
    
    public void setCommonService(CommonService<E> commonService) {
        this.commonService = commonService;
    }

    public void setCommonFormalService(CommonFormalService<T> commonFormalService) {
        this.commonFormalService = commonFormalService;
    }

    public void setEmployeeService(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    public CommonFormalController() {
        ParameterizedType type = (ParameterizedType) this.getClass()
                .getGenericSuperclass();
        clazz = (Class<T>) type.getActualTypeArguments()[0];
        eclazz = (Class<E>) type.getActualTypeArguments()[1];
    }

    private Object invoke(Class<E> clazz, String method, E t, Class<?> clz, Object arg) {
        try {
            return clazz.getDeclaredMethod(method, clz).invoke(t, arg);
        } catch (IllegalAccessException | IllegalArgumentException
                | InvocationTargetException | NoSuchMethodException
                | SecurityException e) {
            e.printStackTrace();
        }
        return null;
    }

    @SuppressWarnings("unused")
    private Object invoke(Class<E> clazz, String method, E t) {
        try {
            return clazz.getDeclaredMethod(method,null).invoke(t,null);
        } catch (IllegalAccessException | IllegalArgumentException
                | InvocationTargetException | NoSuchMethodException
                | SecurityException e) {
            e.printStackTrace();
        }
        return null;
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
            return clazz.getDeclaredMethod(method ,null).invoke(t,null);
        } catch (IllegalAccessException | IllegalArgumentException
                | InvocationTargetException | NoSuchMethodException
                | SecurityException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Object lists(HttpServletRequest req, HttpSearchForm searchForm) {
        String queryOption = (String) req.getParameter("queryOption");
        Integer pageSize = Integer.parseInt(req.getParameter("rows"));
        Integer pageNow = Integer.parseInt(req.getParameter("page"));
        String businessType = req.getParameter("businessType");
        searchForm.setQueryOption(queryOption);
        searchForm.setBusinessType(businessType);
        Map<String, Object> map = commonFormalService.getByPage(searchForm,
                pageSize, pageNow);
        return JSONObject.fromObject(map);
    }

    public HttpJson insertNull(HttpServletRequest req) {
        Employee employee = UserLoginSessionUtil.getLoginEmployee(req,
                employeeService);
        String employeeName = employee.geteCname();
        String businessType = req.getParameter("businessType");
        T t = commonFormalService.insertNull(employeeName, businessType);
        HttpJson j = new HttpJson();
        j.setSuccess(true);
        j.setObj(invoke("getId", t) + "&&" + invoke("getStartTime", t) + "&&"
                + invoke("getEditTime", t));
        j.setMsg("插入失败");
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

    private boolean saveList(List<T> list, String employeeName) {
        boolean flag = false;
        for (T t : list) {
            if (!StringUtils.isEmpty((String) (invoke("getLeaveTime", t)))) {
                String leaveTime = ((String) (invoke("getLeaveTime", t)))
                        .substring(0, 16);
                invoke("setLeaveTime", t, String.class, leaveTime);
            }

            if (invoke("getId", t) == null)
                flag = commonFormalService.insert(t, employeeName);
            else
                flag = commonFormalService.update(t, employeeName);

        }
        return flag;
    }

    public String popSave(HttpServletRequest req) {
        String popUpdated = req.getParameter("popUpdated");
        Employee employee = UserLoginSessionUtil.getLoginEmployee(req,
                employeeService);
        String employeeName = employee.geteCname();
        JSONUtils.getMorpherRegistry().registerMorpher(
                new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));
        if (popUpdated != null) {
            popUpdated = "[" + popUpdated + "]";
            JSONArray jsonArray = JSONArray.fromObject(popUpdated);
            List<T> list = (List<T>) JSONArray.toCollection(jsonArray, clazz);
            for (T t : list) {
                commonFormalService.update(t, employeeName);
            }
        }
        return "success";
    }
    
    public String delete(HttpServletRequest req) {
        String idStr = req.getParameter("ids");
        String ids[] = idStr.split(",");
        Employee employee = UserLoginSessionUtil.getLoginEmployee(req,
                employeeService);
        String employeeName = employee.geteCname();
        int number = 0;
        for (String id : ids) {
            T t = commonFormalService.getByPrimaryKey(new BigDecimal(id));
            System.out.println(t);
            BigDecimal businessId = (BigDecimal) invoke("getBusinessId", t);
            if (businessId!= null && commonService.isCostChecked(businessId.toString())) {
                number++;
            } else {
                commonFormalService.delete(t);
                if (businessId != null) {
                    E e = commonService.getByPrimaryKey(businessId);
                    invoke(eclazz, "setCheckSign", e, String.class, "");
                    commonService.update(e, employeeName, true);
                }
            }
        }
        return String.valueOf(number);
    }
    
    public Object getCosts(HttpServletRequest req) {
        String businessIds = req.getParameter("businessIds");
        JSONArray ja = commonService.getCosts(businessIds);
        return ja;
    }
}
