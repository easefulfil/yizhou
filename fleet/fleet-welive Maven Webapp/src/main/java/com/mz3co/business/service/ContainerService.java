package com.mz3co.business.service;

import java.util.Map;

import net.sf.json.JSONArray;

/**
 * @author chengxl@cst.zju.edu.cn
 * @Date: 2014年10月3日
 * 
 */
public interface ContainerService {
	
	/**
	 * 
	 * @author chengxl@cst.zju.edu.cn at 2014年10月3日 
	 * 根据微信的click事件获取最新的箱单信息
	 * @return
	 */
	public String getLastestContainerInfo(Map<String, String> requestMap,int type);
	
	
	/**
	 * 获取历史箱单信息
	 * @param requestMap
	 * @return
	 */
	public JSONArray getHistoryContainerInfo(Map<String, String> requestMap);
	
	//任务接收
	public boolean receiveTask(Map<String, String> requestMap);
	
	//修改箱号与箱封号
	public boolean updateBoxNoAndSealNo(Map<String, String> requestMap) ;

}
