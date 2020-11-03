package com.ezhen.fleet.gwms.service.impl;

import com.ezhen.fleet.gwms.service.TransportTaskDetailService;
import com.ezhen.fleet.gwms.service.TransportTaskService;
import com.ezhen.fleet.gwms.utils.HttpTransportTask;
import com.ezhen.fleet.gwms.utils.HttpTransportTaskSearchForm;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.admin.util.FleetUtils;
import com.mz3co.fleet.dataaccess.dao.GwmsTransportTaskMapper;
import com.mz3co.fleet.dataaccess.dao.TrackingLogMapper;
import com.mz3co.fleet.dataaccess.model.GwmsTransportTask;
import com.mz3co.fleet.dataaccess.model.GwmsTransportTaskExample;
import com.mz3co.fleet.page.Page;
import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.*;


@Service
public class TransportTaskServiceImpl implements TransportTaskService {

    @Autowired
    private GwmsTransportTaskMapper transportTaskMapper;

    @Autowired
    private TrackingLogMapper trackingLogMapper;

    @Autowired
    private TransportTaskDetailService taskDetailService;

    @Override
    public List <BigDecimal> getUnFinshedInvTaskIds ( List <GwmsTransportTask> tasks ) {


        List <BigDecimal> taskIdList = new ArrayList <BigDecimal>();

        for (GwmsTransportTask task : tasks) {

            taskIdList.add(task.getTaskId());

        }

        return taskIdList;

    }

    @Override
    public List <GwmsTransportTask> getUnFinshedInvTasks () {

        GwmsTransportTaskExample example = new GwmsTransportTaskExample();


        GwmsTransportTaskExample.Criteria criteria =  example.createCriteria();
        criteria.andInvStatusNotEqualTo("完成派车");//未完成派车
        criteria.andIsCancelEqualTo("0");//未取消

        return transportTaskMapper.selectByExample(example);
    }


    @Override
    public Map <String, Object> getTaskByPage ( HttpTransportTaskSearchForm taskSearchForm, Integer pageSize, Integer pageNow ) {


        GwmsTransportTaskExample example = new GwmsTransportTaskExample();
        GwmsTransportTaskExample.Criteria criteria = example.createCriteria();

        this._setCriteria(taskSearchForm, criteria);

        int totalRecords = transportTaskMapper.countByExample(example);

        Page page = new Page();
        page.setBegin((pageNow - 1) * pageSize);
        page.setEnd(pageNow * pageSize);
        example.setPage(page);

        JsonConfig config = new JsonConfig();
        config.setIgnoreDefaultExcludes(false);
        config.registerJsonValueProcessor(Date.class, new DateJsonValueProcessor("yyyy-MM-dd"));

        List <GwmsTransportTask> taskList = transportTaskMapper.selectByExample(example);
        List <HttpTransportTask> httpTransportTaskList = new ArrayList <HttpTransportTask>();

        for (GwmsTransportTask task : taskList) {
            HttpTransportTask httpTransportTask = new HttpTransportTask();
            BeanUtils.copyProperties(task, httpTransportTask);

            Map <String, Integer> invStatus = taskDetailService.getTaskDetailStatusMap(task.getTaskInvSid());

            //任务总数
            httpTransportTask.setTaskTotal(invStatus.get("total"));
            //已派车任务数量
            httpTransportTask.setTaskBeInvTotal(invStatus.get("完成派车"));

            httpTransportTaskList.add(httpTransportTask);
        }
        JSONArray resultArray = JSONArray.fromObject(httpTransportTaskList, config);

        Map <String, Object> map = new HashMap <String, Object>();
        map.put("rows", resultArray);
        map.put("total", totalRecords);

        return map;

    }

    private void _setCriteria ( HttpTransportTaskSearchForm taskSearchForm, GwmsTransportTaskExample.Criteria criteria ) {

        String selectTime = taskSearchForm.getSelectTime();
        String queryOption = taskSearchForm.getQueryOption();
        String queryText = taskSearchForm.getQueryText();
        String receiveTime = taskSearchForm.getReceiveTime();
        String timeStart = taskSearchForm.getTimeStart();
        String timeEnd = taskSearchForm.getTimeEnd();
        String invStatus = taskSearchForm.getInvStatus();

        if (StringUtils.isEmpty(selectTime))
            ;
        else {
            try {
                //按接收的时间段查询
                if (selectTime.equals("receiveTime")) {
                    if (!StringUtils.isEmpty(timeStart)) {
                        criteria.andReceiveTimeGreaterThanOrEqualTo(FleetUtils.formatDate(timeStart));
                    }
                    if (!StringUtils.isEmpty(timeEnd)) {
                        criteria.andReceiveTimeLessThanOrEqualTo(FleetUtils.formatDate(timeEnd));
                    }
                }
                //按派车时间查询
                if (selectTime.equals("invTime")) {

                    if (!StringUtils.isEmpty(timeStart)) {
                        criteria.andInvTimeGreaterThanOrEqualTo(FleetUtils.formatDate(timeStart));
                    }
                    if (!StringUtils.isEmpty(timeEnd)) {
                        criteria.andInvTimeLessThanOrEqualTo(FleetUtils.formatDate(timeEnd));
                    }
                }

            } catch (ParseException e) {
                e.printStackTrace();
            }
        }


        if (!FleetUtils.isEmptyStr(receiveTime)) {
            try {
                criteria.andReceiveTimeGreaterThanOrEqualTo(FleetUtils.formatDate(receiveTime));
                //由于数据库里面存了具体时间，日期+1
                criteria.andReceiveTimeLessThan(DateHandler.strToDate(DateHandler.addDay(receiveTime, 1), "yyyy-MM-dd"));
            } catch (ParseException e1) {
                e1.printStackTrace();
            }
        }

        if (!StringUtils.isEmpty(queryOption) && !StringUtils.isEmpty(queryText)) {
            if (queryOption.equals("taskInvSid")) {//任务单ID
                criteria.andTaskInvSidLike("%" + queryText + "%");
            }
            if (queryOption.equals("fromCorpName")) {//发货单位名称
                criteria.andFromCorpNameLike("%" + queryText + "%");
            }
            if (queryOption.equals("toCorpName")) {
                criteria.andToCorpNameLike("%" + queryText + "%");
            }
        }

        if(!FleetUtils.isEmptyStr(invStatus))
            criteria.andInvStatusEqualTo(invStatus);
    }


    @Override
    public boolean update ( GwmsTransportTask task ) {

        return transportTaskMapper.updateByPrimaryKeySelective(task) == 1;
    }

    @Override
    public boolean updateInvStatus ( String taskInvSid, String status ) {
        GwmsTransportTask task = new GwmsTransportTask();

        task.setTaskInvSid(taskInvSid);
        task.setInvStatus(status);

        task.setInvTime(new Date());

        return this.update(task);
    }

    @Override
    public GwmsTransportTask getByPrimaryKey ( BigDecimal id ) {

        // TODO Auto-generated method stub
        return transportTaskMapper.selectByPrimaryKey(id);
    }

    @Override
    public boolean delete ( BigDecimal taskId ) {
        return transportTaskMapper.deleteByPrimaryKey(taskId) == 1;
    }

    @Override
    public boolean delete ( List <String> ids ) {
        return false;
    }

    /**
     * 派车时，分配中烟任务，并设置派车状态
     * 1、查询任务单下单所有任务明细，按照任务明细单派车状态（INV_STATUS）设置中烟任务单状态
     * 2、判断规则  任务明细单状态分为 未派车，部分派车，完成派车,taskDetailTotal
     * if(完成派车  = total )
     * 任务单派车状态未  部分派车
     * else  if(未派车 =  total)
     * 未派车
     * else
     * 部分派车
     *
     * @param taskInvSid
     * @return
     */
    @Override
    public boolean distributeTask ( String taskInvSid ) {

//        Map <String, Integer> taskInvStatus = taskDetailService.getInvItemStatus(taskInvSid);
        String taskInvStatus = taskDetailService.getTaskDetailStatus(taskInvSid);

        GwmsTransportTask task = new GwmsTransportTask();

        task.setInvStatus(taskInvStatus);
        task.setInvTime(new Date());
        GwmsTransportTaskExample example = new GwmsTransportTaskExample();
        GwmsTransportTaskExample.Criteria criteria = example.createCriteria();
        criteria.andTaskInvSidEqualTo(taskInvSid);

        return transportTaskMapper.updateByExampleSelective(task, example) == 1;
    }


    public boolean insert ( GwmsTransportTask task ) {


        transportTaskMapper.insert(task);

        return false;
    }

}
