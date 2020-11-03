package com.mz3co.fleet.ws.util;

public class TimeFormat {
	/**
	 * @author Zy
	 * @param t=2014/1/1
	 * @return t2=2014/01/01
	 */
	public static String timeFormat(String t){
		/*String T[]= t.split(" ");
		System.out.println(T[0]);
		System.out.println(T[1]);*/
		String t1[] = t.split("/");
		int month = Integer.parseInt(t1[1]);
		int day = Integer.parseInt(t1[2]);
		if(day<=9&&day>=1)
		{
			t1[2]="0"+t1[2];			
		}
		if(month<=9&&month>=1)
		{
			t1[1]="0"+t1[1];			
		}
		String t2 =t1[0]+"-"+t1[1]+"-"+t1[2];
		System.out.println(t2);
		return t2;
		
	}
}
