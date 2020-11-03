package com.mz3co.fleet.admin.service.impl;

/**
 * 各类 excecl 报表service层
 */

import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.excelMapper.ContainerECIMapper;
import com.mz3co.fleet.admin.excelMapper.ContainerEMapper;
import com.mz3co.fleet.admin.excelMapper.ContainerEProfitMapper;
import com.mz3co.fleet.admin.excelMapper.VehicleEMapper;
import com.mz3co.fleet.admin.excelModel.ContainerE;
import com.mz3co.fleet.admin.excelModel.ContainerE2;
import com.mz3co.fleet.admin.excelModel.ContainerECIDTO;
import com.mz3co.fleet.admin.excelModel.ContainerEProfitDTO;
import com.mz3co.fleet.admin.excelModel.VehicleE;
import com.mz3co.fleet.admin.excelModel.VehicleEDTO;
import com.mz3co.fleet.admin.util.ExcelUtils;
import com.mz3co.fleet.dataaccess.dao.ContactMapper;
import com.mz3co.fleet.dataaccess.dao.ContainerMapper;
import com.mz3co.fleet.dataaccess.dao.CostsMapper;
import com.mz3co.fleet.dataaccess.dao.VehicleMapper;

import net.sf.json.JSONArray;

import oracle.jdbc.driver.OracleTypes;

@Service
public class ExcelService {

	@Autowired
	private ContainerMapper containerMapper;
	@Autowired
	private VehicleMapper vehicleMapper;
	@Autowired
	private ContactMapper contactMapper;
	@Autowired
	private CostsMapper costsMapper;
	@Autowired
	private ContainerEMapper containerEMapper;
	@Autowired
	private ContainerECIMapper containerECIMapper;
	@Autowired
	private ContainerEProfitMapper containerEProfitMapper;
	@Autowired
	VehicleEMapper vehicleEMapper;

	@Autowired
	DataSource dataSource;

	public JSONArray test(String timeStart, String timeEnd,String businessType,String costsBusiness_Type,String vehicleBelong,String vehicleBelongTable,String clientIdField,String clientId,String checkStatus) {
		List result = new ArrayList();
		Connection conn = null;
		;
		CallableStatement cstmt = null;
		;
	
		ResultSet rs = null;
		
		try {
			
			conn = dataSource.getConnection();
			

			cstmt = conn.prepareCall("{ call sp_vehicle(?,?,?,?,?,?,?,?,?,?)}");

			cstmt.registerOutParameter(1, OracleTypes.CURSOR);
			cstmt.setString(2,timeStart);
			cstmt.setString(3,timeEnd);
			cstmt.setString(4,businessType);
			cstmt.setString(5,costsBusiness_Type);
			cstmt.setString(6,vehicleBelong);
			cstmt.setString(7,vehicleBelongTable);
			cstmt.setString(8,clientIdField);
			cstmt.setString(9,clientId);
			cstmt.setString(10,checkStatus);
			cstmt.execute();
			
			rs = (ResultSet) cstmt.getObject(1);
			ResultSetMetaData metaData = rs.getMetaData();
//			if(metaData==null){
//			 for(int i=1; i<=metaData.getColumnCount(); i++) {
//			 //得到当前列的列名
//			 String name = metaData.getColumnName(i);
//			 //得到当前列的值
//			 System.out.println(metaData.getColumnName(i));
//			 System.out.println("--------------------------------");
//			 }
			int number=metaData.getColumnCount();
			double[] arr=new double[number+3];
			String [] strArray = new String [number+1];
			
			
			if(rs.next()) {
				Map map = new LinkedHashMap<>();
				double sum1 = 0;
				double sum2 = 0;
				for (int i = 1; i <= number; i++) {
					
					// 得到当前列的列名
					String name = metaData.getColumnName(i);
					// 得到当前列的值
					String value = rs.getString(i);
					strArray[i]=metaData.getColumnName(i);
					if(i>3){
						arr[i]+=Double.parseDouble(value);
					}
					if (name.equals("VEHICLE_NO")) {
						map.put("车号", value);
					} else if (name.equals("SELF_CODE")) {
						map.put("自编号", value);
					} else if (name.equals("DRIVER_NAME")) {
						map.put("驾驶员", value);
					} else if (name.equals("HUIHUO")) {
						map.put("回货费", value);
					} else if (name.contains("带货费")) {
						sum1 = sum1 + Double.parseDouble(value);
						if(!"带货费".equals(name))
							name = name.replace("带货费", "带货费0.");
						map.put(name, value);
					} else if (name.contains("工资")) {
						sum2 = sum2 + Double.parseDouble(value);
						BigDecimal   b   =   new   BigDecimal(sum1);
						double   f   =   b.setScale(2,   BigDecimal.ROUND_HALF_UP).doubleValue();
						map.put("产值总计", f);
						
						if(!"工资".equals(name))
							name = name.replace("工资", "工资0.");
						map.put(name, value);
						if (i == number) {
							BigDecimal   b2   =   new   BigDecimal(sum2);
							double   f2   =   b2.setScale(2,   BigDecimal.ROUND_HALF_UP).doubleValue();
							map.put("工资总计", f2);
						}
						
					}

				}
				result.add(map);
				arr[number+1]+=sum1;
				arr[number+2]+=sum2;
				
			}
			
			else{
				return null;
			}
			while (rs.next()) {
				Map map = new LinkedHashMap<>();
				double sum1 = 0;
				double sum2 = 0;
				for (int i = 1; i <= number; i++) {

					// 得到当前列的列名
					String name = metaData.getColumnName(i);
					// 得到当前列的值
					String value = rs.getString(i);
					if(i>3){
						arr[i]+=Double.parseDouble(value);
					}
					if (name.equals("VEHICLE_NO")) {
						map.put("车号", value);
					}else if (name.equals("SELF_CODE")) {
						map.put("自编号", value);
					} else if (name.equals("DRIVER_NAME")) {
						map.put("驾驶员", value);
					} else if (name.equals("HUIHUO")) {
						map.put("回货费", value);
					} else if (name.contains("带货费")) {
						sum1 = sum1 + Double.parseDouble(value);
						if(!"带货费".equals(name))
							name = name.replace("带货费", "带货费0.");
						map.put(name, value);
					} else if (name.contains("工资")) {
						sum2 = sum2 + Double.parseDouble(value);
						BigDecimal   b   =   new   BigDecimal(sum1);
						double   f   =   b.setScale(2,   BigDecimal.ROUND_HALF_UP).doubleValue();
						map.put("产值总计", f);
						if(!"工资".equals(name)) 
							name = name.replace("工资", "工资0.");
						map.put(name, value);
						if (i == number) {
							BigDecimal   b2   =   new   BigDecimal(sum2);
							double   f2   =   b2.setScale(2,   BigDecimal.ROUND_HALF_UP).doubleValue();
							map.put("工资总计", f2);
						}
					}

				}
				arr[number+1]+=sum1;
				arr[number+2]+=sum2;
				result.add(map);	
				}
			//最后一行
			Map map1 = new LinkedHashMap<>();
			for (int i = 1; i <= number; i++) {

				// 得到当前列的列名
				String name = strArray[i];
				
				
				if (name.equals("VEHICLE_NO")) {
					map1.put("车号", "总计");
				} else if (name.equals("SELF_CODE")) {
					map1.put("自编号", "---");
				}else if (name.equals("DRIVER_NAME")) {
					map1.put("驾驶员", "---");
				} else if (name.equals("HUIHUO")) {
					BigDecimal   b1   =   new   BigDecimal(arr[i]); 
					double   f1   =   b1.setScale(2,   BigDecimal.ROUND_HALF_UP).doubleValue();  
					map1.put("回货费", f1);
				}else if (name.contains("带货费")){
					if(!"带货费".equals(name))
						name = name.replace("带货费", "带货费0.");
					BigDecimal   b2   =   new   BigDecimal(arr[i]);
					double   f2   =   b2.setScale(2,   BigDecimal.ROUND_HALF_UP).doubleValue();  
					map1.put(name, f2);
				}else if (name.contains("工资")){
					BigDecimal   b3   =   new   BigDecimal(arr[number+1]);
					double   f3   =   b3.setScale(2,   BigDecimal.ROUND_HALF_UP).doubleValue();
					map1.put("产值总计", f3);
					if(!"工资".equals(name)) 
						name = name.replace("工资", "工资0.");
					BigDecimal   b4   =   new   BigDecimal(arr[i]);
					double   f4   =   b4.setScale(2,   BigDecimal.ROUND_HALF_UP).doubleValue();
					map1.put(name, f4);
					if (i == number) {
						BigDecimal   b5   =   new   BigDecimal(arr[number+2]);
						double   f5   =   b5.setScale(2,   BigDecimal.ROUND_HALF_UP).doubleValue();
						map1.put("工资总计", f5);
					}
				}
				
				}
			result.add(map1);
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {

			try {
				if (rs != null)
					rs.close();

				if (cstmt != null)
					cstmt.close();

				if (conn != null)
					conn.close();

			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}
		JSONArray array = JSONArray.fromObject(result);
//		System.out.println(array);
		return array;
		

	
	}

	// 拖卡 收付 带货费
	public HSSFWorkbook getContainer(String clientId, String timeStart, String timeEnd, String inOrOut, String check,
			String fileName, String businessType, String config) {

		// BigDecimal sum = new BigDecimal(0);
		

		List<ContainerE> dlist = containerEMapper.getContainerE(timeStart, timeEnd, clientId, inOrOut, check,
				businessType);
//		System.out.println(dlist);
		if (dlist.size() == 0) {
			return null;
		}

		// //根据日期进行排序
		// Collections.sort(dlist, new Comparator<ContainerE>() {
		// public int compare(ContainerE arg0, ContainerE arg1) {
		// return arg0.getStartTime().compareTo(arg1.getStartTime());
		// }
		// });

		// 添加合计信息
		this.setContainerETotal(dlist);

		// ContainerE.sum = sum;

		ContainerE.head = fileName;
		HSSFWorkbook wb = null;
		try {
			wb = ExcelUtils.excelTpls(dlist, config);
		} catch (Exception e) {
			System.out.println("生成excel错误");
			e.printStackTrace();
		}
		return wb;
	}
	public JSONArray getContainer2(String clientId, String timeStart, String timeEnd) {

		// BigDecimal sum = new BigDecimal(0);
		
		JSONArray array = new JSONArray(); 
		List<ContainerE2> dlist = new ArrayList<ContainerE2>();
	
		 dlist = containerEMapper.getContainerE2(timeStart, timeEnd,clientId);
		 double sum=0;
		 double sumDhy=0;
		 double sumZysn=0;
		 double sumZysw=0;
		 double sumOther=0;
		 double sumZj=0;
		 double sumSalary=0;
		if (dlist.size() == 0) {
			return null;
		}else{
			for(int i = 0; i < dlist.size(); i++)  
	        {  
	         sum=Double.parseDouble(dlist.get(i).getE_dahongying())+Double.parseDouble(dlist.get(i).getF_xiangyanshengnei())+
	        		 Double.parseDouble(dlist.get(i).getG_xiangyanshengwai())+Double.parseDouble(dlist.get(i).getH_other());
	        dlist.get(i).setI_sum(sum);
	        sumDhy+=Double.parseDouble(dlist.get(i).getE_dahongying());
	        sumZysn+=Double.parseDouble(dlist.get(i).getF_xiangyanshengnei());
	        sumZysw+= Double.parseDouble(dlist.get(i).getG_xiangyanshengwai());
	        sumOther+=Double.parseDouble(dlist.get(i).getH_other());
	        sumZj+=sum;
	        sumSalary+=Double.parseDouble(dlist.get(i).getK_salary());
	        }  
//			Collection<ContainerE2> array2=[];
//			//			[vehicleNo=浙B0A383, driver=程小柒, startTime=2016-08-02 00:00:00, address=乔司--无锡, dahongying=0, xiangyanshengnei=0, xiangyanshengwai=3398.15, other=0, carryRate=0.73, salary=0]
//			dlist.add(ContainerE2 array2);
			ContainerE2 containerE2=new ContainerE2();
			containerE2.setA_vehicleNo("总计");
			containerE2.setB_driver("  ---");
			containerE2.setC_startTime("  ---");
			containerE2.setD_address("  ---");
			BigDecimal   b1   =   new   BigDecimal(sumDhy);
			double   f1   =   b1.setScale(2,   BigDecimal.ROUND_HALF_UP).doubleValue();
			containerE2.setE_dahongying(f1+"");
			BigDecimal   b2   =   new   BigDecimal(sumZysn);
			double   f2   =   b2.setScale(2,   BigDecimal.ROUND_HALF_UP).doubleValue();
			containerE2.setF_xiangyanshengnei(f2+"");
			BigDecimal   b3   =   new   BigDecimal(sumZysw);
			double   f3   =   b3.setScale(2,   BigDecimal.ROUND_HALF_UP).doubleValue();
			containerE2.setG_xiangyanshengwai(f3+"");
			BigDecimal   b4   =   new   BigDecimal(sumOther);
			double   f4   =   b4.setScale(2,   BigDecimal.ROUND_HALF_UP).doubleValue();
			containerE2.setH_other(f4+"");
			BigDecimal   b5   =   new   BigDecimal(sumZj);
			double   f5   =   b5.setScale(2,   BigDecimal.ROUND_HALF_UP).doubleValue();
			containerE2.setI_sum(f5);
			containerE2.setJ_carryRate("  ---");
			BigDecimal   b6   =   new   BigDecimal(sumSalary);
			double   f6   =   b6.setScale(2,   BigDecimal.ROUND_HALF_UP).doubleValue();
			containerE2.setK_salary(f6+"");
			dlist.add(containerE2);
			array = JSONArray.fromObject(dlist);
//			System.out.println(array);
			return array;
		}	
	}

	private void setContainerETotal(List<ContainerE> dlist) {
		// 设置合计
		ContainerE ceTotal = new ContainerE();
		ceTotal.setStartTime("合计");
		ceTotal.setMoney("0");

		DecimalFormat df = new DecimalFormat("#0.00");

		for (ContainerE e : dlist) {
			if (!StringUtils.isEmpty(e.getMoney()))
				ceTotal.setMoney(
						Double.toString(Double.parseDouble(ceTotal.getMoney()) + Double.parseDouble(e.getMoney())));
			// sum = sum.add(new BigDecimal(e.getMoney()));
		}

		ceTotal.setMoney(df.format(Double.parseDouble(ceTotal.getMoney())));
		dlist.add(ceTotal);

	}

	// 带货 收,付
	public HSSFWorkbook getContainerC(String clientId, String timeStart, String timeEnd, String inOrOut, String check,
			String filename, String businessType, String config) {

		List<ContainerECIDTO> dtoList = containerECIMapper.getContainerECI(timeStart, timeEnd, clientId, inOrOut, check,
				businessType);
		
		if (dtoList == null || dtoList.size() == 0)
			return null;

		// //根据日期进行排序
		// Collections.sort(dtoList, new Comparator<ContainerECIDTO>() {
		// public int compare(ContainerECIDTO arg0, ContainerECIDTO arg1) {
		// return arg0.getStartTime().compareTo(arg1.getStartTime());
		// }
		// });

		// 添加合计信息
		this.setContainerECIDTOTotal(dtoList);

		ContainerECIDTO.head = filename;
		HSSFWorkbook wb = null;
		try {
			wb = ExcelUtils.excelTpls(dtoList, config);
		} catch (Exception e) {
			System.out.println("生成excel错误");
			e.printStackTrace();
		}
		return wb;

	}

	/**
	 * 添加 带货 应收 合计
	 * 
	 * @param dtoList
	 */
	private void setContainerECIDTOTotal(List<ContainerECIDTO> dtoList) {
		// 设置合计
		ContainerECIDTO ceTotal = new ContainerECIDTO();
		ceTotal.setStartTime("合计");
		ceTotal.setLoadMoney("0");
		ceTotal.setCarryMoney("0");
		ceTotal.setTotalMoney("0");

		for (ContainerECIDTO e : dtoList) {
			if (!StringUtils.isEmpty(e.getLoadMoney()))
				ceTotal.setLoadMoney(Double
						.toString(Double.parseDouble(ceTotal.getLoadMoney()) + Double.parseDouble(e.getLoadMoney())));

			if (!StringUtils.isEmpty(e.getCarryMoney()))
				ceTotal.setCarryMoney(Double
						.toString(Double.parseDouble(ceTotal.getCarryMoney()) + Double.parseDouble(e.getCarryMoney())));

			if (!StringUtils.isEmpty(e.getTotalMoney()))
				ceTotal.setTotalMoney(Double
						.toString(Double.parseDouble(ceTotal.getTotalMoney()) + Double.parseDouble(e.getTotalMoney())));
			// sum = sum.add(new BigDecimal(e.getMoney()));
		}
		DecimalFormat df = new DecimalFormat("#0.000");

		ceTotal.setLoadMoney(df.format(Double.parseDouble(ceTotal.getLoadMoney())));
		ceTotal.setCarryMoney(df.format(Double.parseDouble(ceTotal.getCarryMoney())));
		ceTotal.setTotalMoney(df.format(Double.parseDouble(ceTotal.getTotalMoney())));
		dtoList.add(ceTotal);
	}

	/**
	 * 生成集卡 托卡核算利率
	 */
	public HSSFWorkbook getContainerProfit(String clientId, String timeStart, String timeEnd, String check,
			String businessType, String filename) {

		List<ContainerEProfitDTO> dtoList = null;
		String config = "";
		if ("拖卡".equals(businessType)) {
			dtoList = containerEProfitMapper.getContainerEProfit(timeStart, timeEnd, check, clientId, "container");

			config = "excelTpls/containerE_A";
		}

		if ("带货".equals(businessType)) {
			dtoList = containerEProfitMapper.getContainerEProfit_Carry(timeStart, timeEnd, check, clientId,
					"containerCarry");
			config = "excelTpls/containerE_A_CARRY";
		}

		if (dtoList == null || dtoList.size() == 0)
			return null;

		// 将费用的null 设为0
		dtoList = this._setNullTo0(dtoList);

		// //根据日期进行排序
		// Collections.sort(dtoList, new Comparator<ContainerEProfitDTO>() {
		// public int compare(ContainerEProfitDTO arg0, ContainerEProfitDTO
		// arg1) {
		// return arg0.getStartTime().compareTo(arg1.getStartTime());
		// }
		// });
		//
		if (dtoList.size() > 0)
			this.setContainerProfitTotal(dtoList);

		ContainerEProfitDTO.head = filename;
		HSSFWorkbook wb = null;
		try {
			wb = ExcelUtils.excelTpls(dtoList, config);
		} catch (Exception e) {
			System.out.println("生成excel错误");
			e.printStackTrace();
		}
		return wb;
	}

	/**
	 * /将费用的null 设为0
	 * 
	 * @param dtoList
	 * @return
	 */
	private List<ContainerEProfitDTO> _setNullTo0(List<ContainerEProfitDTO> dtoList) {

		List<ContainerEProfitDTO> eDtoList = new ArrayList<ContainerEProfitDTO>();

		for (ContainerEProfitDTO dto : dtoList) {

			ContainerEProfitDTO eDto = new ContainerEProfitDTO();

			try {
				BeanUtils.copyProperties(eDto, dto);
			} catch (IllegalAccessException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (InvocationTargetException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			eDto.setInMoney(dto.getInMoney() == null ? "0" : dto.getInMoney());
			eDto.setOutMoney(dto.getOutMoney() == null ? "0" : dto.getOutMoney());
			eDto.setProfit(dto.getProfit() == null ? "0" : dto.getProfit());

			eDtoList.add(eDto);
		}

		return eDtoList;

	}

	private void setContainerProfitTotal(List<ContainerEProfitDTO> dtoList) {

		ContainerEProfitDTO dtoTotal = new ContainerEProfitDTO();
		dtoTotal.setBusinessId("合计");
		dtoTotal.setInMoney("0");
		dtoTotal.setOutMoney("0");
		dtoTotal.setProfit("0");

		for (ContainerEProfitDTO dto : dtoList) {

			dtoTotal.setInMoney(
					Double.toString(Double.parseDouble(dtoTotal.getInMoney()) + Double.parseDouble(dto.getInMoney())));
			dtoTotal.setOutMoney(Double
					.toString(Double.parseDouble(dtoTotal.getOutMoney()) + Double.parseDouble(dto.getOutMoney())));
			dtoTotal.setProfit(
					Double.toString(Double.parseDouble(dtoTotal.getProfit()) + Double.parseDouble(dto.getProfit())));
		}

		DecimalFormat df = new DecimalFormat("#0.000");

		dtoTotal.setInMoney(df.format(Double.parseDouble(dtoTotal.getInMoney())));
		dtoTotal.setOutMoney(df.format(Double.parseDouble(dtoTotal.getOutMoney())));
		dtoTotal.setProfit(df.format(Double.parseDouble(dtoTotal.getProfit())));

		dtoList.add(dtoTotal);
	}

	public HSSFWorkbook getVehicle(String vehicleBelong, String timeStart, String timeEnd, String check,
			String business, String filename, String config) {

		BigDecimal sum = new BigDecimal(0);

		String isJK = "";
		String isXC = "";
		String isSH = "";
		String isLC = "";
		String isWHP = "";

		if (StringUtils.isEmpty(business))
			;
		else { // 业务类型，“container”，“van”，“bulkvehicle”，“frozenvehicle”，“danvehicle”
			if (business.contains("container"))
				isJK = "是";
			if (business.contains("van"))
				isXC = "是";
			if (business.contains("bulkvehicle"))
				isSH = "是";
			if (business.contains("frozenvehicle"))
				isLC = "是";
			if (business.contains("danvehicle"))
				isWHP = "是";
		}

		List<VehicleE> dlist = vehicleEMapper.getVehicleE(timeStart, timeEnd, vehicleBelong, check, business, isJK,
				isXC, isSH, isLC, isWHP);

		// System.out.println(dlist);
		// JSONArray array=JSONArray.fromObject(dlist);
		// System.out.println(array);

		if (dlist == null || dlist.size() == 0)
			return null;

		// 设置合计
		this.setVehicleTotalCost(dlist);

		VehicleE.sum = sum;
		VehicleE.head = filename;
		HSSFWorkbook wb = null;

		try {

			wb = ExcelUtils.excelTpls2(dlist, config);

		} catch (Exception e) {
			System.out.println("生成excel错误");
			e.printStackTrace();
		}
		return wb;
	}

	// public HSSFWorkbook willdel_getVehicle(String vehicleBelong, String
	// timeStart,
	// String timeEnd, String filename, String config) {
	//
	// BigDecimal sum = new BigDecimal(0);
	// List<VehicleE> dlist = _vehicleDTO2E("", vehicleBelong, timeStart,
	// timeEnd);
	//
	// VehicleE.sum = sum;
	// VehicleE.head = filename;
	// HSSFWorkbook wb = null;
	//
	// try {
	//
	// wb = ExcelUtils.excelTpls2(dlist, config);
	//
	// } catch (Exception e) {
	// System.out.println("生成excel错误");
	// e.printStackTrace();
	// }
	// return wb;
	// }

	// // 传入参数 vehicleType container van bulkVehicle frezonVehicle danVehicle
	// private List<VehicleE> _vehicleDTO2E(String cname, String vehicleBelong,
	// String startDate, String endDate) {
	// List<VehicleE> result = null;
	// List<VehicleEDTO> vehicleEDTO = vehicleEMapper.getVehicleE(startDate,
	// endDate, vehicleBelong);
	//
	// result = listToMap(vehicleEDTO);
	//
	// // 设置合计
	// this.setVehicleTotalCost(result);
	//
	//
	// return result;
	// }

	// // 传入参数 vehicleType container van bulkVehicle frezonVehicle danVehicle
	// private List<VehicleE> willdel_vehicleDTO2E(String cname, String
	// vehicleBelong,
	// String startDate, String endDate) {
	// List<VehicleE> result = null;
	// List<VehicleEDTO> vehicleEDTO = vehicleEMapper.getVehicleE(startDate,
	// endDate, vehicleBelong);
	//
	// result = listToMap(vehicleEDTO);
	//
	// // 设置合计
	// this.setVehicleTotalCost(result);
	//
	//
	// return result;
	// }

	private List<VehicleE> listToMap(List<VehicleEDTO> list) {
		Map<String, Map<String, Double>> map = new HashMap<String, Map<String, Double>>();
		List<VehicleE> result = new ArrayList<VehicleE>();
		for (VehicleEDTO vehicleEDTO : list) {
			if (map.containsKey(vehicleEDTO.getVehicleNo())) {
				Map<String, Double> inMap = map.get(vehicleEDTO.getVehicleNo());
				if (inMap.containsKey(vehicleEDTO.getCostName())) {
					inMap.put(vehicleEDTO.getCostName(),
							inMap.get(vehicleEDTO.getCostName()) + Double.valueOf(vehicleEDTO.getMoney()));
				} else
					inMap.put(vehicleEDTO.getCostName(), Double.valueOf(vehicleEDTO.getMoney()));
			} else {
				Map<String, Double> inMap = new HashMap<String, Double>();
				inMap.put(vehicleEDTO.getCostName(), Double.valueOf(vehicleEDTO.getMoney()));
				map.put(vehicleEDTO.getVehicleNo(), inMap);
			}

		}

		// 根据车牌 对费用进行排序
		List<Map.Entry<String, Map<String, Double>>> vehicleElist = new ArrayList<Map.Entry<String, Map<String, Double>>>(
				map.entrySet());

		// 排序
		Collections.sort(vehicleElist, new Comparator<Map.Entry<String, Map<String, Double>>>() {
			public int compare(Map.Entry<String, Map<String, Double>> o1, Map.Entry<String, Map<String, Double>> o2) {
				// return (o2.getValue() - o1.getValue());
				return o1.getKey().compareTo(o2.getKey());
				// return (o1.getKey()).toString().compareTo(o2.getKey());
			}
		});

		// for (String vehicleNo : map.keySet()) {
		for (Map.Entry<String, Map<String, Double>> newMap : vehicleElist) {
			VehicleE vehicleE = new VehicleE();
			// vehicleE.setVehicleNo(vehicleNo);
			vehicleE.setVehicleNo(newMap.getKey());
			Map<String, Double> keyValueMap = newMap.getValue();// map.get(vehicleNo);
			for (String costName : keyValueMap.keySet()) {
				Double value = keyValueMap.get(costName);
				if (value == null)
					value = 0.0;
				if ("拖卡费".equals(costName))
					vehicleE.setTuokafee(value);
				else if ("带货费".equals(costName))
					vehicleE.setDaohuofee(value);
				else if ("回货费".equals(costName))
					vehicleE.setHuihuoFee(value);
				else if ("其他收入".equals(costName))
					vehicleE.setQitaInFee(value);

				else if ("工资".equals(costName))
					vehicleE.setGongzifee(value);
				else if ("过路费".equals(costName))
					vehicleE.setGuoluofee(value);
				else if ("油费".equals(costName))
					vehicleE.setYoufee(value);
				else if ("配件".equals(costName))
					vehicleE.setPeijianfee(value);
				else if ("维修费".equals(costName))
					vehicleE.setWeixiufee(value);
				else if ("轮胎".equals(costName))
					vehicleE.setLuntaifee(value);
				else if ("保险费".equals(costName))
					vehicleE.setBaoxianfee(value);
				else {
					if (vehicleE.getQitafee() != null) {

						vehicleE.setQitafee(vehicleE.getQitafee() + value);
					} else
						vehicleE.setQitafee(value);
				}
			}
			vehicleE.setAllin(isNull(vehicleE.getTuokafee()) + isNull(vehicleE.getDaohuofee())
					+ isNull(vehicleE.getHuihuoFee()) + isNull(vehicleE.getQitaInFee()));
			vehicleE.setAllout(isNull(vehicleE.getGongzifee()) + isNull(vehicleE.getGuoluofee())
					+ isNull(vehicleE.getYoufee()) + isNull(vehicleE.getPeijianfee()) + isNull(vehicleE.getWeixiufee())
					+ isNull(vehicleE.getLuntaifee()) + isNull(vehicleE.getBaoxianfee())
					+ isNull(vehicleE.getQitafee()));
			vehicleE.setProfit(isNull(vehicleE.getAllin()) - isNull(vehicleE.getAllout()));
			result.add(vehicleE);
		}

		return result;
	}

	private void setVehicleTotalCost(List<VehicleE> vehicleEList) {

		VehicleE veTotal = new VehicleE();

		for (VehicleE ve : vehicleEList) {

			veTotal.setAllin(isNull(veTotal.getAllin()) + isNull(ve.getAllin()));
			veTotal.setAllout(isNull(veTotal.getAllout()) + isNull(ve.getAllout()));
			veTotal.setBaoxianfee(isNull(veTotal.getBaoxianfee()) + isNull(ve.getBaoxianfee()));

			veTotal.setDaohuofee(isNull(veTotal.getDaohuofee()) + isNull(ve.getDaohuofee()));

			veTotal.setGongzifee(isNull(veTotal.getGongzifee()) + isNull(ve.getGongzifee()));
			veTotal.setGuoluofee(isNull(veTotal.getGuoluofee()) + isNull(ve.getGuoluofee()));
			veTotal.setLuntaifee(isNull(veTotal.getLuntaifee()) + isNull(ve.getLuntaifee()));
			veTotal.setPeijianfee(isNull(veTotal.getPeijianfee()) + isNull(ve.getLuntaifee()));
			veTotal.setProfit(isNull(veTotal.getProfit()) + isNull(ve.getProfit()));
			veTotal.setQitafee(isNull(veTotal.getQitafee()) + isNull(ve.getQitafee()));
			veTotal.setTuokafee(isNull(veTotal.getTuokafee()) + isNull(ve.getTuokafee()));
			veTotal.setWeixiufee(isNull(veTotal.getWeixiufee()) + isNull(ve.getWeixiufee()));
			veTotal.setYoufee(isNull(veTotal.getYoufee()) + isNull(ve.getYoufee()));

			veTotal.setHuihuoFee(isNull(veTotal.getHuihuoFee()) + isNull(ve.getHuihuoFee()));
			veTotal.setQitaInFee(isNull(veTotal.getQitaInFee()) + isNull(ve.getQitaInFee()));

		}
		veTotal.setVehicleNo("合计");
		vehicleEList.add(veTotal);

	}

	private Double isNull(Double number) {
		return number == null ? 0.0 : number;
	}
}
