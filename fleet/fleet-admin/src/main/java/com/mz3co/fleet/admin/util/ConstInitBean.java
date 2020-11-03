package com.mz3co.fleet.admin.util;

import javax.servlet.ServletContext;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.ServletContextAware;

import com.mz3co.fleet.admin.service.CodeLibraryService;
import com.mz3co.fleet.admin.service.ContactService;
import com.mz3co.fleet.admin.service.VehicleSevice;

public class ConstInitBean implements InitializingBean, ServletContextAware{
	
	@Autowired
	private CodeLibraryService codeLibraryService;
	
	@Autowired
	private VehicleSevice vehicleSevice;
	
	@Autowired
	private ContactService contactService;

	@Override
	public void setServletContext(ServletContext servletContext) {
		
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		codeLibraryService.init_RESOURCES();
		vehicleSevice.init_RESOURCES();
		contactService.init_RESOURCES();
	}

}
