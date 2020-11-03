package com.ezhen.fleet.gwms.service.impl;

import com.YTMS.CancelTransportInv.*;
import com.YTMS.SendTransportInv.OaYTMSSendTransportInv_HTTPSPort_Client;
import com.YTMS.SendVehicleArriveInfo.OaYTMSSendVehicleArriveInfo_HTTPSPort_Client;
import com.ezhen.fleet.gwms.service.*;
import com.ezhen.fleet.gwms.utils.GwmsTransportInvEx;
import com.ezhen.fleet.gwms.utils.HttpTransportInv;
import com.ezhen.fleet.gwms.utils.HttpTransportInvSearchForm;
import com.ezhen.fleet.gwms.utils.HttpTransportTaskDetail;
import com.mz3co.fleet.admin.service.BulkVehicleService;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.admin.util.FleetUtils;
import com.mz3co.fleet.dataaccess.dao.GwmsTransportInvLogMapper;
import com.mz3co.fleet.dataaccess.dao.GwmsTransportInvMapper;
import com.mz3co.fleet.dataaccess.model.*;
import com.mz3co.fleet.page.Page;
import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.sql.DataSource;
import java.io.File;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.regex.Pattern;

@Service
public class TransportInvServiceImpl implements TransportInvService {

    @Autowired
    private GwmsTransportInvMapper transportInvMapper;

    @Autowired
    private GwmsTransportInvLogMapper transportInvLogMapper;

    @Autowired
    private BulkVehicleService bulkVehicleService;

    @Autowired
    private TransportInvItemService transportInvItemSerivce;

    @Autowired
    private TransportTaskDetailService transportTaskDetailService;

    @Autowired
    private TransportTaskService transportTaskService;

    @Autowired
    private TransportMsgService transportMsgService;


    @Autowired
    private DataSource dataSource;


    @Override
    public boolean updateTonnage ( BigDecimal invId ) {


        return  this.update_TONNAGE(invId);
    }

    @Override
    public String getvehicleMark ( String tmsInvSid ) {

        GwmsTransportInvExample example = new GwmsTransportInvExample();
        example.or().andTmsInvSidEqualTo(tmsInvSid);

        List <GwmsTransportInv> invList = transportInvMapper.selectByExample(example);

        if(invList == null || invList.size() == 0)
            ;
        else
            return invList.get(0).getVehicleMark();
        return "";
    }


    @Override
    public Map <String, Object> getInvByPage ( HttpTransportInvSearchForm invSearchForm, Integer pageSize, Integer pageNow ) {
        GwmsTransportInvExample example = new GwmsTransportInvExample();
        GwmsTransportInvExample.Criteria criteria = example.createCriteria();

        this._setCriteria(invSearchForm, criteria);

        int totalRecords = transportInvMapper.countByExample(example);

        Page page = new Page();
        page.setBegin((pageNow - 1) * pageSize);
        page.setEnd(pageNow * pageSize);
        example.setPage(page);

        JsonConfig config = new JsonConfig();
        config.setIgnoreDefaultExcludes(false);
        config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));

        List <GwmsTransportInv> invList = transportInvMapper.selectByExample(example);
        List <HttpTransportInv> httpTransportInvList = new ArrayList <HttpTransportInv>();

        for (GwmsTransportInv inv : invList) {
            HttpTransportInv httpTransportInv = new HttpTransportInv();
            BeanUtils.copyProperties(inv, httpTransportInv);

            httpTransportInv.setConfirmTypeName(this.getInvConfirmType(inv.getConfirmType()));
            httpTransportInv.setInvPhotoData(changeInvPhotoData(inv.getInvPhotoData()));

            httpTransportInvList.add(httpTransportInv);
        }
        JSONArray resultArray = JSONArray.fromObject(httpTransportInvList, config);


        Map <String, Object> map = new HashMap <String, Object>();
        map.put("rows", resultArray);
        map.put("total", totalRecords);

        return map;
    }

    private String changeInvPhotoData ( String invPhotoData ) {

        if (StringUtils.isEmpty(invPhotoData))
            return "";

        String newStringList[] = invPhotoData.split(";");
        String newString = "";
        String tempString;
        for (int i = 0; i < newStringList.length; i++) {
            tempString = "<a href='" + newStringList[i] + "' target='_blank'>图片" + (i + 1) + "</a>";
            newString = newString + tempString;
        }
        return newString;
    }

    private void _setCriteria ( HttpTransportInvSearchForm invSearchForm, GwmsTransportInvExample.Criteria criteria ) {

        String selectTime = invSearchForm.getSelectTime();
        String queryOption = invSearchForm.getQueryOption();
        String queryText = invSearchForm.getQueryText();
        String deliverDate = invSearchForm.getDeliverDate();
        String timeStart = invSearchForm.getTimeStart();
        String timeEnd = invSearchForm.getTimeEnd();
//        String invStatus = invSearchForm.getInvStatus();

        if (StringUtils.isEmpty(selectTime))
            ;
        else {
            try {
                //按接收的时间段查询
                if (selectTime.equals("deliverDate")) {
                    if (!StringUtils.isEmpty(timeStart)) {
                        criteria.andDeliverDateGreaterThanOrEqualTo(FleetUtils.formatDate(timeStart));
                    }
                    if (!StringUtils.isEmpty(timeEnd)) {
                        criteria.andDeliverDateLessThanOrEqualTo(FleetUtils.formatDate(timeEnd));
                    }
                }
                //按派车时间查询
                if (selectTime.equals("createDate")) {

                    if (!StringUtils.isEmpty(timeStart)) {
                        criteria.andCreateDateGreaterThanOrEqualTo(FleetUtils.formatDate(timeStart));
                    }
                    if (!StringUtils.isEmpty(timeEnd)) {
                        criteria.andCreateDateLessThanOrEqualTo(FleetUtils.formatDate(timeEnd));
                    }
                }

                //按派车时间查询
                if (selectTime.equals("confirmDate")) {

                    if (!StringUtils.isEmpty(timeStart)) {
                        criteria.andConfirmDateGreaterThanOrEqualTo(FleetUtils.formatDate(timeStart));
                    }
                    if (!StringUtils.isEmpty(timeEnd)) {
                        criteria.andConfirmDateLessThanOrEqualTo(FleetUtils.formatDate(timeEnd));
                    }
                }

            } catch (ParseException e) {
                e.printStackTrace();
            }
        }


        if (!FleetUtils.isEmptyStr(deliverDate)) {
            try {
                criteria.andDeliverDateGreaterThanOrEqualTo(FleetUtils.formatDate(deliverDate));
                //由于数据库里面存了具体时间，日期+1
                criteria.andDeliverDateLessThan(DateHandler.strToDate(DateHandler.addDay(deliverDate, 1), "yyyy-MM-dd"));
            } catch (ParseException e1) {
                e1.printStackTrace();
            }
        }

        if (!StringUtils.isEmpty(queryOption) && !StringUtils.isEmpty(queryText)) {
            if (queryOption.equals("taskInvSid")) {//任务单ID
                criteria.andInvIdIn(transportInvItemSerivce.getInvIdsByTaskInvSid(queryText));
            }
            if (queryOption.equals("tmsInvSid")) {//发货单位名称
                criteria.andTmsInvSidLike("%" + queryText + "%");
            }
            if (queryOption.equals("driverName")) {
                criteria.andDriverNameLike("%" + queryText + "%");
            }
            if (queryOption.equals("mobileNo")) {
                criteria.andMobileNoLike("%" + queryText + "%");
            }

            if (queryOption.equals("vehicleMark")) {
                criteria.andVehicleMarkLike("%" + queryText + "%");
            }
        }

    }

    @Override
    public boolean insert ( GwmsTransportInv inv ) {

        inv.setDlvCorpSid("000000003");
        inv.setDivCorpName("一洲");
        inv.setVehicleType(StringUtils.isEmpty(inv.getVehicleType()) ? "13米" : inv.getVehicleType());

        return transportInvMapper.insertSelective(inv) == 1;
    }

    @Override
    public boolean update ( GwmsTransportInv inv ) {

        if (inv.getTmsInvSid() != null) {

            GwmsTransportInvExample example = new GwmsTransportInvExample();
            example.createCriteria().andTmsInvSidEqualTo(inv.getTmsInvSid());

            transportInvMapper.updateByExampleSelective(inv, example);
        } else
            transportInvMapper.updateByPrimaryKeySelective(inv);

        return true;
    }

    @Override
    public boolean updateInvStatus ( BigDecimal invId, String status ) {

        GwmsTransportInv inv = new GwmsTransportInv();

        inv.setInvId(invId);
        inv.setConfirmType(status);

        inv.setConfirmDate(new Date());

        return this.update(inv);
    }

    @Override
    public boolean uploadInvPhoto ( MultipartFile[] files, String invId, String path ) {

        StringBuffer filePaths = new StringBuffer();

        //循环获取file数组中得文件
        for (int i = 0; i < files.length; i++) {

            MultipartFile file = files[i];
            //保存文件
            String filePath = this._saveFile(file, path);
            if (!"".equals(filePath)) {
                filePaths.append(filePath + ";");

            } else
                return false;
        }

        //更新车辆到达图片
        return this._updateInvPhotos(invId, filePaths);
    }

    private String _saveFile ( MultipartFile file, String path ) {
        // 判断文件是否为空
        if (!file.isEmpty()) {
            try {
                File filepath = new File(path);

                if (!filepath.exists())
                    filepath.mkdirs();
                String fileName = this.getNewFileName(file.getOriginalFilename());
                // 文件保存路径
                String savePath = path + fileName;//file.getOriginalFilename();
                // 转存文件
                file.transferTo(new File(savePath));
//                return savePath;
                return "/fleet-uploads/gwms/" + fileName;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    //生成唯一标识
    private String getNewFileName ( String originalFileName ) {
        String s = UUID.randomUUID().toString();

        return s + originalFileName;

    }

    //更新 车辆到达图片
    private boolean _updateInvPhotos ( String invId, StringBuffer filePaths ) {

        GwmsTransportInv inv = new GwmsTransportInv();

        inv.setInvPhotoData(filePaths.toString());
        inv.setInvId(new BigDecimal(invId));

        return this.update(inv);

    }

    @Override
    public GwmsTransportInv getByPrimaryKey ( BigDecimal id ) {
        return transportInvMapper.selectByPrimaryKey(id);
    }

    @Override
    public boolean delete ( BigDecimal invId ) {
        return transportInvMapper.deleteByPrimaryKey(invId) == 1;
    }

    /**
     * 删除时先做取消处理
     * @param invIds
     * @return
     */
    @Override
    @Transactional
    public boolean delete ( List <BigDecimal> invIds ) {
        GwmsTransportInvExample example = new GwmsTransportInvExample();

        example.createCriteria().andInvIdIn(invIds);

        this.cancelInvByIds(invIds);

        return transportInvMapper.deleteByExample(example)>0?true:false;
    }


    /**
     * 单次配货
     *
     * @param httpTaskDetail
     * @return
     */
    @Override
    public boolean distributeTaskDetail ( HttpTransportTaskDetail httpTaskDetail, String tmsInvSid ) {

        GwmsTransportTaskDetail taskDetail = transportTaskDetailService.getByPrimaryKey(httpTaskDetail.getTaskDetailId());


        //已派车数量 = 原来已派车数量 + 本次派车数量
        Double invQuantity = taskDetail.getInvQuantity() + httpTaskDetail.getToInvQuantity();
        Double invQuantity2 = taskDetail.getInvQuantity2() + httpTaskDetail.getToInvQuantity2();


        GwmsTransportInvItem invItem = new GwmsTransportInvItem();

        BeanUtils.copyProperties(httpTaskDetail, invItem);

        taskDetail.setInvQuantity(invQuantity);
        taskDetail.setInvQuantity2(invQuantity2);

        //设置派车数量和派车辅助数量
        invItem.setQuantity(httpTaskDetail.getToInvQuantity());
        invItem.setQuantity2(httpTaskDetail.getToInvQuantity2());
        invItem.setInvId(httpTaskDetail.getInvId());
        invItem.setTmsInvSid(tmsInvSid);

        this.distributeInvItem(taskDetail, invItem);

        this.update_TONNAGE(httpTaskDetail.getInvId());

        return true;//,,httpTaskDetail.getToInvQuantity2()
    }


    /**
     * 根据任务明细Id，进行批量配货
     *
     * @param taskDetailIds
     * @return todo 派车明细单中需要添加收发货信息
     */

    @Override
    public boolean distributeInvItems ( List <BigDecimal> taskDetailIds, BigDecimal invId, String tmsInvSid ) {

        List <GwmsTransportTaskDetail> taskDetails = transportTaskDetailService.getTaskDetails(taskDetailIds);

        for (GwmsTransportTaskDetail taskDetail : taskDetails) {

            //已派车数量 = 原来已派车数量 + 本次派车数量
            Double toInvQuantity = taskDetail.getQuantity() - taskDetail.getInvQuantity();
            Double toInvQuantity2 = taskDetail.getQuantity2() - taskDetail.getInvQuantity2();

            taskDetail.setInvQuantity(taskDetail.getQuantity());
            taskDetail.setInvQuantity2(taskDetail.getQuantity2());

            GwmsTransportInvItem invItem = new GwmsTransportInvItem();

            BeanUtils.copyProperties(taskDetail, invItem);

            //设置派车数量和派车辅助数量
            invItem.setTmsInvSid(tmsInvSid);

            invItem.setQuantity(toInvQuantity);
            invItem.setQuantity2(toInvQuantity2);
            invItem.setInvId(invId);
            invItem.setTmsInvSid(tmsInvSid);

            if (!this.distributeInvItem(taskDetail, invItem))
                return false;
        }

        //修改中烟派车单 TONNAGE 吨位数字段，进行派车明细数据汇总
        this.update_TONNAGE(invId);


        return true;
    }

    /**
     * 根据配货明细，修改派车单中单吨位数，件数
     * 放到‘数量备注’
     * 1.宁波->南宁 物料名称 19件 3800公斤
     * 2.宁波->南宁 物料名称 30件 6000公斤
     *
     * @param invId
     * @return
     */
    private boolean update_TONNAGE ( BigDecimal invId ) {
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;


        StringBuffer tonnageRemark = new StringBuffer();

        Double tonnageTotal = 0.0;
        Double pieceTotal = 0.0;
        Double tonnage = 0.0;
        Double piece = 0.0;

        try {

            connection = dataSource.getConnection();
            statement = connection.createStatement();

            String sql = "SELECT FROM_CORP_NAME,TO_CORP_NAME,MATERIAL_NAME,sum(QUANTITY) piece,sum(QUANTITY2)  tonnage "
                    + " FROM GWMS_TRANSPORT_INV_ITEM "
                    + " WHERE INV_ID =" + invId
                    + " GROUP BY FROM_CORP_NAME,TO_CORP_NAME,MATERIAL_NAME";


            resultSet = statement.executeQuery(sql);
            int i = 1;

            while (resultSet.next()) {

                tonnage = resultSet.getDouble("tonnage");
                piece = resultSet.getDouble("piece");

                tonnageRemark.append(i + ". " + resultSet.getString("FROM_CORP_NAME") + " -> " + resultSet.getString("TO_CORP_NAME")
                        + " " + resultSet.getString("MATERIAL_NAME") + "  " + piece + "件 " + tonnage + "吨 </br>");

                tonnageTotal += tonnage;
                pieceTotal += piece;

                i++;
            }

            GwmsTransportInv inv = new GwmsTransportInv();
            inv.setTonnage(tonnageTotal / 1000);//公斤转吨
            inv.setTonnageRemark(tonnageRemark.toString());
            inv.setInvId(invId);
            transportInvMapper.updateByPrimaryKeySelective(inv);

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

        return true;
    }

    /**
     * 配货
     * 1、插入配货明细到派车明细表(GWMS_TRANSPORT_INV_ITEM)
     * 2、修改任务明细表中已派车物资数量(GWMS_TRANSPORT_TASK_DETAIL)
     * 3、修改任务单，任务单明细单的状态字段 INV_STATUS，部分派车，完成派车
     * 4、修改中烟派车单GWMS_TRANSPORT_INV 中 TONNAGE 吨位数字段
     * 规则：任务单明细，剩余数量为 0 完成派车，否则为部分派车
     * 任务单：完成派车，指所有任务单明细完成派车，否则为部分派车
     */

    @Transactional
    public boolean distributeInvItem ( GwmsTransportTaskDetail taskDetail, GwmsTransportInvItem invItem ) {

        if (taskDetail.getInvQuantity() > taskDetail.getQuantity() || taskDetail.getInvQuantity2() > taskDetail.getQuantity2())
            return false;


        //插入派车明细
        transportInvItemSerivce.insert(invItem, taskDetail.getTaskId());

        //修改原来的任务单明细
        transportTaskDetailService.distributeTaskDetail(taskDetail);

        //修改原任务单的派车状态字段
        transportTaskService.distributeTask(taskDetail.getTaskInvSid());

        return true;
    }

    /**
     * 派车单确认
     * 1、修改派车单 GWMS_TRANSPORT_INV 的ConfirmType
     * 2、插入派车单确认日志记录 GWMS_TRANSPORT_INV_LOG
     * 3、插入散货总单记录
     *
     * @param invLogs
     * @return
     */
    @Transactional
    @Override
    public boolean confirmInv ( GwmsTransportMsg transportMsg, List <GwmsTransportInvLog> invLogs ) {

        transportMsg.setReceiverSys("FROM-GWMS");
        transportMsg.setReceiverTime(new Date());
        transportMsgService.insert(transportMsg);
        this.confirmInv(invLogs);
        return true;
    }

    /**
     * 派车单确认
     * 1、修改派车单 GWMS_TRANSPORT_INV 的ConfirmType
     * 2、插入派车单确认日志记录 GWMS_TRANSPORT_INV_LOG
     * 3、插入散货总单记录
     *
     * @param invLogs
     * @return
     */
    @Transactional
    @Override
    public boolean confirmInv ( List <GwmsTransportInvLog> invLogs ) {

        //1、修改派车单，2，插入派车单确认日志记录
        List tmsInvSids = this.updateInvByInvLog(invLogs, false);

        GwmsTransportInvExample example = new GwmsTransportInvExample();

        example.createCriteria().andTmsInvSidIn(tmsInvSids);

        List <GwmsTransportInv> invs = transportInvMapper.selectByExample(example);


        return this.invToBulkVehicle(invs);
//        return  true;
    }


    //根据中烟派车单，查找对应的派车单明细，根据任务单Id（TaskInvSid）不同，依次生成（插入）散货总单
    private boolean invToBulkVehicle ( List <GwmsTransportInv> invs ) {

        for (GwmsTransportInv inv : invs) {
            List <GwmsTransportInvItem> invItemList = transportInvItemSerivce.getInvItems(inv.getInvId());

            //一个派车单有多条明细派车单，也可能对应多个任务单，根据明细中存在单任务单生成散货单
            for (GwmsTransportInvItem invItem : invItemList) {


                BulkVehicle bulkVehicle = bulkVehicleService.getByBillNo(inv.getTmsInvSid());

                if (bulkVehicle == null)
                    //插入并返回bulkVehicle对象
                    bulkVehicle = bulkVehicleService.insertNull("FROM-GWMS", "bulkVehicleCarry");

                bulkVehicle.setSelfCode(inv.getVehicleMark());//设置中烟派车单中单车牌号
                bulkVehicle.setDriverName(inv.getDriverName());

                if (isNumeric(inv.getMobileNo()))
                    bulkVehicle.setDriverTel(Long.parseLong(inv.getMobileNo()));

                //备注字段保存中烟任务单ID
                bulkVehicle.setRemark("中烟任务单号：" + invItem.getTaskInvSid());
                bulkVehicle.setBillNo(inv.getTmsInvSid());
                bulkVehicle.setEntryAddr(invItem.getFromCorpName() + "->" + invItem.getToCorpName());//设置中烟任务单中单起止地
                bulkVehicle.setStartTime(DateHandler.dateToStr(inv.getDeliverDate(),"yyyy-MM-dd"));
//                bulkVehicle.setStartAddr(invItem.getFromCorpName());
//                bulkVehicle.setEndAddr(invItem.getToCorpName());
                bulkVehicle.setWaybillStatus(inv.getTonnageRemark());
                bulkVehicle.setAmount(inv.getTonnage().toString());
                bulkVehicle.setClientName("3162");//中烟（烟草）
                bulkVehicleService.update(bulkVehicle, "FROM-GWMS");
            }
        }

        return true;
    }

    private boolean isNumeric ( String str ) {
        if (str == null) return false;
        Pattern pattern = Pattern.compile("[0-9]*");
        return pattern.matcher(str).matches();
    }

    /**
     * 派车单取消
     * 1、修改派车单 GWMS_TRANSPORT_INV 的ConfirmType 类型为 9;插入派车单取消日志记录 GWMS_TRANSPORT_INV_LOG
     * 2、根据派车单ID，找到派车单明细表中单（TRANSPORT_INV_ITEM）Quantity Quantity2字段单数量修改
     * 任务单明细表（GWMS_TRANSPORT_TASK_DETAIL）中的Quantity Quantity2,INV_Quantity,INV_Quantity2字段字段
     * 3、修改任务单，任务单明细表单派车状态字段 INV_STATUS
     * 4、删除派车单明细
     *
     * @param invLogs
     * @return
     */
    @Transactional
    public boolean cancelInv ( List <GwmsTransportInvLog> invLogs ) {

        //1、修改派车单，2，插入派车单确认日志记录
        List tmsInvSids = this.updateInvByInvLog(invLogs, true);


        return false;
    }

    /**
     * 删除（取消中烟派车单）
     *
     * @param invIds
     * @return
     */
    @Override
    @Transactional
    public boolean cancelInvByIds ( List <BigDecimal> invIds ) {

        List <String> tmsInvSids = new ArrayList <>();
        GwmsTransportInvExample example = new GwmsTransportInvExample();

        example.createCriteria().andInvIdIn(invIds);

        List <GwmsTransportInv> invs = transportInvMapper.selectByExample(example);

        for (GwmsTransportInv inv : invs) {

            //不允许取消
            if ("0".equals(inv.getConfirmType()) || "2".equals(inv.getConfirmType()))
                ;
            else
                tmsInvSids.add(inv.getTmsInvSid());

        }

        transportInvItemSerivce.cancelInvItemsByTmsInvSids(tmsInvSids);

        GwmsTransportInv inv = new GwmsTransportInv();

        inv.setConfirmType("9");//
        inv.setConfirmDate(new Date());

        return transportInvMapper.updateByExampleSelective(inv, example) > 0;
    }


    /**
     * 发送派车单信息
     *
     * @param invIds
     * @return
     */
    @Override
    @Transactional
    public boolean sendInvToGWMS ( List <BigDecimal> invIds ) {


        List <GwmsTransportInvEx> transportInvList = new ArrayList <GwmsTransportInvEx>();
        List <GwmsTransportInvItem> transportInvItemList = new ArrayList <GwmsTransportInvItem>();

        GwmsTransportInvExample example = new GwmsTransportInvExample();

        example.createCriteria().andInvIdIn(invIds);

                List <GwmsTransportInv> invs = transportInvMapper.selectByExample(example);

        List <GwmsTransportInvItem> invItems = transportInvItemSerivce.getInvItemByInvIds(invIds);

        for (GwmsTransportInv inv : invs) {

            GwmsTransportInvEx transportInvEx = new GwmsTransportInvEx();

            BeanUtils.copyProperties(inv, transportInvEx);
            List <GwmsTransportInvItem> dlvitems = new ArrayList <>();
            for (GwmsTransportInvItem invItem : invItems) {

                if (invItem.getInvId().compareTo(inv.getInvId()) == 0) {
                    dlvitems.add(invItem);
                }
            }
            transportInvEx.setDlvitems(dlvitems);

            transportInvList.add(transportInvEx);

//            //不允许发送
//            if ("0".equals(inv.getConfirmType()) || "1".equals(inv.getConfirmType()) || "2".equals(inv.getConfirmType()))
//                ;
//            else
//                tmsInvSids.add(inv.getTmsInvSid());

           this.insertInvLog(inv);
        }

       GwmsTransportMsg msg =  transportMsgService.getHeaderMSG("oa_YZMS_SendTransportInv");
       msg.setGwmsMsgId(transportMsgService.insertMSG(msg));
       msg.setMessage("推送派车单信息："+invIds.toString());
       msg.setIsSuccess("1");
        OaYTMSSendTransportInv_HTTPSPort_Client.SendTransportInv(transportInvList,msg);
//        transportInvItemSerivce.cancelInvItemsByTmsInvSids(tmsInvSids);
//
        GwmsTransportInv inv = new GwmsTransportInv();

        inv.setConfirmType("8");//已发送
        inv.setConfirmDate(new Date());


        return transportInvMapper.updateByExampleSelective(inv, example) > 0;
    }

    private boolean insertInvLog(GwmsTransportInv inv){

        GwmsTransportInvLog invLog = new GwmsTransportInvLog();

        invLog.setTmsInvSid(inv.getTmsInvSid());
        invLog.setDlvCorpSid(inv.getDlvCorpSid());
        invLog.setDivCorpName(inv.getDivCorpName());
        invLog.setConfirmType(inv.getConfirmType());
        invLog.setConfirmDate(inv.getConfirmDate() == null?"":DateHandler.dateToStr(inv.getConfirmDate(),"yyyy-MM-dd hh:mm:ss"));
        invLog.setRemark1(inv.getRemark1());
        invLog.setRemark2(inv.getRemark2());
        invLog.setRemark3(inv.getRemark3());

        transportInvLogMapper.insert(invLog);

        return  true;
    }


    /**
     * 取消派车单信息
     *
     * @param invIds
     * @return
     */
    @Override
    @Transactional
    public boolean cancelInvToGWMS ( List <BigDecimal> invIds ) {

        if (invIds == null || invIds.size() == 0)
            return true;


        GwmsTransportInvExample example = new GwmsTransportInvExample();

        example.createCriteria().andInvIdIn(invIds);

        List <GwmsTransportInv> invs = transportInvMapper.selectByExample(example);


        StringBuffer tmsInvSids = new StringBuffer();
        for (GwmsTransportInv inv : invs) {

            tmsInvSids.append(inv.getTmsInvSid() + ",");
        }


        GwmsTransportMsg msg =  transportMsgService.getHeaderMSG("os_YZMS_CancelTransportInv");
        msg.setGwmsMsgId(transportMsgService.insertMSG(msg));
        msg.setMessage("取消派车单信息："+invIds.toString());
        msg.setIsSuccess("1");
        this.handleCancelInvToGWMSReturn(tmsInvSids.toString(), OsYTMSCancelTransportInv_HTTPSPort_Client.CancelTransportInv(invs,msg));

        return true;
    }

    /**
     * 根据从GWMS返回到派车单取消结果到消息，修改业务表
     * 1、插入返回消息的header和是否成功信息 到GWMS_TRANSPORT_MSG表中
     * 2、根据返回消息中单各任务单的取消结果，修改对应的派车单信息
     * 3、将返回消息中单各任务单的取消结果 插入到GWMS_TRANSPORT_LOG表中
     *
     * @param resultEntity
     * @return
     */
    private boolean handleCancelInvToGWMSReturn ( String tmsInvSids, DlvInvCancelResultEntity resultEntity ) {


        GwmsTransportMsg msg = new GwmsTransportMsg();


        if (resultEntity == null) {

            msg.setIsSuccess("9");
            msg.setMessage(tmsInvSids + "等的派车单号到取消派车单返回的信息为空！");
            msg.setReceiverTime(new Date());

        } else {
//            || resultEntity.getHeader() == null || resultEntity.getHeader().getValue() == null
            Header header = resultEntity.getHeader().getValue();

            msg.setGwmsMsgId(header.getMsgId().getValue());
            msg.setReceiverTime(new Date());
            msg.setReceiverSys("FROM-GWMS");
            msg.setBbType(header.getBbType().getValue());
            msg.setSenderSys(header.getSenderSys().getValue());
            msg.setSendTime(header.getSendTime().getValue());
            msg.setIsSuccess(resultEntity.getResult().getValue().getIssuccess().getValue());
            msg.setMessage(resultEntity.getResult().getValue().getMessage().getValue());

        }

        transportMsgService.insert(msg);


        //根据返回结果处理派车单信息
        IShMatdlvinvcancelWsDataEntity wsEntity = resultEntity.getDataList().getValue();

        if (wsEntity == null)
            return true;

        List <IShMatdlvinvcancel> cancelInvList = wsEntity.getData();

        for (IShMatdlvinvcancel cancelInv : cancelInvList) {


            GwmsTransportInv inv = new GwmsTransportInv();
            inv.setTmsInvSid(cancelInv.getTmsinvsid().getValue());

            inv.setConfirmType("1" + cancelInv.getIssuccess().getValue());//在confirmType前加 "1"表示该状态值有取消时服务端返回
            inv.setRemark3(cancelInv.getMessage().getValue());

            inv.setConfirmDate(new Date());
            this.update(inv);

            GwmsTransportInvLog invLog = new GwmsTransportInvLog();

            invLog.setDlvCorpSid(cancelInv.getDlvcorpsid().getValue());
            //invLog.setDivCorpName(cancelInv.getDlvcorpname().getValue());
            invLog.setTmsInvSid(cancelInv.getTmsinvsid().getValue());
            invLog.setConfirmType(cancelInv.getIssuccess().getValue());
            invLog.setConfirmDate(DateHandler.dateToStr(new Date(), "yyyy-MM-dd"));
//            invLog.setRemark1(cancelInv.getRemark1().getValue());
//            invLog.setRemark2(cancelInv.getRemark2().getValue());
//            invLog.setRemark3(cancelInv.getRemark3().getValue());

            transportInvLogMapper.insert(invLog);
        }

        return true;
    }


    /**
     * 发送车辆到达信息
     *
     * @param invIds
     * @return
     */
    @Override
    @Transactional
    public boolean sendVehicleArriveInfoTOGWMS ( List <BigDecimal> invIds ) {

        GwmsTransportInvExample example = new GwmsTransportInvExample();

        example.createCriteria().andInvIdIn(invIds);

        List <GwmsTransportInv> invs = transportInvMapper.selectByExample(example);

        for (GwmsTransportInv inv : invs) {

            inv.setConfirmType("6");
            inv.setConfirmDate(new Date());
            // 历史轨迹调用：参数是‘车号’‘发车日期’‘预计到达日期’
            // http://nbtt1.gps-share.com:9000/yizhou/history?carNumber=浙B0Y832&startTime=2019-06-11&endTime=2019-06-12
            if (inv.getDeliverDate() == null)
                inv.setDeliverDate(new Date());

            if (inv.getCalArriveDate() == null)
                inv.setCalArriveDate(DateHandler.addDay(new Date(), 3));

            inv.setRemark1("http://nbtt1.gps-share.com:9000/yizhou/history?carNumber=" + inv.getVehicleMark() + "&startTime=" +
                    DateHandler.dateToStr(inv.getDeliverDate(), "yyyy-MM-dd") + "&endTime=" + DateHandler.dateToStr(inv.getCalArriveDate(), "yyyy-MM-dd"));

            //修改确认状态为 车辆达到信息已发送
            transportInvMapper.updateByPrimaryKeySelective(inv);

            this.insertInvLog(inv);

        }


        GwmsTransportMsg msg =  transportMsgService.getHeaderMSG("oa_YZMS_SendVehicleArriveInfo");
        msg.setGwmsMsgId(transportMsgService.insertMSG(msg));
        msg.setMessage("推送车辆到达信息："+invIds.toString());
        msg.setIsSuccess("1");
        OaYTMSSendVehicleArriveInfo_HTTPSPort_Client.SendVehicleArriveInfo(invs,msg);

        return true;
    }



    @Override
    public String vechicleMarkbyTmsInvId ( String TmsInvId ) {

        GwmsTransportInvExample example = new GwmsTransportInvExample();

        example.or().andTmsInvSidEqualTo(TmsInvId);

        List <GwmsTransportInv> list = transportInvMapper.selectByExample(example);

        if (list == null || list.size() == 0) {
            return "false";
        }


        return list.get(0).getVehicleMark();
    }

    /**
     * 根据GWMS确认或取消修改中烟派车单 ConfirmType,ConfirmDate等字段
     *
     * @param invLogs
     * @param isCancel
     * @return
     */
    private List <String> updateInvByInvLog ( List <GwmsTransportInvLog> invLogs, boolean isCancel ) {

        GwmsTransportInvExample example = new GwmsTransportInvExample();

        //TMS派车单ID
        List <String> tmsInvSids = new ArrayList <String>();

        for (GwmsTransportInvLog invLog : invLogs) {

            tmsInvSids.add(invLog.getTmsInvSid());

            GwmsTransportInv inv = new GwmsTransportInv();

            example.clear();

            example.createCriteria().andTmsInvSidEqualTo(StringUtils.trim(invLog.getTmsInvSid()));

            //   BeanUtils.copyProperties(invLogs, inv);

            if (isCancel)
                inv.setConfirmType("9");//取消派车单
            try {
                inv.setTmsInvSid(invLog.getTmsInvSid());
                inv.setDlvCorpSid(invLog.getDlvCorpSid());
                inv.setDivCorpName(invLog.getDivCorpName());
                inv.setConfirmType(invLog.getConfirmType());
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                if (invLog.getConfirmDate() != null) {
                    Date date = sdf.parse(invLog.getConfirmDate());
                    inv.setConfirmDate(date);
                } else {
                    inv.setConfirmDate(new Date());
                    invLog.setConfirmDate(DateHandler.dateToStr(new Date(), "yyyy-MM-dd hh:mm:ss"));
                }


                inv.setRemark1(invLog.getRemark1());
                inv.setRemark2(invLog.getRemark2());
                inv.setRemark3(invLog.getRemark3());

            } catch (Exception e) {
                e.printStackTrace();
            }

            //修改派车单
            if (transportInvMapper.updateByExampleSelective(inv, example) != 1 || transportInvLogMapper.insert(invLog) != 1)
                return null;
        }

        return tmsInvSids;
    }

    @Override
    public GwmsTransportInv insertNullInv ( String employeeName ) {

        GwmsTransportInv inv = new GwmsTransportInv();

//        inv.setDelStatus((short) 0);
//        inv.setBusinessType("van");

        inv.setConfirmType("-1");//未确认派车单
        inv.setTmsInvSid(this.generateTmsInvSid());
        inv.setCreateDate(new Date());
        inv.setDlvCorpSid("000000003");
        inv.setDivCorpName("一洲");
        inv.setVehicleType(StringUtils.isEmpty(inv.getVehicleType()) ? "13米" : inv.getVehicleType());

        if (transportInvMapper.insertSelective(inv) != 1)
            return null;


//        doTrackingLog(inv, employeeName, "录单", TrackingLogCode.TAG[0], null);
        return inv;
    }

    /**
     * 通过tmsInvSid查询日志
     * @param tmsInvSid
     * @return List<GwmsTransportInvLog>
     */
    @Override
    public List<GwmsTransportInvLog> listByTmsInvSid(String tmsInvSid) {
        GwmsTransportInvLogExample example = new GwmsTransportInvLogExample();

        example.or().andTmsInvSidEqualTo(tmsInvSid);

        List<GwmsTransportInvLog> list = transportInvLogMapper.selectByExample(example);



        return list;
    }

    private synchronized String generateTmsInvSid () {

        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        String prefixTmsInvSid = "YZ" + DateHandler.dateToStr(new Date(), "yyyyMMdd");

        String lastestTmsInvSid = "";

        try {

            connection = dataSource.getConnection();
            statement = connection.createStatement();

            String sql = "select MAX（TMS_INV_SID） as MAX_TMS_INV_SID " +
                    " from GWMS_TRANSPORT_INV " +
                    " where SUBSTR（TMS_INV_SID,1,10)='" + prefixTmsInvSid + "'";

            resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {

                lastestTmsInvSid = resultSet.getString("MAX_TMS_INV_SID");


            }

            if (StringUtils.isEmpty(lastestTmsInvSid))
                return prefixTmsInvSid + "00001";

            else {

                return "YZ" + new BigInteger(lastestTmsInvSid.replace("YZ", "")).add(BigInteger.valueOf(1)).toString();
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
        return prefixTmsInvSid + 00000;
    }


    /**
     * 确认派车单的状态值：0-确认派车单（不可修改）   1-确认派车单可取消 2-确认派车单不可取消
     * <p>
     * 8-派车单已发送，9-中烟任务单取消
     * 取消派车单返回的状态值：0-失败  1-成功  2-待审核（后续通过确认派车单接口发送确认结果），
     * 对应confirmType值为 10，11，12
     * <p>
     * <p>
     * confirmType = -1, 11，9 可修改
     * confirmType =-1, 11，9  可删除
     * confirmType =-1, 11，8 可推送派车单信息
     * confirmType = 1， 8 可取消派车单
     * confirmType = 0,1，2，6,可推送车辆到达信息
     *
     * @param confirmTypeId
     * @return
     */

    public String getInvConfirmType ( String confirmTypeId ) {

        String type = "";
        try {
            if (confirmTypeId == null)
                return new String("未确认".getBytes(), "UTF-8");

            switch (confirmTypeId) {
                case "-1":
                    type = "未确认";
                    break;
                case "0":
                    type = "已确认";
                    break;
                case "1":
                    type = "已确认可取消";
                    break;
                case "2":
                    type = "已确认不可取消";
                    break;
                case "6":
                    type = "车辆达到信息已发送";
                    break;
                case "8":
                    type = "派车单已发送";
                    break;
                case "10":
                    type = "车队取消失败";
                    break;
                case "11":
                    type = "车队取消成功";
                    break;
                case "12":
                    type = "车队取消返回-待审核";
                    break;
                case "9":
                    type = "中烟取消";
                    break;
                default:
                    type = "未确认";
            }


            // return new String(type.getBytes(), "UTF-8");
            return type;
        } catch (Exception e) {

            e.printStackTrace();
            return "异常";
        }
    }


}
