package com.mz3co.fleet.admin.service.impl;


import java.io.*;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.HashMap;
import java.util.Iterator;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import org.dom4j.Attribute;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.SAXReader;
import org.dom4j.io.XMLWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.service.EstaticService;
import com.mz3co.fleet.admin.service.XmlService;

@Service
public class XmlServiceImpl implements XmlService {

    @Autowired
    private EstaticService estaticService;

    @Override
    public void createXml(String fileName) {
        // TODO Auto-generated method stub
        try {
            Document document = DocumentHelper.createDocument();
            Element template = document.addElement("template");//添加文档根
        /* Element template = root.addElement("template"); //添加root的子节点 
         Element table = template.addElement("table");  
         Element code = template.addElement("code");*/

            OutputFormat format = OutputFormat.createPrettyPrint();
            format.setEncoding("UTF-8");//根据需要设置编码
            OutputStreamWriter ow = new OutputStreamWriter(new FileOutputStream(fileName), "UTF-8");
            XMLWriter writer = new XMLWriter(ow, format);
            writer.write(document); //输出到文件
            writer.close();
        } catch (IOException e) {
            // TODO Auto-generated catch block  
            e.printStackTrace();
        }
    }

    @Override
    public JSONArray parserXml(String fileName) {
        // TODO Auto-generated method stub
        JSONArray jsonArray = new JSONArray();
        try {
            JSONObject json = new JSONObject();
            HashMap<String, String> map = new HashMap<String, String>();
            SAXReader sax = new SAXReader();
            InputStreamReader isr = null;
            try {
                isr = new InputStreamReader(new FileInputStream(fileName), "UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                return null;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                
                return null;
            }
            Document xmlDoc = sax.read(isr);
            Element root = xmlDoc.getRootElement();//根节点

            Element table = root.element("table");
            Iterator it = table.elementIterator();
            StringBuffer names = new StringBuffer();
            StringBuffer fields = new StringBuffer();

            // Iterator it = root.elementIterator();
            while (it.hasNext()) {
                Element ele = (Element) it.next();

                if (ele.getName().equals("maintable")) {
                    Attribute name = ele.attribute("name");
                    Attribute description = ele.attribute("description");
                    map.put("name", name.getStringValue());
                    map.put("description", description.getStringValue());
                    Iterator its = ele.elementIterator();
                    while (its.hasNext()) {
                        Element node = (Element) its.next();
                        if ("column".equals(node.getName())) {
                            Attribute nam = node.attribute("name");
                            Attribute field = node.attribute("field");
                            names.append(nam.getStringValue());
                            names.append(",");
                            fields.append(field.getStringValue());
                            fields.append(",");
                        }

                    }
                    map.put("code", names.toString().substring(0, names.toString().length() - 1));
                    map.put("excelName", fields.toString().substring(0, fields.toString().length() - 1));


                    json.put("maintable", map);
                    jsonArray.add(json);
                    json.clear();
                    map.clear();
                    names.delete(0, names.toString().length());
                    fields.delete(0, fields.toString().length());
                }
                if (ele.getName().equals("subtable")) {
                    Attribute name = ele.attribute("name");
                    if ("".equals(name.getStringValue())) {
                        return jsonArray;
                    }
                    Attribute description = ele.attribute("description");
                    map.put("name", name.getStringValue());
                    map.put("description", description.getStringValue());
                    Iterator its = ele.elementIterator();
                    while (its.hasNext()) {
                        Element node = (Element) its.next();
                        if ("column".equals(node.getName())) {
                            Attribute nam = node.attribute("name");
                            Attribute field = node.attribute("field");
                            names.append(nam.getStringValue());
                            names.append(",");
                            fields.append(field.getStringValue());
                            fields.append(",");
                        }

                    }
                    map.put("code", names.toString().substring(0, names.toString().length() - 1));
                    map.put("excelName", fields.toString().substring(0, fields.toString().length() - 1));


                    json.put("subtable", map);
                    jsonArray.add(json);
                    json.clear();
                    map.clear();
                    names.delete(0, names.toString().length() - 1);
                    fields.delete(0, fields.toString().length() - 1);
                }
            }
        
        
        /*while(it.hasNext()){  
            Element template = (Element)it.next(); 
            Iterator its = template.elementIterator();
            while(its.hasNext()){ 
            	Element node = (Element)its.next();
            	if("sub".equals(node.getName()))
            		json.put("sub", node.getText());
            	if("table".equals(node.getName()))
            	     json.put("table", node.getText());
            	if("tableName".equals(node.getName()))
           	         json.put("tableName", node.getText());
            	if("code".equals(node.getName()))
            	    json.put("code", node.getText());
            	if("excelname".equals(node.getName()))
            	    json.put("excelname", node.getText());
            	 
                 	
            }
            jsonArray.add(json);   	
            json.clear();
              
        } */
        } catch (DocumentException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println(jsonArray);
        return jsonArray;


    }

    @Override
    public void addDataToXml(String fileName, String table, String tableName, String code, String excelname
            , String tablesub, String tableNamesub, String codesub, String excelnamesub) {
        // TODO Auto-generated method stub
        try {
            SAXReader sax = new SAXReader();
            Document xmlDoc = sax.read(new File(fileName));
            Element root = xmlDoc.getRootElement();//根节点
        
       /* Element template = root.addElement("template");//添加一个元素 
        Element psub = template.addElement("sub");
        psub.addText(sub);
        
        Element tab = template.addElement("table");
        tab.addText(table);
        Element tabName = template.addElement("tableName");
        tabName.addText(tableName);
        Element cod = template.addElement("code");
        cod.addText(code);
        Element nam = template.addElement("excelname");
        nam.addText(excelname);*/

            Element tabl = root.addElement("table");
            Connection conn = estaticService.getConnection();
            DatabaseMetaData dmd = (DatabaseMetaData) conn.getMetaData();
            String sqlType = null;


            Element maintable = tabl.addElement("maintable");
            maintable.addAttribute("name", table);
            maintable.addAttribute("description", tableName);

            String[] names = code.split(",");
            String[] fields = excelname.split(",");


            for (int i = 0; i < names.length; i++) {
                Element column = maintable.addElement("column");
                column.addAttribute("name", names[i]);
                column.addAttribute("field", fields[i]);


                ResultSet columnSet = dmd.getColumns(null, "%", table, "%");
                while (columnSet.next()) {
                    if (names[i].equals(columnSet.getString("COLUMN_NAME")))   //判断是不是要查的字段的Jdbc类型
                        sqlType = columnSet.getString("TYPE_NAME");
                }
                column.addAttribute("jdbcType", sqlType);
                column.addAttribute("notNull", "true");

            }

            if (tablesub != null) {
                Element subtable = tabl.addElement("subtable");
                subtable.addAttribute("name", tablesub);
                subtable.addAttribute("description", tableNamesub);
                String[] names2 = codesub.split(",");
                String[] fields2 = excelnamesub.split(",");


                for (int i = 0; i < names2.length; i++) {
                    Element column = subtable.addElement("column");
                    column.addAttribute("name", names2[i]);
                    column.addAttribute("field", fields2[i]);


                    ResultSet columnSet = dmd.getColumns(null, "%", tablesub, "%");

                    ResultSetMetaData data = columnSet.getMetaData();

                    while (columnSet.next()) {
                        if (names2[i].equals(columnSet.getString("COLUMN_NAME")))   //判断是不是要查的字段的Jdbc类型
                            sqlType = columnSet.getString("TYPE_NAME");
                    }
                    column.addAttribute("jdbcType", sqlType);
                    column.addAttribute("notNull", "true");

                }


            }


            OutputFormat format = OutputFormat.createPrettyPrint();
            OutputStreamWriter ow = new OutputStreamWriter(new FileOutputStream(fileName), "UTF-8");
            format.setEncoding("UTF-8");//根据需要设置编码
            XMLWriter writer = new XMLWriter(ow, format);
            writer.write(xmlDoc); //输出到文件
            writer.close();


        } catch (DocumentException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();

        } catch (IOException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

	/*public static void main(String[] args) { 
		XmlServiceImpl i=new XmlServiceImpl();
		i.parserXml("D:\\apache-tomcat-7.0.54\\webapps\\template\\template.xml");
	
	}*/
}
