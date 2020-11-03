package com.mike.timer;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.mike.dao.VehicleGpsMapper;
import com.mike.model.VehicleGps;
import com.mike.service.VehicleGpsService;
import com.mike.utils.Global;

@Component("taskJob")
public class TaskJob {
	@Autowired
	VehicleGpsService vehiGpsService;

	
	/**
	 * 插入数据库操作，每一小时执行一次
	 */
	public void job1() {
		System.out.println(new Date());
		vehiGpsService.insertMap();
		Global.VehicleGpsMap.clear();
	}
}
