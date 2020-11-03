package com.mz3co.fleet.admin.httpModel;

import java.math.BigDecimal;

@SuppressWarnings("serial")
public class HttpCodeLibrary implements java.io.Serializable {

	public BigDecimal codeId;
	private BigDecimal id;
	private String text;
	private String code;
	private BigDecimal seq;
	private String descript;
    private String iconCls;

	private BigDecimal codePid;
	private String pText;
	private String state;
	private String checked;
	
	public String getDescript() {
		return descript;
	}

	public void setDescript(String descript) {
		this.descript = descript;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getChecked() {
		return checked;
	}

	public void setChecked(String checked) {
		this.checked = checked;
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

	public BigDecimal getSeq() {
		return seq;
	}

	public void setSeq(BigDecimal seq) {
		this.seq = seq;
	}


	public BigDecimal getCodeId() {
		return codeId;
	}

	public void setCodeId(BigDecimal codeId) {
		this.codeId = codeId;
	}

	public String getpText() {
		return pText;
	}

	public void setpText(String pText) {
		this.pText = pText;
	}


	public BigDecimal getCodePid() {
		return codePid;
	}

	public void setCodePid(BigDecimal codePid) {
		this.codePid = codePid;
	}

	public String getIconCls() {
		return iconCls;
	}

	public void setIconCls(String iconCls) {
		this.iconCls = iconCls;
	}

	public BigDecimal getId() {
		return id;
	}

	public void setId(BigDecimal id) {
		this.id = id;
	}
}
