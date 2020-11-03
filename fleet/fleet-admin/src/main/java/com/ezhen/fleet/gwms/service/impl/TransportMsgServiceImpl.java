package com.ezhen.fleet.gwms.service.impl;

import com.ezhen.fleet.gwms.service.TransportMsgService;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.dataaccess.dao.GwmsTransportMsgMapper;
import com.mz3co.fleet.dataaccess.model.GwmsTransportMsg;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.math.BigInteger;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Date;


@Service
public class TransportMsgServiceImpl implements TransportMsgService {

    @Autowired
    private GwmsTransportMsgMapper msgMapper;

    @Autowired
    private DataSource dataSource;


    @Override
    public boolean insert ( GwmsTransportMsg transportMsg ) {


        return msgMapper.insertSelective(transportMsg) == 1 ? true : false;

    }


    @Override
    public GwmsTransportMsg getHeaderMSG(String bbType){

        GwmsTransportMsg msg = new GwmsTransportMsg();


        msg.setBbType(bbType);
        msg.setSendTime(DateHandler.dateToStr(new Date(), "yyyy-MM-dd hh:mm:ss"));
        msg.setSenderSys("YZMS");
        msg.setReceiverSys("GWMS");

        return msg;
    }

    /**
     * 插入msg，并返回生成的gwms_msg_id
     * @param transportMsg
     * @return
     */
    @Override
    public String insertMSG(GwmsTransportMsg transportMsg){
        String gwmsMsgId = this.generateGwmsMsgId();

        transportMsg.setGwmsMsgId(gwmsMsgId);

        if( this.insert(transportMsg))
            return gwmsMsgId;
        else
            return "";

    }

    private synchronized String generateGwmsMsgId () {

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        String prefixTmsInvSid = "YZMGS" + DateHandler.dateToStr(new Date(), "yyyyMMdd");

        String lastestMsgId = "";

        try {

            connection = dataSource.getConnection();
            statement = connection.createStatement();

            String sql = "select MAX（GWMS_MSG_ID） as MAX_GWMS_MSG_ID " +
                    " from GWMS_TRANSPORT_MSG " +
                    " where SUBSTR（GWMS_MSG_ID,1,13)='" + prefixTmsInvSid + "'";

            resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {

                lastestMsgId = resultSet.getString("MAX_GWMS_MSG_ID");
            }

            if (StringUtils.isEmpty(lastestMsgId))
                return prefixTmsInvSid + "0001";

            else {
                return "YZMGS" + new BigInteger(lastestMsgId.replace("YZMGS", "")).add(BigInteger.valueOf(1)).toString();
//               String seq =  lastestTmsInvSid.substring(14,19);
//
//               int newSeq = Integer.parseInt(seq) +1;
//
//               return prefixTmsInvSid + newSeq +1;
            }


        } catch (Exception e) {
            e.printStackTrace();

        } finally {

            try {

                if (resultSet != null)
                    resultSet.close();

                if (statement != null)
                    statement.close();

                if (connection != null)
                    connection.close();

            } catch (Exception e) {

                e.printStackTrace();
            }
        }
        return prefixTmsInvSid + 0000;
    }


}
