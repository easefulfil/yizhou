package com.tf56.iloop.tms.web.webservice2;

import com.tf56.iloop.tms.web.utils.Constant;

import java.io.FileInputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Properties;

public class jdbc {
    Connection connect = null;
    PreparedStatement statement = null;
    ResultSet resultSet = null;
    public void getConnection() {
        try {

            String driver = Constant.PROP.getProperty("driver");
            String jdbcUrl = Constant.PROP.getProperty("jdbcUrl");
            String user = Constant.PROP.getProperty("user");
            String password = Constant.PROP.getProperty("password");
            Class.forName(driver);
            //connect = DriverManager.getConnection("jdbc:oracle:thin:@10.82.1.13:1521:ORCL1", "cd", "cd2019");
            connect = DriverManager.getConnection(jdbcUrl, user, password);

            //第二种方式：直接使用Driver
//            Properties pro = new Properties();
//            pro.put("user", "你的oracle数据库用户名");
//            pro.put("password", "用户名密码");
//            connect = driver.connect("jdbc:oracle:thin:@localhost:1521:XE", pro);

            //测试connect正确与否


            System.out.println(connect);

        }catch (Exception e) {
            e.printStackTrace();
        }

    }

    public int insertGwmsTransportTask (GwmsTransportTask gwmsTransportTask){
       int taskid =0;
            try{
                String generatedColumns[] = { "TASK_ID" };
                String sql = "insert into GWMS_TRANSPORT_TASK(TASK_INV_SID,IS_CANCEL,FROM_CORP_SID,FROM_CORP_NAME,TO_CORP_SID,TO_CORP_NAME,REMARK1,REMARK2,REMARK3,RECEIVE_TIME,INV_TIME) values(?,?,?,?,?,?,?,?,?,?,?)";
              // statement = connect.prepareStatement(sql,statement.RETURN_GENERATED_KEYS);
                statement = connect.prepareStatement(sql, generatedColumns);
                statement.setObject(1,gwmsTransportTask.getTaskInvSid());
                statement.setObject(2,gwmsTransportTask.getIsCancel());
                statement.setObject(3,gwmsTransportTask.getFromCorpSid());
                statement.setObject(4,gwmsTransportTask.getFromCorpName());
                statement.setObject(5,gwmsTransportTask.getToCorpSid());
                statement.setObject(6,gwmsTransportTask.getToCorpName());
                statement.setObject(7,gwmsTransportTask.getRemark1());
                statement.setObject(8,gwmsTransportTask.getRemark2());
                statement.setObject(9,gwmsTransportTask.getRemark3());
                java.sql.Date currentDate = new java.sql.Date(System.currentTimeMillis());
                statement.setDate(10,currentDate);
//                if (gwmsTransportTask.getInvStatus() != null) {
//                    statement.setObject(11, gwmsTransportTask.getInvStatus());
//                }
//                else {
//                    statement.setNull(11,Types.VARCHAR);
//                }
                java.util.Date date2= gwmsTransportTask.getReceiveTime();
                if (date2 == null){
                    statement.setNull(11,Types.DATE);
                }
                else {
                statement.setObject(11,new java.sql.Date(date2.getTime())); }
                statement.executeUpdate();
                resultSet = statement.getGeneratedKeys();
                if (resultSet.next()){
                  taskid = resultSet.getInt(1);
                }

                return taskid;

            }catch (Exception e){
                e.printStackTrace();
            }finally {
                try {
                    if (statement != null) statement.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return taskid;

    }

    public boolean updateGwmsTransportTask (GwmsTransportTask gwmsTransportTask){
        try{

            String sql = "update  GWMS_TRANSPORT_TASK set IS_CANCEL = '1'"+"where TASK_INV_SID ='"+gwmsTransportTask.getTaskInvSid()+"'";
            statement = connect.prepareStatement(sql);
            statement.executeUpdate();
            return true;

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                if (statement != null) statement.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public boolean insertGwmsTransportTaskDetail (GwmsTransportTaskDetail gwmsTransportTaskDetail){
        try{

          //  statement = connect.createStatement();
            String sql ="insert into GWMS_TRANSPORT_TASK_DETAIL(TASK_ID,TASK_INV_SID,FROM_STOR_SID,FROM_STOR_NAME,FROM_BUILDING_SID,FROM_BUILDING_NAME,DLV_CORP_SID,DLV_CORP_NAME,CREATE_DATE,MATERIAL_CODE,MATERIAL_NAME,MATERIAL_BATCH,SUPPLIER_SID,DELIVER_DATE,QUANTITY,QUANTITY_UNIT,QUANTITY2,QUANTITY_UNIT2,REMARK11,REMARK12,REMARK13,INV_TIME,INV_QUANTITY,INV_QUANTITY2) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            statement = connect.prepareStatement(sql);
            statement.setBigDecimal(1,gwmsTransportTaskDetail.getTaskId());
            statement.setString(2,gwmsTransportTaskDetail.getTaskInvSid());
            statement.setString(3,gwmsTransportTaskDetail.getFromStorSid());
            statement.setString(4,gwmsTransportTaskDetail.getFromStorName());
            statement.setString(5,gwmsTransportTaskDetail.getFromBuildingSid());
            statement.setString(6,gwmsTransportTaskDetail.getFromBuildingName());
            statement.setString(7,gwmsTransportTaskDetail.getDlvCorpSid());
            statement.setString(8,gwmsTransportTaskDetail.getDlvCorpName());
            java.util.Date date11= gwmsTransportTaskDetail.getCreateDate();
            if (date11 == null){
                statement.setNull(9,Types.DATE);
            }else
            { statement.setDate(9,new java.sql.Date(date11.getTime()));}
            statement.setString(10,gwmsTransportTaskDetail.getMaterialCode());
            statement.setString(11,gwmsTransportTaskDetail.getMaterialName());
            statement.setString(12,gwmsTransportTaskDetail.getMaterialBatch());
            statement.setString(13,gwmsTransportTaskDetail.getSupplierSid());
            statement.setString(14,gwmsTransportTaskDetail.getDeliverDate());
            statement.setObject(15,gwmsTransportTaskDetail.getQuantity());
            statement.setString(16,gwmsTransportTaskDetail.getQuantityUnit());
            statement.setObject(17,gwmsTransportTaskDetail.getQuantity2());
            statement.setString(18,gwmsTransportTaskDetail.getQuantityUnit2());
            statement.setString(19,gwmsTransportTaskDetail.getRemark11());
            statement.setString(20,gwmsTransportTaskDetail.getRemark12());
            statement.setString(21,gwmsTransportTaskDetail.getRemark13());
         //   statement.setString(22,gwmsTransportTaskDetail.getInvStatus());
            java.util.Date date1= gwmsTransportTaskDetail.getInvTime();
            if (date1 == null){
                statement.setNull(22,Types.DATE);
            }
            else {statement.setDate(22,new java.sql.Date(date1.getTime()));}
            statement.setObject(23,0);
            statement.setObject(24,0);
            statement.executeUpdate();
            return true;

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                if (statement != null) statement.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;

    }

    public void closeConnection(){
        try {
            if (connect!=null) connect.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public ResponseTraInfo dataintodb(List<Data> data) {
        boolean isSuccess = true;
        boolean IsSuccess =true;
        ResponseTraInfo responseTraInfo =new ResponseTraInfo();
        Result result = new Result();
        Datalist datalist =new Datalist();
        getConnection();
       int taskid =0;
        try {
            connect.setAutoCommit(false);//将事务模式设置为手动提交事务：
     //       connect.setTransactionIsolation(Connection.TRANSACTION_REPEATABLE_READ); //设置事务的隔离级别。
            for( int temp = 0;temp<data.size (); temp++) {
                Data gwmsTask = data.get(temp);
                GwmsTransportTask gwmsTransportTask = new GwmsTransportTask();
                gwmsTransportTask.setFromCorpName(gwmsTask.getFromCorpName());
                gwmsTransportTask.setFromCorpSid(gwmsTask.getFromCorpSid());
                gwmsTransportTask.setTaskInvSid(gwmsTask.getTaskInvSid());
                gwmsTransportTask.setIsCancel(gwmsTask.getIsCancel());
                gwmsTransportTask.setRemark1(gwmsTask.getRemark1());
                gwmsTransportTask.setRemark2(gwmsTask.getRemark2());
                gwmsTransportTask.setRemark3(gwmsTask.getRemark3());
                gwmsTransportTask.setToCorpName(gwmsTask.getToCorpName());
                gwmsTransportTask.setToCorpSid(gwmsTask.getToCorpSid());
                if (gwmsTransportTask.getIsCancel().equals("1")) {
                    isSuccess = updateGwmsTransportTask(gwmsTransportTask);
                    SendMail.testSendMail(SendMail.newTextString(gwmsTransportTask));

                } else {
                    taskid = insertGwmsTransportTask(gwmsTransportTask);
                    if (taskid==0) isSuccess = false;
                    System.out.println(taskid);
                    //获取运输任务单明细表
                    MaterialDtls materialDtls = gwmsTask.getMateralDtls();
                    List<MateralDtl> materalDtl = materialDtls.getMateralDtl();

                    //发送邮件
                    SendMail.testSendMail(SendMail.newTextString(gwmsTransportTask,materalDtl.size()));
                    for (int temp1 = 0; temp1 < materalDtl.size(); temp1++) {
                        MateralDtl materaldtl = materalDtl.get(temp1);
                        GwmsTransportTaskDetail gwmsTransportTaskDetail = new GwmsTransportTaskDetail();
                        BigDecimal taskid1 = new BigDecimal(taskid);
                        gwmsTransportTaskDetail.setTaskInvSid(gwmsTask.getTaskInvSid());
                        gwmsTransportTaskDetail.setTaskId(taskid1);
                        gwmsTransportTaskDetail.setFromBuildingName(materaldtl.getFromBuildingName());
                        gwmsTransportTaskDetail.setFromBuildingSid(materaldtl.getFromBuildingSid());
                        gwmsTransportTaskDetail.setFromStorName(materaldtl.getFromStorName());
                        gwmsTransportTaskDetail.setFromStorSid(materaldtl.getFromStorSid());
                        gwmsTransportTaskDetail.setDlvCorpName(materaldtl.getDlvCorpName());
                        gwmsTransportTaskDetail.setDlvCorpSid(materaldtl.getDlvCorpSid());

                        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
                        if (materaldtl.getCreateDate()!=null) {
                            java.util.Date date = sdf.parse(materaldtl.getCreateDate());
                                    gwmsTransportTaskDetail.setCreateDate(date);
                        }
                        gwmsTransportTaskDetail.setMaterialBatch(materaldtl.getMaterialBatch());
                        gwmsTransportTaskDetail.setMaterialCode(materaldtl.getMaterialCode());
                        gwmsTransportTaskDetail.setMaterialName(materaldtl.getMaterialName());
                        gwmsTransportTaskDetail.setSupplierSid(materaldtl.getSupplierSid());
                        gwmsTransportTaskDetail.setDeliverDate(materaldtl.getDeliverDate());
                        gwmsTransportTaskDetail.setQuantity(materaldtl.getQuantity());
                        gwmsTransportTaskDetail.setQuantity2(materaldtl.getQuantity2());
                        gwmsTransportTaskDetail.setQuantityUnit(materaldtl.getQuantityUnit());
                        gwmsTransportTaskDetail.setQuantityUnit2(materaldtl.getQuantityUnit2());
                        gwmsTransportTaskDetail.setRemark11(materaldtl.getRemark11());
                        gwmsTransportTaskDetail.setRemark12(materaldtl.getRemark12());
                        gwmsTransportTaskDetail.setRemark13(materaldtl.getRemark13());
                        isSuccess = insertGwmsTransportTaskDetail(gwmsTransportTaskDetail);

                    }

                }
                Data data1 =new Data();
                data1.setTaskInvSid(gwmsTransportTask.getTaskInvSid());
                if (isSuccess){
                    data1.setIsSuccess("1");
                }
                else {
                    data1.setIsSuccess("0");
                    data1.setMessage("失败");
                    IsSuccess =false;
                }
                datalist.getData().add(data1);
                isSuccess =true;
                taskid =0;

            }
            if (IsSuccess) {
                result.setIsSuccess("1");
            }
            else{
                result.setIsSuccess("0");
                result.setMessage("失败");
            }
            responseTraInfo.setRESULT(result);
            responseTraInfo.setDataList(datalist);
            connect.commit();
        }catch (Exception e) {
            e.printStackTrace();
            try {
                connect.rollback();
            }catch (Exception x) {
                x.printStackTrace();
        }
        }finally {
            closeConnection();
        }

    return responseTraInfo;
    }



}






