<%@page import="com.mz3co.sysadmin.model.SysUsers"%>
<%@ page language="java" import="java.util.*,net.sf.json.JSONObject" pageEncoding="UTF-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>
<%
SysUsers user=(SysUsers)session.getAttribute("user_login");
System.out.println("user login:" + user);
/* JSONObject strObj = (JSONObject)request.getAttribute("authResultJson");
String str = strObj.toString();
System.out.println("2:" + str); */
 %>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta charset="UTF-8" />
<title>一洲货运有限公司V1.0</title>
<link rel="shortcut icon" href="images/logo.ico" />
<link rel="stylesheet" type="text/css" href="css/main.css" />
<link rel="stylesheet" href="easyui/themes/theme-icons.css"
	type="text/css"></link>
<script type="text/javascript" src="bootstrap.js"></script>
<script type="text/javascript" src="js/jquery.cookie.js"></script>
<script type="text/javascript" src="easyui/easyui.all.min.js"></script>
<script type="text/javascript" src="js/index.js"></script>
<script type="text/javascript" src="Exteasyui/onCollapse.js"></script>
<script type="text/javascript" src="js/fullScreen.js"></script>
<script type="text/javascript" src="easyui/locale/ui/lang-zh_CN.min.js"></script>

<script type="text/javascript">
$(document).ready(function(){
		var hname = "<%=user.getUsername()%>";		
		var hpassword = compile("<%=user.getUsername()%>");
		$.cookie("username", hname, {
			expires : 1
		});
		$.cookie("hostpassword", hpassword, {
			expires : 1
		});

		var hname = $.cookie("username");
		var hpassword = $.cookie("hostpassword");
		if (hname && hpassword) {
			$("#username").val(hname);
			$("#password").val(hpassword);
		}
});


</script>
</head>
<body id="body" class="easyui-layout" border="false" fit="true">
	<!-- 判断浏览器开启脚本支持 -->
	<noscript>
		<div
			style=" position:absolute; z-index:100000; height:2046px;top:0px;left:0px; width:100%; background:white; text-align:center;">
			<img src="images/noscript.gif" alt='抱歉，请开启脚本支持！' />
		</div>
	</noscript>
	<div id="header" style="height:42px;"
		data-options="region:'north',border:false">
		<div id="header-inner">
			<table cellspacing="0" cellpadding="0" style="width:100%;">
				<tbody>
					<tr>
						<td style="height:35px;">
							<div style="color:#969696;font-size:22px;font-weight:bold;">
								<div
									style="color:#969696;font-size:22px;font-weight:bold;text-decoration:none;margin-left:100px;">
									<img src="images/logo.png" width="33" height="33"
										align="absmiddle" /> 一洲货运TMS系统V1.0
								</div>
							</div></td>
						<td
							style="padding-right:5px;text-align:center;vertical-align:bottom;width:250px;">
							<span style="color:#969696;font-size:12px;">更换皮肤: </span> <input
							id="themes" style="width:135px;" />
						<!-- 切换主题初始化combobox在main.js中 --></td>
						<td style="vertical-align:bottom;"><a
							href="javascript:void(0);" class="easyui-menubutton"
							menu="#layout_north_setMenu" iconCls="icon-hamburg-settings">工具箱</a>
						</td>
						<td
							style="padding-right:5px;text-align:right;vertical-align:bottom;">
							<div id="topmenu">
								<a href="javascript:void(0);" class="easyui-linkbutton"
									plain=true iconCls="icon-hamburg-user">当前登录: &nbsp;<%=user.getUsername()%></a>
								<a href="javascript:void(0);" class="easyui-menubutton"
									menu="#layout_north_zxMenu" iconCls="icon-hamburg-logout">注销</a>
							</div>
							<div id="layout_north_zxMenu"
								style="width: 100px; display: none;">
								<div id="editpass"
									data-options="plain: true, iconCls: 'icon-hamburg-user'">修改密码</div>
								<div id="loginOut"
									data-options="plain: true, iconCls: 'icon-hamburg-sign-out'">安全退出</div>
							</div>
							<div id="layout_north_setMenu"
								style="width: 100px; display: none;">
								<!-- <div id="calculatorBox" data-options="plain: true, iconCls: 'icon-standard-calculator'">计算器</div>
                      <div class="menu-sep"></div> -->
								<div id="btnFullScreen"
									data-options="plain: true, iconCls: 'icon-standard-arrow-inout'">全屏</div>
							</div></td>
					</tr>
				</tbody>
			</table>
		</div>
	</div>
	<div id="west"
		data-options="
				region:'west',
				title:'导航菜单',
				iconCls:'icon-monitor',
				headerCls:'header-center'
	"
		style="width:180px;">
		<div id="demoLinks" class="easyui-accordion"
			data-options="border:false,fit:true">
			<!-- <div data-options="iconCls:'icon-search',collapsed:false,collapsible:false" style="padding:10px;">
            <input id='category' class="easyui-combobox" data-options="
						   width : 120,
                           url: 'webpage/category_data.json', 
                           valueField:'pindex',
                           textField:'text',
                           groupField:'group',
						   onChange : function(newValue, oldValue){
								Index.positionPanel(newValue);
						   }
				    " />
        </div> -->
		</div>
	</div>
	<div id="center" data-options="region:'center',border:false">
		<div id="demoTabs" class="easyui-tabs"
			data-options="fit:true,tools:'#tab-tools'">
			<div title="欢迎使用" data-options="iconCls:'icon-house',fit:true"
				style="padding:20px;overflow:hidden; color:red; ">
				<h1 style="font-size:24px;">
					<img src="images/logo.png" width="50" height="50" align="absmiddle" />
					一洲货运有限公司欢迎您
				</h1>
			</div>
			<!-- <div id="About" title="关于" style="padding:5px" data-options="fit:true,href:''"></div> -->
		</div>
		<div id="tab-tools">
			<a href="javascript:void(0)"
				class="easyui-linkbutton easyui-tooltips" title="刷新当前选项卡"
				data-options="plain:true,iconCls:'icon-reload'"
				onclick="refreshPanel()"></a> <a href="javascript:void(0)"
				class="easyui-linkbutton easyui-tooltips" title="关闭当前选项卡"
				data-options="plain:true,iconCls:'icon-cancelsmall'"
				onclick="removePanel()"></a> <a href="javascript:void(0)"
				class="easyui-linkbutton easyui-tooltips" title="最大化当前选项卡"
				data-options="plain:true,iconCls:'icon-standard-arrow-inout'"
				onclick="togglePanel()"></a>
		</div>
	</div>
	<div id="footer" data-options="region:'south',border:false"
		style="padding:5px;">
		<div>
			Copyright@ 宁波市一洲货运有限公司&nbsp;&nbsp; 技术支持:宁波数联软件有限公司 0574-27880887<!-- 浙ICP备<a
				href="http://www.miibeian.gov.cn/">06009160</a>号 -->
		</div>
	</div>

	<!--修改密码窗口-->
	<div id="w" class="easyui-window" closed="true" title="修改密码"
		collapsible="false" minimizable="false" maximizable="false"
		style="width: 300px; height: 150px; padding:20px 10px 20px 30px;
        background: #fafafa;">
		<form>
			<table>
				<tr>
					<td>新密码：</td>
					<td><input id="txtNewPass" type="password" class="txt01" />
					</td>
				</tr>
				<tr>
					<td>确认密码：</td>
					<td><input id="txtRePass" type="password" class="txt01" />
					</td>
				</tr>
			</table>
			<div style="padding:5px;text-align:center;">
				<a id="btnEp" class="easyui-linkbutton" icon="icon-ok"
					href="javascript:void(0)">确定</a> <a id="btnCancel"
					class="easyui-linkbutton" icon="icon-cancel"
					href="javascript:void(0)">取消</a>
			</div>
		</form>
	</div>
	<div id="calculatorWin"></div>
	<!-- 右键菜单列表 -->
	<div id="mm" class="easyui-menu" style="width:150px;">
		<div id="refresh" data-options="iconCls:'icon-tabrefresh'">刷新</div>
		<div id="max" data-options="iconCls:'icon-standard-arrow-inout'">最大化</div>
		<div class="menu-sep"></div>
		<div id="close" data-options="iconCls:'icon-tabdelete'">关闭</div>
		<div id="closeall" data-options="iconCls:'icon-cancel'">全部关闭</div>
		<div id="closeother" data-options="iconCls:'icon-cancelsmall'">除此之外全部关闭</div>
		<div class="menu-sep"></div>
		<div id="closeright" data-options="iconCls:'icon-tabcloseright'">当前页右侧全部关闭</div>
		<div id="closeleft" data-options="iconCls:'icon-tabcloseleft'">当前页左侧全部关闭</div>
	</div>

<script type="text/javascript" src="webpage/main.js"></script>
</body>
</html>