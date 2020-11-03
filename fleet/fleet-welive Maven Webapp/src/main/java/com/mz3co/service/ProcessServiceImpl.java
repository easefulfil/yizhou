//fleet-welive Maven Webapp
package com.mz3co.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.mz3co.message.resp.Article;
import com.mz3co.message.resp.BaseMessage;
import com.mz3co.message.resp.MusicMessage;
import com.mz3co.message.resp.NewsMessage;
import com.mz3co.message.resp.TextMessage;
import com.mz3co.util.MessageUtil;

/**
 * @author chengxl@cst.zju.edu.cn
 * @Date: 2014年9月26日
 *  
 */
public class ProcessServiceImpl implements ProcessService {

	/**
	 * 
	 */
	public ProcessServiceImpl() {
		// TODO Auto-generated constructor stub
	}

	/* (non-Javadoc)
	 * @see com.mz3co.service.ProcessService#processTextMessage(java.util.Map)
	 */
	@Override
	public String processTextMessage(Map<String, String> requestMap) {
		// TODO Auto-generated method stub
		return null;
	}

	/* (non-Javadoc)
	 * @see com.mz3co.service.ProcessService#processEventMessage(java.util.Map)
	 */
	@Override
	public String processEventMessage(Map<String, String> requestMap) {
		// TODO Auto-generated method stub		
		String respContent = "";
		// 事件类型
		String eventType = requestMap.get("Event");
		
		// 订阅
		if (eventType.equals(MessageUtil.EVENT_TYPE_SUBSCRIBE)) {
			System.out.print(this.createSubscribeMessage(requestMap));
			return this.createSubscribeMessage(requestMap);
		}
		// 取消订阅
		if (eventType.equals(MessageUtil.EVENT_TYPE_UNSUBSCRIBE)) {
			// TODO 取消订阅后用户再收不到公众号发送的消息，因此不需要回复消息
			return "";
		}
		
		// click 事件KEY值，与创建自定义菜单时指定的KEY值对应
		String key = requestMap.get("EventKey");
		
		

		return "";
		
		

	}
	
	
	private String processClickEvent(String key){
		
		switch(Integer.parseInt(key)){
		case 11:
			
		case 12:
		case 13:
		case 14:
		case 15:
		case 21:
		case 22:
		case 23:
		case 31:
		case 32:
		case 33:
			
			
			
		}
		
		return "";
	}
	
	private String createSubscribeMessage(Map<String, String> requestMap){
		
		/*//根据类型创建基本的消息
		NewsMessage newsMessage = (NewsMessage)this.createBaseMessage(requestMap, "news");
		
		List<Article> articleList = new ArrayList<Article>();
		Article article = new Article();
		article.setTitle("将您手机号关联到一洲货运系统");
		article.setDescription("欢迎加入一洲货运公众号，我们将竭诚为您实时提供各类货运的信息。</br><a href=''>账户管理</a>");
		article.setPicUrl("http://112.15.173.236/fleet-admin/images/logo.png");
		article.setUrl("http://112.15.173.236/fleet-welive/index.jsp");
		
		articleList.add(article);
		
		newsMessage.setArticles(articleList);
		newsMessage.setArticleCount(articleList.size());
		
		return MessageUtil.newsMessageToXml(newsMessage);*/
		
		// 回复文本消息
		TextMessage textMessage = (TextMessage)this.createBaseMessage(requestMap, "text");
		textMessage.setContent("将您手机号关联到一洲货运系统.\n <a href='http://112.15.173.236/fleet-welive/wxlogin.html?openId="+requestMap.get("FromUserName")+"'>帐号帮定</a>");
		return MessageUtil.textMessageToXml(textMessage);
		
	}
	


	private BaseMessage createBaseMessage(Map<String, String> requestMap,String respMsgType) {

		// 发送方帐号（open_id）
		String fromUserName = requestMap.get("FromUserName");

		// 公众帐号
		String toUserName = requestMap.get("ToUserName");
		// 消息类型
		String msgType = requestMap.get("MsgType");

		if (MessageUtil.RESP_MESSAGE_TYPE_TEXT.equals(respMsgType)) {
			// 回复文本消息
			TextMessage textMessage = new TextMessage();
			textMessage.setToUserName(fromUserName);
			textMessage.setFromUserName(toUserName);
			textMessage.setCreateTime(new Date().getTime());
			textMessage.setMsgType(MessageUtil.RESP_MESSAGE_TYPE_TEXT);
			textMessage.setFuncFlag(0);

			return textMessage;
		}

		if (MessageUtil.RESP_MESSAGE_TYPE_NEWS.equals(respMsgType)) {
			// 回复图文消息
			NewsMessage newsMessage = new NewsMessage();
			newsMessage.setToUserName(fromUserName);
			newsMessage.setFromUserName(toUserName);
			newsMessage.setCreateTime(new Date().getTime());
			newsMessage.setMsgType(MessageUtil.RESP_MESSAGE_TYPE_NEWS);
			newsMessage.setFuncFlag(0);

			return newsMessage;

		}

		if (MessageUtil.RESP_MESSAGE_TYPE_MUSIC.equals(respMsgType)) {
			// 回复音乐消息
			MusicMessage musicMessage = new MusicMessage();
			musicMessage.setToUserName(fromUserName);
			musicMessage.setFromUserName(toUserName);
			musicMessage.setCreateTime(new Date().getTime());
			musicMessage.setMsgType(MessageUtil.RESP_MESSAGE_TYPE_MUSIC);
			musicMessage.setFuncFlag(0);

			return musicMessage;
		}

		return null;

	}


}
