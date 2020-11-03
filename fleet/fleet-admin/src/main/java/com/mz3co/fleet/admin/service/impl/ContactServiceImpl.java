package com.mz3co.fleet.admin.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.httpModel.HttpContactCombox;
import com.mz3co.fleet.admin.httpModel.HttpContactSearchForm;
import com.mz3co.fleet.admin.service.ContactService;
import com.mz3co.fleet.admin.util.DateHandler;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.admin.util.FleetConst;
import com.mz3co.fleet.dataaccess.dao.ContactMapper;
import com.mz3co.fleet.dataaccess.model.Contact;
import com.mz3co.fleet.dataaccess.model.ContactExample;
import com.mz3co.fleet.dataaccess.model.ContactExample.Criteria;
import com.mz3co.fleet.page.Page;

@Service
public class ContactServiceImpl implements ContactService {
	@Autowired
	private ContactMapper contactMapper;

	@Override
	public Contact insert(Contact contact) {
		
		if (this.isExistContactWhenUpdate(contact))
			return null;
		
		contact.setDelStatus((short) 0);
		contactMapper.insertSelective(contact);

		this.init_RESOURCES();
		return contact;
	}

	@Override
	public Contact update(Contact contact) {

		if (this.isExistContactWhenUpdate(contact))
			return null;

		contactMapper.updateByPrimaryKeySelective(contact);
		this.init_RESOURCES();
		return contact;
	}

	private boolean isExistContactWhenUpdate(Contact contact) {

		ContactExample example = new ContactExample();
		
		example.or().andCnameEqualTo(contact.getCname()).andDelStatusEqualTo((short)0);
		
		if(!StringUtils.isEmpty(contact.getEmail()))
			example.or().andEmailEqualTo(contact.getEmail()).andDelStatusEqualTo((short)0);
		
		if(!StringUtils.isEmpty(contact.getTel()))
			example.or().andTelEqualTo(contact.getTel()).andDelStatusEqualTo((short)0);
			
//		if((contact.getType() != null && contact.getType().contains("客户"))){
//			example.or().andEmailEqualTo(contact.getEmail());
//			example.or().andTelEqualTo(contact.getTel());
//		}
//		Criteria criteria = example.createCriteria();
//		criteria.andCnameEqualTo(contact.getCname());

		List<Contact> list = contactMapper.selectByExample(example);
//		if((contact.getType() != null && contact.getType().contains("客户")) && list.size() > 0)
		if( list.size() > 0)
		{
			for(Contact ct:list){
				if(
						(contact.getCname().equalsIgnoreCase(ct.getCname()) ||
						(contact.getEmail() !=null && contact.getEmail().equalsIgnoreCase(ct.getEmail()))||
						(contact.getTel() != null && contact.getTel().equals(ct.getTel())))
						&& ((contact.getId() != null&&!ct.getId().equals(contact.getId())||contact.getId() == null))
				  )
					return true;
			}
//		}else if(list.size() > 0){
//			return true;
		}

		return false;

	}

	@Override
	public Contact delete(Contact contact) {
		contact.setDelStatus((short) 1);
		contactMapper.updateByPrimaryKeySelective(contact);
		this.init_RESOURCES();
		return contact;
	}

	@Override
	public Contact getByPrimaryKey(Long id) {
		// Auto-generated method stub
		return contactMapper.selectByPrimaryKey(id);
	}

	/**
	 * 假如有多个type，则用逗号分隔
	 */
	@Override
	public List<HttpContactCombox> getContactCombox(String type, String businessType) {
		String[] types = type.split(",");
		List<HttpContactCombox> list = new ArrayList<HttpContactCombox>();
		boolean isContains = false;
		/*
		 * ContactExample example = new ContactExample(); Criteria criteria =
		 * example.createCriteria(); example.setDistinct(true);
		 * criteria.andDelStatusNotEqualTo((short) 1); // not deleted for(String
		 * eachType : types){ example.or().andDelStatusNotEqualTo((short)
		 * 1).andTypeLike("%" + eachType + "%"); }
		 * 
		 * List<Contact> list = contactMapper.selectByExample(example);
		 * List<HttpContactCombox> httpList = null; for (Contact c : list) {
		 * HttpContactCombox hc = new HttpContactCombox();
		 * BeanUtils.copyProperties(c, hc); httpList.add(hc); } return httpList;
		 */
		// FleetConst.CONTACT_MAP.values()
		Set<String> set = FleetConst.CONTACT_MAP.keySet();
		set.remove(null);
		for (String key : set) {
			for (String eachType : types) {
				if (key.contains(eachType))
					isContains = true;
			}
			if (isContains) {
				List<HttpContactCombox> l = FleetConst.CONTACT_MAP.get(key);
				if (l != null){
				    for(HttpContactCombox combox : l){
				        if(businessType != null && !"".equals(businessType)){
				            if("集卡".equals(businessType) && "是".equals(combox.getIsjk())) list.add(combox);
				            else if("厢车".equals(businessType) && "是".equals(combox.getIsxc())) list.add(combox);
				            else if("散货车".equals(businessType) && "是".equals(combox.getIssh())) list.add(combox);
				            else if("冷藏车".equals(businessType) && "是".equals(combox.getIslc())) list.add(combox);
				            else if("危化车".equals(businessType) && "是".equals(combox.getIswhp())) list.add(combox);
				        }
				        else list.add(combox);
				    }
				}
			}
			isContains = false;
		}
		return list;
		// for (String eachType : types) {
		// List<HttpContactCombox> l = FleetConst.CONTACT_MAP.get(eachType);
		// if (l == null) continue;
		// list.addAll(l);
		// }
		// return list;
	}

	public Map<String, Object> getContactByPage(
			HttpContactSearchForm contactSearchForm, Integer pageSize,
			Integer pageNow) {
		String option = contactSearchForm.getQueryOption();
		// 直接由前端把参数的值传到HttpModel里
		String cname = contactSearchForm.getCname();
		String areaName = contactSearchForm.getAreaName();
		String onJob = contactSearchForm.getOnJob();
		String timeStart = contactSearchForm.getTimeStart();
		String timeEnd = contactSearchForm.getTimeEnd();
		String type = contactSearchForm.getType();
		String clientType = contactSearchForm.getClientType();
		String tag = contactSearchForm.getTag();

		ContactExample example = getQueryExample(option, cname, areaName,onJob,
				timeStart, timeEnd, type, clientType, tag);

		int totalRecords = contactMapper.countByExample(example);
		Page page = new Page();
		if (pageNow != null || pageSize != null) {
			page.setBegin((pageNow - 1) * pageSize);
			page.setEnd(pageNow * pageSize);
			example.setPage(page);
		}
		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		config.registerJsonValueProcessor(Date.class,
				new DateJsonValueProcessor("yyyy-MM-dd"));
		config.registerJsonValueProcessor(Object.class,
				new DateJsonValueProcessor("yyyy-MM-dd"));
		example.setOrderByClause("ID DESC");
		List<Contact> contactList = contactMapper.selectByExample(example);

		Map<String, Object> map = new HashMap<String, Object>();
		JSONArray resultArray = JSONArray.fromObject(contactList, config);

		map.put("rows", resultArray);
		map.put("total", totalRecords);
		return map;
	}

	private ContactExample getQueryExample(String option, String cname,
			String areaName, String onJob, String timeStart, String timeEnd, String type,
			String clientType, String tag) {
		ContactExample example = new ContactExample();
		Criteria criteria = example.createCriteria();

		if (!StringUtils.isEmpty(cname)) {
			criteria.andCnameLike("%" + cname + "%");
		}

		if (!StringUtils.isEmpty(tag)) {
			if (tag.equals("司机管理")) {
				criteria.andTypeEqualTo("司机");
			}
			if (tag.equals("客户管理")) {
				criteria.andTypeNotEqualTo("司机");
				if (!StringUtils.isEmpty(type)
						&& !StringUtils.isEmpty(type.trim())) {
					criteria.andTypeLike("%" + type.trim() + "%");
				}
			}
		}

		/*
		 * if (!StringUtils.isEmpty(type) && type.equals("司机")) {
		 * criteria.andTypeEqualTo(type); } else {
		 * criteria.andTypeNotEqualTo("司机"); }
		 */

		if (option != null && option.equals("licenseExaminationDate")) {
			if (timeStart != null && !timeStart.equals("")) {
				Date date = DateHandler.strToDate(timeStart, "yyyy-MM-dd");
				String date1 = DateHandler.addYear(date);
				criteria.andLicenseExaminationDateGreaterThanOrEqualTo(DateHandler
						.strToDate(date1, "yyyy-MM-dd"));
			}
			if (timeEnd != null && !timeEnd.equals("")) {
				Date date = DateHandler.strToDate(timeEnd, "yyyy-MM-dd");
				String date1 = DateHandler.addYear(date);
				criteria.andLicenseExaminationDateLessThanOrEqualTo(DateHandler
						.strToDate(date1, "yyyy-MM-dd"));
				/*
				 * criteria.andLicenseExaminationDateLessThanOrEqualTo(DateHandler
				 * .strToDate(timeEnd, "yyyy-MM-dd"));
				 */
			}

		} else if (option != null
				&& option.equals("qualificationExaminationDate")) {
			if (timeStart != null && !timeStart.equals("")) {
				Date date = DateHandler.strToDate(timeStart, "yyyy-MM-dd");
				String date1 = DateHandler.addYear(date);
				criteria.andQualificationExaminationDateGreaterThanOrEqualTo(DateHandler
						.strToDate(date1, "yyyy-MM-dd"));
			}
			if (timeEnd != null && !timeEnd.equals("")) {
				Date date = DateHandler.strToDate(timeEnd, "yyyy-MM-dd");
				String date1 = DateHandler.addYear(date);
				criteria.andQualificationExaminationDateLessThanOrEqualTo(DateHandler
						.strToDate(date1, "yyyy-MM-dd"));
			}

		}
		if (!StringUtils.isEmpty(areaName)) {
			String[] vehis = areaName.split(",");

			List<String> list = new ArrayList<String>();
			for (String vehi : vehis) {
				list.add(vehi);
			}
			criteria.andAreaNameIn(list);
		}
		
		if (!StringUtils.isEmpty(onJob)) {//司机在职状态
			if(!onJob.equals("-1"))	//-1表示全部司机
				criteria.andOnJobEqualTo(onJob);
		}

		criteria.andDelStatusNotEqualTo((short) 1); // û�б�ɾ���

		if (!StringUtils.isEmpty(clientType)) {
			if (clientType.contains("集卡")) {
				criteria.andIsjkLike("是");
			}
			if (clientType.contains("厢车")) {
				criteria.andIsxcLike("是");
			}
			if (clientType.contains("散货")) {
				criteria.andIsshLike("是");
			}
			if (clientType.contains("冷藏")) {
				criteria.andIslcLike("是");
			}
			if (clientType.contains("危化品")) {
				criteria.andIswhpLike("是");
			}
		}

		return example;
	}

	@Override
	public void init_RESOURCES() {
		FleetConst.CONTACT_MAP = new HashMap<String, List<HttpContactCombox>>();
		FleetConst.CONTACT_ID_MAP = new HashMap<>();
		
		FleetConst.CONTACT_NAME_MAP_UNINCLUD_DRIVER = new HashMap<>();
		
		ContactExample example = new ContactExample();
		Criteria criteria = example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1); // not deleted

		List<Contact> list = contactMapper.selectByExample(example);
		List<HttpContactCombox> httpList = null;

		for (Contact c : list) {
			FleetConst.CONTACT_ID_MAP.put(c.getId(), c);
			
			
				FleetConst.CONTACT_NAME_MAP_UNINCLUD_DRIVER.put(c.getCname(), c.getId());
			
			HttpContactCombox hc = new HttpContactCombox();
			BeanUtils.copyProperties(c, hc);
			if (!FleetConst.CONTACT_MAP.containsKey(c.getType())) {
				httpList = new ArrayList<HttpContactCombox>();
				FleetConst.CONTACT_MAP.put(c.getType(), httpList);
			} else {
				httpList = FleetConst.CONTACT_MAP.get(c.getType());
			}
			httpList.add(hc);
		}
	}
}
