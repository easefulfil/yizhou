var container_dg;
var container_form;
var fleetForm;
var fleetNoInput;
var fleetDialog;
var vehicleForm;
var vehicleNoInput;
var vehicleDialog;
var clientForm;
var clientNoInput;
var clientDialog;
var otherFleet_form;
var editRow = undefined;
$(function () {
	fleetForm = $('#fleetForm').form();
	fleetNoInput = fleetForm.find('[name=cname]').validatebox({//cname is validate
		required : true
	});
	fleetDialog = $('#fleetDialog').show().dialog({
		modal : true,
		title : '添加车队信息',
		minimizable:true,
		maximizable:true,
		buttons : [ {
			text : '确定',
			iconCls : 'icon-save',
			plain : true,
			handler : function() {	 
				 var cname = $('#fleetFront + span .combo-text').val();
				 $('#fleetHidden').val(cname);
				 var inserted = serializeObject($('#fleetForm'));
                 var insertedStr="["+JSON.stringify(inserted)+"]";
                 var url='/fleet-admin/contact/save.do?inserted='+insertedStr;
                 fleetForm.form('submit', {
						url : url,
						success : function(data) {
							console.info(data)
							var d = $.parseJSON(data);
							if (d == 'success') {
								fleetDialog.dialog('close');
								$.messager.show({
									msg : '车队信息创建成功！',
									title : '提示'
								});
								container_dg.datagrid('reload');
								containerCarry_dg.datagrid('reload');
							}
							else{
								$.messager.show({
									msg : '车队已存在！请检查车队名称和联系电话是否有重复！',
									title : '提示'
								});
							}
						}
					});
				}
			//}
		} ,{
		text:'取消',
		iconCls :'icon-no',
		plain : true,
		handler:function(){
		 $('#fleetDialog').show().dialog('close');
		 container_dg.datagrid('unselectAll');//确保能够双击行编辑，与双击行中selectRow配合使用
		}
		}]
	}).dialog('close');
	clientForm = $('#clientForm').form();
	clientNoInput = clientForm.find('[name=cname]').validatebox({//cname is validate
		required : true
	});
	clientDialog = $('#clientDialog').show().dialog({
		modal : true,
		title : '添加客户信息',
		minimizable:true,
		maximizable:true,
		buttons : [ {
			text : '确定',
			iconCls : 'icon-save',
			plain : true,
			handler : function() {	 
				 var cname = $('#clientFront + span .combo-text').val();
				 $('#clientHidden').val(cname);
				 var inserted = serializeObject($('#clientForm'));
                 var insertedStr="["+JSON.stringify(inserted)+"]";
                 var url='/fleet-admin/contact/save.do?inserted='+insertedStr;
                 clientForm.form('submit', {
						url : url,
						success : function(data) {
							console.info(data);
							
							var d = $.parseJSON(data);
							if (d == 'success') {
								clientDialog.dialog('close');
								$.messager.show({
									msg : '客户信息创建成功！',
									title : '提示'
								});
								container_dg.datagrid('reload');
								containerCarry_dg.datagrid('reload');
							}
							else{
								$.messager.show({
									msg : '客户已存在！请检查客户名称、邮箱、手机和客户名称是否重复！',
									title : '提示'
								});
							}
						}
					});
				}
			//}
		} ,{
		text:'取消',
		iconCls :'icon-no',
		plain : true,
		handler:function(){
		 $('#clientDialog').show().dialog('close');
		 container_dg.datagrid('unselectAll');//确保能够双击行编辑，与双击行中selectRow配合使用
		}
		}]
	}).dialog('close');
	vehicleForm = $('#vehicleForm').form();
	vehicleNoInput = vehicleForm.find('[name=cname]').validatebox({//cname is validate
		required : true
	});
	vehicleDialog = $('#vehicleDialog').show().dialog({
		modal : true,
		title : '添加外部车辆信息',
		minimizable:true,
		maximizable:true,
		buttons : [ {
			text : '确定',
			iconCls : 'icon-save',
			plain : true,
			handler : function() {
				 var vehicleNo = $('#vehicleFront + span .combo-text').val();
				 $('#vehicleHidden').val(vehicleNo);
				 var inserted = serializeObject($('#vehicleForm'));
                 var insertedStr=JSON.stringify(inserted);
                 var url='/fleet-admin/vehicle/save.do?inserted='+insertedStr;
                 vehicleForm.form('submit', {
						url : url,
						success : function(data) {
							console.info(data)
							try {
								var d = $.parseJSON(data);
								if (d) {
									vehicleDialog.dialog('close');
									$.messager.show({
										msg : '车辆信息创建成功！',
										title : '提示'
									});
									
								}
							} catch (e) {
								$.messager.show({
									msg : '车辆已存在！',
									title : '提示'
								});
							}
						}
					});
				}
			//}
		} ,{
		text:'取消',
		iconCls :'icon-no',
		plain : true,
		handler:function(){
		 $('#vehicleDialog').show().dialog('close');
		 container_dg.datagrid('unselectAll');//确保能够双击行编辑，与双击行中selectRow配合使用
		}
		}]
	}).dialog('close');
	
    container_dg = $("#container_dg").datagrid({
        title: '拖卡总单',
        width: 1200,
        height: 400,
        fit: true,
        border: false,
        method: "get",
        url: "/fleet-admin/container/list.do?businessType=container",
        queryParams: {
            queryOption: 'startTime',
            startTime: $('#tomorrow').datebox('getValue')
        },
        idField: 'id',
        remoteSort: false,
        multiSort: true,
        pagination: true,
        pageSize : 30,//每页显示10条
		pageList : [ 30, 40, 50, 100, 200, 400],//选择每页显示条数
        rownumbers: true,
//        onBeginEdit: function(rowIndex, rowData){
//        	var fleetNameValue = rowData.fleetNameTxt;
//        	if(fleetNameValue == undefined){
//        		fleetNameValue = "一洲车队";
//        	}
//        	$.ajax({
//                url: ' /fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=集卡&fleetName=' + fleetNameValue,
//                dataType: 'json',
//                success: function(data) {
//                    var target = container_dg.datagrid('getEditor', {
//                        'index': rowIndex,
//                        'field': 'vehicleNo'
//                    }).target;
//                    target.combobox('loadData', data);
//                },error:function(){
//    				$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
//    			}
//            });
//        },
        sortName: 'id',
        sortOrder: 'asc',//按业务号递增排序
        frozenColumns: [[
            {field:'checkbox',checkbox:true},
            {field: 'id',title:'id'},
            {field: 'checkSign', title: '审核签字', width: 60, sortable: true, halign: 'center', hidden: true,},
        ]],
        columns: [[
            {
                field: 'fleetName', title: '车队', width: 100, sortable: true, halign: 'center',
                formatter: function (value, rowData, rowIndex) {
                    return rowData.fleetNameTxt;//将该id值映射到文本，其中文本字段来自扩展httpContainer对象中
                },
                editor: {
                    type: 'combobox',
                    options: {
                        panelHeight: 300,
                        sortable: true,
                        valueField: 'id',
                        textField: 'cname',
                        url: '/fleet-admin/contact/getContactCombox.do?type=车队&businessType=集卡',//%2B是避免“+”号被处理为空
                        editable: true,
                        required: false,
                        filter: filterPinYin,
                        onSelect: function (rec) {
                            var tempIndex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
                            
                            var ed = container_dg.datagrid('getEditor', {index: tempIndex, field: 'fleetName'});
                            if (ed.target.combobox('getText') == "外部车队") {
                                container_dg.datagrid('unselectAll');
                                container_dg.datagrid('selectRow', tempIndex);
                                var row = container_dg.datagrid('getSelected');
                                openOtherFleetDialog(container_dg, row, tempIndex);
                            }
                            
                         	//设置默认的车队名
    						if(rec == undefined)
    							fleetName = '一洲车队';
    						else
    							fleetName =rec.cname;

                            $.ajax({
                                url: ' /fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=集卡&fleetName=' + fleetName,
                                dataType: 'json',
                                success: function(data) {
                                	var temp;
                                	temp = container_dg.datagrid('getEditor', {
                                        'index': tempIndex,
                                        'field': 'selfCode'
                                    }).target;
                                	if(temp == '' || temp == '0'){
                                		temp.val('');
                                	}
                                	temp = container_dg.datagrid('getEditor', {
                                        'index': tempIndex,
                                        'field': 'driverName'
                                    }).target;
                                	if(temp == '' || temp == '0'){
                                		temp.val('');
                                	}
                                	temp = container_dg.datagrid('getEditor', {
                                        'index': tempIndex,
                                        'field': 'driverTel'
                                    }).target;
                                	if(temp == '' || temp == '0'){
                                		temp.val('');
                                	}
                                    var target = container_dg.datagrid('getEditor', {
                                        'index': tempIndex,
                                        'field': 'vehicleNo'
                                    }).target;
                                    target.combobox('clear');
                                    target.combobox('loadData', data);
                                },error:function(){
                    				$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
                    			}
                            });
                        }
                    }
                }
            },
            {
                field: 'vehicleNo', title: '车号', width: 80, sortable: true, halign: 'center',
                formatter: function (value, rowData, rowIndex) {
                    return rowData.vehicleNoTxt;//将该id值映射到文本，其中文本字段来自扩展httpContainer对象中
                },
                editor: {
                    type: 'combobox',
                    options: {
                        panelHeight: "300",
                        valueField: 'id',
                        sortable: true,
                        textField: 'vehicleNo',
                        required: false,
                        filter : filterPinYin,
                        onShowPanel : function() {
						 	var tempIndex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
						 	var target = container_dg.datagrid('getEditor', {
										'index' : tempIndex,
										'field' : 'fleetName'
									}).target;
							var getFleetName = target.combobox('getText');
							$(this).combobox('reload', ' /fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=集卡&fleetName=' + getFleetName);
						},
                        onSelect: function (rec) {	//选择车号的时候关联司机及司机手机号
                        	console.log(rec)
                            var tempIndex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
                            
                            var selfCodeTarget = container_dg.datagrid('getEditor', {
                                'index': tempIndex,
                                'field': 'selfCode'
                            }).target;
                            if (rec == undefined) {
                            	selfCodeTarget.val('');
                            } else {
                            	selfCodeTarget.val(rec.selfCode);
                            }
                            
                            var driverNameTarget = container_dg.datagrid('getEditor', {
                                'index': tempIndex,
                                'field': 'driverName'
                            }).target;
                            //if(driverNameTarget.val() == '' || driverNameTarget.val() == '0'){
	                            if (rec == undefined) {
	                                driverNameTarget.val('');
	                            } else {
	                                driverNameTarget.val(rec.driver);
	                            }
                            //}
                            
                            var driverTelTarget = container_dg.datagrid('getEditor', {
                                'index': tempIndex,
                                'field': 'driverTel'
                            }).target;
                            //if(driverTelTarget.val() == '' || driverTelTarget.val() == '0'){
	                            if (rec == undefined) {
	                                driverTelTarget.val('');
	                            } else {
	                                driverTelTarget.val(rec.driverTel);
	                            }
                            //}
                        },
                    }
                }
            },
            
            {
                field: 'selfCode', title: '自编号', width: 80, sortable: true, halign: 'center',
                editor: {
                    type: 'text',
                }
            },
            {
                field: 'driverName', title: '司机', width: 80, sortable: true, halign: 'center',
                editor: {
                    type: 'text',
                }
            },
            {
                field: 'driverTel', title: '司机电话', width: 100, sortable: true, halign: 'center',
                editor: {
                    type: 'text',
                }
            },
            {
                field: 'billNo',
                title: '提单号',
                width: 120,
                sortable: true,
                halign: 'center',
                editor: {type: 'validatebox', options: {missingMessage: '请填写提单号', required: true}}
            },
            {
                field: 'boxNo',
                title: '箱号',
                width: 100,
                sortable: true,
                halign: 'center',
                editor: {type: 'text', options: {required: false}}
            },
            {
                field: 'sealNo',
                title: '封号',
                width: 100,
                sortable: true,
                halign: 'center',
                editor: {type: 'text', options: {required: false}}
            },
            {
                field: 'boxType', title: '箱型', width: 60, sortable: true, halign: 'center',
                formatter: function (value, rowData, rowIndex) {
                    return rowData.boxType;
                },
                editor: {
                    type: 'combobox',
                    options: {
                        panelHeight: "auto",
                        valueField: 'text',
                        textField: 'text',
                        url: '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=222',
                        editable: false,
                        required: false
                    }
                }
            },
            {
                field: 'startAddr',
                title: '装柜地点',
                width: 250,
                sortable: true,
                halign: 'center',
                editor: {type: 'text', options: {required: false}}
            },
            {
                field: 'startTime',
                title: '装柜时间',
                width: 120,
                sortable: true,
                halign: 'center',
                editor: {type: 'datetimebox', options: {editable: false, required: false}}
            },
            {
                field: 'clientName', title: '客户', width: 60, sortable: true, halign: 'center',
                formatter: function (value, rowData, rowIndex) {
                    return rowData.clientNameTxt;//将该id值映射到文本，其中文本字段来自扩展httpContainer对象中
                },
                editor: {
                    type: 'combobox',
                    options: {
                        panelHeight: 300,
                        panelWidth: 150,
                        valueField: 'id',
                        textField: 'cname',
                        url: '/fleet-admin/contact/getContactCombox.do?type=客户&businessType=集卡',
                        editable: true,
                        required: false,
                        filter: filterPinYin,
                        onSelect: function (rec) {
                            var rindex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
                            var clientEmailTarget = container_dg.datagrid('getEditor', {
                                'index': rindex,
                                'field': 'clientEmail'
                            }).target;
                            if (rec == undefined) {
                                clientEmailTarget.val('');
                            } else {
                                clientEmailTarget.val(rec.email);
                            }
                            var clientTelTarget = container_dg.datagrid('getEditor', {
                                'index': rindex,
                                'field': 'clientTel'
                            }).target;
                            if (rec == undefined) {
                                clientTelTarget.val('');
                            } else {
                                clientTelTarget.val(rec.tel);
                            }
                        },
                    }
                }
            },
            {
                field: 'clientEmail', title: '客户邮箱', width: 100, sortable: true, halign: 'center',
                editor: {
                    type: 'text',
                }
            },
            {
                field: 'clientTel', title: '客户手机', width: 100, sortable: true, halign: 'center', editor: {
                type: 'text',
            }
            },
            {
                field: 'money',
                title: '托卡费',
                width: 60,
                sortable: true,
                halign: 'center',
                editor: {type: 'numberbox', options : {
					precision:'2',
                    required: false
				}}
            },
            {
                field: 'otherCost',
                title: '其他费用',
                width: 70,
                sortable: true,
                halign: 'center',
                align: 'center',
                formatter: function (val, row) {
                        if (row.checkSign == '是') {
                            return '<img src="../../css/icons/icons/money_yen.png" align="absmiddle"/>\
	            		<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips">其他费用</a> ';
                        } else
                            return '<img src="../../css/icons/icons/money_yen.png" align="absmiddle"/>\
            		<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips" \
            		title="点击这里录入拖卡其他费用" \
            		onclick="popCostsWin(\'' + row.id + '\',\'' + businessTypeMap[0] + '\',\'' + '0' + '\',\'' + '0' + '\',\'' + row.vehicleNo + '\',\'' + row.vehicleNoTxt + '\',\'' + row.clientName + '\',\'' + row.clientNameTxt + '\',\'' + 'true'+ '\',\''+ '0' + '\',\'' + ''  + '\')">其他费用</a> ';
                    }
            },
            {
                field: 'whiteCon', title: '白卡', width: 60, sortable: true, halign: 'center', align: 'center',
                editor: {
                    type: 'checkbox',
                    options: {
                        on: '是',
                        off: '否'
                    }
                }
            },
            {
                field: 'waybillStatus', title: '任务状态', width: 60, sortable: true, halign: 'center', align: 'center',
                formatter: function statusFormatter(value) {
                    if (value == "任务接收") {
                        return "<div style='font-weight:700;color:yellow;background-color:green;margin:0px;padding:0px;'>已接收</div>";
                    } else {
                        return "<div style='font-weight:700;color:red;background-color:#CCCCCC;text-decoration:line-through'>未接收</div>";
                    }
                }
            },
            {
                field: 'remark',
                title: '备注',
                width: 60,
                sortable: true,
                halign: 'center',
                editor: {type: 'text', options: {required: false}}
            },
            {
                field: 'closingDate',
                title: '截关日',
                width: 100,
                sortable: true,
                halign: 'center',
                editor: {type: 'datebox', options: {editable: false, required: false}}
            },
            {
                field: 'reachTime',
                title: '到厂时间',
                width: 120,
                sortable: true,
                halign: 'center',
                editor: {type: 'datetimebox', options: {editable: false, required: false}}
            },
            {
                field: 'leaveTime',
                title: '出厂时间',
                width: 120,
                sortable: true,
                halign: 'center',
                editor: {type: 'datetimebox', options: {editable: false, required: false}}
            },
            {
                field: 'entryTime',
                title: '进港时间',
                width: 120,
                sortable: true,
                halign: 'center',
                editor: {type: 'datetimebox', options: {editable: false, required: false}}
            },
            {
                field: 'factoryTel',
                title: '工厂联系电话',
                width: 100,
                sortable: true,
                halign: 'center',
                formatter: zeroFormatter,
                editor: {type: 'numberbox', options: {required: false}}
            },
            {field: 'ton', title: '吨位', width: 60, sortable: true, halign: 'center', editor: {type: 'text'}},
            {field: 'cube', title: '体积', width: 60, sortable: true, halign: 'center', editor: {type: 'text'}},
            {field: 'amount', title: '件数', width: 60, sortable: true, halign: 'center', editor: {type: 'text'}},
            //{ field: 'externalVehicle', title: '外部车辆备注', width: 80, sortable: true,halign:'center',hidden:true,},
            {field: 'entryAddr', title: '进港地址', width: 60, sortable: true, halign: 'center', editor: {type: 'text'}},
            {field: 'voy', title: '船名航次', width: 60, sortable: true, halign: 'center', editor: {type: 'text'}},
            //{ field: 'voy', title: '航次', width: 60, sortable: true,halign:'center',hidden:true},
            //{ field: 'businessType', title: '业务类型', width: 60, sortable: true,halign:'center',editor:{type:'text'}},
        ]],
        toolbar: "#container_tb",
        onLoadSuccess: onLoadSuccess,
        onClickRow: onClickRow,
        onRowContextMenu: function (e, rowIndex, rowData) {
            e.preventDefault();
            $(this).datagrid('rejectChanges');//避免选中数据翻页以后仍然被选中
            $(this).datagrid('unselectAll');
            $(this).datagrid('selectRow', rowIndex);
            $('#menu').menu('show', {
                left: e.pageX,
                top: e.pageY
            });
        },
        onDblClickRow: function (rowIndex, rowData) {//双击编辑行
            if (rowData.checkSign != '是') {
                $(this).datagrid('beginEdit', rowIndex);
                editRow = rowIndex;
                $(this).datagrid('selectRow', editRow);//选中编辑行
                //autoChange($(this),editRow);
            }
            if (rowData.checkSign == '是') {
                $.messager.show({
                    title: '提示',
                    msg: '审核通过的数据不允许修改！'
                });
                return;
            }
        },
        onAfterEdit:function(){
        	$(this).datagrid("unselectAll");
        	$(this).datagrid("uncheckAll");
        	editRow = undefined;
        },
        rowStyler: rowStyler,
    });

    container_form = $('#container_form').form();
    container_dialog = $('#container_dialog').show().dialog({
        modal: true,
        title: '托单明细',
        minimizable: true,
        maximizable: true,
        onClose: function () {
            container_dg.datagrid('unselectAll');
            $('input:text').removeAttr("disabled");
        },
        onMinimize: function () {
            container_dg.datagrid('unselectAll');
            $('input:text').removeAttr("disabled");
        },
        buttons: [{
            id: 'popEdit_savebtn',
            text: '保存',
            iconCls: 'icon-save',
            plain: true,
            handler: function () {
                if ($("#checkSign").val() == '是') {
                    $.messager.alert('提示', '该条托单已经审核，不允许直接修改，如需修改请在运单中驳回！');
                    return;
                }
                else {
                    var changeVehicleNoText = $('#changeVehicleNo').combobox('getText');//使得combobox输入也能够保存
                    $('#changeVehicleNo').combobox('setValue', changeVehicleNoText);
                    var changeClientText = $('#changeClient').combobox('getText');
                    $('#changeClient').combobox('setValue', changeClientText);
                    var popUpdated = serializeObject($('#container_form'));
                    var updatedStr = JSON.stringify(popUpdated);
                    var url = '/fleet-admin/container/popSave.do?popUpdated=' + updatedStr;
                    container_form.form('submit', {
                        url: url,
                        success: function (data) {
                            container_dialog.dialog('close');
                            $.messager.show({
                                msg: '托单修改成功！',
                                title: '提示'
                            });
                            container_dg.datagrid('reload');
                        }
                    });
                }
            }
        }, {
            text: '取消',
            iconCls: 'icon-no',
            plain: true,
            handler: function () {
                $('#container_dialog').show().dialog('close');
                container_dg.datagrid('unselectAll');//确保能够双击行编辑，与双击行中selectRow配合使用
                $('input:text').removeAttr("disabled");
            }
        }]
    }).dialog('close');
    
});

//审核
function checkBill(dgId){
	var rows = dgId.datagrid("getSelections");
	if(rows[0].checkSign =='是'){
				    $.messager.show({
                         title : '提示',
                         msg : '所选数据已经审核，请重新选择！'
                        });
                        return;
                        }
	if(rows.length>0&&rows[0].checkSign !='是'){
		console.log(rows);
		//vehicleNoTxt billNo boxNo sealNo clientNameTxt
		for(var i=0;i<rows.length;i++){
			if(rows[i].vehicleNoTxt==""||rows[i].billNo==""||rows[i].boxNo==""||rows[i].sealNo==""||rows[i].clientNameTxt==""){
				   $.messager.show({
                       title : '提示',
                       msg : '请检查车号、提单号、箱号、封号、客户是否为空'
                      });
                      return;
			}
		}
		
		$.messager.confirm('提示', '您即将审核<span class="label-info">'+rows.length+'</span>条数据，审核后数据将不能修改、删除，您确定执行此操作吗？', function(r){
			if (r){
				var ids = new Array();
				for(var i=0;i<rows.length;i++){
					ids.push(rows[i].id);
				}
				lockBill(dgId,ids);
			}
		});
	}
}
//查询信息提示
var messagerObj = {
		"timeQueryOption":{
			"startTime":"装柜时间",
			"leaveTime":"出厂时间",
			"entryTime":"进港时间"
		},
		"queryOption":{
			"startTime":"装柜时间",
			"billNo":"提单号",
			"boxNo":"箱号",
			"fleetName":"车队",
			"clientName":"客户",
			"vehicleNo":"车牌号",
			"selfCode":"自编号"
		}
};
function goQuery(queryOption){
	var typeRadio = $('input:radio:checked').val();
	queryOption = (!typeRadio)?"startTime":typeRadio;
	$("#queryOption").attr("value", queryOption);
	if ($("#selectTime").combobox('getValue') == 'leaveTime')
        $("#timeQueryOption").val("leaveTime");
    if ($("#selectTime").combobox('getValue') == 'startTime')
        $("#timeQueryOption").val("startTime");
    if ($("#selectTime").combobox('getValue') == 'entryTime')
        $("#timeQueryOption").val("entryTime");
    if($("#selectTime").combobox('getValue') == '--请选择--'){
    	$('#timeStart').datebox('setValue', '');
        $('#timeEnd').datebox('setValue', '');
        $('#timeQueryOption').val('');
    }
    if ($("#selectTime").combobox('getValue') != '--请选择--') {
    	 $('#tomorrow').datebox('setValue', '');
    	 if ($("#timeStart").datebox('getValue') == '') {
             $.messager.show({title:'提示', msg:'请选择起始日期！'});
             return;
         }
    }
    if ($("#timeStart").datebox('getValue') != '') {
    	 $('#tomorrow').datebox('setValue', '');
    }
    //提示信息
    var currSearchForm = serializeObject($('#containerSearchForm'));
    var msgShow = "";
    if(currSearchForm.timeEnd=="")
		currSearchForm.timeEnd = "今天";
	if(currSearchForm.queryText=="")
		currSearchForm.queryText = "全部";
	
    if(currSearchForm.timeQueryOption!=""){//查询时间按时间段
    	if(currSearchForm.queryOption=="startTime"){//单纯地按时间段
    		msgShow+="【"+messagerObj.timeQueryOption[currSearchForm.timeQueryOption]+
			"】："+currSearchForm.timeStart+"--"+currSearchForm.timeEnd;
    	}else{//时间段+其他参数
    		msgShow+="【"+messagerObj.timeQueryOption[currSearchForm.timeQueryOption]+
			"】："+currSearchForm.timeStart+"--"+currSearchForm.timeEnd+"<br/>【"
			+messagerObj.queryOption[currSearchForm.queryOption]+"】："+currSearchForm.queryText;
    	}
    	
    }else{//查询时间按装柜时间
    	if(currSearchForm.queryOption=="startTime")//单纯按装柜时间
    		msgShow += "【装柜时间】："+currSearchForm.startTime;
    	else//装柜时间+其他参数
    		msgShow+="【装柜时间】："+currSearchForm.startTime+"<br/>【"+messagerObj.queryOption[currSearchForm.queryOption]+"】："+currSearchForm.queryText;
    }
    $.messager.show({
    	title:'提示',
    	msg:'当前选择的查询条件为：<br/>'+msgShow,
    	width:300
    });
    
    $('#container_dg').datagrid('load',serializeObject($('#containerSearchForm')));   
    console.info(serializeObject($('#containerSearchForm')));
	
}
function append_fleetName() {
	$('#fleetFront').combobox('reload');
	fleetDialog.dialog('open');
	fleetNoInput.validatebox({
		required : true
	});
	fleetForm.form('clear');
	fleetForm.find('[name=type]').val("车队");
	var data = $('#select_Dic').combobox('getData');
	$('#select_Dic').combobox('select', data[0].value);
}	
function append_vehicleNo() {
	$('#ownCompanyComboBox').combobox('reload');
	$('#vehicleFront').combobox('reload');
	vehicleDialog.dialog('open');
	vehicleNoInput.validatebox({
		required : true
	});
	vehicleForm.form('clear');
	vehicleForm.find('[name=isjk]').val("是");
	vehicleForm.find('[name=isDhy]').val("否");
	var data = $('#businessType').combobox('getData');
	$('#businessType').combobox('select', data[0].value);
}

function append_clientName() {
	$('#clientFront').combobox('reload');
	clientDialog.dialog('open');
	clientNoInput.validatebox({
		required : true
	});
	clientForm.form('clear');
	clientForm.find('[name=type]').val("客户");
	var data = $('#clientType').combobox('getData');
	$('#clientType').combobox('select', data[0].value);
}

function goClear() {
    //$('#containerSearchForm').form('clear');
	$("#vehicleNoCombo").combobox('setValue','');
    $('#queryText').val('');
    $('#timeStart').datebox('setValue', '');
    $('#timeEnd').datebox('setValue', '');
    $('#tomorrow').datebox('setValue', tomorrowTime);
    $("#selectTime").combobox('setValue', '--请选择--');
    $('#queryOption').val('startTime');
    $("#timeQueryOption").val('');
    $('input[name="queryRadio"]:checked').removeAttr("checked");
    goQuery('startTime');
}