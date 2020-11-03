package com.mz3co.sysadmin.service.utils;
/**
 * 
 */


import java.util.Map;

//import com.mz3co.sysadmin.model.SysEmployee;

/**
 * Copyright@宁波高新区敏智科技有限公司 www.mz3co.com
 * Copyright@浙江大学软件学院S309实验室
 *
 * @author chengxl
 * Cteated time：2015年1月17日 上午9:44:25   
 *
 */


//servcie层常量类,被web继承，在web层启动时做初始化
public abstract class SysConst {
	
	public static String SMS_SENDURL = "http://www.tosms.cn/Api/SendSms.ashx" ;

	public static String SMS_USERNAME = "zy87302728";

	public static String SMS_PASSWORD = "1C1D28F7C44F322A142D1126A003A588";
	
	public static String ADMIN_URL = "cnsce-index.html";
	
	public static String PORTALSYSTEM_URL = "";
	
	/**
	 * 系统员工id，name map
	 */
	public static Map<Integer,String> EMPLOYEE_MAP = null;

	
	/**
	 * 系统参数设置
	 */
	public static Map<String,String> SYSTEMSETTING = null;
	
	/**
	 * 系统资源tree,不包含业务级资源
	 */
	public static SysResourcesTree RESOURCESTREE_UNINCLUDE_BUSINESS = null;
	/**
	 * 系统资源tree
	 */
	public static SysResourcesTree RESOURCESTREE = null;
	
	/**
	 * 系统组织架构 tree
	 */
	public static SysOrganizationStructureTree ORGANIZATIONSTRUCTURE_TREE = null;
	
	/**
	 * 基础数据集tree
	 */
	//public static SysBasicDataSetTree BASICDATASET_TREE = null;
	
	
	
	/**
	 * 角色、资源、组织架构映射常量
	 */
	public static RoleResourceOrganization ROLE_RESOURCE = null;
	
	
	public static class  ExcelConst{
		 
		 
		
		public static final   String[] HEAD_SYSCUSTOMER = {"姓名","性别","身份证","职务","所在单位","感兴趣产品","参观目的",
			"感兴趣产品","参观目的","手机","电话","QQ","EMail","传真","类型"};
			
		public static final   String[] FIELDNAMES_SYSCUSTOMER = {"customerName","sex","identifier","duties","companyName","interestedProducts","target",
			"interestedProducts","target","cellPhone","officePhone","qq","email","fax","type"};
			
			
		public static final   String[] HEAD_SYSCOMPANY = {"单位名称","简称","单位性质","所属行业","地址","联系人","职务",
				"电话","手机","传真","邮箱"};
			
		public static final   String[] FIELDNAMES_SYSCOMPANY = {"companyName","abbreviation","companyType","industry","address","contact","position",
				"phone","cellPhone","fax","email"};
			
			
		public static final   String[] HEAD_SYSEMPLOYEE = {"组委会工作部门","姓名","组委会职务","工作单位","职务",
			"手机","电话","邮件","传真","备注"};
			
		public static final   String[] FIELDNAMES_SYSEMPLOYEE = {"workGroup","employeeName","workGroupDuties","departmentName","employeeDuties",
			"employeeCellPhone","employeeOfficePhone","email","fax","comment"};
				
	
	}

	

}
