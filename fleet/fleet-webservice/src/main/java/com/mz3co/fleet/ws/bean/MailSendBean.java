package com.mz3co.fleet.ws.bean;

import java.util.ArrayList;
import java.util.List;

public class MailSendBean {

    //收件人邮箱地址
    private String to; 
    //发件人邮箱地址
    private String from; 
    //SMTP服务器地址
    private String smtpServer; 
    //登录SMTP服务器的用户名
    private String username ;
    //登录SMTP服务器的密码
    private String password ;
    //邮件主题
    private String subject; 
    //邮件正文
    private String content; 
    //操作人
    private String employeeName;
	//单号
	private String businessId;
    public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	
	public String getBusinessId() {
		return businessId;
	}
	public void setBusinessId(String businessId) {
		this.businessId = businessId;
	}

	//记录所有附件文件的集合
    private List<String> attachments 
        = new ArrayList<String>();
    
    //无参数的构造器
    public MailSendBean(){}
    public MailSendBean(String to , String from , String smtpServer 
            , String username , String password 
            , String subject , String content,String employeeName,String businessId){ 
            this.to = to;
            this.from = from;
            this.smtpServer = smtpServer;
            this.username = username;
            this.password = password;
            this.subject = subject;
            this.content = content;
            this.businessId = businessId;
            this.employeeName = employeeName;
        }
	public String getTo() {
		return to;
	}
	public void setTo(String to) {
		this.to = to;
	}
	public String getFrom() {
		return from;
	}
	public void setFrom(String from) {
		this.from = from;
	}
	public String getSmtpServer() {
		return smtpServer;
	}
	public void setSmtpServer(String smtpServer) {
		this.smtpServer = smtpServer;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	};
	
	public List<String> getAttachments() {
		return attachments;
	}
	public void setAttachments(List<String> attachments) {
		this.attachments = attachments;
	}
    //增加附件，将附件文件名添加的List集合中
    public void attachfile(String fname){
        attachments.add(fname);
    }
	@Override
	public String toString() {
		return "MailSendBean [to=" + to + ", from=" + from + ", smtpServer="
				+ smtpServer + ", username=" + username + ", password="
				+ password + ", subject=" + subject + ", content=" + content
				+ ", employeeName=" + employeeName + ", businessId="
				+ businessId + ", attachments=" + attachments + "]";
	}
}
