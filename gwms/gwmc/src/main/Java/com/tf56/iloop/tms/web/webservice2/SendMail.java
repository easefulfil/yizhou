package com.tf56.iloop.tms.web.webservice2;

import com.tf56.iloop.tms.web.utils.Constant;

import javax.mail.Address;
import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.io.FileInputStream;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

public class SendMail {
    public static void testSendMail(String htmlText) throws Exception {


        //1.设置邮件的一些信息
        Properties props = new Properties();
        //发送邮件的服务器地址
        props.put("mail.smtp.host", Constant.PROP.getProperty("stmpAddress"));//  stmp.qq.com   smtp.sina.com
        //设置发送邮件使用的传输协议
        props.setProperty("mail.transport.protocol", "smtp");
        //并且要设置使用验证：
        props.setProperty("mail.smtp.auth", "true");
        //使用 STARTTLS安全连接:
        props.setProperty("mail.smtp.starttls.enable", "true");
        // 开启debug模式，能够在控制台看到发送邮件的过程
        props.setProperty("mail.debug", "true");

        //2.创建Session对象
        Session session = Session.getInstance(props);

        //3.创建出MimeMessage，邮件的消息对象
        MimeMessage message = new MimeMessage(session);

        //4.设置发件人
        Address fromAddr = new InternetAddress(Constant.PROP.getProperty("fromAddr"));
        message.setFrom(fromAddr);

        //5.设置收件人
        Address toAddr = new InternetAddress(Constant.PROP.getProperty("toAddr"));
        message.setRecipient(Message.RecipientType.TO, toAddr);

        //6.设置邮件的主题
        message.setSubject("任务单");

        //7.设置邮件的正文
      //  message.setText(htmlText);
        message.setContent(htmlText,"text/html;charset=UTF-8");


        //8.得到传输对象
        Transport transport = session.getTransport();
        //连接SMTP服务器
        //第一个参数是你用来发送邮件的邮箱的SMTP服务器地址，第二个是你的邮箱地址，第三个是授权码
        transport.connect(Constant.PROP.getProperty("stmpAddress"), Constant.PROP.getProperty("fromAddr"), Constant.PROP.getProperty("emailPassword"));
        //设置需要发送的信息以及收件人地址，第二个参数是个Address数组：Address[]
        transport.sendMessage(message, message.getAllRecipients());

        transport.close();
        System.out.println("关闭");
    }
    public static String newTextString(GwmsTransportTask gwmsTransportTask){
        String s="取消运输任务单号："+gwmsTransportTask.getTaskInvSid()+";发货单位标识:"+gwmsTransportTask.getFromCorpSid()+";发货单位名称:"+gwmsTransportTask.getFromCorpName();
        s=s+";是否取消:"+gwmsTransportTask.getIsCancel()+";发货单位标识:"+gwmsTransportTask.getFromCorpSid()+";发货单位名称:"+gwmsTransportTask.getFromCorpName();
        s=s+";收货单位标识:"+gwmsTransportTask.getToCorpSid()+";收货单位名称:"+gwmsTransportTask.getToCorpName()+";备注1-3:"+gwmsTransportTask.getRemark1()+","+gwmsTransportTask.getRemark2()+","+gwmsTransportTask.getRemark3()+";\n";
        return s;
    }
    public static String newTextString(GwmsTransportTask gwmsTransportTask,int detailsNumber){
        String s ="";
        s =s+"运输任务单号:"+gwmsTransportTask.getTaskInvSid();
        s=s+";是否取消:"+gwmsTransportTask.getIsCancel()+";发货单位标识:"+gwmsTransportTask.getFromCorpSid()+";发货单位名称:"+gwmsTransportTask.getFromCorpName();
        s=s+";收货单位标识:"+gwmsTransportTask.getToCorpSid()+";收货单位名称:"+gwmsTransportTask.getToCorpName()+";备注1-3:"+gwmsTransportTask.getRemark1()+" "+gwmsTransportTask.getRemark2()+" "+gwmsTransportTask.getRemark3();
        s=s+";任务总数:"+detailsNumber+";录单日期:"+getNowDate()+";\n";
        return s;
    }
    public static String getNowDate(){
        Date date = new Date();

        DateFormat format = new SimpleDateFormat("yyyy-MM-dd");

        String str = format.format(date);

        return str;
    }
}
