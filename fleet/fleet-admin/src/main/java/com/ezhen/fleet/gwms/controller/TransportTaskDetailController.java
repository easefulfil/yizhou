package com.ezhen.fleet.gwms.controller;

import com.ezhen.fleet.gwms.service.TransportTaskDetailService;
import com.ezhen.fleet.gwms.utils.HttpTransportTaskDetailSearchForm;
import net.sf.json.JSONObject;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.Map;

@Controller
@RequestMapping(value = "/gwms/taskDetail")
public class TransportTaskDetailController {


    @Autowired
    private TransportTaskDetailService taskDetailService;

    @RequestMapping(value = "/list.do")
    public @ResponseBody
    Object list ( HttpServletRequest req,
                  HttpTransportTaskDetailSearchForm tasDetailkSearchForm ) {
        String queryOption = req.getParameter("queryOption");
        Integer pageSize = Integer.parseInt(req.getParameter("rows"));
        Integer pageNow = Integer.parseInt(req.getParameter("page"));
        tasDetailkSearchForm.setQueryOption(queryOption);
        Map <String, Object> map = taskDetailService.getTaskDetailByPage(
                tasDetailkSearchForm, pageSize, pageNow);
        return JSONObject.fromObject(map);
    }

    @RequestMapping(value = "/listByTaskId.do")
    public @ResponseBody
    Object listByTaskId ( HttpServletRequest req ) {
        String taskId = req.getParameter("taskId");

        if (StringUtils.isEmpty(taskId))
            return null;

        Map <String, Object> map = taskDetailService.getTaskDetailByTaskId(new BigDecimal(taskId));
        return JSONObject.fromObject(map);
    }

    @RequestMapping(value = "/listUnFinishedTaskDetail.do")
    public @ResponseBody
    Object getUnFinishedTaskDetail(HttpServletRequest req) {

        Map<String, Object> map = taskDetailService.getUnFinishedTaskDetail();
        return JSONObject.fromObject(map);
    }
}