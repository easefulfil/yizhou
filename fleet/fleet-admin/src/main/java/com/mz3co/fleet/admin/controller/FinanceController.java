package com.mz3co.fleet.admin.controller;
import com.mz3co.fleet.admin.httpModel.HttpSubitemSearchForm;
import com.mz3co.fleet.admin.service.FinanceService;
import com.mz3co.fleet.admin.service.VehicleAndFinanceService;
import com.mz3co.fleet.admin.util.EasyuiTreeNode;
import com.mz3co.fleet.admin.util.MyUtil;
import com.mz3co.fleet.dataaccess.model.*;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.*;
@Controller
@RequestMapping(value = "/finance")
public class FinanceController
{
    @Autowired
    private FinanceService financeService;

    @Autowired
    private VehicleAndFinanceService vehicleAndFinanceService;

    @RequestMapping(value="/financeGetTree.do")
    @ResponseBody
    public List<EasyuiTreeNode> tree(HttpServletRequest req,String contactId,String id,Contact contact,Vehicle vehicle)
    {
        String queryText=req.getParameter("queryText");
        String reqId = req.getParameter("reqId");//1:车辆,2:客户,1,2:车辆+客户
        String []ids = reqId.split(",");
        Set<String> idSet = new HashSet<>();
        for (String eachId : ids) {
            idSet.add(eachId);
        }
       /* if (queryText != null)
            try {
                queryText = new String(queryText.getBytes("ISO-8859-1"),
                        "UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }*/
        List<EasyuiTreeNode> tree = new ArrayList<EasyuiTreeNode>();
        EasyuiTreeNode node=new EasyuiTreeNode();
        if (idSet.contains("1")) {
            node.setId("1");
            node.setIconCls("icon-lorryadd");
            node.setText("车辆");
            node.setType("vehicleNo");
            node.setChildren(vehicleAndFinanceService.getTree(id, queryText, vehicle));
            if (!node.getChildren().isEmpty())
                tree.add(node);
        }
        if (idSet.contains("2")) {
            EasyuiTreeNode node1 = new EasyuiTreeNode();
            node1.setId("2");
            node1.setIconCls("icon-group");
            node1.setText("往来户");
            node1.setType("cName");
            node1.setChildren(financeService.getTree(contactId, queryText, contact));
            if (!node1.getChildren().isEmpty())
                tree.add(node1);
        }
        return tree;
    }

    @SuppressWarnings("rawtypes")
	@RequestMapping(value="/auditList.do")
    @ResponseBody
    public Map auditList(HttpServletRequest req,HttpSubitemSearchForm subitemSearchForm,String nodeText,String rootType,String businessType,String checkFlag,Integer page,Integer rows) {
        return financeService.auditList(subitemSearchForm,nodeText,rootType,businessType,checkFlag,page,rows);
    }
    //月账单列表(INVOICE_NO 发票号(不需要管)，CONTACT_ID(结算单位ID), CONTACT_NAME(结算单位名字)，CONTACT_TYPE(结算单位类型)
    //IN_TOTAL，收的总和，OUT_TOTAL，付的总和，CHECK_FLAG:审核标记(默认为0,审核之后为1)，
    @RequestMapping(value = "/monthList.do")
    public @ResponseBody
    Object list(HttpServletRequest req, MonthAccount monthAccount) {
        String nodeTextsStr = (String) req.getParameter("nodeTexts");
        String checkFlagStr = (String) req.getParameter("checkFlag");
        String monthAccountIdStr = (String)req.getParameter("monthAccountId");
        String nodeTexts = "";
        Short checkFlag = null;
        Long monthAccountId = null;
        if(!StringUtils.isEmpty(checkFlagStr))
            checkFlag = Short.parseShort(checkFlagStr);
        if(!StringUtils.isEmpty(nodeTextsStr))
            nodeTexts = nodeTextsStr;
        if(!StringUtils.isEmpty(monthAccountIdStr))
            monthAccountId =  Long.parseLong(monthAccountIdStr);
        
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

        Map<String, Object> map = financeService.getMonthAccountByPage(monthAccount,
                pageSize, pageNow, nodeTexts,checkFlag,monthAccountId);
        return JSONObject.fromObject(map);
    }

    /*审核/驳回费用，根据参数判断*/
    @RequestMapping(value = "/checkMonthAccount.do")
    public @ResponseBody
    String checkMonthAccount(HttpServletRequest req) {
        String operate = req.getParameter("operate");

        String idStr = req.getParameter("ids");
		
	

		/*String employeeName = ((Employee) req.getSession().getAttribute(
				"user_login")).geteCname();*/

        if (StringUtils.isEmpty(idStr) )
            return "success";

        if("check".equals(operate))
            return financeService.checkMonthAccount(idStr);

        if("rebut".equals(operate))
            return financeService.rebutMonthAccount(idStr);

        return "";

    }

    @RequestMapping(value = "/getCostsSum.do")
    public @ResponseBody
    Object getCostsSum(HttpServletRequest req) throws UnsupportedEncodingException {
        String costsJson = req.getParameter("costsJson");
        JSONArray jsonArray = JSONArray.fromObject(costsJson);
        @SuppressWarnings("unchecked")
        List<Costs> listCosts = (List<Costs>) JSONArray.toCollection(jsonArray,
                Costs.class);
        if (listCosts == null || listCosts.size() == 0) return "error";
        List<Costs> unAuditedCosts = new ArrayList<>();
        List<Costs> auditedCosts = new ArrayList<>();
        for (Costs costs : listCosts) {
            if (costs.getCheckFlag().equals("1")) {
                auditedCosts.add(costs);
            } else {
                unAuditedCosts.add(costs);
            }
        }
        JSONArray array = new JSONArray();
        array.add(JSONObject.fromObject(financeService.getCostsSum(unAuditedCosts, false)));
        array.add(JSONObject.fromObject(financeService.getCostsSum(auditedCosts, true)));
        return array;
    }

    /*审核/驳回费用，根据参数判断*/
    @RequestMapping(value = "/checkCosts.do")
    public @ResponseBody
    String checkCosts(HttpServletRequest req) {
        String operate = req.getParameter("operate");

        String idStr = req.getParameter("ids");

        String checkedRows = req.getParameter("checkedRows");

        //判断费用是否已经被驳回
        //true代表已经驳回
        if(financeService.isUnchecked(MyUtil.idsToList(idStr))){
        	return "您选择的费用信息对应的运单已经驳回，请刷新后重试!";
        }
        
		/*String employeeName = ((Employee) req.getSession().getAttribute(
				"user_login")).geteCname();*/

        if (StringUtils.isEmpty(checkedRows))
            return "success";

        if("check".equals(operate))
            return financeService.checkCosts(checkedRows);
        else if("rebut".equals(operate))
            return financeService.rebutCosts(idStr,checkedRows);

        return "";
    }



}
