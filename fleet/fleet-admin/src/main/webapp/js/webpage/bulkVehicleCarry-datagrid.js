var containerCarry_dg;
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
var editRow2 = undefined;
$(function() {
	fleetForm = $('#fleetForm').form();
	fleetNoInput = fleetForm.find('[name=cname]').validatebox({ //cname is validate
		required: true
	});
	fleetDialog = $('#fleetDialog').show().dialog({
		modal: true,
		title: '添加车队信息',
		minimizable: true,
		maximizable: true,
		buttons: [{
			text: '确定',
			iconCls: 'icon-save',
			plain: true,
			handler: function() {
					var cname = $('#fleetFront + span .combo-text').val();
					$('#fleetHidden').val(cname);
					var inserted = serializeObject($('#fleetForm'));
					var insertedStr = "[" + JSON.stringify(inserted) + "]";
					var url = '/fleet-admin/contact/save.do?inserted=' + insertedStr;
					fleetForm.form('submit', {
						url: url,
						success: function(data) {
							console.info(data);
							var d = $.parseJSON(data);
							if (d == 'success') {
								fleetDialog.dialog('close');
								$.messager.show({
									msg: '车队信息创建成功！',
									title: '提示'
								});
								containerCarry_dg.datagrid('reload');
							} else {
								$.messager.show({
									msg: '车队已存在！请检查车队名称和联系电话是否有重复！',
									title: '提示'
								});
							}
						}
					});
				}
				//}
		}, {
			text: '取消',
			iconCls: 'icon-no',
			plain: true,
			handler: function() {
				$('#fleetDialog').show().dialog('close');
				containerCarry_dg.datagrid('unselectAll'); //确保能够双击行编辑，与双击行中selectRow配合使用
			}
		}]
	}).dialog('close');
	clientForm = $('#clientForm').form();
	clientNoInput = clientForm.find('[name=cname]').validatebox({ //cname is validate
		required: true
	});
	clientDialog = $('#clientDialog').show().dialog({
		modal: true,
		title: '添加客户信息',
		minimizable: true,
		maximizable: true,
		buttons: [{
			text: '确定',
			iconCls: 'icon-save',
			plain: true,
			handler: function() {
					var cname = $('#clientFront + span .combo-text').val();
					$('#clientHidden').val(cname);
					var inserted = serializeObject($('#clientForm'));
					var insertedStr = "[" + JSON.stringify(inserted) + "]";
					var url = '/fleet-admin/contact/save.do?inserted=' + insertedStr;
					clientForm.form('submit', {
						url: url,
						success: function(data) {
							console.info(data);
							var d = $.parseJSON(data);
							if (d == 'success') {
								clientDialog.dialog('close');
								$.messager.show({
									msg: '客户信息创建成功！',
									title: '提示'
								});
								containerCarry_dg.datagrid('reload');
							} else {
								$.messager.show({
									msg: '客户已存在！请检查客户名称、邮箱、手机和客户名称是否重复！',
									title: '提示'
								});
							}
						}
					});
				}
				//}
		}, {
			text: '取消',
			iconCls: 'icon-no',
			plain: true,
			handler: function() {
				$('#clientDialog').show().dialog('close');
				containerCarry_dg.datagrid('unselectAll'); //确保能够双击行编辑，与双击行中selectRow配合使用
			}
		}]
	}).dialog('close');
	vehicleForm = $('#vehicleForm').form();
	vehicleNoInput = vehicleForm.find('[name=cname]').validatebox({ //cname is validate
		required: true
	});
	vehicleDialog = $('#vehicleDialog').show().dialog({
		modal: true,
		title: '添加外部车辆信息',
		minimizable: true,
		maximizable: true,
		buttons: [{
			text: '确定',
			iconCls: 'icon-save',
			plain: true,
			handler: function() {
					var vehicleNo = $('#vehicleFront + span .combo-text').val();
					$('#vehicleHidden').val(vehicleNo);
					var inserted = serializeObject($('#vehicleForm'));
					var insertedStr = JSON.stringify(inserted);
					var url = '/fleet-admin/vehicle/save.do?inserted=' + insertedStr;
					vehicleForm.form('submit', {
						url: url,
						success: function(data) {
							console.info(data);
							try {
								var d = $.parseJSON(data);
								if (d) {
									vehicleDialog.dialog('close');
									$.messager.show({
										msg: '车辆信息创建成功！',
										title: '提示'
									});

								}
							} catch (e) {
								$.messager.show({
									msg: '车辆已存在！',
									title: '提示'
								});
							}
						}
					});
				}
				//}
		}, {
			text: '取消',
			iconCls: 'icon-no',
			plain: true,
			handler: function() {
				$('#vehicleDialog').show().dialog('close');
				containerCarry_dg.datagrid('unselectAll'); //确保能够双击行编辑，与双击行中selectRow配合使用
			}
		}]
	}).dialog('close');

	$("#carryTime").datebox({
		onSelect: function(date) {
			$('#timeStart2').datebox('setValue', '');
			$('#timeEnd2').datebox('setValue', '');
			$('#timeQueryOption2').val('');
			goQuery2('startTime');
		}
	}).datebox("setValue", todayTimeEn);
	containerCarry_dg = $("#containerCarry_dg").datagrid({
		title: '散货总单',
		width: 1200,
		height: 400,
		fit: true,
		border: false,
		pageSize: 30,
		//每页显示10条
		pageList: [30, 40, 50, 100, 200, 400],
		//选择每页显示条数
		method: "get",
		url: "/fleet-admin/BulkVehicle/list.do?businessType=bulkVehicleCarry",
		queryParams: {
			queryOption: 'startTime',
			startTime: $('#carryTime').datebox('getValue')
		},
        nowrap:false,
		idField: 'id',
		remoteSort: false,
		multiSort: true,
		pagination: true,
		sortName: 'id',
		sortOrder: 'asc',
		//按业务号递增排序
		pagination: true,
		rownumbers: true,
//		onBeginEdit: function(rowIndex, rowData) {
//			var fleetNameValue = rowData.fleetNameTxt;
//			if (fleetNameValue == undefined) {
//				fleetNameValue = "一洲车队";
//			}
//			$.ajax({
//				url: ' /fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=散货车&fleetName=' + fleetNameValue,
//				dataType: 'json',
//				success: function(data) {
//					var target = containerCarry_dg.datagrid('getEditor', {
//						'index': rowIndex,
//						'field': 'vehicleNo'
//					}).target;
//					target.combobox('loadData', data);
//				},
//				error: function() {
//					$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
//				}
//			});
//		},
		toolbar: "#containerCarry_tb",
		frozenColumns: [
			[{field:'checkbox',checkbox:true},
	         {field: 'id',title:'id'},
	        {
				field: 'checkSign',
				title: '审核签字',
				width: 60,
				sortable: true,
				halign: 'center',
				hidden: true,
			} ]
		],
		columns: [
			[{
				field: 'fleetName',
				title: '车队',
				width: 100,
				sortable: true,
				halign: 'center',
				formatter: function(value, rowData, rowIndex) {
					return rowData.fleetNameTxt;
				},
				editor: {
					type: 'combobox',
					options: {
						panelHeight: 300,
						valueField: 'id',
						textField: 'cname',
						url: '/fleet-admin/contact/getContactCombox.do?type=车队&businessType=散货车',
						//%2B是避免“+”号被处理为空
						editable: true,
						required: false,
						filter: filterPinYin,
						onSelect: function(rec) {
							var tempIndex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
							var ed = containerCarry_dg.datagrid('getEditor', {
								index: tempIndex,
								field: 'fleetName'
							});
							if (ed.target.combobox('getValue') == "外部车队") {
								containerCarry_dg.datagrid('unselectAll');
								containerCarry_dg.datagrid('selectRow', tempIndex);
								var row = containerCarry_dg.datagrid('getSelected');
								openOtherFleetDialog(containerCarry_dg, row, tempIndex);
							}
							
						 	//设置默认的车队名
							if(rec == undefined)
								fleetName = '一洲车队';
							else
								fleetName =rec.cname;


							$.ajax({
								url: ' /fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=散货车&fleetName=' + fleetName,
								dataType: 'json',
								success: function(data) {
									/*  中烟派车单带过来这三个数据，总单调度是不能修改
									containerCarry_dg.datagrid('getEditor', {
										'index': tempIndex,
										'field': 'selfCode'
									}).target.val('');
									containerCarry_dg.datagrid('getEditor', {
										'index': tempIndex,
										'field': 'driverName'
									}).target.val('');
									containerCarry_dg.datagrid('getEditor', {
										'index': tempIndex,
										'field': 'driverTel'
									}).target.val('');*/
									var target = containerCarry_dg.datagrid('getEditor', {
										'index': tempIndex,
										'field': 'vehicleNo'
									}).target;
									target.combobox('clear');
									target.combobox('loadData', data);
								},
								error: function() {
									$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
								}
							});
						}
					}
				}
			}, {
				field: 'vehicleNo',
				title: '车号',
				width: 80,
				sortable: true,
				halign: 'center',
				formatter: function(value, rowData, rowIndex) {
					return rowData.vehicleNoTxt;
				},
				editor: {
					type: 'combobox',
					options: {
						panelHeight: "300",
						valueField: 'id',
						textField: 'vehicleNo',
						url: '/fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=重型半挂车',
						required: false,
						filter : filterPinYin,
	                    onShowPanel : function() {
						 	var tempIndex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
						 	var target = containerCarry_dg.datagrid('getEditor', {
										'index' : tempIndex,
										'field' : 'fleetName'
									}).target;
							var getFleetName = target.combobox('getText');
							$(this).combobox('reload', '/fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=散货车&fleetName=' + getFleetName);
						},
						onSelect: function(rec) { //选择车号的时候关联司机及司机手机号
							var tempIndex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
							var selfCodeTarget = containerCarry_dg.datagrid('getEditor', {
								'index': tempIndex,
								'field': 'selfCode'
							}).target;
							if (rec == undefined) {
								selfCodeTarget.val('');
							} else {
								selfCodeTarget.val(rec.selfCode);
							}

							var driverNameTarget = containerCarry_dg.datagrid('getEditor', {
								'index': tempIndex,
								'field': 'driverName'
							}).target;
							if (rec == undefined) {
								driverNameTarget.val('');
							} else {
								driverNameTarget.val(rec.driver);
							}
							var driverTelTarget = containerCarry_dg.datagrid('getEditor', {
								'index': tempIndex,
								'field': 'driverTel'
							}).target;
							if (rec == undefined) {
								driverTelTarget.val('');
							} else {
								driverTelTarget.val(rec.driverTel);
							}
						},
					}
				}
			}, {
				field: 'selfCode',
				title: '外部车号备份',
				width: 80,
				sortable: true,
				halign: 'center',
				// editor: {
				// 	type: 'text',
				// }
			}, {
				field: 'driverName',
				title: '司机',
				width: 80,
				sortable: true,
				halign: 'center',
				// editor: {
				// 	type: 'text',
				// }
			}, {
				field: 'driverTel',
				title: '司机电话',
				width: 100,
				sortable: true,
				halign: 'center',
				// editor: {
				// 	type: 'text',
				// }
			},{
					field: 'clientName',
					title: '客户',
					width: 80,
					sortable: true,
					halign: 'center',
					formatter: function(value, rowData, rowIndex) {
						return rowData.clientNameTxt;
					},
					editor: {
						type: 'combobox',
						options: {
							panelHeight: 300,
							panelWidth: 150,
							valueField: 'id',
							textField: 'cname',
							url: '/fleet-admin/contact/getContactCombox.do?type=客户&businessType=散货车',
							editable: true,
							required: false,
							filter: filterPinYin,
							onSelect: function(rec) {
								var rindex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
								var clientEmailTarget = containerCarry_dg.datagrid('getEditor', {
									'index': rindex,
									'field': 'clientEmail'
								}).target;
								if (rec == undefined) {
									clientEmailTarget.val('');
								} else {
									clientEmailTarget.val(rec.email);
								}
								var clientTelTarget = containerCarry_dg.datagrid('getEditor', {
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
				// }, {
				// 	field: 'clientEmail',
				// 	title: '客户邮箱',
				// 	width: 100,
				// 	sortable: true,
				// 	halign: 'center',
				// 	editor: {
				// 		type: 'text',
				// 	}
				// }, {
				// 	field: 'clientTel',
				// 	title: '客户电话',
				// 	width: 100,
				// 	sortable: true,
				// 	halign: 'center',
				// 	editor: {
				// 		type: 'text',
				// 	}
				}, {
					field: 'carryType',
					title: '类型',
					width: 80,
					sortable: true,
					halign: 'center',
					formatter: function(value, rowData, rowIndex) {
						return rowData.carryType;
					},
					editor: {
						type: 'combobox',
						options: {
							panelHeight: "auto",
							valueField: 'text',
							textField: 'text',
							url: '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=333',
							editable: false,
							missingMessage: '请填写带货类型',
							required: true
						}
					}
				}, {
					field: 'startAddr',
					title: '始发地',
					width: 60,
					sortable: true,
					halign: 'center',
					editor: {
						type: 'combobox',
						options: {
							valueField: 'startAddr',
							textField: 'startAddr',
							url: '/fleet-admin/mileage/getAddrCombobox.do?businessType=散货',
							onShowPanel: function() {
								$(this).combobox('setValue', '');
							},
							onSelect: function(rec) {
								var tempIndex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
								$.ajax({
									url: ' /fleet-admin/mileage/getEndAddrCombox.do?businessType=散货&startAddr=' + rec.startAddr,
									dataType: 'json',
									success: function(data) {
										var target = containerCarry_dg.datagrid('getEditor', {
											'index': tempIndex,
											'field': 'endAddr'
										}).target;
										target.combobox('clear');
										target.combobox('loadData', data);
									},
									error: function() {
										$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
									}
								});
							},
						}
					}
				}, {
                field: 'endAddr',
                title: '目的地',
                width: 60,
                sortable: true,
                halign: 'center',
                editor: {
                    type: 'combobox',
                    options: {
                        valueField: 'endAddr',
                        textField: 'endAddr',
                        filter: filterPinYin,
                    }
                }
            	}, {
                field: 'entryAddr',
                title: '发-收货单位名称（任务单）',
                width: 120,
                sortable: true,
                halign: 'center',
				}, {
					field: 'startTime',
					title: '发运时间',
					width: 120,
					sortable: true,
					halign: 'center',
					editor: {
						type: 'datetimebox',
						options: {
							editable: false,
							required: false
						}
					}
				}, {
					field: 'endTime',
					title: '到货时间',
					width: 120,
					sortable: true,
					halign: 'center',
					editor: {
						type: 'datetimebox',
						options: {
							editable: false,
							required: false
						}
					}
				}, {
					field: 'waybillStatus',
					title: '数量描述',
					width: 450,
					sortable: true,
					halign: 'center',
					editor: {
						type: 'text',
					}
				}, {
					field: 'amount',
					title: '记重(吨)',
					width: 60,
					sortable: true,
					halign: 'center',
					editor: {
						type: 'text'
					}
				},
				/*{
								field: 'shortStop',
								title: '短驳地',
								width: 80,
								sortable: true,
								halign: 'center',
								editor: {
									type: 'text',
								}
							}, {
								field: 'type',
								title: '类型',
								width: 80,
								sortable: true,
								halign: 'center',
								formatter: function(value, rowData, rowIndex) {
									return rowData.type;
								},
								editor: {
									type: 'combobox',
									options: {
										panelHeight: "auto",
										valueField: 'text',
										textField: 'text',
										url: '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=333',
										editable: false,
										required: false
									}
								}
							}, {
								field: 'shortStopBox',
								title: '短驳箱数',
								width: 80,
								sortable: true,
								halign: 'center',
								editor: {
									type: 'text',
								}
							}, {
								field: 'shortStopFee',
								title: '短驳费',
								width: 80,
								sortable: true,
								halign: 'center',
								editor: {
									type: 'text',
								}
							},  {
								field: 'product',
								title: '产品',
								width: 80,
								sortable: true,
								halign: 'center',
								formatter: function(value, rowData, rowIndex) {
									return rowData.product;
								},
								editor: {
									type: 'combobox',
									options: {
										panelHeight: "auto",
										valueField: 'text',
										textField: 'text',
										url: '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=312',
										onShowPanel: function() {
											$(this).combobox("options").data.push({
												"id": "",
												"name": ""
											});
										},
										editable: true
									}
								}
							},   {
								field: 'putType',
								title: '装运类型',
								width: 60,
								halign: 'center',
								formatter: function(value, rowData, rowIndex) {
									return rowData.putType;
								},
								editor: {
									type: 'combobox',
									options: {
										panelHeight: "auto",
										valueField: 'text',
										textField: 'text',
										url: '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=332',
										editable: false
									}
								}
							}, */
				{
					field: 'carryRate',
					title: '运价率(收)',
					width: 60,
					sortable: true,
					halign: 'center',
					editor: {
						type: 'text'
					}
				}, {
					field: 'miles',
					title: '公里数(收)',
					width: 60,
					sortable: true,
					halign: 'center',
					editor: {
						type: 'text',
					}
				}, {
					field: 'money',
					title: '运费(收)',
					width: 80,
					sortable: true,
					halign: 'center',
					editor: {
						type: 'numberbox',//
						options: {
							precision:'2'
							//required: true
						}
					}
				}, {
					field: 'carryRateOut',
					title: '运价率(付)',
					width: 60,
					sortable: true,
					halign: 'center',
					editor: {
						type: 'text'
					}
				}, {
					field: 'milesOut',
					title: '公里数(付)',
					width: 60,
					sortable: true,
					halign: 'center',
					editor: {
						type: 'text',
					}
				}, {
					field: 'moneyOut',
					title: '运费(付)',
					width: 80,
					sortable: true,
					halign: 'center',
					editor: {
						type: 'numberbox',//
						options: {
							precision:'2'
							//required: true
						}
					}
				}, {
					field: 'remark',
					title: '备注',
					width: 150,
					halign: 'center',
					editor: {
						type: 'text',
						options: {
							required: false
						}
					}
				}, {
					field: 'otherCost',
					title: '其他费用',
					width: 100,
					sortable: true,
					halign: 'center',
					align: 'center',
					formatter: function(val, row) {
						if (row.checkSign == '是') {
							return '<img src="../../css/icons/icons/money_yen.png" align="absmiddle"/>\
	            		<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips">其他费用</a> ';
						} else return '<img src="../../css/icons/icons/money_yen.png" align="absmiddle"/>\
        		<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips" \
        		title="点击这里录入带货其他费用" \
        		onclick="popCostsWin(\'' + row.id + '\',\'' + businessTypeMap[4] + '\',\'' + '0' + '\',\'' + '0' + '\',\'' + row.vehicleNo + '\',\'' + row.vehicleNoTxt + '\',\'' + row.clientName + '\',\'' + row.clientNameTxt + '\',\'' + 'true' + '\',\'' + '0' + '\',\'' + '' + '\')">其他费用</a> ';
					}
				}, {
					field: 'backFlag',
					title: '回单回收',
					width: 50,
					halign: 'center',
					formatter: statusFormatter,
					editor: {
						type: 'checkbox',
						options: {
							on: '1',
							off: '0'
						}
					}
				},
			]
		],
		onLoadSuccess: onLoadSuccess,
		onClickRow: onClickRow,
		onRowContextMenu: function(e, rowIndex, rowData) {
			e.preventDefault();
			$(this).datagrid('rejectChanges'); //避免选中数据翻页以后仍然被选中
			$(this).datagrid('unselectAll');
			$(this).datagrid('selectRow', rowIndex);
			$('#menu').menu('show', {
				left: e.pageX,
				top: e.pageY
			});
		},
		onDblClickRow: function(rowIndex, rowData) {
			if (editRow2 != undefined) {
				containerCarry_dg.datagrid('endEdit', editRow2);
			}
			if (editRow2 == undefined && rowData.checkSign != '是') {
				editRow2 = rowIndex;
				containerCarry_dg.datagrid('unselectAll');
				containerCarry_dg.datagrid('selectRow', editRow2);
				containerCarry_dg.datagrid('beginEdit', rowIndex);
				setEditing(editRow2);
			}
			if (rowData.checkSign == '是') {
				$.messager.show({
					title: '提示',
					msg: '审核通过的数据不允许修改！'
				});
				return;
			}
		},
		rowStyler: rowStyler,
	});
});

function checkBill(dgId) {
	var rows = dgId.datagrid("getSelections");
	if (rows[0].checkSign == '是') {
		$.messager.show({
			title: '提示',
			msg: '所选数据已经审核，请重新选择！'
		});
		return;
	}
	if (rows.length > 0 && rows[0].checkSign != '是') {
		console.log(rows);
		//vehicleNoTxt billNo boxNo sealNo clientNameTxt
		for (var i = 0; i < rows.length; i++) {
			if (rows[i].vehicleNoTxt == "" || rows[i].clientNameTxt == "") {
				$.messager.show({
					title: '提示',
					msg: '请检查车号、客户是否为空'
				});
				return;
			}
		}

		$.messager.confirm('提示', '您即将审核<span class="label-info">' + rows.length + '</span>条数据，审核后数据将不能修改、删除，您确定执行此操作吗？',
			function(r) {
				if (r) {
					var ids = new Array();
					for (var i = 0; i < rows.length; i++) {
						ids.push(rows[i].id);
					}
					lockBill(dgId, ids);
				}
			});
	}
}

function carrymanage_otherCostManage(businessId, id) { // 打开带货费用窗口   
	var stateObject = {};
	var title = "浏览器的地址已经改变但是页面不刷新";
	var newUrl = "/fleet-admin/webpage/bulkVehicle/bulkVehicle-costs.html?businessId=" + businessId;
	history.pushState(stateObject, title, newUrl);
	if (sy.getUrlParam("id") == "undefined") {
		$.messager.alert('操作提示', '请先保存正在编辑的数据！', 'error');
		return false;
	} else {
		$('#cf').window('refresh', 'container-carryfee.html?businessId=' + businessId);
		$('#cf').window('open');
		containerCarry_dg.datagrid('unselectAll'); //only select current row when click
	}
}

function statusFormatter(value) {
	if (value == 1) {
		return "<div style='font-weight:700;color:yellow;background-color:green;margin:0px;padding:0px;'>回单</div>";
	} else {
		return "<div style='font-weight:700;color:red;background-color:#CCCCCC;text-decoration:line-through'>未回单</div>";
	}
}

function autoOperate() {
	var rows = containerCarry_dg.datagrid('getSelections');
	for (var i = 0; i < rows.length; i++) {
		var rowIndex = containerCarry_dg.datagrid('getRowIndex', rows[i]);
		containerCarry_dg.datagrid('endEdit', rowIndex);
	}
	var rows = containerCarry_dg.datagrid('getSelections');
	var list = [];

	var flag = true;

	for (var j = 0; j < rows.length; j++) {
		var row = rows[j];
		list.push(row.id);
//		var rowIndex = containerCarry_dg.datagrid('getRowIndex', row);
//		//var clientNameTag = row.clientNameTxt;
//		var startAddrTag = row.startAddr;
//		var endAddrTag = row.endAddr;
//		var startTimeTag = row.startTime;
//		var date = new Date(Date.parse(startTimeTag.replace(/-/g, "/")));
//		var amountTag = row.amount;
//		var contactId = row.clientName;
//		var vehicleId = row.vehicleNo;
//		var businessId = row.id;
//		/*if (clientNameTag != '浙江中烟') {
//			$.messager.alert('提示', '只有中烟可以自动计算，请选择确认客户是否为浙江中烟！', 'info');
//			continue;
//		}*/
//		var checkObj = {
//			'始发地': startAddrTag,
//			'目的地': endAddrTag,
//			'发运时间': startTimeTag,
//			'记重': amountTag,
//		};
//		var checkArray = [];
//		for (var i in checkObj) {
//			var temp = checkObj[i];
//			if (temp == "") {
//				checkArray.push(i);
//			}
//		}
//		if (checkArray.length != 0) {
//			if (flag == true) $.messager.alert('提示', '请将【<span style="text-decoration:underline">' + checkArray + '</span>】填写完整再执行计算！');
//			flag = false;
//			continue;
//		} else {
//			containerCarry_dg.datagrid('beginEdit', rowIndex);
//			var data = {
//				'contactId': contactId,
//				'vehicleId': vehicleId,
//				'businessId': businessId,
//				'businessType': 'bulkVehicle',
//				'isFormal': '0',
//				'rowIndex': rowIndex,
//				'startAddr': startAddrTag,
//				'endAddr': endAddrTag,
//				'vehicleType': '散货',
//				'startTime': startTimeTag,
//				'pieceCount': amountTag,
//			};
//			list.push(data);
//		}
	}
//	console.log("list:" + JSON.stringify(list));
	$.ajax({
//		url: '/fleet-admin/mileage/bulkAutoCal.do',
		url: '/fleet-admin/BulkVehicle/autoCalculateCost.do',
		data: JSON.stringify(list),
		contentType: "application/json;charset=UTF-8",
		dataType: "json",
		type: "post",
		success: function(res) {
			
			$.messager.show({
				title : '提示',
				msg : '自动计算结果：'+res,
				height:'100%'
			});
			
			containerCarry_dg.datagrid("reload");
			
//			for (var n = 0; n < res.length; n++) {
//				var rec = res[n];
////				console.log("list:" + JSON.stringify(res));
////				console.log("list:" + JSON.stringify(rec));
//				var milesTag = containerCarry_dg.datagrid('getEditor', {
//					'index': rec.rowIndex,
//					'field': 'miles'
//				}).target;
//				var carryRateTag = containerCarry_dg.datagrid('getEditor', {
//					'index': rec.rowIndex,
//					'field': 'carryRate'
//				}).target;
//				var moneyTag = containerCarry_dg.datagrid('getEditor', {
//					'index': rec.rowIndex,
//					'field': 'money'
//				}).target;
//				milesTag.val(rec.miles);
//				carryRateTag.val(rec.price);
//				moneyTag.val(rec.priceFinal);
//				var milesOutTag = containerCarry_dg.datagrid('getEditor', {
//					'index': rec.rowIndex,
//					'field': 'milesOut'
//				}).target;
//				var carryRateOutTag = containerCarry_dg.datagrid('getEditor', {
//					'index': rec.rowIndex,
//					'field': 'carryRateOut'
//				}).target;
//				var moneyOutTag = containerCarry_dg.datagrid('getEditor', {
//					'index': rec.rowIndex,
//					'field': 'moneyOut'
//				}).target;
//				milesOutTag.val(rec.milesOut);
//				carryRateOutTag.val(rec.priceOut);
//				moneyOutTag.val(rec.priceFinalOut);
//			}
		},
		error: function() {
			$.messager.alert('提示', '计算失败，没有找到对应的运价率，请联系管理员！', 'error');
		}
	});
}

//查询信息提示
var messagerObj2 = {
		"startTime":"发运时间",
		"queryOption":{
			"startTime":"发运时间",
			"fleetName":"车队",
			"clientName":"客户",
			"vehicleNo":"车牌号",
			"selfCode":"自编号",
			"endAddr":"目的地"
		}
};

function goQuery2(queryOption){
	var typeRadio = $('input[name=queryRadio2]:checked').val();
	queryOption = (!typeRadio)?"startTime":typeRadio;
	$("#queryOption2").attr("value", queryOption);
	if($("#timeStart2").datebox('getValue') != ''){
		$("#timeQueryOption2").val("startTime");
		$('#carryTime').datebox('setValue', '');
	}
    //提示信息
    var currSearchForm2 = serializeObject($('#containerSearchForm2'));
    var msgShow = "";
    if(currSearchForm2.timeEnd=="")
		currSearchForm2.timeEnd = "今天";
	if(currSearchForm2.queryText=="")
		currSearchForm2.queryText = "全部";
	
    if(currSearchForm2.timeQueryOption!=""){//查询时间按时间段
    	if(currSearchForm2.queryOption=="startTime"){//单纯地按时间段
    		msgShow+="【"+messagerObj2.startTime+
			"】："+currSearchForm2.timeStart+"--"+currSearchForm2.timeEnd;
    	}else{//时间段+其他参数
    		msgShow+="【"+messagerObj2.startTime+
			"】："+currSearchForm2.timeStart+"--"+currSearchForm2.timeEnd+"<br/>【"
			+messagerObj2.queryOption[currSearchForm2.queryOption]+"】："+currSearchForm2.queryText;
    	}
    	
    }else{//查询时间按发运时间
    	if(currSearchForm2.queryOption=="startTime")//单纯按装柜时间
    		msgShow += "【发运时间】："+currSearchForm2.startTime;
    	else//发运时间+其他参数
    		msgShow+="【发运时间】："+currSearchForm2.startTime+"<br/>【"+messagerObj2.queryOption[currSearchForm2.queryOption]+"】："+currSearchForm2.queryText;
    }
    $.messager.show({
    	title:'提示',
    	msg:'当前选择的查询条件为：<br/>'+msgShow,
    	width:300
    });
    
    $('#containerCarry_dg').datagrid('load', serializeObject($('#containerSearchForm2')));  
    console.info(serializeObject($('#containerSearchForm2')));
	
}

function goClear2() {
	$("#vehicleNoCombo2").combobox('setValue','');
    $('#queryText2').val('');
    $('#timeStart2').datebox('setValue', '');
    $('#timeEnd2').datebox('setValue', '');
    $('#carryTime').datebox('setValue', todayTimeEn);
    $('#queryOption2').val('startTime');
    $("#timeQueryOption2").val('');
    $('input[name="queryRadio2"]:checked').removeAttr("checked");
    goQuery2('startTime');
}

function append_fleetName() {
	$('#fleetFront').combobox('reload');
	fleetDialog.dialog('open');
	fleetNoInput.validatebox({
		required: true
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
		required: true
	});
	vehicleForm.form('clear');
	vehicleForm.find('[name=issh]').val("是");
	vehicleForm.find('[name=isDhy]').val("否");
	var data = $('#businessType').combobox('getData');
	$('#businessType').combobox('select', data[0].value);
}

function append_clientName() {
	$('#clientFront').combobox('reload');
	clientDialog.dialog('open');
	clientNoInput.validatebox({
		required: true
	});
	clientForm.form('clear');
	clientForm.find('[name=type]').val("客户");
	var data = $('#clientType').combobox('getData');
	$('#clientType').combobox('select', data[0].value);
}