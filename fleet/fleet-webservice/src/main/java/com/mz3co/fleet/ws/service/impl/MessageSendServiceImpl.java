package com.mz3co.fleet.ws.service.impl;

import java.util.Iterator;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.FormParam;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.fleet.dataaccess.model.SmsReceive;
import com.mz3co.fleet.ws.bean.MessageSendBean;
import com.mz3co.fleet.ws.manager.MessageManager;
import com.mz3co.fleet.ws.service.MessageSendService;
import com.mz3co.fleet.ws.util.HttpContentToMessage;
import com.mz3co.fleet.ws.util.TimeFormat;

@Controller
@Path("/Message")
public class MessageSendServiceImpl implements MessageSendService {
	@Autowired
	private MessageManager messageManager;

	@POST
	@Path(value = "/sendMessage.do")
	@Produces(MediaType.APPLICATION_JSON)
	public Response sendMessage(@FormParam("Content") String content,@FormParam ("employeeName") String employeeName) {
		// TODO Auto-generated method stub
		MessageSendBean message = new MessageSendBean();
		message.setEmployeeName(employeeName);
		String result = "";
		Map<String, String> messageMap = HttpContentToMessage
				.contentToDriverTaskMessageMap(content);
		JSONArray ja = new JSONArray();
		for (Iterator i = messageMap.keySet().iterator(); i.hasNext();) {
		    String  phone = (String)i.next();		    
		    message.setPhone(phone);
		    message.setContent(messageMap.get(phone));
		    System.out.println(phone);
		    System.out.println(messageMap.get(phone));
		    ja.add(messageManager.sendMessage(message));
		}
		return Response.status(Response.Status.OK).entity(ja).build();
	}
	@POST
	@Path(value = "/sendMessageCommon.do")
	@Produces(MediaType.APPLICATION_JSON)
	public Response sendMessageCommon(@FormParam("Content") String content) {
		// TODO Auto-generated method stub
		MessageSendBean message = new MessageSendBean();
		String result = "";
		Map<String, String> messageMap = HttpContentToMessage
				.contentToDriverTaskMessageMap(content);
		JSONArray ja = new JSONArray();
		for (Iterator i = messageMap.keySet().iterator(); i.hasNext();) {
		    String  phone = (String)i.next();		    
		    message.setPhone(phone);
		    message.setContent(messageMap.get(phone));
		    System.out.println(phone);
		    System.out.println(messageMap.get(phone));
		    ja.add(messageManager.sendMessageCommon(message));
		}
		return Response.status(Response.Status.OK).entity(ja).build();
	}
	@POST
	@Path(value = "/receiveMessage.do")
	@Produces(MediaType.APPLICATION_JSON)
	public @ResponseBody
	String receiveMessage(@Context HttpServletRequest req) {
		System.out.println("-------------");
		String eventName = req.getParameter("username");
		String incomingNum = req.getParameter("phone");
		String receiveContent = req.getParameter("content");
		String receiveTime = req.getParameter("time");
		System.out.println(eventName);
		System.out.println(incomingNum);
		System.out.println(receiveContent);
		System.out.println(receiveTime);
		String rT[] = receiveTime.split(" ");
		rT[0] = TimeFormat.timeFormat(rT[0]);
		SmsReceive smsReceive = new SmsReceive();
		smsReceive.setEventName(eventName);
		smsReceive.setIncomingNum(incomingNum);
		smsReceive.setReceiveContent(receiveContent);
		smsReceive.setReceiveDay(rT[0]);
		smsReceive.setReceiveTime(rT[1]);
		smsReceive.setCheckStatus((short) 0);
		return messageManager.receiveMessage(smsReceive) == true ? "ok"
				: "error";
	}

	@GET
	@Path(value = "/listReceiveMessage.do")
	@Produces(MediaType.APPLICATION_JSON)
	public @ResponseBody
	Object list(@Context HttpServletRequest req) {
		Integer pageSize = Integer.parseInt(req.getParameter("rows"));
		Integer pageNow = Integer.parseInt(req.getParameter("page"));
		SmsReceive smsReceive = new SmsReceive();
		Map<String, Object> map = messageManager.getReceiveMessageByPage(
				smsReceive, pageSize, pageNow);
		return JSONObject.fromObject(map);
	}
	
	@GET
	@Path(value = "/listTimeMessage.do")
	@Produces(MediaType.APPLICATION_JSON)
	public @ResponseBody
	Object listTimeMessage(@Context HttpServletRequest req) {
		String startTime = req.getParameter("startTime");
		String endTime = req.getParameter("endTime");
		String incomingNum = req.getParameter("phone"); 
		Integer pageSize = Integer.parseInt(req.getParameter("rows"));
		Integer pageNow = Integer.parseInt(req.getParameter("page"));
		SmsReceive smsReceive = new SmsReceive();
		Map<String, Object> map = messageManager.getTimeMessageByPage(
				smsReceive, startTime,endTime,incomingNum,pageSize, pageNow);
		return JSONObject.fromObject(map);
	}
}
