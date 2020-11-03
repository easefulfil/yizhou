package com.mz3co.sysadmin.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;

import com.mz3co.sysadmin.dao.SysUsersRolesMapper;
import com.mz3co.sysadmin.service.utils.CommonUtils;
import com.mz3co.sysadmin.model.SysRoles;
import com.mz3co.sysadmin.model.SysUsersRoles;
import com.mz3co.sysadmin.model.SysUsersRolesExample;
import com.mz3co.sysadmin.model.SysUsersRolesExample.Criteria;
import com.mz3co.sysadmin.model.ex.RolesEx;
import com.mz3co.sysadmin.service.SysRolesService;
import com.mz3co.sysadmin.service.SysUsersRolesService;

public class SysUsersRolesServiceImpl implements SysUsersRolesService {

	@Autowired
	private SysUsersRolesMapper usersRolesMapper;

	@Autowired
	private SysRolesService rolesService;

	public SysUsersRolesServiceImpl() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public boolean isExistRoleUser(Integer userId, Integer roleId) {
		// TODO Auto-generated method stub

		SysUsersRolesExample example = new SysUsersRolesExample();

		Criteria criteria = example.createCriteria();
		criteria.andUidEqualTo(new BigDecimal(userId));
		criteria.andRidEqualTo(new BigDecimal(roleId));

		List<SysUsersRoles> list = usersRolesMapper.selectByExample(example);

		if (list == null || list.size() < 1)
			return false;

		return true;
	}

	@Override
	public boolean isExistUsers(List<Integer> rolesIds) {
		// TODO Auto-generated method stub

		SysUsersRolesExample example = new SysUsersRolesExample();
		List<BigDecimal> listD=new ArrayList<BigDecimal>();
		for(Integer i:rolesIds){
			listD.add(new BigDecimal(i));
		}
		example.or().andRidIn(listD);

		List<SysUsersRoles> list = usersRolesMapper.selectByExample(example);

		if (list == null || list.size() < 1)
			return false;

		return true;
	}

	@Override
	public boolean insert(SysUsersRoles usersRoles) {

		// TODO Auto-generated method stub
		return usersRolesMapper.insertSelective(usersRoles) == 1 ? true : false;
	}

	@Override
	public boolean delete(String ids) {

		// TODO Auto-generated method stub
		SysUsersRolesExample example = new SysUsersRolesExample();
		List<BigDecimal> listD=new ArrayList<BigDecimal>();
		for(Integer i:CommonUtils.idsArrayToList(ids)){
			listD.add(new BigDecimal(i));
		}
		example.or().andIdIn(listD);
		
		try{
			
			usersRolesMapper.deleteByExample(example) ;
			
			
		}catch(Exception e){
			e.printStackTrace();
			
			return false;
			
		}
		

		return true;
	}

	@Override
	public boolean updata(SysUsersRoles usersRoles) {
		// TODO Auto-generated method stub
		return usersRolesMapper.updateByPrimaryKey(usersRoles) == 1 ? true
				: false;
	}

	@Override
	public String getRoleNames(Integer userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<RolesEx> getUserHttpRoles(String userId) {
		// TODO Auto-generated method stub
		if (userId == null || "".equals(userId))
			return null;

		Map<Integer, Boolean> checkedRoles = this.setCheckedRoles(this
				.getUserRoles(Integer.parseInt(userId)));

		List<SysRoles> roles = rolesService.getRoles(""); 

		List<RolesEx> httpRoles = new ArrayList<RolesEx>();
		for (SysRoles role : roles) {
			RolesEx httpRole = new RolesEx();

//			ReflectionUtils.parentToChild(role, httpRole);


			BeanUtils.copyProperties(role, httpRole);
			if (checkedRoles.containsKey(role.getId().intValue()))
				httpRole.setChecked(true);
			else
				httpRole.setChecked(false);
			httpRoles.add(httpRole);
		}

		return httpRoles;
	}

	private Map<Integer, Boolean> setCheckedRoles(List<SysUsersRoles> usersRoles) {

		Map<Integer, Boolean> checkedRoles = new HashMap<Integer, Boolean>();

		for (SysUsersRoles userRole : usersRoles) {

			checkedRoles.put(userRole.getRid().intValue(), true);

		}

		return checkedRoles;
	}

	@Override
	public List<SysUsersRoles> getUserRoles(Integer userId) {

		// TODO Auto-generated method stub
		SysUsersRolesExample example = new SysUsersRolesExample();

		example.or().andUidEqualTo(new BigDecimal(userId));

		return usersRolesMapper.selectByExample(example);

	}

	@Override
	public boolean insert(String userId, String roleId) {
		// TODO Auto-generated method stub

		if (userId == null || "".equals(userId) || roleId == null
				|| "".equals(roleId))
			return false;

		// 如果存在已分配的角色不再分配
		if (this.isExistRoleUser(Integer.parseInt(userId),
				Integer.parseInt(roleId)))
			return true;

		SysUsersRoles ur = new SysUsersRoles();

		ur.setUid(new BigDecimal(userId));
		ur.setRid(new BigDecimal(roleId));

		return this.insert(ur);
	}

	@Override
	public boolean delete(String userId, String roleId) {
		// TODO Auto-generated method stub
		if (userId == null || "".equals(userId))
			return false;

		SysUsersRolesExample example = new SysUsersRolesExample();

		Criteria criteria = example.createCriteria();
		criteria.andUidEqualTo(new BigDecimal(userId));
		
		if( roleId == null || "".equals(roleId))
		;
		else
			criteria.andRidEqualTo(new BigDecimal(roleId));
		
		try{
			usersRolesMapper.deleteByExample(example);
		}catch(Exception e){
			e.printStackTrace();
			return false;
			
		}

		return true;
	}

	@Override
	public boolean isExistUsers(Integer roleId) {
		// TODO Auto-generated method stub
		SysUsersRolesExample example = new SysUsersRolesExample();

		example.or().andRidEqualTo(new BigDecimal(roleId));

		List<SysUsersRoles> list = usersRolesMapper.selectByExample(example);

		if (list == null || list.size() < 1)
			return false;
		
		return true;

	}
}
