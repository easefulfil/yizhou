package com.mz3co.fleet.admin.util;

import java.util.List;
import java.util.Map;

/**
 * easyuiʹ�õ�treeģ��
 * 
 * 
 */
@SuppressWarnings("serial")
public class EasyuiTreeNode implements java.io.Serializable {

	private String id;
	private String codeId;
	private String text;// ���ڵ����
	private String iconCls;// ǰ���Сͼ����ʽ
	private String selfCode;//自编号
	private Boolean checked = false;// �Ƿ�ѡ״̬
	private Map<String, Object> attributes;// �������
	private List<EasyuiTreeNode> children;// �ӽڵ�
	private String state = "open";// �Ƿ�չ��(open,closed)
    private String type;
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public Boolean getChecked() {
		return checked;
	}

	public void setChecked(Boolean checked) {
		this.checked = checked;
	}

	public Map<String, Object> getAttributes() {
		return attributes;
	}

	public void setAttributes(Map<String, Object> attributes) {
		this.attributes = attributes;
	}

	public List<EasyuiTreeNode> getChildren() {
		return children;
	}

	public void setChildren(List<EasyuiTreeNode> children) {
		this.children = children;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getIconCls() {
		return iconCls;
	}

	public void setIconCls(String iconCls) {
		this.iconCls = iconCls;
	}

	public String getCodeId() {
		return codeId;
	}

	public void setCodeId(String codeId) {
		this.codeId = codeId;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getSelfCode() {
		return selfCode;
	}

	public void setSelfCode(String selfCode) {
		this.selfCode = selfCode;
	}

}

