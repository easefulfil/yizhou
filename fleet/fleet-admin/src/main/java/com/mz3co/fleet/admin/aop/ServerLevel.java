package com.mz3co.fleet.admin.aop;

import org.apache.log4j.Level;
import org.apache.log4j.net.SyslogAppender;

public class ServerLevel extends Level {
	public ServerLevel() {  
		super(36000, "SERVER", SyslogAppender.LOG_LOCAL0);  
	} 
}
