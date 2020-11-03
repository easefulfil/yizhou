package com.mz3co.fleet.ws.manager.impl;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.dataaccess.dao.DriverMapper;
import com.mz3co.fleet.dataaccess.model.Driver;
import com.mz3co.fleet.dataaccess.model.DriverExample;
import com.mz3co.fleet.dataaccess.model.DriverExample.Criteria;
import com.mz3co.fleet.ws.manager.DriverManager;

@Service
public class DriverManagerImpl implements DriverManager {
	
	@Autowired
	private DriverMapper driverMapper;

	
	@Override
	public boolean bandingWXOpendIdByPhone(String phoneNumber,String openId){
		// TODO Auto-generated method stub
		
		Driver record = new Driver();
		
		String phone = "";
		if(phoneNumber == null || "".equals(phoneNumber))
			return false;
		else
			phone = String.valueOf(phoneNumber);
		
//		record.setTel(phone);
		record.setWeixinId(openId);
		
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");//设置日期格式
		record.setBandingTime(df.format(new Date()));//// new Date()为获取当前系统时间
		
		
		DriverExample example = new DriverExample();
		Criteria criteria = example.createCriteria();

		criteria.andTelEqualTo(phone);
		
		
		return driverMapper.updateByExampleSelective(record, example) == 1?true:false;
	}
	
	@Override
	public boolean delWXOpendIdByPhone(String phoneNumber,String openId){
		// TODO Auto-generated method stub
		
		Driver record = new Driver();
		
		String phone = "";
		if(phoneNumber == null || "".equals(phoneNumber))
			return false;
		else
			phone = String.valueOf(phoneNumber);
		
//		record.setTel(phone);
		record.setWeixinId("");
		
		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");//设置日期格式
		record.setBandingTime(df.format(new Date()));//// new Date()为获取当前系统时间
		
		
		DriverExample example = new DriverExample();
		Criteria criteria = example.createCriteria();

		criteria.andTelEqualTo(phone);
		criteria.andWeixinIdEqualTo(openId);
		
		
		
		return driverMapper.updateByExampleSelective(record, example) == 1?true:false;
	}
	



}
