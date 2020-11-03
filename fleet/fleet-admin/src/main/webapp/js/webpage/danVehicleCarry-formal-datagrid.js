var danVehicleCarry_dg;
var danVehicle_form;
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
var baseUrlFormal = "/fleet-admin/danVehicleFormal/";
var editRow2 = undefined;
$(function() {

	fleetForm = $('#fleetForm').form();
	fleetNoInput = fleetForm.find('[name=cname]').validatebox({ // cname is
																// validate
		required : true
	});
	fleetDialog = $('#fleetDialog')
			.show()
			.dialog(
					{
						modal : true,
						title : '添加车队信息',
						minimizable : true,
						maximizable : true,
						buttons : [
								{
									text : '确定',
									iconCls : 'icon-save',
									plain : true,
									handler : function() {
										var cname = $(
												'#fleetFront + span .combo-text')
												.val();
										$('#fleetHidden').val(cname);
										var inserted = serializeObject($('#fleetForm'));
										var insertedStr = "["
												+ JSON.stringify(inserted)
												+ "]";
										var url = '/fleet-admin/contact/save.do?inserted='
												+ insertedStr;
										fleetForm
												.form(
														'submit',
														{
															url : url,
															success : function(
																	data) {
																console
																		.info(data);
																var d = $
																		.parseJSON(data);
																if (d == 'success') {
																	fleetDialog
																			.dialog('close');
																	$.messager
																			.show({
																				msg : '车队信息创建成功！',
																				title : '提示'
																			});
																	danVehicleCarry_dg
																			.datagrid('reload');
																} else {
																	$.messager
																			.show({
																				msg : '车队已存在！请检查车队名称和联系电话是否有重复！',
																				title : '提示'
																			});
																}
															}
														});
									}
								// }
								},
								{
									text : '取消',
									iconCls : 'icon-no',
									plain : true,
									handler : function() {
										$('#fleetDialog').show()
												.dialog('close');
										danVehicleCarry_dg
												.datagrid('unselectAll'); // 确保能够双击行编辑，与双击行中selectRow配合使用
									}
								} ]
					}).dialog('close');
	clientForm = $('#clientForm').form();
	clientNoInput = clientForm.find('[name=cname]').validatebox({ // cname is
																	// validate
		required : true
	});
	clientDialog = $('#clientDialog')
			.show()
			.dialog(
					{
						modal : true,
						title : '添加客户信息',
						minimizable : true,
						maximizable : true,
						buttons : [
								{
									text : '确定',
									iconCls : 'icon-save',
									plain : true,
									handler : function() {
										var cname = $(
												'#clientFront + span .combo-text')
												.val();
										$('#clientHidden').val(cname);
										var inserted = serializeObject($('#clientForm'));
										var insertedStr = "["
												+ JSON.stringify(inserted)
												+ "]";
										var url = '/fleet-admin/contact/save.do?inserted='
												+ insertedStr;
										clientForm
												.form(
														'submit',
														{
															url : url,
															success : function(
																	data) {
																console
																		.info(data);
																var d = $
																		.parseJSON(data);
																if (d == 'success') {
																	clientDialog
																			.dialog('close');
																	$.messager
																			.show({
																				msg : '客户信息创建成功！',
																				title : '提示'
																			});
																	danVehicleCarry_dg
																			.datagrid('reload');
																} else {
																	$.messager
																			.show({
																				msg : '客户已存在！请检查客户名称、邮箱、手机和客户名称是否重复！',
																				title : '提示'
																			});
																}
															}
														});
									}
								// }
								},
								{
									text : '取消',
									iconCls : 'icon-no',
									plain : true,
									handler : function() {
										$('#clientDialog').show().dialog(
												'close');
										danVehicleCarry_dg
												.datagrid('unselectAll'); // 确保能够双击行编辑，与双击行中selectRow配合使用
									}
								} ]
					}).dialog('close');
	vehicleForm = $('#vehicleForm').form();
	vehicleNoInput = vehicleForm.find('[name=cname]').validatebox({ // cname is
																	// validate
		required : true
	});
	vehicleDialog = $('#vehicleDialog')
			.show()
			.dialog(
					{
						modal : true,
						title : '添加外部车辆信息',
						minimizable : true,
						maximizable : true,
						buttons : [
								{
									text : '确定',
									iconCls : 'icon-save',
									plain : true,
									handler : function() {
										var vehicleNo = $(
												'#vehicleFront + span .combo-text')
												.val();
										$('#vehicleHidden').val(vehicleNo);
										var inserted = serializeObject($('#vehicleForm'));
										var insertedStr = JSON
												.stringify(inserted);
										var url = '/fleet-admin/vehicle/save.do?inserted='
												+ insertedStr;
										vehicleForm
												.form(
														'submit',
														{
															url : url,
															success : function(
																	data) {
																console
																		.info(data);
																try {
																	var d = $
																			.parseJSON(data);
																	if (d == 'success') {
																		vehicleDialog
																				.dialog('close');
																		$.messager
																				.show({
																					msg : '车辆信息创建成功！',
																					title : '提示'
																				});

																	}
																} catch (e) {
																	$.messager
																			.show({
																				msg : '车辆已存在！',
																				title : '提示'
																			});
																}
															}
														});
									}
								},
								{
									text : '取消',
									iconCls : 'icon-no',
									plain : true,
									handler : function() {
										$('#vehicleDialog').show().dialog(
												'close');
										danVehicleCarry_dg
												.datagrid('unselectAll'); // 确保能够双击行编辑，与双击行中selectRow配合使用
									}
								} ]
					}).dialog('close');
	$("#carryTime").datebox({
		onSelect : function(date) {
			$('#timeStart2').datebox('setValue', '');
			$('#timeEnd2').datebox('setValue', '');
			$('#timeQueryOption2').val('');
			goQuery2('startTime');
		}
	}).datebox("setValue", todayTimeEn);
	danVehicleCarry_dg = $("#danVehicleCarry_dg")
			.datagrid(
					{
						title : '危化运单',
						width : 1200,
						height : 400,
						fit : true,
						border : false,
						pageSize : 30,
						// 每页显示10条
						pageList : [ 30, 40, 50, 100, 200, 400 ],
						// 选择每页显示条数
						method : "get",
						url : "/fleet-admin/danVehicleFormal/list.do?businessType=danVehicleCarry",
						queryParams : {
							queryOption : 'startTime',
							startTime : $('#carryTime').datebox('getValue')
						},
						idField : 'id',
						remoteSort : false,
						multiSort : true,
						pagination : true,
						sortName : 'id',
						sortOrder : 'asc',
						// 按业务号递增排序
						pagination : true,
						rownumbers : true,
						// onBeginEdit: function(rowIndex, rowData) {
						// var fleetNameValue = rowData.fleetNameTxt;
						// if (fleetNameValue == undefined) {
						// fleetNameValue = "一洲车队";
						// }
						// $.ajax({
						// url: '
						// /fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=危化车&fleetName='
						// + fleetNameValue,
						// dataType: 'json',
						// success: function(data) {
						// var target = danVehicleCarry_dg.datagrid('getEditor',
						// {
						// 'index': rowIndex,
						// 'field': 'vehicleNo'
						// }).target;
						// target.combobox('loadData', data);
						// },
						// error: function() {
						// $.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
						// }
						// });
						// },
						toolbar : "#danVehicleCarry_tb",
						frozenColumns : [ [
								{
									field : 'id',
									checkbox : true
								},
								{
									field : 'checkSign',
									title : '审核签字',
									width : 60,
									sortable : true,
									halign : 'center',
									hidden : true,
								},
								 ] ],
						columns : [ [
{
	field : 'fleetName',
	title : '车队',
	width : 100,
	sortable : true,
	halign : 'center',
	formatter : function(value, rowData,
			rowIndex) {
		return rowData.fleetNameTxt;
	},
	editor : {
		type : 'combobox',
		options : {
			panelHeight : 300,
			valueField : 'id',
			textField : 'cname',
			url : '/fleet-admin/contact/getContactCombox.do?type=车队&businessType=危化车',
			// %2B是避免“+”号被处理为空
			editable : true,
			required : false,
			filter : filterPinYin,
			onSelect : function(rec) {
				var tempIndex = $(this)
						.closest(
								'.datagrid-row')
						.attr(
								'datagrid-row-index');
				var ed = danVehicleCarry_dg
						.datagrid(
								'getEditor',
								{
									index : tempIndex,
									field : 'fleetName'
								});
				if (ed.target
						.combobox('getValue') == "外部车队") {
					danVehicleCarry_dg
							.datagrid('unselectAll');
					danVehicleCarry_dg
							.datagrid(
									'selectRow',
									tempIndex);
					var row = danVehicleCarry_dg
							.datagrid('getSelected');
					openOtherFleetDialog(
							danVehicleCarry_dg,
							row, tempIndex);
				}

				// 设置默认的车队名
				if (rec == undefined)
					fleetName = '英顺危化';
				else
					fleetName = rec.cname;

				$
						.ajax({
							url : ' /fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=危化车&fleetName='
									+ fleetName,
							dataType : 'json',
							success : function(
									data) {
								danVehicleCarry_dg
										.datagrid(
												'getEditor',
												{
													'index' : tempIndex,
													'field' : 'selfCode'
												}).target
										.val('');
								danVehicleCarry_dg
										.datagrid(
												'getEditor',
												{
													'index' : tempIndex,
													'field' : 'driverName'
												}).target
										.val('');
								danVehicleCarry_dg
										.datagrid(
												'getEditor',
												{
													'index' : tempIndex,
													'field' : 'driverTel'
												}).target
										.val('');
								var target = danVehicleCarry_dg
										.datagrid(
												'getEditor',
												{
													'index' : tempIndex,
													'field' : 'vehicleNo'
												}).target;
								target
										.combobox('clear');
								target
										.combobox(
												'loadData',
												data);
							},
							error : function() {
								$.messager
										.alert(
												'提示',
												'系统内部错误请联系管理员！',
												'error');
							}
						});
			}
		}
	}
},
{
	field : 'vehicleNo',
	title : '车号',
	width : 80,
	sortable : true,
	halign : 'center',
	formatter : function(value, rowData,
			rowIndex) {
		return rowData.vehicleNoTxt;
	},
	editor : {
		type : 'combobox',
		options : {
			panelHeight : "300",
			valueField : 'id',
			textField : 'vehicleNo',
			url : '/fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=重型半挂车',
			required : false,
			filter : filterPinYin,
			onShowPanel : function() {
				var tempIndex = $(this)
						.closest(
								'.datagrid-row')
						.attr(
								'datagrid-row-index');
				var target = danVehicleCarry_dg
						.datagrid(
								'getEditor',
								{
									'index' : tempIndex,
									'field' : 'fleetName'
								}).target;
				var getFleetName = target
						.combobox('getText');
				$(this).combobox(
						'reload',
						'/fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=危化车&fleetName='
								+ getFleetName);
			},
			onSelect : function(rec) { // 选择车号的时候关联司机及司机手机号
				var tempIndex = $(this)
						.closest(
								'.datagrid-row')
						.attr(
								'datagrid-row-index');
				var selfCodeTarget = danVehicleCarry_dg
						.datagrid(
								'getEditor',
								{
									'index' : tempIndex,
									'field' : 'selfCode'
								}).target;
				if (rec == undefined) {
					selfCodeTarget.val('');
				} else {
					selfCodeTarget
							.val(rec.selfCode);
				}

				var driverNameTarget = danVehicleCarry_dg
						.datagrid(
								'getEditor',
								{
									'index' : tempIndex,
									'field' : 'driverName'
								}).target;
				if (rec == undefined) {
					driverNameTarget.val('');
				} else {
					driverNameTarget
							.val(rec.driver);
				}
				var driverTelTarget = danVehicleCarry_dg
						.datagrid(
								'getEditor',
								{
									'index' : tempIndex,
									'field' : 'driverTel'
								}).target;
				if (rec == undefined) {
					driverTelTarget.val('');
				} else {
					driverTelTarget
							.val(rec.driverTel);
				}
			},
		}
	}
}, {
	field : 'selfCode',
	title : '外部车号备份',
	width : 80,
	sortable : true,
	halign : 'center',
	editor : {
		type : 'text',
	}
}, {
	field : 'driverName',
	title : '司机',
	width : 80,
	sortable : true,
	halign : 'center',
	editor : {
		type : 'text',
	}
}, {
	field : 'driverTel',
	title : '司机电话',
	width : 100,
	sortable : true,
	halign : 'center',
	editor : {
		type : 'text',
	}
},
								{
									field : 'clientName',
									title : '客户',
									width : 80,
									sortable : true,
									halign : 'center',
									formatter : function(value, rowData,
											rowIndex) {
										return rowData.clientNameTxt;
									},
									editor : {
										type : 'combobox',
										options : {
											panelHeight : 300,
											panelWidth : 150,
											valueField : 'id',
											textField : 'cname',
											url : '/fleet-admin/contact/getContactCombox.do?type=客户&businessType=危化车',
											editable : true,
											required : false,
											filter : filterPinYin,
											onSelect : function(rec) {
												var rindex = $(this).closest(
														'.datagrid-row').attr(
														'datagrid-row-index');
												var clientEmailTarget = danVehicleCarry_dg
														.datagrid(
																'getEditor',
																{
																	'index' : rindex,
																	'field' : 'clientEmail'
																}).target;
												if (rec == undefined) {
													clientEmailTarget.val('');
												} else {
													clientEmailTarget
															.val(rec.email);
												}
												var clientTelTarget = danVehicleCarry_dg
														.datagrid(
																'getEditor',
																{
																	'index' : rindex,
																	'field' : 'clientTel'
																}).target;
												if (rec == undefined) {
													clientTelTarget.val('');
												} else {
													clientTelTarget
															.val(rec.tel);
												}
											},
										}
									}
								},
								{
									field : 'clientEmail',
									title : '客户邮箱',
									width : 100,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'text',
									}
								},
								{
									field : 'clientTel',
									title : '客户电话',
									width : 100,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'text',
									}
								},
								{
									field : 'carryType',
									title : '货物类别',
									width : 80,
									sortable : true,
									halign : 'center',
									formatter : function(value, rowData,
											rowIndex) {
										return rowData.carryType;
									},
									editor : {
										type : 'combobox',
										options : {
											panelHeight : "auto",
											valueField : 'text',
											textField : 'text',
											url : '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=740',// 危化品类型
											editable : false,
											missingMessage : '请填写货物类别',
											required : false
										}
									}
								},
								{
									field : 'danRank',
									title : '危险级别',
									width : 80,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'text',
									}
								},
								{
									field : 'product',
									title : '货名',
									width : 80,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'text',
									}
								},
								{
									field : 'pack',
									title : '包装',
									width : 80,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'text',
									}
								},
								{
									field : 'standard',
									title : '规格',
									width : 80,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'text',
									}
								},
								{
									field : 'lot',
									title : '批次',
									width : 80,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'text',
									}
								},
								{
									field : 'startAddr',
									title : '始发地',
									width : 60,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'combobox',
										options : {
											valueField : 'startAddr',
											textField : 'startAddr',
											url : '/fleet-admin/mileage/getAddrCombobox.do?businessType=危化',
											onShowPanel : function() {
												$(this)
														.combobox('setValue',
																'');
											},
											onSelect : function(rec) {
												var tempIndex = $(this)
														.closest(
																'.datagrid-row')
														.attr(
																'datagrid-row-index');
												$
														.ajax({
															url : ' /fleet-admin/mileage/getEndAddrCombox.do?businessType=危化&startAddr='
																	+ rec.startAddr,
															dataType : 'json',
															success : function(
																	data) {
																var target = danVehicleCarry_dg
																		.datagrid(
																				'getEditor',
																				{
																					'index' : tempIndex,
																					'field' : 'endAddr'
																				}).target;
																target
																		.combobox('clear');
																target
																		.combobox(
																				'loadData',
																				data);
															},
															error : function() {
																$.messager
																		.alert(
																				'提示',
																				'系统内部错误请联系管理员！',
																				'error');
															}
														});
											},
										}
									}
								},
								{
									field : 'endAddr',
									title : '目的地',
									width : 60,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'combobox',
										options : {
											valueField : 'endAddr',
											textField : 'endAddr',
											filter : filterPinYin,
										}
									}
								},
								{
									field : 'startTime',
									title : '发运时间',
									width : 120,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'datetimebox',
										options : {
											editable : false,
											required : false
										}
									}
								},
								{
									field : 'endTime',
									title : '到货时间',
									width : 120,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'datetimebox',
										options : {
											editable : false,
											required : false
										}
									}
								},
								{
									field : 'amount',
									title : '数量(桶/袋)',
									width : 60,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'text'
									}
								},
								{
									field : 'cube',
									title : '装车立方',
									width : 80,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'text'
									}
								},
								{
									field : 'ton',
									title : '装车重量(吨)',
									width : 80,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'text'
									}
								},
								{
									field : 'unloadCube',
									title : '卸车立方',
									width : 80,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'text'
									}
								},
								{
									field : 'unloadTon',
									title : '卸车重量(吨)',
									width : 80,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'text'
									}
								},
								{
									field : 'carryRate',
									title : '运价(元/吨)',
									width : 80,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'text'
									}
								},
								{
									field : 'priceType',
									title : '记价方式',
									width : 80,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'combobox',
										options : {
											valueField : 'value',
											textField : 'text',
											data: [{
												value: '卸',
												text: '卸'
											},{
												value: '装',
												text: '装'
											}],
											editable : false,
										}
									}
								},
								/*{
									field : 'miles',
									title : '公里数(收)',
									width : 60,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'text',
									}
								},*/
								{
									field : 'money',
									title : '运费(收)',
									width : 80,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'numberbox',
										options : {
											precision : '2'
										}

									}
								},
								/*{
									field : 'carryRateOut',
									title : '运价率(付)',
									width : 60,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'text'
									}
								},
								{
									field : 'milesOut',
									title : '公里数(付)',
									width : 60,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'text',
									}
								},*/
								{
									field : 'moneyOut',
									title : '运费(付)',
									width : 80,
									sortable : true,
									halign : 'center',
									editor : {
										type : 'numberbox',
										options : {
											precision : '2'
										}
									}
								},
								{
									field : 'remark',
									title : '备注',
									width : 150,
									halign : 'center',
									editor : {
										type : 'text',
										options : {
											required : false
										}
									}
								},
								{
									field : 'otherCost',
									title : '其他费用',
									width : 100,
									sortable : true,
									halign : 'center',
									align : 'center',
									formatter : function(val, row) {
										return '<img src="../../css/icons/icons/money_yen.png" align="absmiddle"/>\
        		<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips" \
        		title="点击这里录入带货其他费用" \
        		onclick="popCostsWin(\''
												+ row.businessId
												+ '\',\''
												+ businessTypeMap[7]
												+ '\',\''
												+ '0'
												+ '\',\''
												+ '0'
												+ '\',\''
												+ row.vehicleNo
												+ '\',\''
												+ row.vehicleNoTxt
												+ '\',\''
												+ row.clientName
												+ '\',\''
												+ row.clientNameTxt
												+ '\',\''
												+ 'true'
												+ '\',\''
												+ '1'
												+ '\',\''
												+ row.id
												+ '\')">其他费用</a> ';
									}
								}, {
									field : 'backFlag',
									title : '回单回收',
									width : 50,
									halign : 'center',
									formatter : statusFormatter,
									editor : {
										type : 'checkbox',
										options : {
											on : '1',
											off : '0'
										}
									}
								}, ] ],
						onLoadSuccess : onLoadSuccess,
						onClickRow : onClickRow,
						onRowContextMenu : function(e, rowIndex, rowData) {
							e.preventDefault();
							$(this).datagrid('rejectChanges'); // 避免选中数据翻页以后仍然被选中
							$(this).datagrid('unselectAll');
							$(this).datagrid('selectRow', rowIndex);
							$('#menu').menu('show', {
								left : e.pageX,
								top : e.pageY
							});
						},
						onDblClickRow : function(rowIndex, rowData) {
							if (editRow2 != undefined) {
								danVehicleCarry_dg
										.datagrid('endEdit', editRow2);
							}
							if (editRow2 == undefined
									&& rowData.checkSign != '是') {
								editRow2 = rowIndex;
								danVehicleCarry_dg.datagrid('unselectAll');
								danVehicleCarry_dg.datagrid('selectRow',
										editRow2);
								danVehicleCarry_dg.datagrid('beginEdit',
										rowIndex);
								setEditing(editRow2);
							}
							if (rowData.checkSign == '是') {
								$.messager.show({
									title : '提示',
									msg : '审核通过的数据不允许修改！'
								});
								return;
							}
						},
					});
});

function carrymanage_otherCostManage(businessId, id) { // 打开带货费用窗口
	var stateObject = {};
	var title = "浏览器的地址已经改变但是页面不刷新";
	var newUrl = "/fleet-admin/webpage/danVehicle/danVehicle-carryfee.html?businessId="
			+ businessId;
	history.pushState(stateObject, title, newUrl);
	if (sy.getUrlParam("id") == "undefined") {
		$.messager.alert('操作提示', '请先保存正在编辑的数据！', 'error');
		return false;
	} else {
		$('#cf').window('refresh',
				'danVehicle-carryfee.html?businessId=' + businessId);
		$('#cf').window('open');
		danVehicleCarry_dg.datagrid('unselectAll'); // only select current row
													// when click
	}
}

function statusFormatter(value) {
	if (value == 1) {
		return "<div style='font-weight:700;color:yellow;background-color:green;margin:0px;padding:0px;'>回单</div>";
	} else {
		return "<div style='font-weight:700;color:red;background-color:#CCCCCC;text-decoration:line-through'>未回单</div>";
	}
}

function removes() {
	var rows = danVehicleCarry_dg.datagrid('getSelections'); // 获得选中项
	console.log("test:" + rows.length);
	if (rows.length > 0) {
		var billNos = [];
		for (var i = 0; i < rows.length; i++) {
			billNos.push(rows[i].billNo);
		}
		$.messager.confirm('提示', '您确定要驳回' + rows.length + '条记录吗？', function(b) {
			if (b) {
				var ids = [];
				for (i = 0; i < rows.length; i++) {
					ids.push(rows[i].id);
				}
				$.ajax({
					url : baseUrl + 'delete.do',
					data : {
						ids : ids.join(',')
					},
					dataType : 'json',
					success : function(r) {
						$('#danVehicleCarry_dg').datagrid('load');
						$('#danVehicleCarry_dg').datagrid('unselectAll');
						if (r == "0") {
							$.messager.show({
								title : '提示',
								msg : '该条托单已驳回！'
							});
						} else
							$.messager.show({
								title : '提示',
								msg : '您有' + r + '条记录存在审核的费用, 无法驳回!'
							});
					},
					error : function() {
						$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
					}
				});
			}
		});
	} else {
		$.messager.alert('提示', '请选择要驳回的托单', 'error');
	}
}

function removesWithoutCheck(dgId) {
	var rows = dgId.datagrid('getSelections'); // 获得选中项
	if (rows.length > 0) {
		var billNos = [];
		for (var i = 0; i < rows.length; i++) {
			billNos.push(rows[i].billNo);
		}
		$.messager.confirm('提示', '您确定要驳回提单号为<span style="color:red">【'
				+ billNos.join(',') + '】</span>的<span style="color:red">'
				+ rows.length + '</span>条记录吗？', function(b) {
			if (b) {
				var ids = [];
				for (i = 0; i < rows.length; i++) {
					ids.push(rows[i].id);
				}
				$.ajax({
					url : baseUrlFormal + 'delete.do',
					data : {
						ids : ids.join(',')
					},
					dataType : 'json',
					success : function(r) {
						dgId.datagrid('load');
						dgId.datagrid('unselectAll');
						if (r == "0") {
							$.messager.show({
								title : '提示',
								msg : '该条托单已驳回！'
							});
						} else
							$.messager.show({
								title : '提示',
								msg : '您有' + r + '条记录存在审核的费用, 无法驳回!'
							});
					},
					error : function() {
						$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
					}
				});
			}
		});
	} else {
		$.messager.alert('提示', '请选择要驳回的记录', 'error');
	}
}

function autoOperate() {
	var rows = danVehicleCarry_dg.datagrid('getSelections');
	for (var i = 0; i < rows.length; i++) {
		var rowIndex = danVehicleCarry_dg.datagrid('getRowIndex', rows[i]);
		danVehicleCarry_dg.datagrid('endEdit', rowIndex);
	}
	var rows = danVehicleCarry_dg.datagrid('getSelections');
	var list = [];
	var flag = true;

	for (var j = 0; j < rows.length; j++) {
		var row = rows[j];
		var rowIndex = danVehicleCarry_dg.datagrid('getRowIndex', row);
		// var clientNameTag = row.clientNameTxt;
		var startAddrTag = row.startAddr;
		var endAddrTag = row.endAddr;
		var startTimeTag = row.startTime;
		var date = new Date(Date.parse(startTimeTag.replace(/-/g, "/")));
		var amountTag = row.ton;
		var contactId = row.clientName;
		var vehicleId = row.vehicleNo;
		var businessId = row.businessId;
		var formalId = row.id;
		/*
		 * if (clientNameTag != '浙江中烟') { $.messager.alert('提示',
		 * '只有中烟可以自动计算，请选择确认客户是否为浙江中烟！', 'info'); continue; }
		 */
		var checkObj = {
			'始发地' : startAddrTag,
			'目的地' : endAddrTag,
			'发运时间' : startTimeTag,
			'记重' : amountTag
		};
		var checkArray = [];
		for ( var i in checkObj) {
			var temp = checkObj[i];
			if (temp == "") {
				checkArray.push(i);
			}
		}
		if (checkArray.length != 0) {
			if (flag == true)
				$.messager.alert('提示',
						'请将【<span style="text-decoration:underline">'
								+ checkArray + '</span>】填写完整再执行计算！');
			flag = false;
			continue;
		} else {
			danVehicleCarry_dg.datagrid('beginEdit', rowIndex);
			var data = {
				'contactId' : contactId,
				'vehicleId' : vehicleId,
				'businessId' : businessId,
				'businessType' : 'danVehicle',
				'isFormal' : '1',
				'formalId' : formalId,
				'rowIndex' : rowIndex,
				'startAddr' : startAddrTag,
				'endAddr' : endAddrTag,
				'vehicleType' : '危化',
				'startTime' : startTimeTag,
				'pieceCount' : amountTag
			};
			list.push(data);
		}
	}
	console.log("list:" + JSON.stringify(list));
	$.ajax({
		url : '/fleet-admin/mileage/danAutoCal.do',
		data : JSON.stringify(list),
		contentType : "application/json;charset=UTF-8",
		dataType : "json",
		type : "post",
		success : function(res) {
			for (var n = 0; n < res.length; n++) {
				var rec = res[n];
				console.log("list:" + JSON.stringify(res));
				console.log("list:" + JSON.stringify(rec));
				var milesTag = danVehicleCarry_dg.datagrid('getEditor', {
					'index' : rec.rowIndex,
					'field' : 'miles'
				}).target;

				var carryRateTag = danVehicleCarry_dg.datagrid('getEditor', {
					'index' : rec.rowIndex,
					'field' : 'carryRate'
				}).target;
				var moneyTag = danVehicleCarry_dg.datagrid('getEditor', {
					'index' : rec.rowIndex,
					'field' : 'money'
				}).target;
				milesTag.val(rec.miles);
				carryRateTag.val(rec.price);
				moneyTag.val(rec.priceFinal);
				var milesOutTag = danVehicleCarry_dg.datagrid('getEditor', {
					'index' : rec.rowIndex,
					'field' : 'milesOut'
				}).target;
				var carryRateOutTag = danVehicleCarry_dg.datagrid('getEditor',
						{
							'index' : rec.rowIndex,
							'field' : 'carryRateOut'
						}).target;
				var moneyOutTag = danVehicleCarry_dg.datagrid('getEditor', {
					'index' : rec.rowIndex,
					'field' : 'moneyOut'
				}).target;
				milesOutTag.val(rec.milesOut);
				carryRateOutTag.val(rec.priceOut);
				moneyOutTag.val(rec.priceFinalOut);
			}
		},
		error : function() {
			$.messager.alert('提示', '计算失败，没有找到对应的运价率，请联系管理员！', 'error');
		}
	});
}

// 查询信息提示
var messagerObj2 = {
	"startTime" : "发运时间",
	"queryOption" : {
		"startTime" : "发运时间",
		"fleetName" : "车队",
		"clientName" : "客户",
		"vehicleNo" : "车牌号",
		"selfCode" : "自编号",
		"endAddr" : "目的地"
	}
};

function goQuery2(queryOption) {
	var typeRadio = $('input[name=queryRadio2]:checked').val();
	queryOption = (!typeRadio) ? "startTime" : typeRadio;
	$("#queryOption2").attr("value", queryOption);
	if ($("#timeStart2").datebox('getValue') != '') {
		$("#timeQueryOption2").val("startTime");
		$('#carryTime').datebox('setValue', '');
	}
	// 提示信息
	var currSearchForm2 = serializeObject($('#danVehicleSearchForm2'));
	var msgShow = "";
	if (currSearchForm2.timeEnd == "")
		currSearchForm2.timeEnd = "今天";
	if (currSearchForm2.queryText == "")
		currSearchForm2.queryText = "全部";

	if (currSearchForm2.timeQueryOption != "") {// 查询时间按时间段
		if (currSearchForm2.queryOption == "startTime") {// 单纯地按时间段
			msgShow += "【" + messagerObj2.startTime + "】："
					+ currSearchForm2.timeStart + "--"
					+ currSearchForm2.timeEnd;
		} else {// 时间段+其他参数
			msgShow += "【" + messagerObj2.startTime + "】："
					+ currSearchForm2.timeStart + "--"
					+ currSearchForm2.timeEnd + "<br/>【"
					+ messagerObj2.queryOption[currSearchForm2.queryOption]
					+ "】：" + currSearchForm2.queryText;
		}

	} else {// 查询时间按发运时间
		if (currSearchForm2.queryOption == "startTime")// 单纯按装柜时间
			msgShow += "【发运时间】：" + currSearchForm2.startTime;
		else
			// 发运时间+其他参数
			msgShow += "【发运时间】：" + currSearchForm2.startTime + "<br/>【"
					+ messagerObj2.queryOption[currSearchForm2.queryOption]
					+ "】：" + currSearchForm2.queryText;
	}
	$.messager.show({
		title : '提示',
		msg : '当前选择的查询条件为：<br/>' + msgShow,
		width : 300
	});

	$('#danVehicleCarry_dg').datagrid('load',
			serializeObject($('#danVehicleSearchForm2')));
	console.info(serializeObject($('#danVehicleSearchForm2')));

}

function goClear2() {
	$("#vehicleNoCombo2").combobox('setValue', '');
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
	vehicleForm.find('[name=iswhp]').val("是");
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