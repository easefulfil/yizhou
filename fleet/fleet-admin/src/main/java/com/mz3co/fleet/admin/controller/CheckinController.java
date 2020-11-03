package com.mz3co.fleet.admin.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class CheckinController {
	

	@RequestMapping(value = "/checkin.do")
	public ModelAndView check()
	{ 	
 
		return new ModelAndView("login");
	}
	
	
}


