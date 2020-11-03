package com.mz3co.fleet.admin.controller;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.util.JSONUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.fleet.admin.httpModel.HttpAddrCombobox;
import com.mz3co.fleet.admin.httpModel.HttpMileageMilesAndPriceDTO;
import com.mz3co.fleet.admin.service.MileagePriceService;
import com.mz3co.fleet.admin.service.MileageService;
import com.mz3co.fleet.admin.util.DateMorpherEx;
import com.mz3co.fleet.dataaccess.model.Mileage;

@Controller
@RequestMapping(value = "/mileage")
public class MileageController {
	@Autowired
	private MileageService mileageService;
	@Autowired
	private MileagePriceService mileagePriceService;

	@RequestMapping(value = "/list.do")
	public @ResponseBody Object list(HttpServletRequest req, Mileage mileage) {

		Integer pageSize;
		Integer pageNow;
		if (req.getParameter("rows") == null || req.getParameter("page") == null) {
			pageSize = null;
			pageNow = null;
		} else {
			pageSize = Integer.parseInt(req.getParameter("rows"));
			pageNow = Integer.parseInt(req.getParameter("page"));
		}

		String startLocation = req.getParameter("startLocation");
		String endLocation = req.getParameter("endLocation");
		String vehicleType = req.getParameter("vehicleType");

		Map<String, Object> map = mileageService.getMileageByPage(mileage, pageSize, pageNow, startLocation, endLocation, vehicleType);
		return JSONObject.fromObject(map);

	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/save.do")
	public @ResponseBody String save(HttpServletRequest req) {
		String inserted = req.getParameter("inserted");
		String updated = req.getParameter("updated");

		JSONUtils.getMorpherRegistry().registerMorpher(new DateMorpherEx(new String[] { "yyyy-MM-dd" }, (Date) null));
		if (inserted != null) {
			JSONArray jsonArray = JSONArray.fromObject(inserted);
			List<Mileage> listInserted = (List<Mileage>) JSONArray.toCollection(jsonArray, Mileage.class);
			for (Mileage mileage : listInserted) {
				// mileage.setEditTime(new Date());//设置当前修改时间
				mileageService.insert(mileage);
			}
		}

		if (updated != null) {
			JSONArray jsonArray = JSONArray.fromObject(updated);
			List<Mileage> listUpdated = (List<Mileage>) JSONArray.toCollection(jsonArray, Mileage.class);
			for (Mileage mileage : listUpdated) {
				// mileage.setEditTime(new Date());
				mileageService.update(mileage);
			}
		}
		return "success";
	}

	@RequestMapping(value = "/delete.do")
	public @ResponseBody String delete(HttpServletRequest req) {
		String idStr = req.getParameter("ids");
		String ids[] = idStr.split(",");
		for (String id : ids) {
			Mileage mileage = mileageService.getByPrimaryKey(new Long(id));
			mileageService.delete(mileage);
		}
		return "success";
	}

	@RequestMapping(value = "/getAddrCombobox.do")
	public @ResponseBody Object getStartAddrCombobox(HttpServletRequest req) {
		String businessType = req.getParameter("businessType");
		if ("全部".equals(businessType))
			businessType = "";
		Collection<HttpAddrCombobox> list = mileageService.getAddrCombobox(businessType);
		return JSONArray.fromObject(list);
	}

	@RequestMapping(value = "/getEndAddrCombox.do")
	public @ResponseBody Object getEndAddrCombox(@RequestParam(value = "startAddr", required = false) String startAddr, HttpServletRequest req) {// 根据出发地点取得目的地及公里数，便于级联
		String businessType = req.getParameter("businessType");
		if ("全部".equals(businessType))
			businessType = "";
		Collection<HttpAddrCombobox> list = mileageService.getByStartAddr(startAddr, businessType);
		return JSONArray.fromObject(list);
	}

	@RequestMapping(value = "/getMileageCombox.do")
	public @ResponseBody Object getMileageCombox(HttpServletRequest req) {// 根据出发地点,目的地点取得公里数，级联
		String startAddr = req.getParameter("startAddr");
		String endAddr = req.getParameter("endAddr");
		String businessType = req.getParameter("businessType");
		List<HttpAddrCombobox> list = mileageService.getByStartAndEndAddr(startAddr, endAddr, businessType);
		return JSONArray.fromObject(list);
	}

	// 获取相关级联字段（miles，scale,baseTon,price）
//	@RequestMapping(value = "/getMileageMilesAndPrice.do")
//	public @ResponseBody Object getMileageMilesAndPrice(@RequestBody HttpMileageMilesAndPriceDTO[] dtoList) {// 根据出发地点,目的地点取得公里数，级联
//		String result = mileageService.getMileageResult(dtoList);
//		JSONArray jsonArray = JSONArray.fromObject(result);
//		System.out.println(result.toString());
//		return jsonArray;
//	}

//	@RequestMapping(value = "/bulkAutoCal.do")
//	public @ResponseBody Object bulkAutoCal(@RequestBody HttpMileageMilesAndPriceDTO[] dtoList) {// 根据出发地点,目的地点取得公里数，级联
//		String result = mileageService.bulkAutoCal(dtoList);
//		JSONArray jsonArray = JSONArray.fromObject(result);
//		return jsonArray;
//	}
//	
	@RequestMapping(value = "/danAutoCal.do")
    public @ResponseBody Object danAutoCal(@RequestBody HttpMileageMilesAndPriceDTO[] dtoList) {// 根据出发地点,目的地点取得公里数，级联
        String result = mileageService.danAutoCal(dtoList);
        JSONArray jsonArray = JSONArray.fromObject(result);
        return jsonArray;
    }

//	@RequestMapping(value = "/vanAutoCal.do")
//	public @ResponseBody Object vanAutoCal(@RequestBody BigDecimal ids[]) {// 根据出发地点,目的地点取得公里数，级联
//		mileageService.vanAutoCal(ids);
//		return "success";
//	}
	
	
	@RequestMapping(value = "/frozenAutoCal.do")
	public @ResponseBody Object frozenAutoCal(@RequestBody BigDecimal ids[]) {// 根据出发地点,目的地点取得公里数，级联
		mileageService.frozenAutoCal(ids);
		return "success";
	}
	
}
