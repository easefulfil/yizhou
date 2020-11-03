package com.mz3co.fleet.admin.aop;

import org.apache.log4j.Level;
import org.apache.log4j.net.SyslogAppender;  

public class OperateLevel extends Level {
	public OperateLevel() {  
		super(35000, "OPERATE", SyslogAppender.LOG_LOCAL0);  
	}  

}





