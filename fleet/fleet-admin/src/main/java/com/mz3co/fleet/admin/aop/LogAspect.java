package com.mz3co.fleet.admin.aop;


import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import org.apache.log4j.Logger;
import org.apache.log4j.MDC;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;

import com.mz3co.fleet.admin.service.ClientService;


@Aspect
public class LogAspect {
	 private static Logger logger = Logger.getLogger(LogAspect.class);
	 OperateLevel OPERATE_LEVEL =new OperateLevel();
	 ServerLevel SERVER_LEVEL =new ServerLevel();

	 /*  @Autowired  
	    private LogService logService;
*/	      
	    @Autowired  
	    private ClientService  clientService;// 
	      
	  
	    private void log_O(String message){
			logger.log(OPERATE_LEVEL, message);
		}
		/*private void log_S(String message){
			logger.log(SERVER_LEVEL, message);
		}*/
	  
	    
	
     @Around("execution(* com.mz3co.fleet.admin.service.impl.*.insert*(..)) || execution(* com.mz3co.fleet.admin.service.impl.*.update*(..))" +
 	    		"|| execution(* com.mz3co.fleet.admin.service.impl.*.delete*(..))")
		public Object insertAOP(ProceedingJoinPoint joinPoint) throws Throwable{
	    	
    	 	Object args[]=joinPoint.getArgs();
    	 	String msg ="ARGS:";
    	 	Class cl;
    	 	String className;
    	 	String argString;
	    	
	    	if(joinPoint.getArgs() == null ){
	    		//无参数
//	    		 Object result= joinPoint.proceed();
//	    		 return result;
	    	}
	    	else{
	    		//有参数
	    		for(Object arg: args){
	    			cl=arg.getClass();
	    			className=cl.getCanonicalName();
	    			try{
	    				if(className.equals("java.lang.String") )
	    					argString=(String)arg;
	    				else{
	    					if(className.substring(0,9).equals("java.lang.") || className.equals("java.math.BigDecimal") )
	    						argString=arg.toString();
	    					else{
	    						if(className.substring(0,13).equals("java.util.List") || className.substring(0,12).equals("java.util.awt"))
	    							argString=JSONArray.fromObject(arg).toString();
	    						else
	    							argString=JSONObject.fromObject(arg).toString();	
	    					}
	    				}
	    			}
	    			catch(Exception e){
	    				argString=cl.getCanonicalName();
	    			}
	    				
	    			msg += argString+"&";
	  	        
	  	        }	    		
	    	}
	    	
	       
	        
	        		// System.out.println(jsonObject);
	      //  if(client.getClientId()==null){
	    	 String targetFunction=joinPoint.getSignature().getName();
			 MDC.put("type",targetFunction.replace("'", "$S$"));
	         Object result= joinPoint.proceed();
	         log_O("target:"+joinPoint.getTarget()+"."+joinPoint.getSignature().getName()+";"+msg+"@result: "+JSONObject.fromObject(result).toString());
	        	
			return result;
	     
	   }   
 }