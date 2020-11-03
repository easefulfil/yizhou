
//var baseURL = "http://wx.vcloudsale.com/driver/";//112.15.173.236
var baseURL = "http://60.190.26.162/fleet-welive/driver/";// http://www.bandlive.cn

(function($) {
	$.getUrlParam = function(name){
		var reg = new RegExp("(^|&)" + name + "=([^&]*)(&|$)");
		var r = window.location.search.substr(1).match(reg);

		if (r != null)
			return unescape(r[2]);
		return null;
	};
})(jQuery);


// 登录调用的JS
$(function() {
	$("#login").click(function() {
				
				var openId = $.getUrlParam('openId');
				
				if(openId == ""){
					$("#msg").html("<font color='red'>获取微信openId失败 ！</font>");
					return ;
				}

				var phoneNumber = $("#phoneNumber").val();
				var pwd = $("#password").val();
				
				if (phoneNumber == "" || pwd == "") {
					$("#msg").html("<font color='red'>手机号密码不能为空 ！</font>");
				} else {
					
					$.ajax({
						type : 'POST',
						url : baseURL + "bandingWXOpenIdByPhone.do",
						data : {
							phoneNumber : phoneNumber,
							openId:openId,
							password : pwd
						},
						success : function(returnCode) {
							
							if(returnCode != "绑定成功"){
								$("#msg").html("<font color='red'>绑定失败,请与管理员联系!</font>" +
										"<br/><font color='black'>失败原因:"+returnCode+"</font>");
								return;
							}							
											
							$(".input-text").hide();	
							$("#login").hide();
							$('#btn').hide();
							
							$("#msg").html("<font color='red'>绑定成功,点击左上角 X,返回微信进行相关操作!");
						},
						error : function() {
							alert("无法连接服务器");
						}
					});
				}
			});

});
