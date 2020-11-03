package com.mz3co.fleet.ws.bean;

import org.codehaus.jackson.annotate.JsonProperty;

/**
 * 
 * @author TDJ
 *
 */
public class ErrorBean {
	
	@JsonProperty(value = "errorCode")
	private String errorCode;
	
	@JsonProperty(value = "errorMsg")
	private String errorMsg;

	public String getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}

	public String getErrorMsg() {
		return errorMsg;
	}

	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

	public ErrorBean() {
		super();
	}

	public ErrorBean(String errorCode, String errorMsg) {
		super();
		this.errorCode = errorCode;
		this.errorMsg = errorMsg;
	}
	
	
}
