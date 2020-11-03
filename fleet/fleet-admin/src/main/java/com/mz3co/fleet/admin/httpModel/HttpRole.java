package com.mz3co.fleet.admin.httpModel;

import java.math.BigDecimal;
/**
 * 角色模型
 * 
 * @author wzw
 * 
 */
@SuppressWarnings("serial")
public class HttpRole implements java.io.Serializable {

	private BigDecimal id;
	private BigDecimal pid;
	private String text;
	private BigDecimal seq;
	private String descript;

	private String pText;
	private String state;
	private String checked;
	private String resourcesId;
	private String resourcesText;
	public BigDecimal getId() {
		return id;
	}
	public void setId(BigDecimal id) {
		this.id = id;
	}
	public BigDecimal getPid() {
		return pid;
	}
	public void setPid(BigDecimal pid) {
		this.pid = pid;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public BigDecimal getSeq() {
		return seq;
	}
	public void setSeq(BigDecimal seq) {
		this.seq = seq;
	}
	public String getDescript() {
		return descript;
	}
	public void setDescript(String descript) {
		this.descript = descript;
	}
	public String getpText() {
		return pText;
	}
	public void setpText(String pText) {
		this.pText = pText;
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
	public String getResourcesId() {
		return resourcesId;
	}
	public void setResourcesId(String resourcesId) {
		this.resourcesId = resourcesId;
	}
	public String getResourcesText() {
		return resourcesText;
	}
	public void setResourcesText(String resourcesText) {
		this.resourcesText = resourcesText;
	}


}
