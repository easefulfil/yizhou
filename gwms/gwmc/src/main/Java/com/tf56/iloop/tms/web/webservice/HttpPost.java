package com.tf56.iloop.tms.web.webservice;

import com.alibaba.fastjson.JSON;
import com.tf56.iloop.tms.web.utils.Constant;

import java.io.FileInputStream;
import java.io.InputStream;
import java.sql.*;
import java.util.List;
import java.util.Properties;

public class HttpPost {
    Connection connect = null;
    Statement statement = null;
    ResultSet resultSet = null;

//    public void getConnection() {
//        try {
//            Class.forName("oracle.jdbc.OracleDriver");
//            this.connect = DriverManager.getConnection("jdbc:oracle:thin:@112.15.173.236:1521:ORCL1", "cd", "cd2019");
//            System.out.println(this.connect);
//        } catch (Exception var2) {
//            var2.printStackTrace();
//        }
//
//    }
//
//    public void closeConnection() {
//        try {
//            if (this.connect != null) {
//                this.connect.close();
//            }
//        } catch (SQLException var2) {
//            var2.printStackTrace();
//        }
//
//    }
//
//    public void updateGwmsTransportInv(GwmsTransportInv gwmsTransportInv) {
//        try {
//            this.statement = this.connect.createStatement();
//            String sql = "update GWMS_TRANSPORT_INV set CONFIRM_TYPE = '" + gwmsTransportInv.getConfirmType() + "',DLV_CORP_SID = '" + gwmsTransportInv.getDlvCorpSid() + "',DIV_CORP_NAME ='" + gwmsTransportInv.getDivCorpName() + "',REMARK1 = '" + gwmsTransportInv.getRemark1() + "',REMARK2 = '" + gwmsTransportInv.getRemark2() + "',REMARK3 = '" + gwmsTransportInv.getRemark3() + "' WHERE TMS_INV_SID ='" + gwmsTransportInv.getTmsInvSid() + "'";
//            this.statement.execute(sql);
//        } catch (Exception var11) {
//            var11.printStackTrace();
//        } finally {
//            try {
//                if (this.statement != null) {
//                    this.statement.close();
//                }
//
//                System.out.println("close");
//            } catch (Exception var10) {
//                var10.printStackTrace();
//            }
//
//        }
//
//    }
//
//    public void dataintodb(List<Data> data) {
//        this.getConnection();
//
//        try {
//            for(int temp = 0; temp < data.size(); ++temp) {
//                Data gwmstransp = (Data)data.get(temp);
//                GwmsTransportInv gwmsTransportInv = new GwmsTransportInv();
//                gwmsTransportInv.setDivCorpName(gwmstransp.getDlvCorpName());
//                gwmsTransportInv.setDlvCorpSid(gwmstransp.getDlvCorpSid());
//                gwmsTransportInv.setTmsInvSid(gwmstransp.getTMSInvSid());
//                gwmsTransportInv.setRemark1(gwmstransp.getRemark1());
//                gwmsTransportInv.setRemark2(gwmstransp.getRemark2());
//                gwmsTransportInv.setRemark3(gwmstransp.getRemark3());
//                gwmsTransportInv.setConfirmType(gwmstransp.getConfirmType());
//                this.updateGwmsTransportInv(gwmsTransportInv);
//            }
//        } catch (Exception var8) {
//            var8.printStackTrace();
//        } finally {
//            this.closeConnection();
//        }
//
//    }


    public static void post(RequestTraInfo data){
        String text = JSON.toJSONString(data);
        System.out.println(text);


        String url = Constant.PROP.getProperty("httpUrl");
        HttpRequest.sendPost(url, text);

    }
}
