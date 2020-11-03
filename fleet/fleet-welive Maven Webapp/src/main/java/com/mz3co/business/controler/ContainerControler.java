package com.mz3co.business.controler;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import net.sf.json.JSONObject;

import org.codehaus.jackson.map.util.JSONPObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.mz3co.business.service.ContainerService;
import com.mz3co.business.util.CommonUtil;

@Controller
public class ContainerControler {

	@Autowired
	private ContainerService containerService;

	// 查询历史任务
	@RequestMapping(value = "/queryHistroyContainerInfo.do")
	public @ResponseBody
	Object queryHistroyContainerInfo(HttpServletRequest req) {
		
		//String callback = req.getParameter("callback");

		Map<String, String> requestMap = new HashMap<String, String>();
		requestMap.put("phone", req.getParameter("phone"));
		requestMap.put("billNo", req.getParameter("billNo"));

		// requestMap.put("openId",req.getParameter("openId"));

		return containerService.getHistoryContainerInfo(requestMap);
		
		//跨域返回
		//return new JSONPObject(callback, containerService.getHistoryContainerInfo(requestMap));
	}

	// 查询历史箱单
	public void queryHistoryList(HttpServletRequest req) {

	}

	// 司机回复箱号和箱封号
	@RequestMapping(value = "/replyContainerno.do")
	public @ResponseBody
	Object replyContainerno(HttpServletRequest req) {
		Map<String, String> requestMap = new HashMap<String, String>();
	

		String sendTimeStamp = req.getParameter("sendTimeStamp");
		//String callback = req.getParameter("callback");

		JSONObject jo = new JSONObject();

		// ModelAndView mv = new ModelAndView("replycontainerno");

		if (this.isOverdue(sendTimeStamp,
				CommonUtil.INTERVAL_TIME_OF_REPLY_CONTAINERNO)) {
			jo.put("result", "回复已过期!");
			//return new JSONPObject(callback,jo);
			return jo;
		}

	

		requestMap.put("businessId", req.getParameter("businessId"));
		requestMap.put("phone", req.getParameter("phone"));
		requestMap.put("boxNo", req.getParameter("boxNo"));
		requestMap.put("sealNo", req.getParameter("sealNo"));

		try {
			jo.put("result",
					containerService.updateBoxNoAndSealNo(requestMap) == true ? "箱号与箱封号回复成功!"
							: "箱号与箱封号回复失败!");

		} catch (Exception e) {
			e.printStackTrace();
			jo.put("result", "系统执行出现异常,箱号与箱封号失败");

		}

		 return jo;

		//return new JSONPObject(callback, jo);

	}

	// 司机任务接收
	@RequestMapping(value = "/receiveTask.do")
	public ModelAndView receiveTask(HttpServletRequest req) {
		Map<String, String> requestMap = new HashMap<String, String>();

		String sendTimeStamp = req.getParameter("sendTimeStamp");

		ModelAndView mv = new ModelAndView("taskreceived");

		if (this.isOverdue(sendTimeStamp,
				CommonUtil.INTERVAL_TIME_OF_RECEIVE_TASK)) {
			mv.addObject("result", "任务已过期!");
			return mv;
		}

		requestMap.put("businessId", req.getParameter("businessId"));
		requestMap.put("phone", req.getParameter("phone"));

		try {
			mv.addObject(
					"result",
					containerService.receiveTask(requestMap) == true ? "任务接收成功!"
							: "任务接收失败!");

		} catch (Exception e) {
			e.printStackTrace();
			mv.addObject("result", "系统执行出现异常,任务接收失败");
		}
		
		return mv;
	}

	// 根据当前时间戳和发送时的时间戳判断任务接收是否失败
	private boolean isOverdue(String sendTimeStamp, Long interval) {

		// 任务已过期
		if (System.currentTimeMillis() - new Long(sendTimeStamp) > interval)
			return true;

		return false;

	}
}
