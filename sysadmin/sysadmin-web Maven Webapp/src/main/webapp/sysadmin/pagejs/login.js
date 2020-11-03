
//	$(function() {
//		
//	
//	})


$(document).ready(function() {

	if(getUrlParam("errorMsg") == "error")
		
		$("#errorMsg").css("display","block").css("font-size","0.5em");
	else
		$("#errorMsg").css("display","none");
		
	
	$(".formitem input").focus(
			function(){
				$(this).next().html("*");
			}
		);

		$(".formitem input").blur(
			function(){
				if(this.value=="")
				{
					$(this).next().html("* 不能为空");
				}
			}
		);
	
/// 重置
$('#forgetpass').click(function(e) {
	$(":input").each(function() {
	$('#'+this.name).val("");
	});
});

//点击登录
$('#but_login').click(function(e) {
	if(submit()){
	
		$("#formLogin").submit();
	}
	else
	{
		event.preventDefault();
	}

		
});

function getUrlParam(name) {
	var reg = new RegExp("(^|&)" + name + "=([^&]*)(&|$)");
	var r = window.location.search.substr(1).match(reg);
	if (r != null)
		return unescape(r[2]);
	return null;
};

//回车登录
$(document).keydown(function(e){
	if(e.keyCode == 13&&submit()) {
		$("#formLogin").submit();
	}
});

$('#Kaptcha').click(     
        function() {     
           $(this).hide().attr('src','Kaptcha.jpg?' + Math.floor(Math.random() * 100)).fadeIn();     
    });
});

//表单提交
function submit()
{

	var submit = true;
	var loginType,userName,password;
	loginType = $("#loginType")[0].value;
	
//	//提交到查询系统登陆
//	if(loginType == "QUERY")
//		$("#formLogin").attr("action","/pcbas-query/login.do");
	
	userName = $("#userName")[0].value;
	password = $("#password")[0].value;
	
	
	if(!(userName&&password))
	{
		$.each($(".formitem input"),
			function(){
				if(this.value=="")
				{
					$(this).next().html("* 不能为空");
				}
			}
		);
		submit = false;
		return false;
	}
	
	if (submit) {
		return true;
	}
	
	
}

//点击消息关闭提示
$('#alertMessage').click(function() {
	hideTop();
});
////显示错误提示
function showError(str) {
	$('#alertMessage').addClass('error').html(str).stop(true, true).show().animate({
		opacity : 1,
		right : '0'
	}, 500);

}

function hideTop() {
	$('#alertMessage').animate({
		opacity : 0,
		right : '-20'
	}, 500, function() {
		$(this).hide();
	});
}

//表单晃动
function jrumble() {
	$('.inner').jrumble({
		x : 4,
		y : 0,
		rotation : 0
	});
	$('.inner').trigger('startRumble');
	setTimeout('$(".inner").trigger("stopRumble")', 500);
}