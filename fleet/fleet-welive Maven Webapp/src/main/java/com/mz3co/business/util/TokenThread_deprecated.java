package com.mz3co.business.util;

import com.mz3co.pojo.AccessToken;
import com.mz3co.util.WeixinUtil;

public class TokenThread_deprecated implements Runnable {


	public static AccessToken accessToken = null;

	@Override
	public void run() {
		while (true) {
			try {

				accessToken = WeixinUtil.getAccessToken(CommonUtil.appid, CommonUtil.appsecret);

				if (null != accessToken) {
					// log.info("获取access_token成功，有效时长{}秒 token:{}",
					// accessToken.getExpiresIn(), accessToken.getToken());
					// 休眠7000秒
					Thread.sleep((accessToken.getExpiresIn() - 200) * 1000);
				} else {
					// 如果access_token为null，60秒后再获取
					Thread.sleep(60 * 1000);
				}
			} catch (InterruptedException e) {
				try {
					Thread.sleep(60 * 1000);
				} catch (InterruptedException e1) {
					e1.printStackTrace();
					// log.error("{}", e1);
				}
				// log.error("{}", e);
			}
		}
	}
}
