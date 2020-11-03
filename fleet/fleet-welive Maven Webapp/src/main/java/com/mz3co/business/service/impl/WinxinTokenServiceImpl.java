package com.mz3co.business.service.impl;

import com.mz3co.business.service.WinxinTokenService;
import com.mz3co.business.util.CommonUtil;
import com.mz3co.pojo.AccessToken;
import com.mz3co.util.WeixinUtil;



public class WinxinTokenServiceImpl implements WinxinTokenService {

	//public static AccessToken accessToken = null;

	@Override
	public void refreshToken() {
		// TODO Auto-generated method stub
		
		try {

			CommonUtil.accessToken = WeixinUtil.getAccessToken(CommonUtil.appid, CommonUtil.appsecret);

			//System.out.println(accessToken.getTimeOfGetToken());
			
			
		} catch (Exception e) {
			
			e.printStackTrace();
			// log.error("{}", e);
		}

	}

}
