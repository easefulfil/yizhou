var columnNameJSON = {"vehicleNo":"检测提醒——车牌号","owener":"车主姓名","owenerTel":"车主联系电话","driver":"司机姓名","driverTel":"司机电话",
		"serviceExamineDate":"年检时间","oilRemind":"机油更换时间","hubRemind":"轮毂保养时间","examineSeasonDate":"季检时间",
		"compulsoryInsuranceTime":"强制保险","businessInsuranceTime":"商业保险","carrierInsuranceTime":"货运保险"};
function operateYearPlanReady(){
    //发送年检提醒微信	
	$('#sendYearPlanWeixin').click(function() {	
		var oilRemindFlag = vehicleCheck_dg.datagrid('getColumnOption','oilRemind').hidden;//机油更换时间是否隐藏
		var hubRemindFlag = vehicleCheck_dg.datagrid('getColumnOption','hubRemind').hidden;//轮毂保养时间是否隐藏
		if(oilRemindFlag == true&&hubRemindFlag == true){
			var fieldArray =['driverTel','driver','driverTel','vehicleNo','serviceExamineDate'];	
			sendWeixin('#weixinDialog','#weixinForm',fieldArray);  
		}else if(oilRemindFlag == false){
			var fieldArray =['driverTel','driver','driverTel','vehicleNo','oilRemind'];	
		    sendWeixin('#weixinDialog','#weixinForm',fieldArray);  
		} else {
			var fieldArray =['driverTel','driver','driverTel','vehicleNo','hubRemind'];	
		    sendWeixin('#weixinDialog','#weixinForm',fieldArray);  
		}		
    });
    //发送年检提醒短信	
	$('#sendYearPlanSms').click(function() {
		var oilRemindFlag = vehicleCheck_dg.datagrid('getColumnOption','oilRemind').hidden;//机油更换时间是否隐藏
		var hubRemindFlag = vehicleCheck_dg.datagrid('getColumnOption','hubRemind').hidden;//轮毂保养时间是否隐藏
		if(oilRemindFlag == true&&hubRemindFlag == true){
			var fieldArray =['driverTel','vehicleNo','serviceExamineDate'];
			sendSms('#smsDialog','#smsForm',fieldArray);  
		} else if (oilRemindFlag == false){
			var fieldArray =['driverTel','vehicleNo','oilRemind'];	
			sendSms('#smsDialog','#smsForm',fieldArray);  
		} else {
			var fieldArray =['driverTel','vehicleNo','hubRemind'];	
			sendSms('#smsDialog','#smsForm',fieldArray);  
		}		
    });	
    //导出检测Excel
    $('#export').click(function() {
    	var rows = vehicleCheck_dg.datagrid('getSelections');
    	if(rows.length==0){
    		$.messager.show({title:'提示',msg:'请选择要导出的车辆信息！'});
    		return;
    	}
    	$.messager.confirm('提示','您当前共选择<span style="color:red">' + rows.length + '</span>条记录，是否立即导出？',function(b){
    	    if(b){
    		/*var vehicleNos=[];*/
				var Ids=[];
	        for(var i=0;i<rows.length;i++){
	        	Ids.push(rows[i].id);
	    	}
                var url = "/fleet-admin/employee/estaticExcle.do?type=annualReview&Id=" +Ids.join(',');
			    window.location.href = url;
    	    }
    	});				
    });
}//ready函数1在这里结束

function operateSeasonPlanReady(){	
    //发送季检提醒
	$('#sendSeasonPlanWeixin').click(function() {
		var fieldArray =['driverTel','driver','driverTel','vehicleNo','examineSeasonDate'];	
		sendWeixin('#weixinDialog','#weixinForm',fieldArray);  
    });
	//发送季检提醒短信	
	$('#sendSeasonPlanSms').click(function() {
		var fieldArray =['driverTel','vehicleNo','examineSeasonDate'];
		sendSms('#smsDialog','#smsForm',fieldArray);  
    });
	//导出检测Excel
	$('#export').click(function() {
		var rows = vehicleCheck_dg.datagrid('getSelections');
		if(rows.length==0){
			$.messager.show({
				title:'提示',
				msg:'请选择要导出的车辆信息！'
			});
			return;
		}
		$.messager.confirm('提示','您当前共选择<span style="color:red">' + rows.length + '</span>条记录，是否立即导出？',function(b){
			if(b){
				/*var vehicleNos=[];*/
				var Ids=[];
				for(var i=0;i<rows.length;i++){
					Ids.push(rows[i].id);
				}
				var url = "/fleet-admin/employee/estaticExcle.do?type=seasonReview&Id=" +Ids.join(',');
				window.location.href = url;
			}
		});
	});
}//ready2函数在这里结束

function operateInsuranceRemindReady(){	
    //发送保险微信提醒
	$('#sendInsuranceRemindWeixin').click(function() {
		var businessFlag = vehicleCheck_dg.datagrid('getColumnOption','businessInsuranceTime').hidden;//商业保险时间是否隐藏
		var carrierFlag = vehicleCheck_dg.datagrid('getColumnOption','carrierInsuranceTime').hidden;//货运保险时间是否隐藏
		if(businessFlag == true&&carrierFlag == true){
			var fieldArray =['driverTel','driver','driverTel','vehicleNo','compulsoryInsuranceTime'];	
			sendWeixin('#weixinDialog','#weixinForm',fieldArray);  
		}else if(businessFlag == false){
			var fieldArray =['driverTel','driver','driverTel','vehicleNo','businessInsuranceTime'];	
		    sendWeixin('#weixinDialog','#weixinForm',fieldArray);  
		} else {
			var fieldArray =['driverTel','driver','driverTel','vehicleNo','carrierInsuranceTime'];	
		    sendWeixin('#weixinDialog','#weixinForm',fieldArray);  
		}		
    });
	//发送保险短信提醒短信	
	$('#sendInsuranceRemindSms').click(function() {
		var businessFlag = vehicleCheck_dg.datagrid('getColumnOption','businessInsuranceTime').hidden;//商业保险时间是否隐藏
		var carrierFlag = vehicleCheck_dg.datagrid('getColumnOption','carrierInsuranceTime').hidden;//货运保险时间是否隐藏
		if(businessFlag == true&&carrierFlag == true){
			var fieldArray =['driverTel','driver','vehicleNo','compulsoryInsuranceTime'];	
			sendSms('#smsDialog','#smsForm',fieldArray);  
		}else if(businessFlag == false){
			var fieldArray =['driverTel','driver','vehicleNo','businessInsuranceTime'];	
		    sendSms('#smsDialog','#smsForm',fieldArray);  
		} else {
			var fieldArray =['driverTel','driver','vehicleNo','carrierInsuranceTime'];	
		    sendSms('#smsDialog','#smsForm',fieldArray);  
		}
    });
	//导出检测Excel
	$('#export').click(function() {
		var businessFlag = vehicleCheck_dg.datagrid('getColumnOption','businessInsuranceTime').hidden;//商业保险时间是否隐藏
		var carrierFlag = vehicleCheck_dg.datagrid('getColumnOption','carrierInsuranceTime').hidden;//货运保险时间是否隐藏
	    	var rows = vehicleCheck_dg.datagrid('getSelections');
	    	if(rows.length==0){
	    		$.messager.show({
	    			title:'提示',
	    			msg:'请选择要导出的车辆信息！'
	    		});
	    		return;
	    	}
	    	$.messager.confirm('提示','您当前共选择<span style="color:red">' + rows.length + '</span>条记录，是否立即导出？',function(b){
	    	    if(b&&businessFlag == true&&carrierFlag == true){
	    		/*var vehicleNos=[];*/
					var Ids=[];
		        for(var i=0;i<rows.length;i++){
		        	Ids.push(rows[i].id);
		    	}
	                var url = "/fleet-admin/employee/estaticExcle.do?type=compulsoryInsurance&Id=" +Ids.join(',');
				    window.location.href = url;
	    	    }
				else if(b&&businessFlag == false)
				{
					var Ids=[];
					for(var i=0;i<rows.length;i++){
						Ids.push(rows[i].id);
					}
					var url = "/fleet-admin/employee/estaticExcle.do?type=businessInsurance&Id=" +Ids.join(',');
					window.location.href = url;
				}
				else
				{
					var Ids=[];
					for(var i=0;i<rows.length;i++){
						Ids.push(rows[i].id);
					}
					var url = "/fleet-admin/employee/estaticExcle.do?type=carrierInsurance&Id=" +Ids.join(',');
					window.location.href = url;
				}
	    	});				
	    });
}//ready3函数在这里结束

//微信内容加载
function sendWeixin(dialogID,formID,fieldArray) {
	var rows = vehicleCheck_dg.datagrid('getSelections');
	if (rows.length > 0) {
		var phones = [];
		var contents = [];
		for ( var i = 0; i < rows.length; i++) {
			phones.push(rows[i].owenerTel);
		}
		$.each(rows,function(i,row){
			var msg  = '';
			$.each(fieldArray,function(i,value){
				
				
				if(columnNameJSON[value].indexOf("时间") < 0)
					msg += columnNameJSON[value]+":"+row[value]+";";
				else{//添加年检，纪检时间
					var d = new Date();
					var vMon = d.getMonth() + 1;
					msg += columnNameJSON[value]+":"+vMon+"月;";
				}
					
			});
			contents.push(msg);
			$(formID).form('load', {
				    employeeName : $.cookie("userName"),
				    phone : phones.join(','),
					content : contents.join('\r\n'),
					smstips : rows.length,
				});	
		});
		fWeixinDialog(dialogID,formID).dialog('open');	
	} else {
		$.messager.show({
			msg : '请选择需要发送的信息！',
			title : '提示'
		});
	}
}

//微信发送定义及功能实现 '#weixinDialog'
function fWeixinDialog(dialogID,formID){ 
	return weixinDialog = $(dialogID).show().dialog({	
	modal : true,
	width:800,
	height:300,
	title : '发送微信',
	iconCls : 'icon-weixin',
	buttons : [ {
		text : '发送',
		iconCls:'icon-ok',
		handler : function() {
			$.messager.progress();	// 显示进度条
			$.ajax({
		        type: "POST",
		        //url: 'http://wx.vcloudsale.com/weixinTemplateMessage/sendTaskToDriver.do',
		        url: '/fleet-welive/weixinTemplateMessage/sendVehicleYearlyInspection.do',
		        data: {
	                content: $("#wxContent").val(),
	                employeeName:$.cookie("userName")
	            },
		        dataType: "json",
//		        crossDomain: true, 
		        success: function(result) {
	            	 console.info(result);//result就是后台的result
	            	 var data=eval(result);//后台返回的是json字符串，应该通过eval将其对象化
	            	 var resultStr="";
	            	 for(var i=0;i<data.length;i++)
	            	 {
	            	  resultStr+="手机号:"+data[i].phone+"，结果:"+data[i].result+"<br/>";
	            	 }
	            	 console.info(resultStr);
	                      $.messager.progress('close');	// 如果提交成功则隐藏进度条
	                      $(formID).form('clear');
	                      $.messager.alert('提示',resultStr);
	                      weixinDialog.dialog('close'); 
		        },
	            error:function(XMLHttpRequest, textStatus, errorThrown){
	                //通常情况下textStatus和errorThrown只有其中一个包含信息
	                this;   //调用本次ajax请求时传递的options参数
	                $.messager.progress('close');
	                $.messager.alert('提示','内部错误');
	             }
		    });
		}
	} , {
		text : '取消',
		iconCls:'icon-redo',
		handler : function() {
			$(formID).form('clear');
			weixinDialog.dialog('close');
			vehicleCheck_dg.datagrid('unselectAll');
		}
	}]
}).dialog('close');
};

//短信内容加载
function sendSms(dialogID,formID,fieldArray) {
	var rows = vehicleCheck_dg.datagrid('getSelections');
	if (rows.length > 0) {
		var phones = [];
		var contents = [];
		for ( var i = 0; i < rows.length; i++) {
			phones.push(rows[i].owenerTel);
		}
		$.each(rows,function(i,row){
			var msg  = '';
			$.each(fieldArray,function(i,value){
				if(columnNameJSON[value].indexOf("时间") < 0)
					msg += columnNameJSON[value]+":"+row[value]+";";
				else{//添加年检，纪检时间
					var d = new Date();
					var vMon = d.getMonth() + 1;
					msg += columnNameJSON[value]+":"+vMon+"月;";
				}
			});
			contents.push(msg);
			$(formID).form('load', {
				    username:'zy87302728',
				    Password:'1C1D28F7C44F322A142D1126A003A588',
				    employeeName : $.cookie("userName"),
				    Phones : phones.join(','),
					Content : contents.join('\r\n'),
					smstips : rows.length,
				});	
		});
		fSmsDialog(dialogID,formID).dialog('open');	
	} else {
		$.messager.show({
			msg : '请选择需要发送的信息！',
			title : '提示'
		});
	}
}

//短信发送定义及功能实现 '#smsDialog'
function fSmsDialog(DialogID,formID){ 
	$(".tr").css('display','none');//不显示用户名和密码
	return smsDialog = $(DialogID).show().dialog({	
	modal : true,
	width:800,
	height:300,
	title : '发送短信',
	iconCls : 'icon-sms',
	buttons : [ {
		text : '发送',
		iconCls:'icon-ok',
		handler : function() {
			$.messager.progress();	// 显示进度条
			$(formID).form('submit', {
            url: '/fleet-webservice/v1/Message/sendMessageCommon.do',
            onSubmit: function(){
                      var isValid = $(this).form('validate');
                      if (!isValid){
	                      $.messager.progress('close');	// 如果表单是无效的则隐藏进度条
                      }
                      return isValid;	// 返回false终止表单提交
             },
             success: function(result){
            	 console.info(result);//result就是后台的result
            	 if(result=='{"errorCode":"500","errorMsg":"INTERNAL_SERVER_ERROR"}'){
            		 $.messager.alert('提示','手机号不符合格式（请注意手机号前后的符号分隔），发送失败！','error');
            		 $.messager.progress('close');
            		 return;
            	 }
            	 var data=eval(result);//后台返回的是json字符串，应该通过eval将其对象化
            	 var resultStr="";
            	 for(var i=0;i<data.length;i++)
            	 {
            	  resultStr+="手机号:"+data[i].phone+"，结果:"+data[i].result+"<br/>";
            	 }
                      $.messager.progress('close');	// 如果提交成功则隐藏进度条
                      $(formID).form('clear');
                      $.messager.alert('提示',resultStr);
                      smsDialog.dialog('close');
              }
             });	
		}
	} , {
		text : '取消',
		iconCls:'icon-redo',
		handler : function() {
			smsDialog.dialog('close');
			vehicleCheck_dg.datagrid('unselectAll');
		}
	}]
}).dialog('close');
};

//textarea内容禁止手动换行
function checkEnter(e)
{
    var et=e||window.event;
    var keycode=et.charCode||et.keyCode;  
    if(keycode==13)
    {
        if(window.event)
           window.event.returnValue = false;
         else
           e.preventDefault();//for firefox
    }
}

function editRemind() {//修改提醒时间
	var rows = vehicleCheck_dg.datagrid('getSelections');
	if (rows.length == 1) {
		if (editRow != undefined) {
			vehicleCheck_dg.datagrid('endEdit', editRow);
		}
		if (editRow == undefined) {
			var index = vehicleCheck_dg.datagrid('getRowIndex', rows[0]);
			vehicleCheck_dg.datagrid('beginEdit', index);
			editRow = index;
			vehicleCheck_dg.datagrid('selectRow',editRow);
		}
	} else {
	    $.messager.show({
	    msg : '每次只能编辑一行，您可以双击快速修改多个时间！',
	    title : '提示'
        });
	}
}
function saveRemind() {//保存修改后的提醒时间
var rows = vehicleCheck_dg.datagrid('getRows');
for ( var i = 0; i < rows.length; i++) {
	vehicleCheck_dg.datagrid('endEdit', i);
}
var changeRows = vehicleCheck_dg.datagrid('getChanges');
if (changeRows.length) {
	var updated = vehicleCheck_dg.datagrid('getChanges', "updated");
	var effectRow = new Object();
	if (updated.length) {
		effectRow["updated"] = JSON.stringify(updated);
	}
	$.post("/fleet-admin/vehicle/remindSave.do", effectRow,
			function(data) {
				if (data == 'success') {
					$.messager.show({
						title : '提示',
						msg : '保存成功'
					});
					//vehicleCheck_dg.datagrid('reload');	
				}
			}, "JSON").error(function() {
		$.messager.show({
			title : '提示',
			msg : '保存失败'
		});
	});
  }
}
function rejectEdit(){//取消编辑
	editRow = undefined;
    vehicleCheck_dg.datagrid('rejectChanges');
    vehicleCheck_dg.datagrid('unselectAll');
    vehicleCheck_dg.datagrid('reload');
}

//打开日志窗口
function containerLog(){
	row=vehicleCheck_dg.datagrid("getSelected");
	rows=vehicleCheck_dg.datagrid("getSelections");
	if(row==null)
		{
		$.messager.show({title:'提示',msg:'请选择要追踪的一条托单！'});
		return;
		}
	if(rows.length>1)
		{
		$.messager.show({title:'提示',msg:'一次只能查看一条托单的跟踪信息！'});
		return;
		}
	var stateObject = {};
	var title = "浏览器的地址已经改变但是页面不刷新";
	var newUrl = "/fleet-admin/webpage/manage/containerLog.html?businessId="+ row.businessId;
	history.pushState(stateObject,title,newUrl);
	$('#popWindow').empty();
	$('#popWindow').window({ 
	modal:true,
	collapsible:false,
	width:830, 
	height:450,
	href:'containerLog.html?businessId=' + row.businessId, 
	title:'单证追踪', 
	onClose:function(){vehicleCheck_dg.datagrid('unselectAll');},
	});
}