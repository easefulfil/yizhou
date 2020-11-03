package com.ezhen.fleet.gwms.service;

import com.ezhen.fleet.gwms.utils.HttpTransportTaskSearchForm;
import com.mz3co.fleet.dataaccess.model.GwmsTransportTask;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface TransportTaskService {


    //获取未完成派车的任务单ID list
    List<BigDecimal> getUnFinshedInvTaskIds( List<GwmsTransportTask> tasks );

    //获取未完成派车的任务list
    List<GwmsTransportTask> getUnFinshedInvTasks ();

    Map<String, Object> getTaskByPage( HttpTransportTaskSearchForm taskSearchForm,
                                       Integer pageSize, Integer pageNow);

    boolean update ( GwmsTransportTask task );

    boolean updateInvStatus ( String taskInvSid, String status );

    GwmsTransportTask getByPrimaryKey ( BigDecimal id );

    boolean delete ( BigDecimal taskId );

    boolean delete ( List <String> ids );

    //派车时 分配中烟任务单，修改任务单派车状态（部分派车， 完成派车）
    boolean distributeTask(String taskInvSid);
}
