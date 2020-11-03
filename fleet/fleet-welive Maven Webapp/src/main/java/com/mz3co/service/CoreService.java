package com.mz3co.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.mz3co.message.resp.Article;
import com.mz3co.message.resp.BaseMessage;
import com.mz3co.message.resp.Music;
import com.mz3co.message.resp.MusicMessage;
import com.mz3co.message.resp.NewsMessage;
import com.mz3co.message.resp.TextMessage;
import com.mz3co.util.MessageUtil;

/**
 * 核心服务类
 */
public class CoreService {
	/**
	 * 处理微信发来的请求
	 * 
	 * @param request
	 * @return
	 */
	public static String processRequest(HttpServletRequest request) {
		String respMessage = null;
		try {
			// 默认返回的文本消息内容
			String respContent = "请求处理异常，请稍候尝试！";

			// xml请求解析
			Map<String, String> requestMap = MessageUtil.parseXml(request);

			String msgType = requestMap.get("MsgType");
			String msgContent = requestMap.get("Content");
			
			ProcessService processService = new ProcessServiceImpl();
			// 文本消息
			if (msgType.equals(MessageUtil.REQ_MESSAGE_TYPE_TEXT)) {
				
				return processService.processTextMessage(requestMap);
			}
			

			if (msgType.equals(MessageUtil.REQ_MESSAGE_TYPE_EVENT)) {
				

				return processService.processEventMessage(requestMap);
			}
			
			

			/*
			 * // 发送方帐号（open_id） String fromUserName =
			 * requestMap.get("FromUserName");
			 * 
			 * System.out.println("aaa:" + fromUserName); // 公众帐号 String
			 * toUserName = requestMap.get("ToUserName"); // 消息类型 String msgType
			 * = requestMap.get("MsgType"); // 回复文本消息 TextMessage textMessage =
			 * new TextMessage(); textMessage.setToUserName(fromUserName);
			 * textMessage.setFromUserName(toUserName);
			 * textMessage.setCreateTime(new Date().getTime());
			 * textMessage.setMsgType(MessageUtil.RESP_MESSAGE_TYPE_TEXT);
			 * textMessage.setFuncFlag(0);
			 * 
			 * // 回复图文消息 NewsMessage newsMessage = new NewsMessage();
			 * newsMessage.setToUserName(fromUserName);
			 * newsMessage.setFromUserName(toUserName);
			 * newsMessage.setCreateTime(new Date().getTime());
			 * newsMessage.setMsgType(MessageUtil.RESP_MESSAGE_TYPE_NEWS);
			 * newsMessage.setFuncFlag(0);
			 * 
			 * // 回复音乐消息 MusicMessage musicMessage = new MusicMessage();
			 * musicMessage.setToUserName(fromUserName);
			 * musicMessage.setFromUserName(toUserName);
			 * musicMessage.setCreateTime(new Date().getTime());
			 * musicMessage.setMsgType(MessageUtil.RESP_MESSAGE_TYPE_MUSIC);
			 * musicMessage.setFuncFlag(0);
			 */

			/*List<Article> articleList = new ArrayList<Article>();

			// 文本消息
			if (msgType.equals(MessageUtil.REQ_MESSAGE_TYPE_TEXT)) {
				String content = requestMap.get("Content");
				String ticketId = content.substring(0, 2);

				if ("彩色的黑".equals(content)) {
					Music music = new Music();
					music.setTitle("彩色的黑");
					music.setDescription("吉克隽逸诠释自我的诚意之作!");
					music.setMusicUrl("http://stream13.qqmusic.qq.com/32480192.mp3");
					music.setHQMusicUrl("http://stream13.qqmusic.qq.com/32480192.mp3");

					musicMessage.setMusic(music);
					respMessage = MessageUtil.musicMessageToXml(musicMessage);
				} else if ("一起摇摆".equals(content)) {
					Music music = new Music();
					music.setTitle("一起摇摆");
					music.setDescription("一起舞动,一起呼喊,在这首歌里让我们尽情地《一起摇摆》！");
					music.setMusicUrl("http://stream14.qqmusic.qq.com/35021949.mp3");
					music.setHQMusicUrl("http://stream14.qqmusic.qq.com/35021949.mp3");

					musicMessage.setMusic(music);
					respMessage = MessageUtil.musicMessageToXml(musicMessage);
				}

				else if ("伤心的人别听慢歌".equals(content)) {
					Music music = new Music();
					music.setTitle("伤心的人别听慢歌");
					music.setDescription("末日没有到来，明日会更精采，快乐，是诺亚方舟航行的最强动力！");
					music.setMusicUrl("http://stream17.qqmusic.qq.com/35021655.mp3");
					music.setHQMusicUrl("http://stream17.qqmusic.qq.com/35021655.mp3");

					musicMessage.setMusic(music);
					respMessage = MessageUtil.musicMessageToXml(musicMessage);
				}

				else if ("QP".equals(ticketId)) {
					String ticketNum = content.substring(2);
					Article article = new Article();
					article.setTitle("XXXX演唱会入场券");
					article.setDescription("请妥善保管！这将是您入场的唯一凭证！您的取票编码是："
							+ ticketNum + "!点击查看二维码！");
					article.setPicUrl("http://bcs.duapp.com/liveimage/%E9%99%88%E7%99%BE%E5%BC%BA%E4%BA%8C%E5%8D%81%E5%91%A8%E5%B9%B4.jpg");
					article.setUrl("http://bcs.duapp.com/liveimage/qrcode.jpg");
					articleList.add(article);
					newsMessage.setArticleCount(articleList.size());
					newsMessage.setArticles(articleList);
					respMessage = MessageUtil.newsMessageToXml(newsMessage);
				}

			}
			// 事件推送
			else if (msgType.equals(MessageUtil.REQ_MESSAGE_TYPE_EVENT)) {
				// 事件类型
				String eventType = requestMap.get("Event");
				// 订阅
				if (eventType.equals(MessageUtil.EVENT_TYPE_SUBSCRIBE)) {
					respContent = "bandlive,唱出巅峰，听到极致！";
					textMessage.setContent(respContent);
					respMessage = MessageUtil.textMessageToXml(textMessage);
				}
				// 取消订阅
				else if (eventType.equals(MessageUtil.EVENT_TYPE_UNSUBSCRIBE)) {
					// TODO 取消订阅后用户再收不到公众号发送的消息，因此不需要回复消息
				}
				// 自定义菜单点击事件
				else if (eventType.equals(MessageUtil.EVENT_TYPE_CLICK)) {
					// 事件KEY值，与创建自定义菜单时指定的KEY值对应
					String eventKey = requestMap.get("EventKey");

					if (eventKey.equals("21")) {
						Article article1 = new Article();
						article1.setTitle("2013澳洲精灵中国巡回演唱会");
						article1.setDescription("");
						article1.setPicUrl("http://bcs.duapp.com/liveimage/2013%E6%BE%B3%E6%B4%B2%E7%B2%BE%E7%81%B5%E4%B8%AD%E5%9B%BD%E5%B7%A1%E5%9B%9E%E6%BC%94%E5%94%B1%E4%BC%9A.jpg");
						article1.setUrl("http://music.baidu.com/topic/show/lenka?pst=jiaodian");

						Article article2 = new Article();
						article2.setTitle("不要再说你爱我");
						article2.setDescription("");
						article2.setPicUrl("http://bcs.duapp.com/liveimage/21%E4%B8%8D%E8%A6%81%E5%86%8D%E8%AF%B4%E4%BD%A0%E7%88%B1%E6%88%91.jpg");
						article2.setUrl("http://www.baidu.com/");

						Article article3 = new Article();
						article3.setTitle("许多年");
						article3.setDescription("");
						article3.setPicUrl("http://bcs.duapp.com/liveimage/21%E8%AE%B8%E5%A4%9A%E5%B9%B4.jpg");
						article3.setUrl("http://music.baidu.com/");

						Article article4 = new Article();
						article4.setTitle("我和我的小伙伴都惊呆了");
						article4.setDescription("");
						article4.setPicUrl("http://bcs.duapp.com/liveimage/21%E6%88%91%E5%92%8C%E6%88%91%E7%9A%84%E5%B0%8F%E4%BC%99%E4%BC%B4%E9%83%BD%E6%83%8A%E5%91%86%E4%BA%86.jpg");
						article4.setUrl("http://image.baidu.com/");

						articleList.add(article1);
						articleList.add(article2);
						articleList.add(article3);
						articleList.add(article4);
						newsMessage.setArticleCount(articleList.size());
						newsMessage.setArticles(articleList);
						respMessage = MessageUtil.newsMessageToXml(newsMessage);
					} else if (eventKey.equals("mytickets")) {
						Article article1 = new Article();
						article1.setTitle("bandlive第XXXX期音乐人排行榜");
						article1.setDescription("");
						// 将图片置为空
						article1.setPicUrl("");
						article1.setUrl("http://music.baidu.com/artist?fr=nf_nav_1");

						Article article2 = new Article();
						article2.setTitle("王菲");
						article2.setDescription("");
						article2.setPicUrl("http://bcs.duapp.com/liveimage/%E7%8E%8B%E8%8F%B2.jpg");
						article2.setUrl("http://music.baidu.com/artist/45561");

						Article article3 = new Article();
						article3.setTitle("汪峰");
						article3.setDescription("");
						article3.setPicUrl("http://bcs.duapp.com/liveimage/%E6%B1%AA%E5%B3%B0.jpg");
						article3.setUrl("http://music.baidu.com/artist/1157");

						Article article4 = new Article();
						article4.setTitle("张学友");
						article4.setDescription("");
						article4.setPicUrl("http://bcs.duapp.com/liveimage/%E5%BC%A0%E5%AD%A6%E5%8F%8B.jpg");
						article4.setUrl("http://music.baidu.com/artist/2507");

						Article article5 = new Article();
						article5.setTitle("陈慧娴");
						article5.setDescription("");
						article5.setPicUrl("http://bcs.duapp.com/liveimage/%E9%99%88%E6%85%A7%E5%A8%B4.jpg");
						article5.setUrl("http://music.baidu.com/artist/11699");

						Article article6 = new Article();
						article6.setTitle("陈奕迅");
						article6.setDescription("");
						article6.setPicUrl("http://bcs.duapp.com/liveimage/%E9%99%88%E5%A5%95%E8%BF%85.jpg");
						article6.setUrl("http://music.baidu.com/artist/1077");

						articleList.add(article1);
						articleList.add(article2);
						articleList.add(article3);
						articleList.add(article4);
						articleList.add(article5);
						articleList.add(article6);
						newsMessage.setArticleCount(articleList.size());
						newsMessage.setArticles(articleList);
						respMessage = MessageUtil.newsMessageToXml(newsMessage);
					} else if (eventKey.equals("23")) {
						Article article1 = new Article();
						article1.setTitle("bandlive第XXXX期音乐排行榜");
						article1.setDescription("");
						// 将图片置为空
						article1.setPicUrl("");
						article1.setUrl("http://music.baidu.com/top/dayhot");

						Article article2 = new Article();
						article2.setTitle("Moon Landing");
						article2.setDescription("");
						article2.setPicUrl("http://bcs.duapp.com/liveimage/Moon%20Landing.jpg");
						article2.setUrl("http://music.baidu.com/album/89103782");

						Article article3 = new Article();
						article3.setTitle("爱无反顾");
						article3.setDescription("");
						article3.setPicUrl("http://bcs.duapp.com/liveimage/%E7%88%B1%E6%97%A0%E5%8F%8D%E9%A1%BE.jpg");
						article3.setUrl("http://music.baidu.com/album/91009757");

						Article article4 = new Article();
						article4.setTitle("记得是最好的遗忘");
						article4.setDescription("");
						article4.setPicUrl("http://bcs.duapp.com/liveimage/%E8%AE%B0%E5%BE%97%E6%98%AF%E6%9C%80%E5%A5%BD%E7%9A%84%E9%81%97%E5%BF%98.jpg");
						article4.setUrl("http://music.baidu.com/album/92250711");

						Article article5 = new Article();
						article5.setTitle("Graceland 恩赐之地");
						article5.setDescription("");
						article5.setPicUrl("http://bcs.duapp.com/liveimage/Graceland%20%E6%81%A9%E8%B5%90%E4%B9%8B%E5%9C%B0.jpg");
						article5.setUrl("http://music.baidu.com/album/90982694");

						Article article6 = new Article();
						article6.setTitle("我的小清新");
						article6.setDescription("");
						article6.setPicUrl("http://bcs.duapp.com/liveimage/%E6%88%91%E7%9A%84%E5%B0%8F%E6%B8%85%E6%96%B0.jpg");
						article6.setUrl("http://music.baidu.com/album/90345423");

						articleList.add(article1);
						articleList.add(article2);
						articleList.add(article3);
						articleList.add(article4);
						articleList.add(article5);
						articleList.add(article6);
						newsMessage.setArticleCount(articleList.size());
						newsMessage.setArticles(articleList);
						respMessage = MessageUtil.newsMessageToXml(newsMessage);
					} else if (eventKey.equals("24")) {
						Article article = new Article();
						article.setTitle("音乐专题《青春那些年》");
						article.setDescription("幼稚、懵懂、玩世不恭,但每次都无比深情,一次次击中我们的泪腺,这可能就是青春吧。");
						article.setPicUrl("http://bcs.duapp.com/liveimage/%E8%B5%B7%E5%BA%8A%E5%A4%A7%E4%BD%9C%E6%88%98.jpg");
						article.setUrl("http://music.baidu.com/songlist/3560?pst=jiaodian");
						articleList.add(article);
						// 设置图文消息个数
						newsMessage.setArticleCount(articleList.size());
						// 设置图文消息包含的图文集合
						newsMessage.setArticles(articleList);
						// 将图文消息对象转换成xml字符串
						respMessage = MessageUtil.newsMessageToXml(newsMessage);
					} else if (eventKey.equals("25")) {
						Article article = new Article();
						article.setTitle("音乐专题《总有不一样》");
						article.setDescription("总有人不一样，总有一刻，不同寻常。");
						article.setPicUrl("http://bcs.duapp.com/liveimage/2013%E6%96%B0%E8%83%BD%E9%87%8F%E9%9F%B3%E4%B9%90%E8%AE%A1%E5%88%92.jpg");
						article.setUrl("http://y.baidu.com/campaign/newenergy?pst=jiaodian");
						articleList.add(article);
						// 设置图文消息个数
						newsMessage.setArticleCount(articleList.size());
						// 设置图文消息包含的图文集合
						newsMessage.setArticles(articleList);
						// 将图文消息对象转换成xml字符串
						respMessage = MessageUtil.newsMessageToXml(newsMessage);
					} else if (eventKey.equals("31")) {
						respContent = "返回文本信息，详细讲解如何在微信内听歌！";
						textMessage.setContent(respContent);
						respMessage = MessageUtil.textMessageToXml(textMessage);
					} else if (eventKey.equals("32")) {
						respContent = "返回文本信息，一份详细的该公共帐号的使用方法！";
						textMessage.setContent(respContent);
						respMessage = MessageUtil.textMessageToXml(textMessage);
					}
				}

			}
*/
			/*
			 * textMessage.setContent(respContent); respMessage =
			 * MessageUtil.textMessageToXml(textMessage);
			 */
		} catch (Exception e) {
			e.printStackTrace();
		}

		return respMessage;
	}



}
