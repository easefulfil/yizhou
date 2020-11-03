package com.ezhen.fleet.gwms.service.impl;

import com.ezhen.fleet.gwms.service.TransportInvItemService;
import com.ezhen.fleet.gwms.service.TransportInvService;
import com.ezhen.fleet.gwms.service.TransportTaskDetailService;
import com.ezhen.fleet.gwms.service.TransportTaskService;
import com.ezhen.fleet.gwms.utils.HttpTransportInvItem;
import com.ezhen.fleet.gwms.utils.HttpTransportInvItemSearchForm;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.dataaccess.dao.GwmsTransportInvItemMapper;
import com.mz3co.fleet.dataaccess.dao.TrackingLogMapper;
import com.mz3co.fleet.dataaccess.model.GwmsTransportInvItem;
import com.mz3co.fleet.dataaccess.model.GwmsTransportInvItemExample;
import com.mz3co.fleet.dataaccess.model.GwmsTransportTask;
import com.mz3co.fleet.page.Page;
import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;


@Service
public class TransportInvItemSerivceImpl implements TransportInvItemService {

    @Autowired
    private GwmsTransportInvItemMapper invItemMapper;

    @Autowired
    private TrackingLogMapper trackingLogMapper;

    @Autowired
    private DataSource dataSource;

    @Autowired
    private TransportTaskDetailService taskDetailService;

    @Autowired
    private TransportTaskService taskService;

    @Autowired
    private TransportInvService taskInvService;

    @Override
    public Map <String, Object> listByTaskInvSid ( String taskInvSid ) {

        GwmsTransportInvItemExample example = new GwmsTransportInvItemExample();

        example.createCriteria().andTaskInvSidEqualTo(taskInvSid);

        example.setOrderByClause(" TASK_INV_SID DESC" );

        JsonConfig config = new JsonConfig();
        config.setIgnoreDefaultExcludes(false);
        config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));

        List <GwmsTransportInvItem> invItemList = invItemMapper.selectByExample(example);
        List <HttpTransportInvItem> httpTransportInvItemList = new ArrayList <HttpTransportInvItem>();

        for (GwmsTransportInvItem invItem : invItemList) {
            HttpTransportInvItem httpTransportInvItem = new HttpTransportInvItem();
            BeanUtils.copyProperties(invItem, httpTransportInvItem);

            if(!StringUtils.isEmpty(invItem.getTmsInvSid()))
                httpTransportInvItem.setVehicleMark(taskInvService.getvehicleMark(invItem.getTmsInvSid()));

            httpTransportInvItemList.add(httpTransportInvItem);
        }
        JSONArray resultArray = JSONArray.fromObject(httpTransportInvItemList, config);


        Map <String, Object> map = new HashMap <String, Object>();
        map.put("rows", resultArray);


        return map;
    }

    @Override
    public Map <String, Object> getInvItemByPage ( HttpTransportInvItemSearchForm invItemSearchForm, Integer pageSize, Integer pageNow ) {

        GwmsTransportInvItemExample example = new GwmsTransportInvItemExample();
        GwmsTransportInvItemExample.Criteria criteria = example.createCriteria();

        this._setCriteria(invItemSearchForm, criteria);

        int totalRecords = invItemMapper.countByExample(example);

        Page page = new Page();
        page.setBegin((pageNow - 1) * pageSize);
        page.setEnd(pageNow * pageSize);
        example.setPage(page);

        JsonConfig config = new JsonConfig();
        config.setIgnoreDefaultExcludes(false);
        config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));

        List <GwmsTransportInvItem> invList = invItemMapper.selectByExample(example);
        List <HttpTransportInvItem> httpTransportInvItemList = new ArrayList <HttpTransportInvItem>();

        for (GwmsTransportInvItem invItem : invList) {
            HttpTransportInvItem httpTransportInvItem = new HttpTransportInvItem();
            BeanUtils.copyProperties(invItem, httpTransportInvItem);


            httpTransportInvItemList.add(httpTransportInvItem);
        }
        JSONArray resultArray = JSONArray.fromObject(httpTransportInvItemList, config);


        Map <String, Object> map = new HashMap <String, Object>();
        map.put("rows", resultArray);
        map.put("total", totalRecords);

        return map;
    }

    private void _setCriteria ( HttpTransportInvItemSearchForm invItemSearchForm, GwmsTransportInvItemExample.Criteria criterias ) {


    }

    @Override
    public Map <String, Object> listByInvId ( BigDecimal invId ) {
        GwmsTransportInvItemExample example = new GwmsTransportInvItemExample();

        example.createCriteria().andInvIdEqualTo(invId);

        JsonConfig config = new JsonConfig();
        config.setIgnoreDefaultExcludes(false);
        config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));

        List <GwmsTransportInvItem> invList = invItemMapper.selectByExample(example);
        List <HttpTransportInvItem> httpTransportInvItemList = new ArrayList <HttpTransportInvItem>();

        for (GwmsTransportInvItem invItem : invList) {
            HttpTransportInvItem httpTransportInvItem = new HttpTransportInvItem();
            BeanUtils.copyProperties(invItem, httpTransportInvItem);


            httpTransportInvItemList.add(httpTransportInvItem);
        }
        JSONArray resultArray = JSONArray.fromObject(httpTransportInvItemList, config);


        Map <String, Object> map = new HashMap <String, Object>();
        map.put("rows", resultArray);


        return map;
    }

    @Override
    public boolean update ( GwmsTransportInvItem invItem ) {
        return false;//invItemMapper.up(invItem) == 1 ? true : false;
    }

    @Override
    public boolean insertInvItems ( List <GwmsTransportInvItem> invItems ) {

        for (GwmsTransportInvItem invItem : invItems) {

            if (invItemMapper.insertSelective(invItem) !=1)
                return false;

        }
        return true;
    }

    @Override
    public boolean insert ( GwmsTransportInvItem invItem ,BigDecimal taskId) {

        GwmsTransportTask task = taskService.getByPrimaryKey(taskId);

        invItem.setToCorpSid(task.getToCorpSid());
        invItem.setToCorpName(task.getToCorpName());
        invItem.setFromCorpSid(task.getFromCorpSid());
        invItem.setFromCorpName(task.getFromCorpName());

        return invItemMapper.insertSelective(invItem) == 1;
    }

    @Override
    public boolean updateInvStatus ( BigDecimal invId, String status ) {

        GwmsTransportInvItem invItem = new GwmsTransportInvItem();

        invItem.setInvId(invId);
        invItem.setConfirmType(status);


        return invItemMapper.updateByPrimaryKeySelective(invItem) == 1 ? true : false;
    }

    @Override
    public GwmsTransportInvItem getByPrimaryKey ( BigDecimal id ) {

        return null;//invItemMapper.selectByPrimaryKey(id);
    }

    @Override
    public List <BigDecimal> getInvIdsByTaskInvSid ( String taskInvSids ) {

        List <BigDecimal> invIds = new ArrayList <>();

        GwmsTransportInvItemExample example = new GwmsTransportInvItemExample();

        example.createCriteria().andTaskInvSidEqualTo(taskInvSids);

        List <GwmsTransportInvItem> invItemList = invItemMapper.selectByExample(example);

        Set<BigDecimal> invIdSet = new HashSet<BigDecimal>();

        for (GwmsTransportInvItem invItem : invItemList) {

            invIdSet.add(invItem.getInvId());

        }
        return new ArrayList<BigDecimal>(invIdSet);

    }

    @Override
    public List <GwmsTransportInvItem> getInvItemByInvIds ( List <BigDecimal> invIds ) {


        GwmsTransportInvItemExample example = new GwmsTransportInvItemExample();

        example.createCriteria().andInvIdIn(invIds);


        return invItemMapper.selectByExample(example);
    }

    @Override
    public List <GwmsTransportInvItem> getInvItems (BigDecimal invId ) {
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        List <GwmsTransportInvItem> invItemList = new ArrayList <GwmsTransportInvItem>();

        try {

            connection = dataSource.getConnection();
            statement = connection.createStatement();

            String sql = "select  TASK_INV_SID,FROM_CORP_NAME,TO_CORP_NAME " +
                    " from GWMS_TRANSPORT_INV_ITEM " +
                    " where INV_ID =" + invId +
                    " GROUP BY  TASK_INV_SID,FROM_CORP_NAME,TO_CORP_NAME ";

            resultSet = statement.executeQuery(sql);

            int total = 0;
            while (resultSet.next()) {
                GwmsTransportInvItem invItem = new GwmsTransportInvItem();

                invItem.setTaskInvSid(resultSet.getString("TASK_INV_SID"));
                invItem.setFromCorpName(resultSet.getString("FROM_CORP_NAME"));
                invItem.setToCorpName(resultSet.getString("TO_CORP_NAME"));

                invItemList.add(invItem);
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

        return invItemList;
    }


    /**
     * 取消配货 扩展函数，添加了修改派车单吨位
     * @param invItemIds
     * @return
     */
    @Override
    public boolean cancelInvItemsByIds_EX ( List <BigDecimal> invItemIds ) {

        Set<BigDecimal> invIds  = this.cancelInvItemsByIds(invItemIds);

        //修改派车单吨位
        for (BigDecimal invId: invIds){

            taskInvService.updateTonnage(invId);
        }

        return true;
    }
    /**
     * 取消配货
     * 1、删除 配货明细中的记录
     * 2、修改 中烟任务明细表的 配货数量，状态
     * 3、修改 中烟任务表的配货状态
     *
     * @param invItemIds
     * @return
     */
    @Override
    @Transactional
    public  Set<BigDecimal>  cancelInvItemsByIds ( List <BigDecimal> invItemIds) {


        GwmsTransportInvItemExample example = new GwmsTransportInvItemExample();

        example.createCriteria().andInvItemIdIn(invItemIds);

        List <GwmsTransportInvItem> invItems = invItemMapper.selectByExample(example);

        Set<BigDecimal> invIds = this.cancelInvItems(invItems);

        invItemMapper.deleteByExample(example);

        return invIds;

    }


    private  Set <BigDecimal>  cancelInvItems ( List <GwmsTransportInvItem> invItems ) {

        Set <String> taskInvSids = new HashSet <String>();
        Set <BigDecimal> invIds = new HashSet <BigDecimal>();

        //修改中烟任务明细
        for (GwmsTransportInvItem invItem : invItems) {

            taskDetailService.cancelTaskDetail(invItem);
            taskInvSids.add(invItem.getTaskInvSid());
            invIds.add(invItem.getInvId());
        }

        //修改中烟任务
        for (String taskInvSid : taskInvSids) {

            taskService.distributeTask(taskInvSid);


        }

        return invIds;
    }

    /**
     * 取消 中烟派车单
     * 1、根据中烟派车单明细，恢复中烟任务单中已派任务单货运数量（Quantity,Quantity2）
     * 2、删除中烟派车单明细
     * 3、修改中烟任务单 INV_STATUS
     *
     * @param tmsInvSids
     * @return
     */
    @Override
    public boolean cancelInvItemsByTmsInvSids ( List tmsInvSids ) {

        GwmsTransportInvItemExample example = new GwmsTransportInvItemExample();

        example.createCriteria().andTmsInvSidIn(tmsInvSids); //todo 表里面添加一个派车单Id


        List <GwmsTransportInvItem> invItems = invItemMapper.selectByExample(example);

        this.cancelInvItems(invItems);

        //删除配货明细
        invItemMapper.deleteByExample(example);

        return true;

    }


}
