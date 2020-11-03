package com.mz3co.fleet.admin.service.impl;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import net.sf.json.JSONObject;












import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.mz3co.fleet.admin.service.InsertDataService;
import com.mz3co.fleet.admin.util.ExcelReader;
import com.mz3co.fleet.dataaccess.dao.ContainerMapper;
import com.mz3co.fleet.dataaccess.model.Container;

@Service
public class InsertDataServiceImpl implements InsertDataService {


	@Autowired
	private ContainerMapper containerMapper;
	
	
	
	
	@Override
	public List<Container> insertData(MultipartFile clientFile,String tbName) throws IOException {
		
		 ExcelReader excelReader = new ExcelReader();
         java.io.InputStream is = clientFile.getInputStream();
         //String[] colName = excelReader.readExcelTitle(is);  
        // FileInputStream fs = newFileInputStream(is);   
         XSSFWorkbook   wb = new XSSFWorkbook(is);    
         XSSFSheet   sheet = wb.getSheetAt(0); 
         int rowNum = sheet.getLastRowNum();      
         XSSFRow    row = sheet.getRow(0);      
         int colNum = row.getPhysicalNumberOfCells();
         
         String []column ={"billNo","boxType","loadAddr","loadTime","remark","itemsNumber","ton","cube","vessel","voy"};
         List<Container> list=new ArrayList<Container>();
         
         
         for (int i = 1; i <= rowNum; i++) {
        	 JSONObject json =  new JSONObject();
       
             row = sheet.getRow(i);      
             int j = 0;      
             while (j<colNum) {         
        //     String   temp = excelReader.getStringCellValue(row.getCell(j)).trim();  
             String   temp = String.valueOf(row.getCell(j)).trim();  
         

                 //日期的特殊处理  
                /* if (colName[j].indexOf("date") != -1){  
                	 
                     temp = temp.substring(0, temp.length()-2);  
                     //excel是以1990年为基数的，而java中的date是以1970年为基数的。所以要扣除差 25569天  
                     Date d = new Date((Long.valueOf(temp) - 25569) * 24 * 3600 * 1000);  
                     DateFormat formater = new SimpleDateFormat("yyyy-MM-dd");  
                     temp = "'" + formater.format(d) + "'";  
                 }  
                 */
                 json.put(column[j], temp);
    
                 j ++;      
             }
             
           Container container =  (Container) JSONObject.toBean(json,Container.class);
           
           list.add(container);
             
         }
		 return list; 
	}
	
	
	/*
public Connection getConnection()throws Exception {
		
		WebApplicationContext webApplicationContext = ContextLoader.getCurrentWebApplicationContext(); 
		ServletContext context = webApplicationContext.getServletContext();
		
		WebApplicationContext wac = WebApplicationContextUtils.getRequiredWebApplicationContext(context);
		
		DataSource ds=(DataSource)wac.getBean("dataSource") ;
		return DataSourceUtils.getConnection(ds );
	}
	@SuppressWarnings("deprecation")
	public String insertData(MultipartFile clientFile,String tbName,Connection conn) {
		
		try {  
            
            //casilin:插入数据，先从excel中读取数据  
			String src=request.getParameter("src");
			String s=src.replace("\\", "/");
            java.io.InputStream is = new FileInputStream(s);  
            ExcelReader excelReader = new ExcelReader();
            java.io.InputStream is = clientFile.getInputStream();
            String[] colName = excelReader.readExcelTitle(is);  
          
            //开始建立插入的sql语句,每一次插入的开头都是不变的,都是字段名  
            StringBuffer sqlBegin = new StringBuffer("insert into " + tbName + "(");  
            //获取字段名，并添加入sql语句中  
            for (int i = 0; i < colName.length; i ++){  
            	
            	String tilName=excelReader.exchangeExcelTitle(colName[i]);
                sqlBegin.append(tilName);
                if (i != colName.length -1&&colName[i]!="") {  
                    sqlBegin.append(","); 
                } 
                else sqlBegin.append("");
            } 
            
       
            sqlBegin.append(",DEL_STATUS,BUSINESS_ID) values(");  
            is.close();  
              
            //下面读取字段内容  
         //   is = new FileInputStream(s); 
            is =clientFile.getInputStream();
            POIFSFileSystem fs = new POIFSFileSystem(is);   
            HSSFWorkbook   wb = new HSSFWorkbook(fs);    
            HSSFSheet   sheet = wb.getSheetAt(0);  
                  
            //得到总行数      
            int rowNum = sheet.getLastRowNum();      
            HSSFRow    row = sheet.getRow(0);      
            int colNum = row.getPhysicalNumberOfCells();      
            //正文内容应该从第二行开始,第一行为表头的标题      
            String sql = new String(sqlBegin);  
            String temp;  
            for (int i = 1; i <= rowNum; i++) {      
                row = sheet.getRow(i);      
                int j = 0;      
                while (j<colNum) {         
                    temp = excelReader.getStringCellValue(row.getCell((short) j)).trim();  
                      
                    //日期的特殊处理  
                    if (colName[j].indexOf("date") != -1){  
                        temp = temp.substring(0, temp.length()-2);  
                        //excel是以1990年为基数的，而java中的date是以1970年为基数的。所以要扣除差 25569天  
                        Date d = new Date((Long.valueOf(temp) - 25569) * 24 * 3600 * 1000);  
                        DateFormat formater = new SimpleDateFormat("yyyy-MM-dd");  
                        temp = "'" + formater.format(d) + "'";  
                    }  
                      
                    sql = sql + temp;  
                    if (j != colNum-1&&colName[j]!=""){  
                        sql = sql + ",";  
                    }
                    else sqlBegin.append("");
                    j ++;      
                }  
                
                sql = sql +","+0+","+getNextBusinessId().toString()+ ")";  
                System.out.println(sql.toString());  
                PreparedStatement ps = conn.prepareStatement(sql.toString());  
                ps.execute();  
                ps.close();  
                sql = "";  
                sql = sqlBegin.toString();  
            }  
           
        }  catch (FileNotFoundException e) {  
            
            //e.printStackTrace();
        	 return "";
        }  catch (IOException e) {      
           // e.printStackTrace();
        	 return "";
        } catch (SQLException e) {            
            //e.printStackTrace(); 
        	 return "";
        } 
		   return "success"; 
    } */
	/*protected BigDecimal getNextBusinessId(){
		 java.util.Date today=new java.util.Date();
		 SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
		 String todayString = formatter.format(today);
		 System.out.println(todayString);	
		 String start=todayString+"0001";
		 BigDecimal bid=containerMapper.selectMaxBusinessId();
		 BigDecimal nextBid;
		 if(bid!=null && bid.toString().compareTo(start)>=0)
			 nextBid=bid.add(new BigDecimal("1"));
		 else
			 nextBid=new BigDecimal(start);
		return nextBid;
	}
	*/
	
	
	
	
	
	
	}


