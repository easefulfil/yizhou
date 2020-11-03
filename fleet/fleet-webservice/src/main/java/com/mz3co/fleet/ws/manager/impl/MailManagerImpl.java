package com.mz3co.fleet.ws.manager.impl;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import javax.activation.DataHandler;
import javax.activation.FileDataSource;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import net.sf.json.JSONObject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.util.TrackingLogCode;
import com.mz3co.fleet.ws.bean.MailSendBean;
import com.mz3co.fleet.ws.manager.MailManager;
import com.mz3co.fleet.ws.manager.TrackingLogManager;
import com.mz3co.fleet.ws.util.HttpContentToMessage;

@Service
public class MailManagerImpl implements MailManager{

	@Autowired
	TrackingLogManager trackingLogManager;
	
    //发送邮件
	@Override
	public JSONObject sendMail(MailSendBean mail){
		TrackingLog trackingLog = new TrackingLog();
		/*trackingLog.setEmployeeName("zy");*/
		String empName = mail.getEmployeeName();
		/*try {
			if (empName != null)
				empName = new String(empName.getBytes("ISO-8859-1"),
						"UTF-8");
            if (mail.getSubject() != null && !mail.getSubject().equals("")) {
                mail.setSubject(new String(mail.getSubject().getBytes("ISO-8859-1"), "UTF-8"));
            }
            if (mail.getContent() != null && !mail.getContent().equals("")) {
                mail.setContent(new String(mail.getContent().getBytes("ISO-8859-1"), "UTF-8"));
            }
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		*/
		trackingLog.setEmployeeName(empName);
		trackingLog.setType(TrackingLogCode.TYPE[0]);
		trackingLog.setOprate(TrackingLogCode.CONTAINER_OPRATE[10]);
		
		/*String contentforBusinessId = transferChinese(mail.getContent());
		System.out.println(contentforBusinessId);*/
		JSONObject jo = new JSONObject();
        //创建邮件Session所需的Properties对象
	    //收件人邮箱地址
	    String to=mail.getTo(); 
	    jo.put("address", to);
	    //发件人邮箱地址
	    String from=mail.getFrom(); 
	    //SMTP服务器地址aa
	    String smtpServer=mail.getSmtpServer(); 
	    //登录SMTP服务器的用户名
	    final String username=mail.getUsername();
	    //登录SMTP服务器的密码
	    final String password=mail.getPassword() ;
	    //邮件主题
	    String subject=mail.getSubject(); 
	    //邮件正文
	    String content=mail.getContent(); 
	    content = HttpContentToMessage.DeleteContentBusinessId(content);
	    //记录所有附件文件的集合
	    List<String> attachments=mail.getAttachments();
        Properties props = new Properties();
        props.put("mail.smtp.host" , smtpServer);
        props.put("mail.smtp.auth" , "true");
        //创建Session对象
        Session session = Session.getInstance(props
            //以匿名内部类的形式创建登录服务器的认证对象
            , new Authenticator(){
                public PasswordAuthentication getPasswordAuthentication(){
                    return new PasswordAuthentication(username,password); 
                }
            });
        try{
            //构造MimeMessage并设置相关属性值
            MimeMessage msg = new MimeMessage(session);
            //设置发件人
            msg.setFrom(new InternetAddress(from));
            //设置收件人
            InternetAddress[] addresses = {new InternetAddress(to)};
            msg.setRecipients(Message.RecipientType.TO , addresses);
            //设置邮件主题
            msg.setSubject(subject);    
            //构造Multipart
            Multipart mp = new MimeMultipart();
            //向Multipart添加正文
            MimeBodyPart mbpContent = new MimeBodyPart();
            mbpContent.setText(content);
            //将BodyPart添加到MultiPart中
            mp.addBodyPart(mbpContent);
            //向Multipart添加附件
            //遍历附件列表，将所有文件添加到邮件消息里
            for(String efile : attachments){
                MimeBodyPart mbpFile = new MimeBodyPart();
                //以文件名创建FileDataSource对象
                FileDataSource fds = new FileDataSource(efile);
                //处理附件
                mbpFile.setDataHandler(new DataHandler(fds));
                mbpFile.setFileName(fds.getName());
                //将BodyPart添加到MultiPart中
                mp.addBodyPart(mbpFile);
            }
            //清空附件列表
            attachments.clear();
            //向Multipart添加MimeMessage
            msg.setContent(mp);
            //设置发送日期
            msg.setSentDate(new Date());
            //发送邮件
            Transport.send(msg);
            jo.put("result", "邮件发送成功");
			trackingLog.setStatus(TrackingLogCode.STATUS[0]);
			trackingLog.setRemark("邮件发送成功");
        }
        catch (MessagingException mex){
            mex.printStackTrace();
            jo.put("result", "邮件发送异常，请检查邮箱或密码");
            trackingLog.setRemark("邮件发送异常");
			trackingLog.setType(TrackingLogCode.STATUS[1]);
        }
        
        for(String businessId: HttpContentToMessage.getBusinessIds(mail.getContent())){
		
        	trackingLog.setBusinessId(new BigDecimal(businessId));
        	
			trackingLogManager.insertTrackLog(trackingLog);
		}
        System.out.println("asd");
        return jo;
    }
	
    /*//把邮件主题转换为中文
    public String transferChinese(String strText){
        try{
            strText = new String (strText.getBytes("ISO-8859-1"),"UTF-8");
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return strText;
    }*/
}
