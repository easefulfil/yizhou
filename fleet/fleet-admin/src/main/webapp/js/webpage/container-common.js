    var lastIndex;

	var baseUrl = "/fleet-admin/container/";
	
    function openOtherFleetDialog(dgId,row, tempIndex) {
        otherFleet_form = $('#otherFleet_form').form();
        otherFleet_dialog = $('#otherFleet_dialog').show().dialog({
            title: '外部车队登记',
            minimizable: false,
            maximizable: false,
            buttons: [{
                text: '确定',
                iconCls: 'icon-save',
                plain: true,
                handler: function() {
                    var edDriverName = dgId.datagrid('getEditor', {
                        index: tempIndex,
                        field: 'driverName'
                    });
                    edDriverName.target.val($('#driverName').val());
                    var edVehicleNo = dgId.datagrid('getEditor', {
                        index: tempIndex,
                        field: 'vehicleNo'
                    });
                    edVehicleNo.target.combobox('setValue', $('#vehicleNo').val());
                    var edDriverTel = dgId.datagrid('getEditor', {
                        index: tempIndex,
                        field: 'driverTel'
                    });
                    edDriverTel.target.val($('#driverTel').val());

                    $('#otherFleet_dialog').show().dialog('close');
                }
            },
            {
                text: '取消',
                iconCls: 'icon-no',
                plain: true,
                handler: function() {
                    $('#otherFleet_dialog').show().dialog('close');
                    var edFleetName = dgId.datagrid('getEditor', {
                        index: tempIndex,
                        field: 'fleetName'
                    });
                    if(edFleetName.target.combobox('getValue')=='外部车队')
                        edFleetName.target.combobox('setValue','');
                }
            }]
        }).dialog('close');
        otherFleet_dialog.dialog('open');
        otherFleet_form.form('clear');
        otherFleet_form.form('load', {
            id: row.id,
            fleetName: row.fleetName,
            driverName: row.driverName,
            vehicleNo: row.vehicleNo,
            driverTel: row.driverTel,
        });
    }
function insert(dgId,businessType) {
	dgId.datagrid('endEdit', lastIndex);
	initData = {
		id : '',
		editTime : '',
		startTime : '',
		editName : $.cookie('userName')
	};
	$.ajax({
		url : baseUrl + 'insert.do',
		data : {businessType:businessType},
		cache : false,
		dataType : "json",
		success : function(r) {
			if (r.success) {
				var ret = r.obj.split('&&');
				initData.id = ret[0];
				//initData.startTime = ret[1];
				initData.startTime = (dgId == container_dg)?$("#tomorrow").datebox("getValue"):$("#carryTime").datebox("getValue");
				initData.editTime = ret[2];
				dgId.datagrid('appendRow', initData);
				lastIndex = dgId.datagrid('getRows').length - 1;
				dgId.datagrid('selectRow', lastIndex);
				dgId.datagrid('beginEdit', lastIndex);
                dgId.datagrid('getEditor', {index:lastIndex,field:"fleetName"}).target.combobox('select','3121');//默认添加的是“一洲车队”
				var ed = dgId.datagrid('getEditors', lastIndex);
				for ( var i = 0; i < ed.length; i++) {
					var e = ed[i];
					if (e) {
						$(e.target).bind("keyup", function() {
							toUpper($(this));
							//writeToCombo($(this));
						}).bind("change", function() {
							toUpper($(this));
							//writeToCombo($(this));
						});
					}
				}
			} else {
				$.messager.show({
					msg : '添加托单失败!',
					title : '提示'
				});
			}
		},error:function(){
			$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
		}
	});
}
    /*function insert(){
    	dgId.datagrid('endEdit', lastIndex);
    	dgId.datagrid('appendRow',{
			
		});
		lastIndex = dgId.datagrid('getRows').length-1;
		dgId.datagrid('selectRow', lastIndex);
		dgId.datagrid('beginEdit', lastIndex);
}*/

	function imports(dgId){
		if(dgId==container_dg)
			document.importForm.action="/fleet-admin/commonImport/importExcel.do?type=CONTAINER";
		else
			document.importForm.action="/fleet-admin/commonImport/importExcel.do?type=CONTAINER_CARRY";
		$('#uploadFile').window({title:"导入"+((dgId==container_dg)?'【拖卡】':'【带货】')+"Excel文件"});
        $('#uploadFile').window('open');//open fileUpload window to import
        $(function(){  
            $('#form1').form({  
                success:function(data){  
                	if(data == "")
                		$.messager.show({
                			title:'系统提示',
                			msg:'导入成功！'
                		});
                	else
                        $.messager.alert('系统提示', data, 'info');
                	dgId.datagrid('reload');
                    $('#uploadFile').window('close');
                    $('#form1').form("clear");//清空以便下次重新选择文件
                }  
            });  
        });
    }
	function rejectChooseExcel(){
		$("#uploadFile").window('close');
	}
    function removes(dgId) {
				var selectedRows = dgId.datagrid('getSelections');//获得选中项
				var rows = [];
				for(var i=0;i<selectedRows.length;i++){
					if(selectedRows[i].checkSign !='是'){
						rows.push(selectedRows[i]);
	                }
				}
				if (rows.length>0) {
			    var billNos = [];
			    for ( var i = 0; i < rows.length; i++) {
				    billNos.push(rows[i].billNo);
			    }
			    $.messager.confirm('提示','您确定要删除当前选择的<span style="color:red">'+ rows.length + '</span>条记录吗？【审核后的数据不能被删除】',function(b){
				    if(b){
				    var ids=[];
				    for(i=0;i<rows.length;i++){
				    ids.push(rows[i].id);
				    }
				    $.ajax({
                    url : baseUrl+'delete.do',
                    data : {ids : ids.join(',')},
                    dataType : 'json',
                    success : function(r) {
                    dgId.datagrid('load');
                    dgId.datagrid('unselectAll');
                    if(r=='success')
                      $.messager.show({title:'提示',msg:'删除成功！'});
                    else
                      $.messager.show({title:'提示',msg:'删除失败！'});  	
                    },error:function(){
        				$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
        			}
                    });
				    }
				});
		        }else{
				$.messager.alert('提示','请选择删除未审核的数据！','error');
				}
				}
	function save(dgId) {
		var rows = dgId.datagrid('getRows');
        for ( var i = 0; i < rows.length; i++) {
         dgId.datagrid('endEdit', i);
        }
				    if($('.datagrid-editable-input.validatebox-invalid').length>0)//提单不为空
					{
					$.messager.show({title:'警告',msg:'必填信息不能为空！'});
					return;
					}
					if (dgId.datagrid('getChanges').length) {
                        var inserted = dgId.datagrid('getChanges', "inserted");
                        var updated = dgId.datagrid('getChanges', "updated");
                        console.log(inserted,updated)
                        var effectRow = new Object();
                            if (inserted.length) {
                            	console.log(inserted.length)
                            effectRow["inserted"] = JSON.stringify(inserted);
                            }
                            if (updated.length) {
                            	console.log(updated.length)
                            effectRow["updated"] = JSON.stringify(updated);
                            }
                        dgId.datagrid('unselectAll');
                         $.post(baseUrl+"save.do", effectRow, function(data) {
                        	 console.log(effectRow)
                        	 if(data=='success'){
                               editRowIndex=undefined;
                               $.messager.show({
                               title : '提示',
                               msg : '保存成功'
                              });
                              dgId.datagrid('reload');
                            }
                         }, "JSON").error(function() {
                              $.messager.show({
                               title : '提示',
                               msg : '保存失败'
                              });
                         });
				    }
				    
			    }
	function edit(dgId) {
					var rows = dgId.datagrid('getSelections');
					if(rows[0].checkSign =='是'){
				    $.messager.show({
                         title : '提示',
                        msg : '审核通过的数据不允许修改！'
                        });
                        return;
                        }
					/*if (rows.length != 1) {
						$.messager.show({
                               title : '提示',
                               msg : '一次只能修改一条数据！'
                              });
						return;
					}*/
						if (rows[0].checkSign !='是') {
							editRowIndex = undefined;
							var index =dgId.datagrid('getRowIndex', rows[0]);
							dgId.datagrid('beginEdit', index);
							editRowIndex = index;
							dgId.datagrid('selectRow',editRowIndex);
							autoChange(dgId,editRowIndex);//构建拖卡的大写转换
							/*if(dgId == "containerCarry_dg"){
								setEditing(editRowIndex);//构建带货中烟自动计算的按钮
							}*/
							for(var i = 0;i<rows.length;i++){
								var index = dgId.datagrid('getRowIndex', rows[i]);
								dgId.datagrid('beginEdit', index);
							}
						}
				
				}
	function popEdit(dgId) {
		var rows = dgId.datagrid('getSelections');
		container_dialog.dialog('open');
		container_form.form('clear');
		$('#popEdit_savebtn').linkbutton('enable');
		$('input:text').removeAttr("disabled");
		if(rows[0].checkSign=='是'){
			$.messager.alert('提示','该条托单已经审核，不允许直接修改，如需修改请在运单中驳回！');
			$('#popEdit_savebtn').linkbutton('disable');
			$('input:text').attr("disabled","disabled");
        }
		container_form.form('load', rows[0]);
		
			}
	function redo(dgId) {
					dgId.datagrid('rejectChanges');
					dgId.datagrid('unselectAll');
					if(dgId.datagrid('options').id == 'container_dg'){
						goQuery('startTime');
						editRow = undefined;
					}else{
						goQuery2('startTime');
						editRow2= undefined;
					}					
				}	

function checkBill(dgId){
	var selectedRows = dgId.datagrid("getSelections");
	var rows = [];
	for(var i=0;i<selectedRows.length;i++){
		if(selectedRows[i].checkSign !='是'){
			rows.push(selectedRows[i]);
		}
	}
	if(rows.length>0){
		$.messager.confirm('提示', '您即将审核<span class="label-info">'+rows.length+'</span>条数据，审核后数据将不能修改、删除，您确定执行此操作吗？', function(r){
			if (r){
				var ids = new Array();
				for(var i=0;i<rows.length;i++){
					ids.push(rows[i].id);
				}
				lockBill(dgId,ids);
			}
		});
	}else{
		$.messager.alert('提示','请选择未审核的数据进行审核！','error');
	}
}
function lockBill(dgId,ids){
	  var rows = dgId.datagrid("getSelections");
		$.ajax({
			  type: 'POST',
			  url: baseUrl+'checkBill.do',
			  data: {"ids":ids.join(',')},
			  success:function(result){
				  if(result=='success'){
					  $.messager.show({
	                               title : '提示',
	                               msg : '<span class="label-info">'+rows.length+'</span>条数据审核成功'
	                              });
					  dgId.datagrid("reload");
				  }else{
					  $.messager.show({
	                               title : '提示',
	                               msg : '审核失败'
	                              });
				  }
                  dgId.datagrid('unselectAll')
			  },error:function(){
					$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
				}
			});
	}
	
	function autoChange(dgId,editRowIndex){//绑定keyup及change事件
		var ed = dgId.datagrid('getEditors', editRowIndex);
		if(ed == null){
			ed = dgId.datagrid('getEditors', lastIndex);
			{
		        var e = ed[i];
		        if(e)
		        {
			        $(e.target).bind("keyup",function(){
	         	        writeToCombo($(this));
	         	        toUpper($(this));
	    	        }).bind("change", function(){
	         	        writeToCombo($(this));
	         	        toUpper($(this));
	    	        });
		        }
	        }
		}else{
			for (var i = 0; i < ed.length; i++)
	        {
		        var e = ed[i];
		        if(e)
		        {
			        $(e.target).bind("keyup",function(){
	         	        //writeToCombo($(this));
	         	        toUpper($(this));
	    	        }).bind("change", function(){
	         	        //writeToCombo($(this));
	         	        toUpper($(this));
	    	        });
		        }
	        }
		}       
	}
	function toUpper(validatebox)//小写转大写
    {
        var currentWords = $(validatebox).val();
        if (currentWords)
        {
            $(validatebox).val($(validatebox).val().toUpperCase());
        }
    }
	
	/*function writeToCombo(combobox)//返回combobox写入填充
	{
		var fieldName = ['fleetName','driverName','vehicleNo','driverTel'];
		for(var i=0;i<fieldName.length;i++){
			ed=dgId.datagrid('getEditor', {index : editRowIndex,field : fieldName[i]});
			if(ed == null){
				ed=dgId.datagrid('getEditor', {index : lastIndex,field : fieldName[i]});
				comboWords=ed.target.combobox('getText');
				console.info(comboWords);
				if(comboWords)
					{
					ed.target.combobox('setValue',comboWords);
					}
			}else{
				comboWords=ed.target.combobox('getText');
				console.info(comboWords);
				if(comboWords)
					{
					ed.target.combobox('setValue',comboWords);
					}
			}		
		}	
	}*/
	$(document).keydown(function(event){
		if(event.ctrlKey && event.which == 40){
		insert();
		}
		if (event.ctrlKey && event.which == 39){
		removes();
		}
		if (event.ctrlKey && event.altKey && event.which == 83){
			save();
		}
		}); 
