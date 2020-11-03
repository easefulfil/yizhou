package com.mz3co.fleet.admin.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.httpModel.HttpClientCombox;
import com.mz3co.fleet.admin.service.ClientService;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.dataaccess.dao.ClientMapper;
import com.mz3co.fleet.dataaccess.dao.EmployeeMapper;
import com.mz3co.fleet.dataaccess.model.Client;
import com.mz3co.fleet.dataaccess.model.ClientExample;
import com.mz3co.fleet.dataaccess.model.ClientExample.Criteria;
import com.mz3co.fleet.dataaccess.model.Employee;
import com.mz3co.fleet.page.Page;

@Service
public class ClientServiceImpl implements ClientService {

	@Autowired
	private ClientMapper clientMapper;

	@Autowired
	private EmployeeMapper employeeMapper;

	@Override
	public Map<String, Object> getClientByPage(Client client, Integer pageSize,
			Integer pageNow) {
		ClientExample example = new ClientExample();
		Criteria criteria = example.createCriteria();
		if (!StringUtils.isEmpty(client.getClientName())) {
			criteria.andClientNameLike("%" + client.getClientName() + "%");
		}
		if (!StringUtils.isEmpty(client.getAreaName())) {
			if (!client.getAreaName().equals("ȫ��"))
				criteria.andAreaNameEqualTo(client.getAreaName());
		}
		criteria.andDelStatusNotEqualTo((short) 1); // 删除标志
		int totalRecords = clientMapper.countByExample(example);
		Page page = new Page();
		page.setBegin((pageNow - 1) * pageSize);
		page.setEnd(pageNow * pageSize);
		example.setPage(page);

		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		config.registerJsonValueProcessor(Date.class,
				new DateJsonValueProcessor("yyyy-MM-dd"));

		List<Client> clientList = clientMapper.selectByExample(example);
// 	    List<HttpClient> httpCientList=new ArrayList<HttpClient>();
//		List<HttpClient> hcList = new ArrayList<HttpClient>();
//		for (Client c : clientList) {
//			HttpClient hc = new HttpClient();
//			BeanUtils.copyProperties(c, hc);
//			if (c.getEmpId() != null) {
//				Employee emp = employeeMapper.selectByPrimaryKey(c.getEmpId());
//				if (emp != null)
//					hc.setEmployeeName(emp.geteCname());
//			}
//
//			hcList.add(hc);
//		}
//		Map<String, Object> map = new HashMap<String, Object>();
//		JSONArray resultArray = JSONArray.fromObject(hcList, config);
		
		Map<String, Object> map = new HashMap<String, Object>();
		JSONArray resultArray = JSONArray.fromObject(clientList, config);
		// System.out.println("json:" + resultArray.toString());
		map.put("rows", resultArray);
		map.put("total", totalRecords);

		return map;
	}

	@Override
	public boolean insert(Client client) {
		client.setDelStatus((short) 0); //

		client.setEditTime( DateHandler.dateToStr(new Date(), "yyyy-MM-dd hh:mm:ss"));
		return clientMapper.insertSelective(client) == 1?true:false;
	}

	@Override
	public boolean update(Client client) {

		client.setEditTime( DateHandler.dateToStr(new Date(), "yyyy-MM-dd hh:mm:ss"));
		return clientMapper.updateByPrimaryKeySelective(client) == 1?true:false;
	}

	@Override
	public Client delete(Client client) {
		client.setDelStatus((short) 1); //
		clientMapper.updateByPrimaryKeySelective(client);
		return client;
	}

	@Override
	public Client getByPrimaryKey(Long eId) {

		return clientMapper.selectByPrimaryKey(eId);
	}

	@Override
	public List<HttpClientCombox> getClientCombox(String type) {
		ClientExample example = new ClientExample();
		Criteria criteria = example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1); // not deleted
		if (type != null && !"".equals(type))
			criteria.andTypeEqualTo(type);

		List<Client> list = clientMapper.selectByExample(example);

		List<HttpClientCombox> httpList = new ArrayList();

		for (Client c : list) {
			HttpClientCombox hc = new HttpClientCombox();
			BeanUtils.copyProperties(c, hc);
			httpList.add(hc);
		}

		return httpList;
	}

	@Override
	public boolean insert(List<Client> clientlist) {
		// TODO Auto-generated method stub
		boolean returnFlag = false;
		for (Client client : clientlist) {
		//	client.setEditTime(new Date());
			Long empId = client.getEmpId();
			if (empId != null)
				client.setEmpName(this.getEmployeeName(empId));
			
			returnFlag = this.insert(client);
		}
		return returnFlag;
	}

	@Override
	public boolean update(List<Client> clientlist) {
		// TODO Auto-generated method stub
		boolean returnFlag = false;
		for (Client client : clientlist) {
			Long empId = client.getEmpId();
			if (empId != null)
				client.setEmpName(this.getEmployeeName(empId));
			
			returnFlag = this.update(client);
		}
		return returnFlag;
	}
	
	private String getEmployeeName(Long empId){
		
		Employee e = employeeMapper.selectByPrimaryKey(empId);
		
		if(e == null)
			return "";
		
		return e.geteCname();
		
	}

	@Override
	public boolean delete(Long cId) {
		// TODO Auto-generated method stub
		
		
		return clientMapper.deleteByPrimaryKey(cId) == 1?true:false;
	}

	@Override
	public boolean delete(String[] cIds) {
		// TODO Auto-generated method stub
		boolean returnFlag = false;
		for (String id : cIds) {
			Long cId = Long.parseLong(id);
			returnFlag = this.delete(cId);
			
		}
		return returnFlag;
	}

}
