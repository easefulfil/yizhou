package com.mz3co.fleet.admin.controller;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.util.JSONUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.fleet.admin.httpModel.HttpFactoryCombox;
import com.mz3co.fleet.admin.service.AccessoryService;
import com.mz3co.fleet.admin.service.StockService;
import com.mz3co.fleet.admin.service.VendorRepfactoryService;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.admin.util.MyUtil;
import com.mz3co.fleet.dataaccess.model.Accessory;
import com.mz3co.fleet.dataaccess.model.Stock;

@Controller
@RequestMapping(value = "/stock")
public class StockController {
	@Autowired
	private StockService stockService;
	@Autowired
	private VendorRepfactoryService vendorRepfactoryService;
	@Autowired
	private AccessoryService accessoryService;
	@RequestMapping(value = "/list.do")
	public @ResponseBody
	Object list(HttpServletRequest req, Stock stock) {
		String accId =(String)  req.getParameter("accId");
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
		stock.setAccId(new BigDecimal(accId));
		Map<String, Object> map = stockService.getStockByPage(stock, pageSize,
				pageNow);
		return JSONObject.fromObject(map);
	}
	@RequestMapping(value = "/list1.do")
	public @ResponseBody
	Object list1(HttpServletRequest req, Stock stock) {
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
		Map<String, Object> map = stockService.getStockByPage(stock, pageSize,
				pageNow);
		return JSONObject.fromObject(map);
	}
    
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/save.do")
	public @ResponseBody
	String save(HttpServletRequest req) {
		//String accId =(String)  req.getParameter("accId");
		String inserted = req.getParameter("inserted");
		String updated = req.getParameter("updated");

		JSONUtils.getMorpherRegistry().registerMorpher(
				new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));
		JSONArray jsonArray = null;

		if (updated != null)
			jsonArray = JSONArray.fromObject(updated);

		if (inserted != null)
			jsonArray = JSONArray.fromObject(inserted);

		if (jsonArray == null || jsonArray.size() == 0)
			return "";
		List<Stock> stockList = (List<Stock>) JSONArray.toCollection(jsonArray,
				Stock.class);
		return this.saveStockList(stockList) == true ? "success" : "error";
	}

	private boolean saveStockList(List<Stock> stockList) {
		boolean flag = false;
		for (Stock stock : stockList) {
			if (stock.getId() == null)
			{
				Accessory accessory=accessoryService.getByPrimaryKey(stock.getAccId());
				stock=stockService.getAccessoryToStock(accessory, stock);
				flag = stockService.insert(stock);
			}
			else
				flag = stockService.update(stock);
		}
		return flag;
	}

	@RequestMapping(value = "/delete.do")
	public @ResponseBody
	String delete(HttpServletRequest req) {
		String idStr = req.getParameter("ids");
		String ids[] = idStr.split(",");

		return this.delete(ids) == true ? "success" : "error";
	}

	private boolean delete(String[] ids) {
		for (String id : ids) {
			Stock sto = stockService.getByPrimaryKey(new BigDecimal(id));
			stockService.delete(sto);
		}
		return true;
	}
	@RequestMapping(value = "/getNameCombox.do")
	public @ResponseBody
	Object getNameCombox(@RequestParam(value = "type", required = false) String type){
              //type=MyUtil.toUTF8(type);
              List<HttpFactoryCombox> list=vendorRepfactoryService.getFactoryCombox(type);
              return JSONArray.fromObject(list);
	}
}
