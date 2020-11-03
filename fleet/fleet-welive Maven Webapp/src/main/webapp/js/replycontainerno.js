var baseURL = "http://60.190.26.162/fleet-welive/";
// 查询箱单信息 调用的JS
$(function() {
	

	$("#submit").click(function() {
	
		$("#msg").html("");
		
		var sendTimeStamp = $.getUrlParam('sendTimeStamp');
		var businessId = $.getUrlParam('businessId');
		var phone = $.getUrlParam('phone');
		
		if (businessId == undefined || businessId == "") {
			$("#msg").html("<font color='red'>获取手机号失败 ！</font>");
			return;
		}
		
		var boxNo = $("#containerNo").val();
		var sealNo = $("#containerSealNo").val();
		
		if (boxNo == "" || sealNo == "") {
			$("#msg").html("<font color='red'>箱号与箱封号不能为空 ！</font>");

		} else {
			 replyContainerNo(sendTimeStamp,businessId,phone,boxNo, sealNo);
			
		}
	});

});

//通过ajax 查询箱单信息
function replyContainerNo(sendTimeStamp,businessId,phone,boxNo, sealNo) {

	$.ajax({
		type : 'POST',
		url : baseURL + "replyContainerno.do",
		data : {
			sendTimeStamp : sendTimeStamp,
			businessId : businessId,
			phone:phone,
			boxNo:boxNo,
			sealNo:sealNo
		},
		dataType : "json",
		success : function(result) {
	
				$("#msg").html("<font color='red'>"+result.result+"</font>");
	
		
		},
		error : function() {
			return null;
			alert("无法连接服务器");
		}
	});
}
