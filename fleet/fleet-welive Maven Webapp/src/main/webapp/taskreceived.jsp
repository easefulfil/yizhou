<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>


<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <!-- <head>
     <title>任务接收</title>
    
	<meta http-equiv="pragma" content="no-cache">
	<meta http-equiv="cache-control" content="no-cache">
	<meta http-equiv="expires" content="0">    
	<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
	<meta http-equiv="description" content="This is my page">
	
	<link rel="stylesheet" type="text/css" href="styles.css">
	
	
	<meta http-equiv="content-type" content="text/html;charset=utf-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<script type="text/javascript" src="http://code.jquery.com/jquery-1.10.2.min.js"></script>
	<link rel="stylesheet" type="text/css" href="/css/style.css" />

  </head> -->
    <head>
		<meta http-equiv="content-type" content="text/html;charset=utf-8">
		<meta name="viewport" content="width=device-width, initial-scale=1">
		<script type="text/javascript" src="http://code.jquery.com/jquery-1.10.2.min.js"></script>
		<link rel="stylesheet" type="text/css" href="css/style.css" />
	</head>
  <body>
   <div class="header">
			<p class="h1Pos_abs">
				任务接收
			</p>
		</div>
		<div class="content">
			<div class="divOne">
				<p>
					<%=request.getAttribute("result") %><!-- 系统已接收谢谢。 -->
				</p>
			</div>
		</div>
		<div class="footer">
			<p>
				copyright&nbsp;&copy;&nbsp;一洲货运
			</p>
		</div>
  </body>
</html>
