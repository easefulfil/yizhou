package com.mz3co.fleet.admin.service;

import java.util.List;
import java.util.Map;

import com.mz3co.fleet.admin.httpModel.HttpClientCombox;
import com.mz3co.fleet.dataaccess.model.Client;

public interface ClientService {
	/**
	 * 鍒嗛〉鏌ヨ
	 * @param employee  鏌ヨ鏉′欢
	 * @param pageSize 姣忛〉澶у皬
	 * @param pageNow 褰撳墠椤�
	 * @return 鎬昏褰曟暟鍜岃椤电殑鍛樺伐淇℃伅
	 */
	public Map<String,Object> getClientByPage(Client client, Integer pageSize,
			Integer pageNow);
	/**
	 * insert a client
	 * @param employee
	 * @return
	 */
	public boolean insert(Client client);
	
	/**
	 * update a client
	 * @param employee
	 * @return
	 */
	public boolean update(Client client);
	
	/**
	 * delete a client
	 * @param employee
	 * @return
	 */
	public Client delete(Client client);
	
	public Client getByPrimaryKey(Long eId);
	
	public  List<HttpClientCombox> getClientCombox(String type);
	
	
	
	public boolean insert(List<Client> clientlist);
	
	public boolean update(List<Client> clientlist);
	
	public boolean delete(Long eId);
	
	public boolean delete(String[] eIds);
	
}
