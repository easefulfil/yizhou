package com.ezhen.fleet.gwms.utils;

import com.mz3co.fleet.dataaccess.model.GwmsTransportTask;

public class HttpTransportTask  extends GwmsTransportTask {


    //任务总数
    private Integer taskTotal;
    //已派车任务数
    private Integer taskBeInvTotal;


    public Integer getTaskTotal() {
        return taskTotal;
    }

    public void setTaskTotal(Integer taskTotal) {
        this.taskTotal = taskTotal;
    }

    public Integer getTaskBeInvTotal() {
        return taskBeInvTotal;
    }

    public void setTaskBeInvTotal(Integer taskBeInvTotal) {
        this.taskBeInvTotal = taskBeInvTotal;
    }
}
