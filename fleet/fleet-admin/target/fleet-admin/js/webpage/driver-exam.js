var columnNameJSON = {"eCname":"司机姓名","drvierType":"司机类型","licenseNo":"档案号","tel":"手机号码","licenseExaminationDate":"司机驾照年检时间","qualificationExaminationDate":"从业资格证年检时间"};
function operateDrlsReady(){
    //发送年检提醒微信
	$('#sendLicenseExamWeixin').click(function() {
		var fieldArray =['tel','eCname','tel','licenseExaminationDate'];	
		sendWeixin('#weixinDialog','#weixinForm',fieldArray,'sendLicenseInspection.do');  
    });
    //发送年检提醒短信	
	$('#sendLicenseExamSms').click(function() {
		var fieldArray =['tel','eCname','drvierType','licenseNo','licenseExaminationDate'];
		sendSms('#smsDialog','#smsForm',fieldArray);  
    });	
    //导出检测Excel
    $('#export').click(function() {
    	var rows = driverRemind_dg.datagrid('getSelections');
    	if(rows.length==0){
    		$.messager.show({title:'提示',msg:'请选择要导出的车辆信息！'});
    		return;
    	}
    	$.messager.confirm('提示','您当前共选择<span style="color:red">' + rows.length + '</span>条记录，是否立即导出？',function(b){
    	    if(b){
    		/*var cnames=[];*/
				var Ids=[];
	        for(var i=0;i<rows.length;i++){
	        	Ids.push(rows[i].id);
	    	}
                var url = "/fleet-admin/employee/estaticExcle.do?type=driverYearExamination&Id=" +Ids.join(',');
			    window.location.href = url;
    	    }
    	});				
    });
}//ready函数1在这里结束

function operateDrqfeReady(){	
    //发送季检提醒
	$('#sendQualificationExamWeixin').click(function() {
		var fieldArray =['tel','eCname','tel','qualificationExaminationDate'];	
		sendWeixin('#weixinDialog','#weixinForm',fieldArray,'sendQualificationInspection.do');  
    });
	//发送季检提醒短信	
	$('#sendQualificationExamSms').click(function() {
		var fieldArray =['tel','eCname','drvierType','licenseNo','qualificationExaminationDate'];
		sendSms('#smsDialog','#smsForm',fieldArray);  
    });
	//导出检测Excel
	$('#export').click(function() {
	    	var rows = driverRemind_dg.datagrid('getSelections');
	    	console.info(rows)
	    	if(rows.length==0){
	    		$.messager.show({title:'提示',msg:'请选择要导出的车辆信息！'});
	    		return;
	    	}
	    	$.messager.confirm('提示','您当前共选择<span style="color:red">' + rows.length + '</span>条记录，是否立即导出？',function(b){
	    	    if(b){
	    		/*var cnames=[];*/
					var Ids=[];
		        for(var i=0;i<rows.length;i++){
		        	Ids.push(rows[i].id);
		    	}
	                var url = "/fleet-admin/employee/estaticExcle.do?type=qualificationExamination&Id=" +Ids.join(',');
				    window.location.href = url;
	    	    }
	    	});				
	    });
}//ready2函数在这里结束

//微信内容加载
function sendWeixin(dialogID,formID,fieldArray,method) {
	var rows = driverRemind_dg.datagrid('getSelections');
	if (rows.length > 0) {
		var phones = [];
		var contents = [];
		for ( var i = 0; i < rows.length; i++) {
			phones.push(rows[i].tel);
		}
		$.each(rows,function(i,row){
			var msg  = '';
			$.each(fieldArray,function(i,value){
				msg += columnNameJSON[value]+":"+row[value]+";";
			});
			contents.push(msg);
			$(formID).form('load', {
				    employeeName : $.cookie("userName"),
				    phone : phones.join(','),
					content : contents.join('\r\n'),
					smstips : rows.length,
				});	
		});
		fWeixinDialog(dialogID,formID,method).dialog('open');	
	} else {
		$.messager.show({
			msg : '请选择需要发送的信息！',
			title : '提示'
		});
	}
}

//微信发送定义及功能实现 '#weixinDialog'
function fWeixinDialog(dialogID,formID,method){ 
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
		        //url: 'http://101.227.242.229/fleet-welive/weixinTemplateMessage/sendLicenseInspection.do',//驾照提醒发送
		        url: '/fleet-welive/weixinTemplateMessage/'+method,//sendLicenseInspection.do',//  sendQualificationInspection.do,从业资格证提醒发送 /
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
	            	 if(result==""){
	                      $.messager.progress('close');	// 如果提交成功则隐藏进度条
	                      $(formID).form('clear');
	                      $.messager.alert('提示',resultStr);
	                      weixinDialog.dialog('close');
	            	 }else{
	            		 $.messager.progress('close');	// 如果表单是无效的则隐藏进度条
	            		 $.messager.alert('提示',resultStr);
	            		 weixinDialog.dialog('close');
	            	 }	 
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
			driverRemind_dg.datagrid('unselectAll');
		}
	}]
}).dialog('close');
};

//短信内容加载
function sendSms(dialogID,formID,fieldArray) {
	var rows = driverRemind_dg.datagrid('getSelections');
	if (rows.length > 0) {
		var phones = [];
		var contents = [];
		for ( var i = 0; i < rows.length; i++) {
			phones.push(rows[i].tel);
		}
		$.each(rows,function(i,row){
			var msg  = '';
			$.each(fieldArray,function(i,value){
				msg += columnNameJSON[value]+":"+row[value]+";";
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
            	 if(result==""){
                      $.messager.progress('close');	// 如果提交成功则隐藏进度条
                      $(formID).form('clear');
                      $.messager.alert('提示',resultStr);
                      smsDialog.dialog('close');
            	 }else{
            		 $.messager.progress('close');	// 如果表单是无效的则隐藏进度条
            		 $.messager.alert('提示',resultStr);
            		 smsDialog.dialog('close');
            	 }	
              }
             });	
		}
	} , {
		text : '取消',
		iconCls:'icon-redo',
		handler : function() {
			smsDialog.dialog('close');
			driverRemind_dg.datagrid('unselectAll');
		}
	}]
}).dialog('close');
};

function sendMsg(){//短信、微信群发
    var selectRows = driver_dg.datagrid('getSelections');
    if(selectRows.length == 0){
      $.messager.alert('提示','请选择需要发送的手机号！','error');
      return;
    }
    var fieldArray =['tel'];
	sendCommonMsg('#commonMsgDialog','#commonMsgForm',fieldArray);
	$("#writeMsg").keyup(function(){//输入短信内容，添加到短信发送中
      sendCommonMsg('#commonMsgDialog','#commonMsgForm',fieldArray);
    });  	      
}
//短信、微信群发内容加载
function sendCommonMsg(dialogID,formID,fieldArray) {
var rows = driver_dg.datagrid('getSelections');
	var contents = [];
	$.each(rows,function(i,row){
		var msg  = '';
		$.each(fieldArray,function(i,value){
			msg += columnNameJSON[value]+":"+row[value]+";";
			msg2 = $("#writeMsg").val();
			msg3 = msg +msg2;
		});
		contents.push(msg3);
		$(formID).form('load', {
			    username:'zy87302728',
			    Password:'1C1D28F7C44F322A142D1126A003A588',
				Content : contents.join('\r\n'),
				smstips : rows.length,
			});	
	});
	sendCommonMsgDialog(dialogID,formID).dialog('open');	
}
//短信、微信发送定义及功能实现
function sendCommonMsgDialog(DialogID,formID){ 
$(".tr").css('display','none');//不显示发送短信的用户名和密码
return commonMsgDialog = $(DialogID).show().dialog({
modal : true,
width:800,
height:320,
title : '发送短信/微信',
iconCls : 'icon-weixin',
buttons : [ {
	text : '发送短信',
	iconCls:'icon-sms',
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
                  commonMsgDialog.dialog('close');
          }
         });	
	}
} , {
	text : '发送微信',
	iconCls:'icon-weixin',
	handler : function() {
		$.messager.progress();	// 显示进度条
		$.ajax({
	        type: "POST",
	        url: '/fleet-welive/weixinTemplateMessage/sendTaskToDriver.do',
	        data: {
                content: $("#Content").val(),
                //employeeName:$.cookie("userName")
            },
	        dataType: "json",
//	        crossDomain: true, 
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
                      commonMsgDialog.dialog('close');
	        },
            error:function(XMLHttpRequest, textStatus, errorThrown){
                //通常情况下textStatus和errorThrown只有其中一个包含信息
                this;   //调用本次ajax请求时传递的options参数
                $.messager.progress('close');
                $.messager.alert('提示','内部错误');
             }
	    });
	}
},{
	text : '取消',
	iconCls:'icon-redo',
	handler : function() {
		$(formID).form('clear');
		commonMsgDialog.dialog('close');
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
//文本内空格自动消除
function ignoreSpaces(string) {
	var temp = "";
	string = '' + string;
	splitstring = string.split(" ");
	for(var i = 0; i < splitstring.length; i++)
	temp += splitstring[i];
	return temp;
}

function editRemind() {//修改提醒时间
	var rows = driverRemind_dg.datagrid('getSelections');
	if (rows.length == 1) {
		if (editRow != undefined) {
			driverRemind_dg.datagrid('endEdit', editRow);
		}
		if (editRow == undefined) {
			var index = driverRemind_dg.datagrid('getRowIndex', rows[0]);
			driverRemind_dg.datagrid('beginEdit', index);
			editRow = index;
			driverRemind_dg.datagrid('selectRow',editRow);
		}
	} else {
	    $.messager.show({
	    msg : '每次只能编辑一行，您可以双击快速修改多个时间！',
	    title : '提示'
        });
	}
}

function saveRemind() {//保存修改后的提醒时间
	var rows = driverRemind_dg.datagrid('getRows');
	for ( var i = 0; i < rows.length; i++) {
		driverRemind_dg.datagrid('endEdit', i);
	}
	var changeRows = driverRemind_dg.datagrid('getChanges');
	if (changeRows.length) {
		var updated = driverRemind_dg.datagrid('getChanges', "updated");
		var effectRow = new Object();
		if (updated.length) {
			effectRow["updated"] = JSON.stringify(updated);
		}
		$.post("/fleet-admin/contact/save.do", effectRow,
				function(data) {
					if (data == 'success') {
						$.messager.show({
							title : '提示',
							msg : '保存成功'
						});
						//driverRemind_dg.datagrid('reload');	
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
    driverRemind_dg.datagrid('rejectChanges');
    driverRemind_dg.datagrid('unselectAll');
    driverRemind_dg.datagrid('reload');
}