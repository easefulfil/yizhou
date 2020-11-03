package com.ezhen.fleet.gwms.controller;

import com.ezhen.fleet.gwms.service.TransportTaskService;
import com.ezhen.fleet.gwms.utils.HttpTransportTaskSearchForm;
import com.mz3co.fleet.admin.service.VanService;
import net.sf.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

@Controller
@RequestMapping(value = "/gwms/task")
public class TransportTaskController {


    @Autowired
    private TransportTaskService taskService;

    @RequestMapping(value = "/list.do")
    public @ResponseBody
    Object list(HttpServletRequest req,
                HttpTransportTaskSearchForm taskSearchForm) {
        String queryOption = req.getParameter("queryOption");
        Integer pageSize = Integer.parseInt(req.getParameter("rows"));
        Integer pageNow = Integer.parseInt(req.getParameter("page"));
        taskSearchForm.setQueryOption(queryOption);
        Map<String, Object> map = taskService.getTaskByPage(
                taskSearchForm, pageSize, pageNow);
        return JSONObject.fromObject(map);
    }

}
