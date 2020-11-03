package com.ezhen.fleet.gwms.controller;

import com.ctc.wstx.util.StringUtil;
import com.ezhen.fleet.gwms.service.TransportInvService;
import com.ezhen.fleet.gwms.utils.HttpTransportInvSearchForm;
import com.ezhen.fleet.gwms.utils.HttpTransportTaskDetail;
import com.mz3co.fleet.admin.httpModel.HttpJson;
import com.mz3co.fleet.admin.service.EmployeeService;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.admin.util.MyUtil;
import com.mz3co.fleet.admin.util.UserLoginSessionUtil;
import com.mz3co.fleet.dataaccess.model.GwmsTransportInv;
import com.mz3co.fleet.dataaccess.model.GwmsTransportInvLog;
import com.mz3co.fleet.dataaccess.model.GwmsTransportMsg;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.util.JSONUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping(value = "/gwms/inv")
public class TransportInvController {
    @Autowired
    private TransportInvService invService;

    @Autowired
    private EmployeeService employeeService;


    @RequestMapping(value = "/confirmTransportInv.do") //@RequestBody   HttpTransportInvSearchForm invSearchForm
    public @ResponseBody
    Object confirmInv (  @RequestBody  JSONObject object) {


        GwmsTransportMsg transportMsg = (GwmsTransportMsg)JSONObject.toBean((JSONObject) object.get("header"), GwmsTransportMsg.class);


        JSONObject dataList = (JSONObject)object.get("datalist");



        JSONArray dataArray = (JSONArray)dataList.get("data");


        List <GwmsTransportInvLog> invList = (List <GwmsTransportInvLog>) JSONArray.toCollection(
                dataArray, GwmsTransportInvLog.class);

        return invService.confirmInv(transportMsg,invList);
    }


    @RequestMapping(value = "/listByTaskInvSid.do")
    public @ResponseBody
    Object listByTaskInvSid ( HttpServletRequest req,
                              HttpTransportInvSearchForm invSearchForm ) {
        String queryOption = req.getParameter("queryOption");
        Integer pageSize = Integer.parseInt(req.getParameter("rows"));
        Integer pageNow = Integer.parseInt(req.getParameter("page"));
//        invSearchForm.setQueryOption(queryOption);
        Map <String, Object> map = invService.getInvByPage(
                invSearchForm, pageSize, pageNow);
        return JSONObject.fromObject(map);
    }


    /**
     *
     * @return
     */
    @RequestMapping(value = "/vechicleMarkByTmsInvId.do",method = RequestMethod.POST)
    public @ResponseBody
    Object vechicleMarkByTmsInvId (HttpServletRequest req){
        String tmsInvId = req.getParameter("taskinv");

        if (StringUtils.isEmpty(tmsInvId)){
            return false;
        }

        String vechicleMark=invService.vechicleMarkbyTmsInvId(tmsInvId);

        if (vechicleMark == "false") return "并无该单号对应车辆";

    return vechicleMark;
}

    @RequestMapping(value = "/list.do")
    public @ResponseBody
    Object list ( HttpServletRequest req,
                  HttpTransportInvSearchForm invSearchForm ) {
        String queryOption = req.getParameter("queryOption");
        Integer pageSize = Integer.parseInt(req.getParameter("rows"));
        Integer pageNow = Integer.parseInt(req.getParameter("page"));
//        invSearchForm.setQueryOption(queryOption);
        Map <String, Object> map = invService.getInvByPage(
                invSearchForm, pageSize, pageNow);
        return JSONObject.fromObject(map);
    }

    /**
     * 通过tmsInvSid返回关于此运输单号的运输日志
     * @param req
     * @return List(日志)
     */
    @RequestMapping(value = "/listByTmsInvSid.do")
    public @ResponseBody
    Object list(HttpServletRequest req){
        String tmsInvSid = req.getParameter("tmsInvSid");
        List<GwmsTransportInvLog> gwmsTransportInvLogs =  invService.listByTmsInvSid(tmsInvSid);
        System.out.println(JSONArray.fromObject(gwmsTransportInvLogs));
        return JSONArray.fromObject(gwmsTransportInvLogs);

    }


    @RequestMapping(value = "/insert.do")
    public @ResponseBody
    HttpJson insertNullVan ( HttpServletRequest req ) {
        String employeeName = UserLoginSessionUtil.getLoginEmployee(req, employeeService).geteCname();
        GwmsTransportInv inv = invService.insertNullInv(employeeName);

        HttpJson j = new HttpJson();
        j.setSuccess(true);
        j.setObj(inv.getTmsInvSid());
        j.setMsg("插入失败");
        return j;
    }

    @SuppressWarnings("unchecked")
    @RequestMapping(value = "/save.do")
    public @ResponseBody
    String save ( HttpServletRequest req ) {
        String updated = req.getParameter("updated");
        String inserted = req.getParameter("inserted");

        String employeeName = UserLoginSessionUtil.getLoginEmployee(req, employeeService).geteCname();

        JSONUtils.getMorpherRegistry().registerMorpher(
                new DateMorpherEx(new String[]{"yyyy-MM-dd"}, (Date) null));

        JSONArray jsonArray = null;

        if (updated != null)
            jsonArray = JSONArray.fromObject(updated);

        if (inserted != null)
            jsonArray = JSONArray.fromObject(inserted);

        if (jsonArray == null || jsonArray.size() == 0)
            return "";

        List <GwmsTransportInv> invList = (List <GwmsTransportInv>) JSONArray.toCollection(
                jsonArray, GwmsTransportInv.class);

        return this.saveInvList(invList, employeeName) == true ? "success"
                : "error";
    }

    private boolean saveInvList ( List <GwmsTransportInv> invList, String employeeName ) {
        boolean flag = false;
        for (GwmsTransportInv inv : invList) {
            if (inv.getInvId() == null && StringUtils.isEmpty(inv.getTmsInvSid()))
                flag = invService.insert(inv);

            else
//                flag = vanService.update(van, employeeName);
                flag = invService.update(inv);

        }
        return flag;
    }


    @RequestMapping(value = "/uploadInvPhoto.do", method = RequestMethod.POST)
    public void importExcel (
            @RequestParam("files") MultipartFile[] files,
            HttpServletRequest request, HttpServletResponse response )
            throws Exception {

        response.setContentType("text/html;charset=utf-8");
        PrintWriter out = response.getWriter();
        out = response.getWriter();

        String invId = request.getParameter("invId");

        if (files == null || files.length == 0) {

            out.println("文件为空，提交失败");
            out.flush();
            out.close();
            return;
        }

       String path = request.getSession().getServletContext().getRealPath("/").replace("fleet-admin", "fleet-uploads") + "/gwms/";
        //String path = "/fleet-uploads/wgms/";

        out.println(invService.uploadInvPhoto(files, invId, path));
        out.flush();
        out.close();

    }


    @RequestMapping(value = "/deleteInv.do")
    public @ResponseBody
    Object deleteInv ( HttpServletRequest req ) {

//        String taskDetailIds = req.getParameter("invIds");
        String invIds = req.getParameter("invIds");

        if (StringUtils.isEmpty(invIds))
            return false;

        List <BigDecimal> idList = MyUtil.idsToList(invIds);


        return invService.delete(idList);
    }

    @RequestMapping(value = "/cancelInv.do")
    public @ResponseBody
    Object cancelInv ( HttpServletRequest req ) {

//        String taskDetailIds = req.getParameter("invIds");
        String invIds = req.getParameter("invIds");

        if (StringUtils.isEmpty(invIds))
            return false;

        List <BigDecimal> idList = MyUtil.idsToList(invIds);


        return invService.cancelInvByIds(idList);
    }

    @RequestMapping(value = "/sendInvToGWMS.do")
    public @ResponseBody
    Object sendInvToGWMS ( HttpServletRequest req ) {

//        String taskDetailIds = req.getParameter("invIds");
        String invIds = req.getParameter("invIds");

        if (StringUtils.isEmpty(invIds))
            return false;

        List <BigDecimal> idList = MyUtil.idsToList(invIds);


        return invService.sendInvToGWMS(idList);
    }


    @RequestMapping(value = "/sendVehicleArriveInfoTOGWMS.do")
    public @ResponseBody
    Object sendVehicleArriveInfoTOGWMS ( HttpServletRequest req ) {

//        String taskDetailIds = req.getParameter("invIds");
        String invIds = req.getParameter("invIds");

        if (StringUtils.isEmpty(invIds))
            return false;

        List <BigDecimal> idList = MyUtil.idsToList(invIds);


        return invService.sendVehicleArriveInfoTOGWMS(idList);
    }

    @RequestMapping(value = "/cancelInvToGWMS.do")
    public @ResponseBody
    Object canInvToGWMS ( HttpServletRequest req ) {

//        String taskDetailIds = req.getParameter("invIds");
        String invIds = req.getParameter("invIds");

        if (StringUtils.isEmpty(invIds))
            return false;

        List <BigDecimal> idList = MyUtil.idsToList(invIds);


        return invService.cancelInvToGWMS(idList);
    }





    @RequestMapping(value = "/distributeInvItems.do")
    public @ResponseBody
    Object distributeInvItems ( HttpServletRequest req ) {

        String taskDetailIds = req.getParameter("taskDetailIds");
        String invId = req.getParameter("invId");
        String tmsInvSid = req.getParameter("tmsInvSid");

        if (StringUtils.isEmpty(taskDetailIds) || StringUtils.isEmpty(invId))
            return false;

        List <BigDecimal> idList = MyUtil.idsToList(taskDetailIds);


        return invService.distributeInvItems(idList, new BigDecimal(invId),tmsInvSid);
    }


    @SuppressWarnings("unchecked")
    @RequestMapping(value = "/distributeInvItem.do")
    public @ResponseBody
    String distributeInvItem ( HttpServletRequest req ) {
        String updated = req.getParameter("updated");
        String inserted = req.getParameter("inserted");
        String invId = req.getParameter("invId");
        String tmsInvSid = req.getParameter("tmsInvSid");

        JSONUtils.getMorpherRegistry().registerMorpher(
                new DateMorpherEx(new String[]{"yyyy-MM-dd"}, (Date) null));

        JSONArray jsonArray = null;

        if (updated != null)
            jsonArray = JSONArray.fromObject(updated);

        if (inserted != null)
            jsonArray = JSONArray.fromObject(inserted);

        if (jsonArray == null || jsonArray.size() == 0)
            return "";

        List <HttpTransportTaskDetail> taskDetailList = (List <HttpTransportTaskDetail>) JSONArray.toCollection(
                jsonArray, HttpTransportTaskDetail.class);


        return this.saveTaskDetailList(taskDetailList, invId,tmsInvSid) == true ? "success" : "error";
    }

    private boolean saveTaskDetailList ( List <HttpTransportTaskDetail> taskDetailList, String invId,String tmsInvSid ) {

        for (HttpTransportTaskDetail taskDetail : taskDetailList) {

            if (taskDetail.getTaskDetailId() == null) {

//                if (invService.insert(taskDetail))
                return false;
            } else {

                taskDetail.setInvId(new BigDecimal(invId));
                if (!invService.distributeTaskDetail(taskDetail,tmsInvSid))
                    return false;
            }
        }

        return true;

    }
}
