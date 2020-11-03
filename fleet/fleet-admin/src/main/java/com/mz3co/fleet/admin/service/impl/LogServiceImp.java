package com.mz3co.fleet.admin.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.service.LogService;
import com.mz3co.fleet.dataaccess.dao.EmployeeMapper;
import com.mz3co.fleet.dataaccess.dao.LogsMapper;
import com.mz3co.fleet.dataaccess.model.Logs;
 

 @Service
public class LogServiceImp implements LogService{
    
    
    @Autowired
    private LogsMapper logsMapper;
    
    @Autowired
    private EmployeeMapper employeeMapper;

    
    @Override
	public void log(Logs log) {
		// TODO Auto-generated method stub
		logsMapper.insert(log);
		
	}

 
	@Override	 
    public String Username() {  
	    
		         return  null;  
		    }  

 
 
}
 