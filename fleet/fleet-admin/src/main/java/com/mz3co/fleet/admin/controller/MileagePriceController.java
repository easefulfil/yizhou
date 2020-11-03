package com.mz3co.fleet.admin.controller;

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
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.fleet.admin.service.MileagePriceService;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.dataaccess.model.MileagePrice;



@Controller
@RequestMapping(value = "/mileagePrice")
public class MileagePriceController {
	@Autowired
	private MileagePriceService mileagePriceService;
	
	@RequestMapping(value = "/list.do")
	public @ResponseBody
	Object list(HttpServletRequest req, MileagePrice mileagePrice) {
		String mileageId =(String)  req.getParameter("mileageId");

		Integer pageSize;
		Integer pageNow;
		if (req.getParameter("rows") == null
				|| req.getParameter("page") == null) {//支持不分页
			pageSize = null;
			pageNow = null;
		} else {//支持分页
		 pageSize=Integer.parseInt(req.getParameter("rows"));
		 pageNow=Integer.parseInt(req.getParameter("page"));
		}
		mileagePrice.setMileageId(new Long(mileageId));
		Map<String, Object> map =mileagePriceService.getMileagePriceByPage(mileagePrice, pageSize, pageNow);		
		return JSONObject.fromObject(map);
	}
	
	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/save.do")
	public @ResponseBody String save(HttpServletRequest req){ 
		String inserted = req.getParameter("inserted");
		String updated = req.getParameter("updated");

		JSONUtils.getMorpherRegistry().registerMorpher(  
	               new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));
		if(inserted != null){
		 JSONArray jsonArray=JSONArray.fromObject(inserted);
		 List<MileagePrice> listInserted = (List<MileagePrice>)JSONArray.toCollection(jsonArray, MileagePrice.class);
		 for(MileagePrice mileagePrice: listInserted){
			 //mileage.setEditTime(new Date());//设置当前修改时间
			 mileagePriceService.insert(mileagePrice);
		 }
		}

		if(updated != null){
		 JSONArray jsonArray=JSONArray.fromObject(updated);
		 List<MileagePrice> listUpdated = (List<MileagePrice>)JSONArray.toCollection(jsonArray, MileagePrice.class);
		 for(MileagePrice mileagePrice: listUpdated){
			 //mileage.setEditTime(new Date());
			 mileagePriceService.update(mileagePrice);
		 }
		}
		return "success";
	}
	
	@RequestMapping(value = "/delete.do")
	public @ResponseBody String delete(HttpServletRequest req){ 
		String idStr=req.getParameter("ids");
		String ids[]=idStr.split(",");
		for(String id: ids){
			MileagePrice mileagePrice=mileagePriceService.getByPrimaryKey(new Long(id));
			mileagePriceService.delete(mileagePrice);
		}
		return "success";
	}

}
