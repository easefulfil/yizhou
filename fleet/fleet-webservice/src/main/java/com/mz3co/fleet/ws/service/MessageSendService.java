package com.mz3co.fleet.ws.service;

import javax.ws.rs.FormParam;
import javax.ws.rs.core.Response;
public interface MessageSendService {

		public Response sendMessage(@FormParam("Content") String content,@FormParam ("employeeName") String employeeName);
		public Response sendMessageCommon(@FormParam("Content") String content);
}
