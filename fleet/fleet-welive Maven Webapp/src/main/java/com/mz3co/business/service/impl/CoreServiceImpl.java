package com.mz3co.business.service.impl;

import java.util.Date;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.business.service.ContainerService;
import com.mz3co.business.service.CoreService;
import com.mz3co.business.service.VehicleSevice;
import com.mz3co.business.util.RespMessageUtil;
import com.mz3co.message.resp.TextMessage;
import com.mz3co.util.MessageUtil;

/**
 * 核心服务，被CoreServlet调用 首先处理来自微信的请求，根据请求的类型，调用业务层的Service
 */
@Service(value = "coreService")
public class CoreServiceImpl implements CoreService {

	@Autowired
	private ContainerService containerService;

	@Autowired
	private VehicleSevice vehicleService;

	/**
	 * 处理微信发来的请求
	 * 
	 * @param request
	 * @return
	 */
	public String processRequest(HttpServletRequest request) {
		String respMessage = null;
		try {
			// 默认返回的文本消息内容
			String respContent = "请求处理异常，请稍后尝试";

			// xml请求解析
			Map<String, String> requestMap = MessageUtil.parseXml(request);

			String msgType = requestMap.get("MsgType");
			// 文本消息
			if (msgType.equals(MessageUtil.REQ_MESSAGE_TYPE_TEXT)) {

				return processTextMessage(requestMap);

			}

			// 事件消息，包括关注、取消关注、click事件
			if (msgType.equals(MessageUtil.REQ_MESSAGE_TYPE_EVENT)) {

				return processEventMessage(requestMap);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return respMessage;
	}

	/**
	 * 处理文本消息
	 * 
	 * @author chengxl@cst.zju.edu.cn at 2014年10月4日
	 * 
	 * @param requestMap
	 * @param ctx
	 * @return
	 */
	private String processTextMessage(Map<String, String> requestMap) {
		// TODO Auto-generated method stub

		//文本消息处理,暂时统一回复一条内容
		return this.createTextMessage(requestMap, RespMessageUtil.Type.RESP_ERROR_FOR_TEXTMESSAGE_99);
	
	}

	/**
	 * 处理事件消息，包括关注、取消关注和菜单click等事件
	 * 
	 * @author chengxl@cst.zju.edu.cn at 2014年10月4日
	 * 
	 * @param requestMap
	 * @param ctx
	 * @return
	 */
	private String processEventMessage(Map<String, String> requestMap) {
		// TODO Auto-generated method stub
		String respContent = "";

		// 事件类型
		String eventType = requestMap.get("Event");

		// 订阅
		if (eventType.equals(MessageUtil.EVENT_TYPE_SUBSCRIBE)) {
			//return this.createSubscribeMessage(requestMap);
			return this.createTextMessage(requestMap, RespMessageUtil.Type.RESP_SUBCRIBE_00);
		}

		// 菜单click事件处理
		if (eventType.equals(MessageUtil.EVENT_TYPE_CLICK)) {
			return this.processClickEvent(requestMap);

		}

		// 取消订阅
		if (eventType.equals(MessageUtil.EVENT_TYPE_UNSUBSCRIBE)) {
			// TODO 取消订阅后用户再收不到公众号发送的消息，因此不需要回复消息

		}

		return "";

	}

	private String processClickEvent(Map<String, String> requestMap) {
		// 事件KEY值，与创建自定义菜单时指定的KEY值对应
		String eventKey = requestMap.get("EventKey");

		Integer key = Integer.parseInt(eventKey == null ? "0" : eventKey);

	//	String respContent = "";
		switch (key) {

		case 11:// 车辆状态 空车
			if (vehicleService.updateStatus(requestMap))
				return this.createTextMessage(requestMap,
						RespMessageUtil.Type.RESP_VECHILE_11);
			else
				return this.createTextMessage(requestMap,
						RespMessageUtil.Type.RESP_ERROR_FOR_CLICKEVENT_VECHILE_881);

		case 12:
			if (vehicleService.updateStatus(requestMap))
				return this.createTextMessage(requestMap,
						RespMessageUtil.Type.RESP_VECHILE_12);
			else
				return this.createTextMessage(requestMap,
						RespMessageUtil.Type.RESP_ERROR_FOR_CLICKEVENT_VECHILE_881);

		case 13:
			if (vehicleService.updateStatus(requestMap))
				return this.createTextMessage(requestMap,
						RespMessageUtil.Type.RESP_VECHILE_13);
			else
				return this.createTextMessage(requestMap,
						RespMessageUtil.Type.RESP_ERROR_FOR_CLICKEVENT_VECHILE_881);
		case 14:
			if (vehicleService.updateStatus(requestMap))
				return this.createTextMessage(requestMap,
						RespMessageUtil.Type.RESP_VECHILE_14);
			else
				return this.createTextMessage(requestMap,
						RespMessageUtil.Type.RESP_ERROR_FOR_CLICKEVENT_VECHILE_881);
		case 15:
			if (vehicleService.updateStatus(requestMap))
				return this.createTextMessage(requestMap,
						RespMessageUtil.Type.RESP_VECHILE_15);
			else
				return this.createTextMessage(requestMap,
						RespMessageUtil.Type.RESP_ERROR_FOR_CLICKEVENT_VECHILE_881);
		case 21:
			// ContainerService containerService =(ContainerService)ctx.getBean("containerService");
		
			return this.createTextMessage(requestMap, RespMessageUtil.Type.RESP_DRIVER_21);
			
		case 22:
			return this.createTextMessage(requestMap, RespMessageUtil.Type.RESP_DRIVER_22);
			
		case 23:
			return this.createTextMessage(requestMap, RespMessageUtil.Type.RESP_DRIVER_23);
		// 获取最新箱单信息
		case 31:
			return this.createTextMessage(requestMap, RespMessageUtil.Type.RESP_CLIENT_31);
		case 32:
			return this.createTextMessage(requestMap, RespMessageUtil.Type.RESP_CLIENT_32);
		case 33:
			return this.createTextMessage(requestMap, RespMessageUtil.Type.RESP_CLIENT_33);

		default:
			
			return "";

		}
	}

	private String createTextMessage(Map<String, String> requestMap,int type) {

		// 发送方帐号（open_id)
		String fromUserName = requestMap.get("FromUserName");

		// 公众帐号
		String toUserName = requestMap.get("ToUserName");

		TextMessage textMessage = new TextMessage();
		textMessage.setToUserName(fromUserName);
		textMessage.setFromUserName(toUserName);
		textMessage.setCreateTime(new Date().getTime());
		textMessage.setMsgType(MessageUtil.RESP_MESSAGE_TYPE_TEXT);
		textMessage.setFuncFlag(0);
		
		
		// 回复文本消息
		switch(type){
		case RespMessageUtil.Type.RESP_SUBCRIBE_00:
			// 回复文本消息
			textMessage.setContent(RespMessageUtil.Content.RESP_SUBCRIBE_00.replace(
					"#fromUserName#", fromUserName));
			break;
		case RespMessageUtil.Type.RESP_VECHILE_11:
			textMessage.setContent(RespMessageUtil.Content.RESP_VECHILE_11);
			break;
		case RespMessageUtil.Type.RESP_VECHILE_12:
			textMessage.setContent(RespMessageUtil.Content.RESP_VECHILE_12);
			break;
		case RespMessageUtil.Type.RESP_VECHILE_13:
			textMessage.setContent(RespMessageUtil.Content.RESP_VECHILE_13);
			break;
		case RespMessageUtil.Type.RESP_VECHILE_14:
			textMessage.setContent(RespMessageUtil.Content.RESP_VECHILE_14);
			break;
		case RespMessageUtil.Type.RESP_VECHILE_15:
			textMessage.setContent(RespMessageUtil.Content.RESP_VECHILE_15);
			break;
		case RespMessageUtil.Type.RESP_DRIVER_21:
			//获取最新任务信息
			String taskMSG = containerService.getLastestContainerInfo(requestMap,RespMessageUtil.Type.RESP_DRIVER_21);
			if("".equals(taskMSG))
				textMessage.setContent(RespMessageUtil.Content.RESP_DRIVER_211);
			else
				textMessage.setContent(taskMSG.replace(
						"#fromUserName#", fromUserName));
			break;
		case RespMessageUtil.Type.RESP_DRIVER_22:
			textMessage.setContent(RespMessageUtil.Content.RESP_DRIVER_22);
			break;
		case RespMessageUtil.Type.RESP_DRIVER_23:
			textMessage.setContent(RespMessageUtil.Content.RESP_DRIVER_23.replace(
					"#fromUserName#", fromUserName));
			break;
			
		case RespMessageUtil.Type.RESP_CLIENT_31:
			String containMSG = containerService.getLastestContainerInfo(requestMap,RespMessageUtil.Type.RESP_CLIENT_31);
			if("".equals(containMSG))
				textMessage.setContent(RespMessageUtil.Content.RESP_CLIENT_311);
			else
				textMessage.setContent(containMSG.replace("#fromUserName#", fromUserName));
			break;
		case RespMessageUtil.Type.RESP_CLIENT_32:
			textMessage.setContent( RespMessageUtil.Content.RESP_CLIENT_32);
			break;
		case RespMessageUtil.Type.RESP_CLIENT_33:
			textMessage.setContent( RespMessageUtil.Content.RESP_CLIENT_33.replace(
					"#fromUserName#", fromUserName));
			break;
		case RespMessageUtil.Type.RESP_ERROR_FOR_CLICKEVENT_88:
			textMessage.setContent(RespMessageUtil.Content.RESP_ERROR_FOR_CLICKEVENT_88);
			break;
		case RespMessageUtil.Type.RESP_ERROR_FOR_TEXTMESSAGE_99:
			textMessage.setContent(RespMessageUtil.Content.RESP_ERROR_FOR_TEXTMESSAGE_99+RespMessageUtil.Content.RESP_SUBCRIBE_00);
			break;
		case RespMessageUtil.Type.RESP_ERROR_FOR_CLICKEVENT_VECHILE_881:
			textMessage.setContent(RespMessageUtil.Content.RESP_ERROR_FOR_CLICKEVENT_VECHILE_881);
			break;
		default:
		
		}

		return MessageUtil.textMessageToXml(textMessage);
	}

	
}
