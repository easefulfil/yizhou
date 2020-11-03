package com.mz3co.fleet.admin.util;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class MyUtil {
	
	
	public static List<BigDecimal> idsToList(String ids){
		
		List<BigDecimal> idsList = new ArrayList<BigDecimal>();
		
		for(String id:ids.split(",")){
		
			idsList.add(new BigDecimal(id));
			
			
		}
		return idsList;
	}
	
	
 	public static List<Long> idsToLongList(String ids){
		
		List<Long> idsList = new ArrayList<Long>();
		
		for(String id:ids.split(",")){
		
			idsList.add(Long.parseLong(id));
			
			
		}
		return idsList;
	}
 	
 	
	public static List<String> idsToStrList(String ids){
		
		List<String> idsList = new ArrayList<String>();
		
		for(String id:ids.split(",")){
		
			idsList.add(id);
			
			
		}
		return idsList;
	}
	
	public static boolean isBigDecimal(String input){
		try{
			new BigDecimal(input);
		}catch(NumberFormatException e){
			return false;
		}
		return true;
	}
	
	/*public static String toUTF8(String str){
		
		
		 try {
			 
			 	if(str !=null && !"".equals(str))
			 		str =  new String(str.getBytes("ISO-8859-1"), "UTF-8");
			 	
			 
			} catch (UnsupportedEncodingException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		 
		return str;
	}*/

}
