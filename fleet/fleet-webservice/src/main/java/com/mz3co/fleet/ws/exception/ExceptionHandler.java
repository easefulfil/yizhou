package com.mz3co.fleet.ws.exception;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.mz3co.fleet.ws.bean.ErrorBean;


/**
 * 
 * @author TDJ
 *
 */
@Component
public class ExceptionHandler implements ExceptionMapper<Throwable> {

	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	public Response toResponse(Throwable exception) {
		logger.error("发生异常:[{}]", exception.getMessage());
		logger.error("exception:", exception);
		return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
				.entity(new ErrorBean("500","INTERNAL_SERVER_ERROR")).type(MediaType.APPLICATION_JSON).build();
	}

}
