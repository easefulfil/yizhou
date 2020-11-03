/*function freshAD(){
 var AdHtml="当前时间："+new Date().format("hh:mm:ss")+"&nbsp;&nbsp;今天是："+getChineseCalendar()+"";
 //var AdHtml="<font color='red'>现在时间："+new Date().format("hh:mm:ss")+"</font>";
 $("#opt_info").panel({title:AdHtml});
 setTimeout("freshAD()",500);
 }*/

//设置登录窗口
function openPwd() {
	$('#w').window({
		title : '修改密码',
		width : 300,
		modal : true,
		shadow : true,
		closed : true,
		height : 180,
		resizable : false
	});
}
//关闭登录窗口
function closePwd() {
	$('#w').window('close');
}

//修改密码
function serverLogin() {
	var $newpass = $('#txtNewPass');
	var $rePass = $('#txtRePass');

	if ($newpass.val() == '') {
		$.messager.show({
			title : '系统提示',
			msg : '请输入密码！',
		});
		return false;
	}
	if ($rePass.val() == '') {
		$.messager.show({
			title : '系统提示',
			msg : '请再一次输入密码！',
		});
		return false;
	}

	if ($newpass.val() != $rePass.val()) {
		$.messager.show({
			title : '系统提示',
			msg : '两次密码不一致！请重新输入',
		});
		return false;
	}

//	$.post('/fleet-admin/login/editpsw.do?newpass=' + $newpass.val(),
	$.post('/fleet-admin/auth//updatePassword.do?account='+localStorage.keyName+'&password='+localStorage.keyPass+'&newPassword=' + $newpass.val(),
	
	function(msg) {
		
		if(msg.indexOf('成功')>0 ){
			
			$newpass.val('');
			$rePass.val('');
			$('#w').window('close');
			
			alert('密码修改成功，请重新登录！');
			
			//相当于重新打开一个页面，所以就不能后退了
			location.replace('login.jsp');
			
		}else{
			
			$.messager.alert('系统提示',  msg, 'info');
		}
		
		
	});

}

$(function() {
	//freshAD();
	$("#loading").attr("style","display:none");
	openPwd();
	$('#editpass').click(function() {
		$('#w').window('open');
	});

	$('#btnEp').click(function() {
		serverLogin();
	});

	$('#btnCancel').click(function() {
		closePwd();
	});
	//退出登录
	$('#loginOut').click(function() {
		$.messager.confirm('系统提示', '您确定要退出本次登录吗?', function(r) {

			if (r) {
				//相当于重新打开一个页面，所以就不能后退了
				location.replace('login.jsp');
				//location.href = '<%=path%>/j_spring_security_logout';
			}
		});
	});
});
