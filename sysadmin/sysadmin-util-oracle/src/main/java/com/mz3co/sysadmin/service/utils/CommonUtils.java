package com.mz3co.sysadmin.service.utils;

/**
 * 
 */

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Copyright@宁波高新区敏智科技有限公司 www.mz3co.com Copyright@浙江大学软件学院S309实验室
 * 
 * @author chengxl Cteated time：2015年1月17日 上午10:45:57
 * 
 */
public class CommonUtils {

	/**
	 * 首字母大写，in:deleteDate，out:DeleteDate
	 */
	public static String upperHeadChar(String in) {
		String head = in.substring(0, 1);
		String out = head.toUpperCase() + in.substring(1, in.length());
		return out;
	}

	/**
	 * 将字符串 "1,2,3" 转为 List<Integer>
	 * 
	 * @return
	 */
	public static List<Integer> idsArrayToList(String ids) {
		List<Integer> list = new ArrayList<Integer>();

		for (String roleId : ids.split(","))
			list.add(Integer.parseInt(roleId));

		return list;

	}

	/**
	 * 生成随即6位密码
	 * @param length
	 * @return
	 */
	public static String getRandomPassword(int length) {

		String randString = "0123456789";// 随机产生的字符串 ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz
		Random random = new Random();
		// 绘制随机字符
		String randomPassword = "";
		for (int i = 1; i <= length; i++) {
			randomPassword += String.valueOf(randString.charAt(random.nextInt(randString.length())));
			
		}
		
		return randomPassword;
	}

}
