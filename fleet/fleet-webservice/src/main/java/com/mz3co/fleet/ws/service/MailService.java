package com.mz3co.fleet.ws.service;

import javax.ws.rs.FormParam;
import javax.ws.rs.core.Response;

public interface MailService {

	public Response sendMail(@FormParam("from") String from, @FormParam("password") String password, 
			@FormParam("subject") String subject, @FormParam("content") String content,@FormParam ("employeeName") String employeeName);
}
