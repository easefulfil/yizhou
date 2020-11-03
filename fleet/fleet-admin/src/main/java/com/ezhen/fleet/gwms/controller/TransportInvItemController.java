package com.ezhen.fleet.gwms.controller;

import com.ezhen.fleet.gwms.service.TransportInvItemService;
import com.ezhen.fleet.gwms.utils.HttpTransportInvItem;
import com.ezhen.fleet.gwms.utils.HttpTransportInvItemSearchForm;
import com.ezhen.fleet.gwms.utils.HttpTransportInvSearchForm;
import com.mz3co.fleet.admin.util.MyUtil;
import net.sf.json.JSONObject;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping(value = "/gwms/invItem")
public class TransportInvItemController {

    @Autowired
    private TransportInvItemService invItemService;

    @RequestMapping(value = "/list.do")
    public @ResponseBody
    Object list ( HttpServletRequest req,
                  HttpTransportInvItemSearchForm invItemSearchForm ) {
        String queryOption = req.getParameter("queryOption");
        Integer pageSize = Integer.parseInt(req.getParameter("rows"));
        Integer pageNow = Integer.parseInt(req.getParameter("page"));
//        invSearchForm.setQueryOption(queryOption);
        Map <String, Object> map = invItemService.getInvItemByPage(
                invItemSearchForm, pageSize, pageNow);
        return JSONObject.fromObject(map);
    }

    @RequestMapping(value = "/listByInvId.do")
    public @ResponseBody
    Object listByTaskId(HttpServletRequest req) {
        String invId = req.getParameter("invId");

        if(StringUtils.isEmpty(invId))
            return null;


        Map<String, Object> map = invItemService.listByInvId(new BigDecimal(invId));
        return JSONObject.fromObject(map);
    }


    @RequestMapping(value = "/cancelInvItemsByIds.do")
    public @ResponseBody
    Object cancelInvItemsByIds(HttpServletRequest req) {

        String invItemIds = req.getParameter("invItemIds");

        List<BigDecimal> idList =  MyUtil.idsToList(invItemIds);

     return  invItemService.cancelInvItemsByIds_EX(idList) ? "success" : "error";
    }

    @RequestMapping(value = "/listByTaskInvSid.do")
    public @ResponseBody
    Object listByTaskInvSid(HttpServletRequest req,
                            HttpTransportInvSearchForm invSearchForm) {
        String taskInvSid = req.getParameter("taskInvSid");

        if(StringUtils.isEmpty(taskInvSid))
            return null;


        Map<String, Object> map = invItemService.listByTaskInvSid(taskInvSid);
        return JSONObject.fromObject(map);
    }

}
