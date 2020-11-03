<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
 String exception=(String) session.getAttribute("exception") ;


%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page import="org.springframework.security.web.WebAttributes"%>

<!DOCTYPE HTML>
<html>
<head>
<title>一洲货运有限公司-登录</title>
<meta charset="utf-8">
<link rel="shortcut icon" href="images/logo.ico" />
<link rel="stylesheet" href="css/login-style.css">
<!-- HTML5 shim, for IE6-8 support of HTML5 elements -->
<!--[if lt IE 9]>
            <script src="http://html5shim.googlecode.com/svn/trunk/html5.js"></script>
    <![endif]-->
<script src="easyui/jquery.min.js" charset="UTF-8"
	type="text/javascript"></script>
<script src="js/jquery.cookie.js" charset="UTF-8" type="text/javascript"></script>
<script src="js/login-cloud.js"></script>
<script type="text/javascript">
$(function() {
    $('.loginbox').css({
        'position': 'absolute',
        'left': ($(window).width() - 692) / 2
    });
    $(window).resize(function() {
        $('.loginbox').css({
            'position': 'absolute',
            'left': ($(window).width() - 692) / 2
        });
    });
});
//页面加载时调用的函数判断是否已经记住密码
function pageload() {
    var strName = localStorage.getItem("keyName");
    var strPass = localStorage.getItem("keyPass");
    if (strName) {
        $("#username").val(strName);
    }
    if (strPass) {
        $("#password").val(strPass);
    }
}
function check() {
    //登录成功后保存cookie
    /* var hname = $("#userName").val();
		var hpassword = $("#password").val();
		$.cookie("hostname", hname, {
			expires : 1
		});
		$.cookie("hostpassword", hpassword, {
			expires : 1
		});

		var hname = $.cookie("hostname");
		var hpassword = $.cookie("hostpassword");
		if (hname && hpassword) {
			$("#userName").val(hname);
			$("#password").val(hpassword);
		} */
//登录成功后如果勾选了记住密码则保存到localStorage中
    var strName = $("#username").val();
    var strPass = $("#password").val();
    localStorage.setItem("keyName", strName);
    if (document.getElementById('checkTag').checked) {
        localStorage.setItem("keyPass", strPass);
    } else {
        localStorage.removeItem("keyPass");
    }
}
    </script>
</head>
<body style="background-color:#1c77ac; background-image:url(images/light.png); 
background-repeat:no-repeat; background-position:center top; overflow:hidden;"
onLoad="pageload();">
	<div id="mainBody">
		<div id="cloud1" class="cloud"></div>
		<div id="cloud2" class="cloud"></div>
	</div>

	<div class="logintop">
		<span>欢迎登录一洲货运TMS系统</span>
		<ul>
			<li><a href="#">帮助</a>
			</li>
			<li><a href="#">关于</a>
			</li>
		</ul>
	</div>

	<div class="loginbody">
		<span class="systemlogo"></span>
		<div class="loginbox">
			<form name="formLogin" action="j_spring_security_check"
				id="formLogin" onsubmit="check()" method="post">
				<ul>
					<li><input id="username" name="username" type="text"
						class="loginuser" placeholder="请输入用户名" autofocus required
						oninvalid="setCustomValidity('用户名不能为空')"
						oninput="setCustomValidity('')"
						value="${sessionScope['SPRING_SECURITY_LAST_USERNAME']}" /></li>
					<li><input id="password" name="password" type="password"
						class="loginpwd" placeholder="请输入密码" required
						oninvalid="setCustomValidity('密码不能为空')"
						oninput="setCustomValidity('')" autocomplete="off" /> <br />
					<c:if test="${exception!=null}">
							<font color="red" size="2"><%=exception%> </font>
						</c:if></li>
					<li>
						<button name="Submit" id="Submit" type="submit" class="loginbtn">登
							录</button> <label><input id="checkTag" name="" type="checkbox" value="" checked="checked"/>记住密码</label>
						<!-- <label><a href="#">忘记密码？</a></label> -->
						</li>
				</ul>
			</form>
		</div>
	</div>
	<div class="loginbm">
		Copyright@ 宁波市一洲货运有限公司&nbsp;&nbsp;浙ICP备<a
			href="http://www.miibeian.gov.cn/">06009160</a>号
	</div>
	
	<%
//结束session会话
 session.invalidate();
	 %>
</body>
</html>
