package com.mz3co.fleet.admin.service;
import java.util.List;
import java.util.Map;

import com.mz3co.fleet.admin.httpModel.HttpContactCombox;
import com.mz3co.fleet.admin.httpModel.HttpContactSearchForm;
import com.mz3co.fleet.dataaccess.model.Contact;
public interface ContactService extends InitResourcesService
{
	public Contact insert(Contact contact);
	public Contact update(Contact contact);
	public Contact delete(Contact contact);
	public Contact getByPrimaryKey(Long id);
	public Map<String,Object> getContactByPage(HttpContactSearchForm contactSearchForm, Integer pageSize,Integer pageNow);
	public  List<HttpContactCombox> getContactCombox(String type, String businessType);
}
