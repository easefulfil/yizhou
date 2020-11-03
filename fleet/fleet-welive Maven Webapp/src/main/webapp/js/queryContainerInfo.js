var baseURL = "http://60.190.26.162/fleet-welive/";
// 查询箱单信息 调用的JS
$(function() {
	
	$(".waybillList").hide();
	
	$("#query").click(function() {
		
		var phone = $.getUrlParam('phone');

		if (phone == "") {
			$("#msg").html("<font color='red'>获取手机号失败 ！</font>");
			return;
		}
		
		$("#msg").html("");
		$(".waybillList").hide();

		var billNo = $("#billNo").val();
		

		if (billNo == "") {
			$("#msg").html("<font color='red'>提单号不能为空 ！</font>");

		} else {
			 queryContainerInfo(phone, billNo);
			
		}
	});

});

//显示箱单信息
function viewContainerInfo(containerList) {
	$('.waybillList').html("");
	 var thead = "<thead><tr><th colspan='2'></th>/tr></thead>";
	 var tbody = "<tbody><tr><td>车队：</td><td>外部车队</td></tr>"+
	 			"<tr><td>司机：</td><td>小明</td></tr>"+
	"<tr><td>司机电话：</td><td>13000000000</td></tr>"+
	"<tr><td>箱号：</td><td>XH001</td></tr>"+
	"<tr><td>装箱地点：</td><td>宁波北仑</td></tr>"+
	"<tr><td>装箱时间：</td><td>2014-11-11</td></tr>"+
	"</tbody>";
	 
	 $.each(containerList, function (n, container) {
		
		 //新增一个子表
		 $('.waybillList').append(thead).append(tbody);
		 
		 $('.waybillList thead tr th').eq(n).html("提单号:" +container.billNo +"--第"+(n+1)+"运单");
	 
	 $('.waybillList tbody:eq('+n+') tr').each(function (i) {
		  switch(i){
		  //车队
		  case 0:
			  $(this).children('td').eq(1).html(container.fleetName);
			  break;
		  case 1://司机姓名
			  $(this).children('td').eq(1).html(container.driverName);
			  break;
		  case 2://司机电话
			  $(this).children('td').eq(1).html(container.driverTel);
			  break;
		  case 3://箱号
			  $(this).children('td').eq(1).html(container.boxNo);
			  break;
		  case 4://装箱地点
			  $(this).children('td').eq(1).html(container.loadAddr);
			  break;
		  case 5://装箱时间
			  $(this).children('td').eq(1).html(container.loadTime);
			  break;
		  }
	
      });
	
	 });
	$(".waybillList").show();
	
	

}

//通过ajax 查询箱单信息
function queryContainerInfo(phone, billNo) {

	$.ajax({
		type : 'GET',
		url : baseURL + "queryHistroyContainerInfo.do",
		data : {
			phone : phone,
			billNo : billNo
		},
		dataType : "json",
		success : function(containerList) {
			
			if(null ==  containerList || containerList.length == 0)
				$("#msg").html("<font color='red'>该提单号的箱单信息不存在 ！</font>");
			else
				viewContainerInfo(containerList);
		
		},
		error : function() {
			return null;
			alert("无法连接服务器");
		}
	});
}
