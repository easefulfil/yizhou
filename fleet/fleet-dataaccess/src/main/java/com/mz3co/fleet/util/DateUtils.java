package com.mz3co.fleet.util;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtils {
	private static SimpleDateFormat dateFormat=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	private static SimpleDateFormat dateFormat2=new SimpleDateFormat("yyyy-MM-dd");
	public static Date parse(String date){
		try {
			return dateFormat.parse(date);
		} catch (ParseException e) {
			e.printStackTrace();
			throw new RuntimeException("日期格式转换错误");
		}
	}
	public static Date parse2(String date){
		try {
			return dateFormat2.parse(date);
		} catch (ParseException e) {
			e.printStackTrace();
			throw new RuntimeException("日期格式转换错误");
		}
	}
	
}
