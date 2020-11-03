package com.mz3co.fleet.admin.test;

import com.mz3co.fleet.admin.util.DateHandler;

import java.io.IOException;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
 

 
public class Test {
	 
   
	public  static void main(String[] args)throws IOException {

//		String date = "20190620";
//
//		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
//
//
//		System.out.println(DateHandler.strToDate(date,"yyyy-MM-dd"));
//
//		System.out.println(sdf.format(date));

		String datestr = "20110219";

		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");

		try {
			Date strToDate = sdf.parse(datestr);

			System.out.println(strToDate);

		}catch (Exception e){


		}




		Map tt = new HashMap();

		tt.put("-1","aaa");

		System.out.println(tt.get("-1"));
		int l= 62100001;
		String lastestTmsInvSid = "YZ2019062100123";
		System.out.println(new BigInteger("2019062100001").add( BigInteger.valueOf(1)));

		lastestTmsInvSid = "YZ"+new BigInteger(lastestTmsInvSid.replace("YZ","")).add( BigInteger.valueOf(1)).toString();

		System.out.println(lastestTmsInvSid);



//		double costMoney =  88.335;//31.37 *0.51 * 2350;
//		
//		//四舍五入保留小数点后2位
//		BigDecimal cm = new BigDecimal(Double.toString(costMoney)).setScale(2, BigDecimal.ROUND_HALF_UP);
//		
//		NumberFormat  nf = NumberFormat.getInstance();
//		nf.setMaximumFractionDigits(2);
//		
//		DecimalFormat df = new DecimalFormat("#0.00");
//		System.out.println(cm);
//		
////		String money = df.format(cm.setScale(2,RoundingMode.HALF_UP).doubleValue());
//		
//		System.out.println(cm.setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
//		
//		 Calendar calender = Calendar.getInstance();
//         calender.setTime( DateHandler.strToDate("2014-10", "yyyy-MM"));
//         calender.add(Calendar.MONTH, 1);
//        
//		
//		System.out.print(DateHandler.dateToStr( calender.getTime(),"yyyy-MM"));//DateHandler.strToDate("2014-10", "yyyy-MM")
	}
	   
	/*  String resource = "sqlConfig.xml";     
	
	Reader reader = Resources.getResourceAsReader(resource);
	
	SqlSessionFactory sqlMapper = new SqlSessionFactoryBuilder().build(reader);
				
	SqlSession sqlSession = sqlMapper.openSession();
	 
	 CdroleCdresourcesMapper mapper = sqlSession.getMapper(CdroleCdresourcesMapper.class);
	 CdroleCdresourcesExample example=new CdroleCdresourcesExample();
	 Criteria criteria=example.createCriteria();
	 criteria.andRoleIdEqualTo(new BigDecimal("182"));
		List<CdroleCdresources> allRecords = mapper.getResourceByRole(example);
		System.out.println(allRecords);
		 	 for(CdroleCdresources tt : allRecords){
		 		 
		 	System.out.println(tt.getResources().getDescript());
		}
	}*/
}
