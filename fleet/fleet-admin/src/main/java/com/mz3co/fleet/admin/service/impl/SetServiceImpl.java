package com.mz3co.fleet.admin.service.impl;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.util.Map;
import java.util.Properties;

import net.sf.json.JSONObject;

import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.service.SetService;
import com.mz3co.fleet.admin.util.CommonUtil;

@Service
public class SetServiceImpl implements SetService{
//	@Autowired 
//	private ServletContext servletContext;

//	public  String profilepath=servletContext.getRealPath("/")+"/WEB-INF/classes/SystemSetting.properties";
    
//	public String profilepath="e:/SystemSetting.properties";
	
//    private Properties props = new Properties();
//    {
//        try {
//            props.load(new FileInputStream(profilepath));
//        } catch (FileNotFoundException e) {
//            e.printStackTrace();
//            System.exit(-1);
//        } catch (IOException e) {       
//            System.exit(-1);
//        }
//    }


    /**
    * 读取属性文件中相应键的值
    * @param key  主键       
    * @return String
    */
//    public String getKeyValue(String key) {
//        return props.getProperty(key);
//    }

    /**
    * 根据主键key读取主键的值value
    * @param filePath 属性文件路径
    * @param key 键名
    */
    public String readValue(String filePath, String key) {
        Properties props = new Properties();
        try {
            InputStream in = new BufferedInputStream(new FileInputStream(filePath));
            props.load(in);
            String value = props.getProperty(key);
            System.out.println(key +"键的值是："+ value);
            return value;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
   
    /**
    * 更新（或插入）一对properties信息(主键及其键值)
    * 如果该主键已经存在，更新该主键的值；
    * 如果该主键不存在，则插件一对键值。
    * @param keyname 键名
    * @param keyvalue 键值
    */
    public void writeProperties(String keyname,String keyvalue,String fileName) {       
        try {
        	Properties props = new Properties();
            // 调用 Hashtable 的方法 put，使用 getProperty 方法提供并行性。
            // 强制要求为属性的键和值使用字符串。返回值是 Hashtable 调用 put 的结果。
            OutputStream fos = new FileOutputStream(fileName);
            props.setProperty(keyname, keyvalue);
            // 以适合使用 load 方法加载到 Properties 表中的格式，
            // 将此 Properties 表中的属性列表（键和元素对）写入输出流
            props.store(fos, "Update '" + keyname + "' value");
        } catch (IOException e) {
            System.err.println("属性文件更新错误");
        }
    }
    
    public boolean writeProperties(Map setting,String fileName) {       
    	OutputStream fos = null;
		try {
			fos = new FileOutputStream(fileName);
			
			Object[] b=setting.keySet().toArray();
	    	for(int i=0;i<b.length;i++)
	   		{
//	   	   System.out.println(b[i]);
//	   	   System.out.println(setting.get(b[i]));
//	   		   readValue(fileName,b[i].toString());
	    		Properties props = new Properties();
	    		
	            props.setProperty(b[i].toString(), setting.get(b[i]).toString());
	            // 以适合使用 load 方法加载到 Properties 表中的格式，
	            // 将此 Properties 表中的属性列表（键和元素对）写入输出流
	            props.store(fos, "Update '" + b[i].toString() + "' value");
//	   		   writeProperties(b[i].toString(), setting.get(b[i]).toString(),fileName);  
	    	}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}finally{
			
			if(fos != null)
				try {
					fos.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
					return false;
				}
		}
		
		return true;
    }
    
    /**
    * 更新properties文件的键值对
    * 如果该主键已经存在，更新该主键的值；
    * 如果该主键不存在，则插件一对键值。
    * @param keyname 键名
    * @param keyvalue 键值
    */
//    public void updateProperties(String keyname,String keyvalue) {
//        try {
//            props.load(new FileInputStream(profilepath));
//            // 调用 Hashtable 的方法 put，使用 getProperty 方法提供并行性。
//            // 强制要求为属性的键和值使用字符串。返回值是 Hashtable 调用 put 的结果。
//            OutputStream fos = new FileOutputStream(profilepath);           
//            props.setProperty(keyname, keyvalue);
//            // 以适合使用 load 方法加载到 Properties 表中的格式，
//            // 将此 Properties 表中的属性列表（键和元素对）写入输出流
//            props.store(fos, "Update '" + keyname + "' value");
//        } catch (IOException e) {
//            System.err.println("属性文件更新错误");
//        }
//    }
    
    @Override
	public JSONObject getSystemConfig(String fileName) {
		// TODO Auto-generated method stub
//		JSONObject j = new JSONObject();
//		;
		return read(fileName);
	}

    public JSONObject read(String fileName){
    	Properties pro = new Properties(); 
	    Reader reader = null;
	    JSONObject j = new JSONObject();
	    try { 
	    	    InputStream in = new FileInputStream(new File(fileName));
		        //由于配置文件格式为"UTF-8"，因此显示指明读取文件所使用的编码 
		        reader = new InputStreamReader(in, "UTF-8"); 
		        pro.load(reader);
		        
		        j.put("sys_ChineseName",pro.getProperty("sys_ChineseName"));
		        j.put("sys_EnglishName",pro.getProperty("sys_EnglishName"));
		        j.put("companyCode",pro.getProperty("companyCode"));
		        j.put("sentCode_EDI",pro.getProperty("sentCode_EDI"));
		        j.put("portCode",pro.getProperty("portCode"));
		        j.put("billSentLocation",pro.getProperty("billSentLocation"));
		        j.put("dollarAccount_Bank",pro.getProperty("dollarAccount_Bank"));
		        j.put("dollarAccount",pro.getProperty("dollarAccount"));
		        j.put("chineseAccount_Bank",pro.getProperty("chineseAccount_Bank"));
		        j.put("chineseAccount",pro.getProperty("chineseAccount"));
		        j.put("serviceNumberCompileScheme",pro.getProperty("serviceNumberCompileScheme"));
		        j.put("serviceNumberPrefix",pro.getProperty("serviceNumberPrefix"));
		        j.put("stampTax",pro.getProperty("stampTax"));
		        j.put("exchangeRate",pro.getProperty("exchangeRate"));
		        j.put("businessLicenseNumber",pro.getProperty("businessLicenseNumber"));
		        j.put("taxRegistrationNumber",pro.getProperty("taxRegistrationNumber"));
		        
		        j.put("vehicleSeasonPlan",pro.getProperty("vehicleSeasonPlan"));
		        j.put("vehicleYearPlan",pro.getProperty("vehicleYearPlan"));
		        j.put("oilRemind",pro.getProperty("oilRemind"));
		        j.put("hubRemind",pro.getProperty("hubRemind"));
		        j.put("compulsoryInsuranceTime",pro.getProperty("compulsoryInsuranceTime"));
		        j.put("businessInsuranceTime",pro.getProperty("businessInsuranceTime"));
		        j.put("carrierInsuranceTime",pro.getProperty("carrierInsuranceTime"));
		        j.put("driverQualificationExam",pro.getProperty("driverQualificationExam"));
		        j.put("driverLicenseExam",pro.getProperty("driverLicenseExam"));
		                
	    	} catch (IOException e) { 
	            // TODO Auto-generated catch block 
	            e.printStackTrace(); 
	          }
		return j; 
	        }

	@Override
	public boolean setSystemConfig(Map setting, String fileName) {
		
		
		if(this.writeProperties(setting, fileName)  && 
				this.updateCommonUtilConfig(setting))
			
			return true;
			
		
    	
    	return false;
	}
	
	private  boolean updateCommonUtilConfig(Map setting){
        //给常量类的属性赋值 
		Properties pro = new Properties();
        CommonUtil.sys_ChineseName=pro.getProperty("sys_ChineseName"); 
        CommonUtil.sys_EnglishName=pro.getProperty("sys_EnglishName"); 
        CommonUtil.companyCode=pro.getProperty("companyCode"); 
        CommonUtil.sentCode_EDI=pro.getProperty("sentCode_EDI"); 
        CommonUtil.portCode=pro.getProperty("portCode"); 
        CommonUtil.billSentLocation=pro.getProperty("billSentLocation");
        CommonUtil.dollarAccount_Bank=pro.getProperty("dollarAccount_Bank"); 
        CommonUtil.dollarAccount=pro.getProperty("dollarAccount"); 
        CommonUtil.chineseAccount_Bank=pro.getProperty("chineseAccount_Bank");
        CommonUtil.chineseAccount=pro.getProperty("chineseAccount");
        CommonUtil.serviceNumberCompileScheme=pro.getProperty("serviceNumberCompileScheme");
        CommonUtil.serviceNumberPrefix=pro.getProperty("serviceNumberPrefix");
        CommonUtil.stampTax=pro.getProperty("stampTax");
        CommonUtil.exchangeRate=pro.getProperty("exchangeRate");
        CommonUtil.businessLicenseNumber=pro.getProperty("businessLicenseNumber");
        CommonUtil.taxRegistrationNumber=pro.getProperty("taxRegistrationNumber");
        
        return true;
		
	}
	
}
