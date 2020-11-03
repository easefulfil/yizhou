package com.mz3co.fleet.admin.service;

import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;

import com.mz3co.fleet.admin.service.impl.ExcelService;

import jxl.Workbook;
import jxl.format.Alignment;
import jxl.format.Border;
import jxl.format.BorderLineStyle;
import jxl.format.Colour;
import jxl.format.ScriptStyle;
import jxl.format.UnderlineStyle;

import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableFont;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

public class ExcelJson2 {
	// public static void main(String[] args) {
	// createExcel(null, null);
	// }
	@SuppressWarnings("unchecked")
	// 创建excel文件函数
	// src为待保存的文件路径,json为待保存的json数据
	public static JSONObject createExcel(OutputStream outputStream, JSONObject json,String filename) {
		JSONObject result = new JSONObject(); // 用来反馈函数调用结果
		try {
			// 新建文件
			// File file = new File(src);
			// file.createNewFile();

			// OutputStream outputStream = new FileOutputStream(file);// 创建工作薄
			WritableWorkbook writableWorkbook = Workbook.createWorkbook(outputStream);
			WritableSheet sheet = writableWorkbook.createSheet("First sheet", 0);// 创建新的一页

			JSONArray jsonArray = json.getJSONArray("data");// 得到data对应的JSONArray
			Label label; // 单元格对象
			int column = 0; // 列数计数

			// JSONObject first = jsonArray.getJSONObject(0);
			// Iterator<String> iterator = first.keys(); // 得到第一项的key集合
			// while (iterator.hasNext()) { // 遍历key集合
			// String key = (String) iterator.next(); // 得到key
			// label = new Label(column++, 0, key); //
			// 第一个参数是单元格所在列,第二个参数是单元格所在行,第三个参数是值
			// sheet.addCell(label); // 将单元格加到页
			// }
			//
			// for (int i = 0; i < jsonArray.size(); i++) {
			// JSONObject item = jsonArray.getJSONObject(i); // 得到数组的每项
			// iterator = item.keys(); // 得到key集合
			// column = 0;// 从第0列开始放
			// while (iterator.hasNext()) {
			// String key = iterator.next(); // 得到key
			// String value = item.getString(key); // 得到key对应的value
			// label = new Label(column++, (i + 1), value); //
			// 第一个参数是单元格所在列,第二个参数是单元格所在行,第三个参数是值
			// sheet.addCell(label); // 将单元格加到页
			// }
			// }
			// 将第一行信息加到页中。如：姓名、年龄、性别
			JSONObject first = jsonArray.getJSONObject(0);
			Iterator<String> iterator = first.keys(); // 得到第一项的key集合
			Label labelHeader = new Label(0, 0, filename);
			WritableFont titleWf = new WritableFont(WritableFont.createFont("仿宋_GB2312"), // 字体
					15, // WritableFont.DEFAULT_POINT_SIZE, // 字号
					WritableFont.NO_BOLD, // 粗体
					false, // 斜体
					UnderlineStyle.NO_UNDERLINE, // 下划线
					Colour.BLACK, // 字体颜色
					ScriptStyle.NORMAL_SCRIPT);
			WritableCellFormat wcf = new WritableCellFormat(titleWf);
			wcf.setBackground(Colour.WHITE);// 设置单元格的背景颜色
			wcf.setAlignment(Alignment.CENTRE); // 设置对齐方式
			// wcf.setBorder(Border.ALL, BorderLineStyle.THICK); // 添加边框
			labelHeader.setCellFormat(wcf);
			String[]array=new String[]{"车号","驾驶员","日期","地址","大红鹰","香烟省内","香烟省外","其他","总计","单价","系统工资"};
			
			for(int i=0;i<array.length;i++) { // 遍历key集合
				String key = array[i]; // 得到key
				label = new Label(column++, 1, key); // 第一个参数是单元格所在列,第二个参数是单元格所在行,第三个参数是值
			
				sheet.addCell(label); // 将单元格加到页
				sheet.setColumnView(column-1, 11);//设置列宽
			}
			sheet.mergeCells(0, 0, column -1, 0); // 合并单元格
			sheet.addCell(labelHeader);
			
		
			// 遍历jsonArray
			for (int i = 0; i < jsonArray.size(); i++) {
				JSONObject item = jsonArray.getJSONObject(i); // 得到数组的每项
				iterator = item.keys(); // 得到key集合
				column = 0;// 从第0列开始放
				while (iterator.hasNext()) {
					String key = iterator.next(); // 得到key
					String value = item.getString(key); // 得到key对应的value
					label = new Label(column++, (i + 2), value); // 第一个参数是单元格所在列,第二个参数是单元格所在行,第三个参数是值
					sheet.addCell(label); // 将单元格加到页
				}
			}
			writableWorkbook.write(); // 加入到文件中
			writableWorkbook.close(); // 关闭文件，释放资源
		} catch (Exception e) {
			result.put("result", "failed"); // 将调用该函数的结果返回
			result.put("reason", e.getMessage()); // 将调用该函数失败的原因返回
			return result;
		}
		result.put("result", "successed");
		return result;
	}
}
