package com.ezhen.fleet.gwms.service;

import com.ezhen.fleet.gwms.utils.HttpTransportTaskDetail;
import com.ezhen.fleet.gwms.utils.HttpTransportTaskDetailSearchForm;
import com.mz3co.fleet.dataaccess.model.GwmsTransportInvItem;
import com.mz3co.fleet.dataaccess.model.GwmsTransportTaskDetail;

import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface TransportTaskDetailService {

    Map<String, Object> getTaskDetailByPage(HttpTransportTaskDetailSearchForm taskDetailSearchForm,
                                            Integer pageSize, Integer pageNow);
    //获取未完成派车的任务单明细
    Map<String, Object> getUnFinishedTaskDetail();

    Map<String, Object> getTaskDetailByTaskId(BigDecimal taskId);

    List<GwmsTransportTaskDetail> getTaskDetails(List<BigDecimal> taskDetailIdss);


    public boolean update(GwmsTransportTaskDetail taskDetail);

    boolean insertTaskDetails(List<GwmsTransportTaskDetail> taskDetails);

    public boolean insert(GwmsTransportTaskDetail taskDetail);

    public boolean updateInvStatus(BigDecimal taskId,String status);

    //根据请求方法，修改派车数量，包括invQuantity，invQuantity2
    boolean updateInvQuantity ( BigDecimal taskDetailId, String methodName, String invQuantity ) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException;

    public GwmsTransportTaskDetail getByPrimaryKey( BigDecimal id);


    Map getTaskDetailStatusMap( String taskInvSid );

    String getTaskDetailStatus( String taskInvSid );

    //分配派车单的任务明细
    boolean distributeTaskDetail(GwmsTransportTaskDetail taskDetail);

    //取消派车单单任务明细
    boolean cancelTaskDetail ( GwmsTransportInvItem invItem );
}
