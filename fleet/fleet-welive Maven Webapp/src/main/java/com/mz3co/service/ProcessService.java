//fleet-welive Maven Webapp
package com.mz3co.service;

import java.util.Map;

/**
 * @author chengxl@cst.zju.edu.cn
 * @Date: 2014Äê9ÔÂ26ÈÕ
 * 
 */
public interface ProcessService {
	
	public String processTextMessage(Map<String, String> requestMap);
	
	public String processEventMessage(Map<String, String> requestMap);

}
