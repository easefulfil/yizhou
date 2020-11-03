package com.mz3co.fleet.ws.manager;

import java.util.Map;

import net.sf.json.JSONObject;

import com.mz3co.fleet.dataaccess.model.SmsReceive;
import com.mz3co.fleet.ws.bean.MessageSendBean;

public interface MessageManager {
	
	public JSONObject sendMessage(MessageSendBean message);
	public JSONObject sendMessageCommon(MessageSendBean message);
	public boolean receiveMessage(SmsReceive smsReceive);
	public Map<String,Object> getReceiveMessageByPage(SmsReceive smsReceive, Integer pageSize,Integer pageNow);
	/*public JSONObject receiveHistoryMessage(HistoryMessageBean message);*/
	public Map<String, Object> getTimeMessageByPage(SmsReceive smsReceive,
			String startTime, String endTime, String incomingNum,
			Integer pageSize, Integer pageNow);
}
