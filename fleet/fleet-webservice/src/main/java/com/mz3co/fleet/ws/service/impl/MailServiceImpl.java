package com.mz3co.fleet.ws.service.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.ws.rs.FormParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import net.sf.json.JSONArray;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.mz3co.fleet.ws.bean.MailSendBean;
import com.mz3co.fleet.ws.manager.MailManager;
import com.mz3co.fleet.ws.service.MailService;
import com.mz3co.fleet.ws.util.HttpContentToMessage;

@Controller
@Path("/mail")
public class MailServiceImpl implements MailService{

	@Autowired
	private MailManager mailManager;
	
	@POST
	@Path(value = "/sendMail.do")
	@Produces(MediaType.APPLICATION_JSON)
	public Response sendMail(@FormParam("from") String from, @FormParam("password") String password, 
			@FormParam("subject") String subject, @FormParam("content") String content,@FormParam ("employeeName") String employeeName){
		JSONArray ja = new JSONArray();
		MailSendBean mail=new MailSendBean();
		mail.setSmtpServer("smtp.qq.com");
        //此处设置登录的用户名
		mail.setUsername(from);
        //此处设置登录的密码
		mail.setPassword(password);
        //设置收件人的地址
        //设置发送人地址
		mail.setFrom(from);
        //设置标题
		mail.setSubject(subject);
        //设置内容
		mail.setEmployeeName(employeeName);
		String result="";
		Map<String,String> mailMap = HttpContentToMessage.contentToDriverTaskMessageMap(content);
		for (Iterator i = mailMap.keySet().iterator(); i.hasNext();) {
		    String  to = (String)i.next();		    
		    mail.setTo(to);
		    mail.setContent(mailMap.get(to));
		    System.out.println(to);
		    System.out.println(mailMap.get(to));
		    
		    ja.add(mailManager.sendMail(mail));
		    
		}
		return Response.status(Response.Status.OK).entity(ja).build();
		}
	}



	
