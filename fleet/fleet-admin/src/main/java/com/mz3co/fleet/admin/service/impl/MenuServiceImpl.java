package com.mz3co.fleet.admin.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.service.MenuService;
import com.mz3co.fleet.admin.util.MenuBean;


/**
 * 
 * @author wzw
 */
@Service
public class MenuServiceImpl implements MenuService{

	@Autowired
	//private MenuMapper menuMapper;
	
	@Override
	public List<MenuBean> allTreeNode() {
		// TODO Auto-generated method stub
		return null;
	}

}
