package com.ezhen.fleet.gwms.service.impl;

import com.ezhen.fleet.gwms.service.TransportTaskDetailService;
import com.ezhen.fleet.gwms.service.TransportTaskService;
import com.ezhen.fleet.gwms.utils.HttpTransportTaskDetail;
import com.ezhen.fleet.gwms.utils.HttpTransportTaskDetailSearchForm;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.dataaccess.dao.GwmsTransportTaskDetailMapper;
import com.mz3co.fleet.dataaccess.dao.TrackingLogMapper;
import com.mz3co.fleet.dataaccess.model.GwmsTransportInvItem;
import com.mz3co.fleet.dataaccess.model.GwmsTransportTask;
import com.mz3co.fleet.dataaccess.model.GwmsTransportTaskDetail;
import com.mz3co.fleet.dataaccess.model.GwmsTransportTaskDetailExample;
import com.mz3co.fleet.page.Page;
import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.sql.DataSource;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;

@Service
public class TransportTaskDetailServiceImpl implements TransportTaskDetailService {


    @Autowired
    private GwmsTransportTaskDetailMapper transportTaskDetailMapper;

    @Autowired
    private TrackingLogMapper trackingLogMapper;

    @Autowired
    private DataSource dataSource;

    @Autowired
    private TransportTaskService taskService;

    @Override
    public Map <String, Object> getTaskDetailByPage ( HttpTransportTaskDetailSearchForm taskDetailSearchForm, Integer pageSize, Integer pageNow ) {
        GwmsTransportTaskDetailExample example = new GwmsTransportTaskDetailExample();
        GwmsTransportTaskDetailExample.Criteria criteria = example.createCriteria();

        this._setCriteria(taskDetailSearchForm, criteria);

        int totalRecords = transportTaskDetailMapper.countByExample(example);

        Page page = new Page();
        page.setBegin((pageNow - 1) * pageSize);
        page.setEnd(pageNow * pageSize);
        example.setPage(page);

        JsonConfig config = new JsonConfig();
        config.setIgnoreDefaultExcludes(false);
        config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));

        List <GwmsTransportTaskDetail> taskList = transportTaskDetailMapper.selectByExample(example);
        List <HttpTransportTaskDetail> httpTransportTaskDetailList = new ArrayList <HttpTransportTaskDetail>();

        for (GwmsTransportTaskDetail taskDetail : taskList) {
            HttpTransportTaskDetail httpTransportTaskDetail = new HttpTransportTaskDetail();
            BeanUtils.copyProperties(taskDetail, httpTransportTaskDetail);


            httpTransportTaskDetailList.add(httpTransportTaskDetail);
        }
        JSONArray resultArray = JSONArray.fromObject(httpTransportTaskDetailList, config);

        Map <String, Object> map = new HashMap <String, Object>();
        map.put("rows", resultArray);
        map.put("total", totalRecords);

        return map;
    }


    @Override
    public Map <String, Object> getUnFinishedTaskDetail () {

        List <GwmsTransportTask> tasks = taskService.getUnFinshedInvTasks();

        List <BigDecimal> taskIds = taskService.getUnFinshedInvTaskIds(tasks);

        GwmsTransportTaskDetailExample example = new GwmsTransportTaskDetailExample();

        GwmsTransportTaskDetailExample.Criteria criteria = example.createCriteria();

        criteria.andTaskIdIn(taskIds);

        criteria.andInvStatusNotEqualTo("完成派车");

        List <GwmsTransportTaskDetail> taskDetailList = transportTaskDetailMapper.selectByExample(example);

        List <HttpTransportTaskDetail> httpTransportTaskDetailList = new ArrayList <HttpTransportTaskDetail>();


        httpTransportTaskDetailList.addAll(this._convertHttps(taskDetailList, tasks));

        JsonConfig config = new JsonConfig();
        config.setIgnoreDefaultExcludes(false);
        config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));

        JSONArray resultArray = JSONArray.fromObject(httpTransportTaskDetailList, config);

        Map <String, Object> map = new HashMap <String, Object>();
        map.put("rows", resultArray);


        return map;
    }


    @Override
    public Map <String, Object> getTaskDetailByTaskId ( BigDecimal taskId ) {


        JsonConfig config = new JsonConfig();
        config.setIgnoreDefaultExcludes(false);
        config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));

        JSONArray resultArray = JSONArray.fromObject(this.getHttpTaskDetailListByTaskId(taskId), config);

        Map <String, Object> map = new HashMap <String, Object>();
        map.put("rows", resultArray);
        map.put("total", resultArray.size());

        return map;
    }

    @Override
    public List <GwmsTransportTaskDetail> getTaskDetails ( List <BigDecimal> taskDetailIds ) {

        GwmsTransportTaskDetailExample example = new GwmsTransportTaskDetailExample();

        example.createCriteria().andTaskDetailIdIn(taskDetailIds);


        return transportTaskDetailMapper.selectByExample(example);
    }


    private List <HttpTransportTaskDetail> getHttpTaskDetailListByTaskId ( BigDecimal taskId ) {

        GwmsTransportTask task = taskService.getByPrimaryKey(taskId);

        GwmsTransportTaskDetailExample example = new GwmsTransportTaskDetailExample();

        example.createCriteria().andTaskIdEqualTo(taskId);

        List <GwmsTransportTaskDetail> taskDetailList = transportTaskDetailMapper.selectByExample(example);

        List <HttpTransportTaskDetail> httpTransportTaskDetailList = new ArrayList <HttpTransportTaskDetail>();

        for (GwmsTransportTaskDetail taskDetail : taskDetailList) {
            HttpTransportTaskDetail httpTransportTaskDetail = new HttpTransportTaskDetail();

            BeanUtils.copyProperties(taskDetail, httpTransportTaskDetail);

            httpTransportTaskDetail.setFromCorpName(task.getFromCorpName());
            httpTransportTaskDetail.setToCorpName(task.getToCorpName());

            httpTransportTaskDetailList.add(httpTransportTaskDetail);
        }

        return httpTransportTaskDetailList;

    }

    private List <HttpTransportTaskDetail> _convertHttps ( List <GwmsTransportTaskDetail> taskList, List <GwmsTransportTask> tasks ) {

        List <HttpTransportTaskDetail> httpTransportTaskDetailList = new ArrayList <HttpTransportTaskDetail>();

        for (GwmsTransportTaskDetail taskDetail : taskList) {
            HttpTransportTaskDetail httpTransportTaskDetail = new HttpTransportTaskDetail();

            BeanUtils.copyProperties(taskDetail, httpTransportTaskDetail);

            if(taskDetail.getQuantity() == null)
                taskDetail.setQuantity(new Double(0));
            if(taskDetail.getQuantity2() == null)
                taskDetail.setQuantity2(new Double(0));

            if(taskDetail.getInvQuantity() == null)
                taskDetail.setInvQuantity(new Double(0));
            if(taskDetail.getInvQuantity2() == null)
                taskDetail.setInvQuantity2(new Double(0));

            httpTransportTaskDetail.setToInvQuantity(taskDetail.getQuantity() - taskDetail.getInvQuantity());
            httpTransportTaskDetail.setToInvQuantity2(taskDetail.getQuantity2() - taskDetail.getInvQuantity2());

            for (GwmsTransportTask task : tasks) {

                if (task.getTaskId().equals(taskDetail.getTaskId())) {
                    httpTransportTaskDetail.setToCorpSid(task.getToCorpSid());
                    httpTransportTaskDetail.setFromCorpSid(task.getFromCorpSid());
                    httpTransportTaskDetail.setFromCorpName(task.getFromCorpName());
                    httpTransportTaskDetail.setToCorpName(task.getToCorpName());

                }

            }
            httpTransportTaskDetailList.add(httpTransportTaskDetail);

        }

        return httpTransportTaskDetailList;

    }


    private void _setCriteria ( HttpTransportTaskDetailSearchForm taskSearchForm, GwmsTransportTaskDetailExample.Criteria criteria ) {

    }

    @Override
    public boolean update ( GwmsTransportTaskDetail taskDetail ) {

        return transportTaskDetailMapper.updateByPrimaryKey(taskDetail) == 1;
    }

    @Transactional
    @Override
    public boolean insertTaskDetails ( List <GwmsTransportTaskDetail> taskDetails ) {

        for (GwmsTransportTaskDetail taskDetail : taskDetails) {

            if (!this.insert(taskDetail))
                return false;
        }

        return true;
    }


    @Override
    public boolean insert ( GwmsTransportTaskDetail taskDetail ) {

        return transportTaskDetailMapper.insertSelective(taskDetail) == 1;
    }

    @Override
    public boolean updateInvStatus ( BigDecimal taskDetailId, String status ) {

        GwmsTransportTaskDetail taskDetail = new GwmsTransportTaskDetail();

        taskDetail.setTaskId(taskDetailId);
        taskDetail.setInvStatus(status);

        taskDetail.setInvTime(new Date());

        return this.update(taskDetail);
    }

    @Override
    public boolean updateInvQuantity ( BigDecimal taskDetailId, String methodName, String invQuantity ) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {

        GwmsTransportTaskDetail taskDetail = new GwmsTransportTaskDetail();

        taskDetail.setTaskId(taskDetailId);

        Method method = taskDetail.getClass().getMethod(methodName);

        method.invoke(taskDetail, invQuantity);

        return this.update(taskDetail);
    }


    @Override
    public GwmsTransportTaskDetail getByPrimaryKey ( BigDecimal id ) {


        return transportTaskDetailMapper.selectByPrimaryKey(id);
    }

    @Override
    public String getTaskDetailStatus ( String taskInvSid ) {

        GwmsTransportTaskDetailExample example = new GwmsTransportTaskDetailExample();
        example.createCriteria().andTaskInvSidEqualTo(taskInvSid);

        List <GwmsTransportTaskDetail> taskDetails = transportTaskDetailMapper.selectByExample(example);

        //未派车记录数
        int invNum = 0;

        for (GwmsTransportTaskDetail taskDetail : taskDetails) {

            if ("部分派车".equals(taskDetail.getInvStatus()))
                return "部分派车";
            if ("完成派车".equals(taskDetail.getInvStatus()))
                invNum++;
        }
        if (invNum == taskDetails.size())
            return "完成派车";

        else if (invNum < taskDetails.size() && invNum > 0)
            return "部分派车";
        else return "未派车";
    }


    /**
     * 根据任务的taskId 获得任务明细总数的未派车、部分派车、完成派车的记录数
     * Map对象的key
     * 未派车
     * 部分派车
     * 完成派车
     * total         表示任务明细总的记录数
     *
     * @param taskInvSid
     * @return
     */
    public Map getTaskDetailStatusMap ( String taskInvSid ) {


        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        Map <String, Integer> taskInvStatusMap = new HashMap <String, Integer>();

        try {

            connection = dataSource.getConnection();
            statement = connection.createStatement();

            String sql = "select INV_STATUS,count(*)  num " +
                    " from GWMS_TRANSPORT_TASK_DETAIL " +
                    " where TASK_INV_SID ='" + taskInvSid + "'" +
                    " GROUP BY INV_STATUS ";

            resultSet = statement.executeQuery(sql);

            int total = 0;
            while (resultSet.next()) {

                int num = resultSet.getInt("num");

                taskInvStatusMap.put(resultSet.getString("INV_STATUS"), num);

                total += num;
            }

            if (!taskInvStatusMap.containsKey("未派车"))
                taskInvStatusMap.put("未派车", 0);
            if (!taskInvStatusMap.containsKey("部分派车"))
                taskInvStatusMap.put("部分派车", 0);
            if (!taskInvStatusMap.containsKey("完成派车"))
                taskInvStatusMap.put("完成派车", 0);

            taskInvStatusMap.put("total", total);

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

        return taskInvStatusMap;
    }

    @Override
    public boolean distributeTaskDetail ( GwmsTransportTaskDetail taskDetail ) {


        if (taskDetail.getInvQuantity() == taskDetail.getQuantity() && taskDetail.getInvQuantity2() == taskDetail.getQuantity2())
            taskDetail.setInvStatus("完成派车");
        else
            taskDetail.setInvStatus("部分派车");

        taskDetail.setInvTime(new Date());

        return transportTaskDetailMapper.updateByPrimaryKey(taskDetail) == 1;
    }


    /**
     * 根据派车任务单取消任务明细
     * 1、
     *
     * @param invItem
     * @return
     */
    @Override
    public boolean cancelTaskDetail ( GwmsTransportInvItem invItem ) {

        GwmsTransportTaskDetail taskDetail = transportTaskDetailMapper.selectByPrimaryKey(invItem.getTaskDetailId());

        //恢复任务单明细已数量，任务明细已配货数量-派车明细单中的数量
        taskDetail.setInvQuantity(taskDetail.getInvQuantity() - invItem.getQuantity());
        taskDetail.setInvQuantity2(taskDetail.getInvQuantity2() - invItem.getQuantity2());

        if (taskDetail.getInvQuantity() == 0 && taskDetail.getInvQuantity2() == 0)
            taskDetail.setInvStatus("未派车");
        else
            taskDetail.setInvStatus("部分派车");

        taskDetail.setInvTime(new Date());


        return transportTaskDetailMapper.updateByPrimaryKeySelective(taskDetail) == 1;

    }

}