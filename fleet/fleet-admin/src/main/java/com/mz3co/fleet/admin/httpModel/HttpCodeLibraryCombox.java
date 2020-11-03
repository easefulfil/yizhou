package com.mz3co.fleet.admin.httpModel;

import java.math.BigDecimal;

public class HttpCodeLibraryCombox {
	private BigDecimal codeId;
	private String text;
	private String code;
	
	public BigDecimal getCodeId() {
		return codeId;
	}
	public void setCodeId(BigDecimal codeId) {
		this.codeId = codeId;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
}
