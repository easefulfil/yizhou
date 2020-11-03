package com.mz3co.fleet.admin.controller;

import com.mz3co.fleet.admin.service.AccessoryService;
import com.mz3co.fleet.admin.service.StockService;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.dataaccess.model.Accessory;
import com.mz3co.fleet.dataaccess.model.Stock;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.util.JSONUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping(value = "/accessory")
public class AccessoryController {
    @Autowired
    private AccessoryService accessoryService;
    @Autowired
    private StockService stockService;

    @RequestMapping(value = "/list.do")
    public
    @ResponseBody
    Object list(HttpServletRequest req, Accessory accessory) {
        Integer pageSize;
        Integer pageNow;
        if (req.getParameter("rows") == null
                || req.getParameter("page") == null) {
            pageSize = null;
            pageNow = null;
        } else if("NaN".equals(req.getParameter("rows"))){
        	pageSize = 0;
        	pageNow = 0;
        }
        else{
            pageSize = Integer.parseInt(req.getParameter("rows"));
            pageNow = Integer.parseInt(req.getParameter("page"));
        }
        Map<String, Object> map = accessoryService.getAccessoryByPage(accessory, pageSize, pageNow);
        return JSONObject.fromObject(map);

    }

    @SuppressWarnings("unchecked")
    @RequestMapping(value = "/save.do")
    public
    @ResponseBody
    JSONObject save(HttpServletRequest req) {
        String inserted = req.getParameter("inserted");
        String updated = req.getParameter("updated");

        JSONUtils.getMorpherRegistry().registerMorpher(
                new DateMorpherEx(new String[]{"yyyy-MM-dd"}, (Date) null));
        JSONArray jsonArray = null;

        if (updated != null)
            jsonArray = JSONArray.fromObject(updated);

        if (inserted != null)
            jsonArray = JSONArray.fromObject(inserted);

        if (jsonArray == null || jsonArray.size() == 0)
            return null;
        List<Accessory> accessoryList = (List<Accessory>) JSONArray.toCollection(jsonArray, Accessory.class);
        return this.saveAccessoryList(accessoryList);
    }

    private JSONObject saveAccessoryList(List<Accessory> accessoryList) {

        JSONObject jsonObject = new JSONObject();
        BigDecimal aid = null;
        for (Accessory accessory : accessoryList) {
            if (accessory.getId() == null) {
                //	System.out.println(accessoryService.insert(accessory));
                aid = accessoryService.insert(accessory);
            } else
                aid = accessoryService.update(accessory);

        }
        jsonObject.put("id", aid);
        System.out.println(jsonObject);
        //return JSONObject.fromObject(jsonObject);
        return jsonObject;
    }

    @RequestMapping(value = "/delete.do")
    public
    @ResponseBody
    String delete(HttpServletRequest req) {
        String idStr = req.getParameter("ids");
        String ids[] = idStr.split(",");

        return this.delete(ids) == true ? "success" : "error";
    }

    private boolean delete(String[] ids) {
        for (String id : ids) {
            Accessory acc = accessoryService.getByPrimaryKey(new BigDecimal(id));
            List<Stock> list = stockService.getByAccId(new BigDecimal(id));
            for (Stock stock : list) {
                stockService.delete(stock);
            }
            accessoryService.delete(acc);
        }
        return true;
    }
}

