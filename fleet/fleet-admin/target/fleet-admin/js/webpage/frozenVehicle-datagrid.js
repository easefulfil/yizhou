var curr_time = new Date();
var year = curr_time.getFullYear();
var month = curr_time.getMonth() + 1;
var date = curr_time.getDate();
var tomorrowTime = year + "-" + month + "-" + (date + 1);
var todayTimeCh = year + "年" + month + "月" + date + "日";
var todayTimeEn = year + "-" + month + "-" + date;
var vanFormal_dg;
var editRow = undefined;// 行编辑标志
var lastIndex;
var baseUrl = "/fleet-admin/FrozenVehicle/";
var van_form;
var otherFee_form;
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
var vanFormal_form;
var otherFee_form;
$(function() {
	fleetForm = $('#fleetForm').form();
	fleetNoInput = fleetForm.find('[name=cname]').validatebox({// cname is
		// validate
		required : true
	});
	fleetDialog = $('#fleetDialog').show().dialog({
		modal : true,
		title : '添加车队信息',
		minimizable : true,
		maximizable : true,
		buttons : [ {
			text : '确定',
			iconCls : 'icon-save',
			plain : true,
			handler : function() {
				/*
				 * if(vehicleForm.find('[name=id]').val()!='') {//如果id不为空则执行修改
				 * var updated = serializeObject($('#vehicleForm')); var
				 * updatedStr=JSON.stringify(updated); var
				 * url='/fleet-admin/vehicle/save.do?updated='+updatedStr;
				 * vehicleForm.form('submit', { url :url , success :
				 * function(data) { vehicleDialog.dialog('close');
				 * $.messager.show({ msg : '车辆信息编辑成功！', title : '提示' });
				 * vehicle_dg.datagrid('reload'); } }); } else {//如果车牌号为空则执行增加
				 * 
				 */
				var cname = $('#fleetFront + span .combo-text').val();
				$('#fleetHidden').val(cname);
				var inserted = serializeObject($('#fleetForm'));
				var insertedStr = "[" + JSON.stringify(inserted) + "]";
				var url = '/fleet-admin/contact/save.do?inserted=' + insertedStr;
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
							vanFormal_dg.datagrid('reload');
							containerCarry_dg.datagrid('reload');
						} else {
							$.messager.show({
								msg : '车队已存在！请检查车队名称和联系电话是否有重复！',
								title : '提示'
							});
						}
					}
				});
			}
		// }
		}, {
			text : '取消',
			iconCls : 'icon-no',
			plain : true,
			handler : function() {
				$('#fleetDialog').show().dialog('close');
				vanFormal_dg.datagrid('unselectAll');// 确保能够双击行编辑，与双击行中selectRow配合使用
			}
		} ]
	}).dialog('close');
	clientForm = $('#clientForm').form();
	clientNoInput = clientForm.find('[name=cname]').validatebox({// cname is
		// validate
		required : true
	});
	clientDialog = $('#clientDialog').show().dialog({
		modal : true,
		title : '添加客户信息',
		minimizable : true,
		maximizable : true,
		buttons : [ {
			text : '确定',
			iconCls : 'icon-save',
			plain : true,
			handler : function() {
				/*
				 * if(vehicleForm.find('[name=id]').val()!='') {//如果id不为空则执行修改
				 * var updated = serializeObject($('#vehicleForm')); var
				 * updatedStr=JSON.stringify(updated); var
				 * url='/fleet-admin/vehicle/save.do?updated='+updatedStr;
				 * vehicleForm.form('submit', { url :url , success :
				 * function(data) { vehicleDialog.dialog('close');
				 * $.messager.show({ msg : '车辆信息编辑成功！', title : '提示' });
				 * vehicle_dg.datagrid('reload'); } }); } else {//如果车牌号为空则执行增加
				 * 
				 */
				var cname = $('#clientFront + span .combo-text').val();
				$('#clientHidden').val(cname);
				var inserted = serializeObject($('#clientForm'));
				var insertedStr = "[" + JSON.stringify(inserted) + "]";
				var url = '/fleet-admin/contact/save.do?inserted=' + insertedStr;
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
							vanFormal_dg.datagrid('reload');
							containerCarry_dg.datagrid('reload');
						} else {
							$.messager.show({
								msg : '客户已存在！请检查客户名称、邮箱、手机和客户名称是否重复！',
								title : '提示'
							});
						}
					}
				});
			}
		// }
		}, {
			text : '取消',
			iconCls : 'icon-no',
			plain : true,
			handler : function() {
				$('#clientDialog').show().dialog('close');
				vanFormal_dg.datagrid('unselectAll');// 确保能够双击行编辑，与双击行中selectRow配合使用
			}
		} ]
	}).dialog('close');
	vehicleForm = $('#vehicleForm').form();
	vehicleNoInput = vehicleForm.find('[name=cname]').validatebox({// cname is
		// validate
		required : true
	});
	vehicleDialog = $('#vehicleDialog').show().dialog({
		modal : true,
		title : '添加外部车辆信息',
		minimizable : true,
		maximizable : true,
		buttons : [ {
			text : '确定',
			iconCls : 'icon-save',
			plain : true,
			handler : function() {
				/*
				 * if(vehicleForm.find('[name=id]').val()!='') {//如果id不为空则执行修改
				 * var updated = serializeObject($('#vehicleForm')); var
				 * updatedStr=JSON.stringify(updated); var
				 * url='/fleet-admin/vehicle/save.do?updated='+updatedStr;
				 * vehicleForm.form('submit', { url :url , success :
				 * function(data) { vehicleDialog.dialog('close');
				 * $.messager.show({ msg : '车辆信息编辑成功！', title : '提示' });
				 * vehicle_dg.datagrid('reload'); } }); } else {//如果车牌号为空则执行增加
				 */
				var vehicleNo = $('#vehicleFront + span .combo-text').val();
				$('#vehicleHidden').val(vehicleNo);
				var inserted = serializeObject($('#vehicleForm'));
				var insertedStr = JSON.stringify(inserted);
				var url = '/fleet-admin/vehicle/save.do?inserted=' + insertedStr;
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
		// }
		}, {
			text : '取消',
			iconCls : 'icon-no',
			plain : true,
			handler : function() {
				$('#vehicleDialog').show().dialog('close');
				vanFormal_dg.datagrid('unselectAll');// 确保能够双击行编辑，与双击行中selectRow配合使用
			}
		} ]
	}).dialog('close');
	// ----------------------------------------------------------------------
	$('#dlg').dialog('close');
	vanFormal_dg = $('#vanFormal_dg').datagrid({
		title:'冷藏车总单',
		url : baseUrl + 'list.do',
	    queryParams: {
	    	/*timeStart:todayTimeEn,
	    	timeEnd:todayTimeEn,
	    	queryOption:'transportDate',
	    	selectTime:'transportDate'*/
	    	queryOption: 'startTime',
	        startTime: todayTimeEn
	      },
		pagination : true,// 进度条
		pageSize : 30,// 每页显示10条
		pageList : [ 30, 40, 50, 100, 200, 400, 1000 ],// 选择每页显示条数
		fit : true,
		fitColumns : false,// 设置false页面变窄时显示横向滚动条
		nowrap : true,// 设置为false表格内容自动折行但是影响性能
		border : false,
		striped : true,
		idField : 'id',// 翻页选择标记（便于多页删除）
		sortName : 'id',
		sortOrder : 'asc',
		toolbar : '#vanFormal_tb',
		onLoadSuccess : onLoadSuccess,
		onClickRow : onClickRow,
		rowStyler : rowStyler,
		remoteSort : false,
//		onBeginEdit : function(rowIndex, rowData) {
//			var fleetNameValue = rowData.transportCompanyTxt;
//			if (fleetNameValue == undefined) {
//				fleetNameValue = "一洲车队";
//			}
//			$.ajax({
//				url : ' /fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=冷藏车&fleetName=' + fleetNameValue,
//				dataType : 'json',
//				success : function(data) {
//					var target = vanFormal_dg.datagrid('getEditor', {
//						'index' : rowIndex,
//						'field' : 'vehicleNo'
//					}).target;
//					target.combobox('loadData', data);
//				},error:function(){
//					$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
//				}
//			});
//		},
		frozenColumns : [ [ {field:'checkbox',checkbox:true},
		                    {field: 'id',title:'id'},
		// {title : '业务号',field : 'businessId',width : 100,sortable : true,},
		] ],
		columns : [ [ {
			title : '车队',
			field : 'transportCompany',
			width : 100,
			sortable : true,
			formatter : function(value, rowData, rowIndex) {
				return rowData.transportCompanyTxt;// 将该id值映射到文本，其中文本字段来自扩展httpContainer对象中
			},
			editor : {
				type : 'combobox',
				options : {
					panelHeight : 300,
					valueField : 'id',
					textField : 'cname',
					url : '/fleet-admin/contact/getContactCombox.do?type=车队&businessType=冷藏车',// %2B是避免“+”号被处理为空
					editable : true,
					required : false,
					filter : filterPinYin,
					onSelect : function(rec) {
						var tempIndex = $(this).closest('.datagrid-row').attr('datagrid-row-index');

						//设置默认的车队名
						if(rec == undefined)
							fleetName = '一洲车队';
						else
							fleetName =rec.cname;
						
						$.ajax({
							url : ' /fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=冷藏车&fleetName=' + fleetName,
							dataType : 'json',
							success : function(data) {
						/*		vanFormal_dg.datagrid('getEditor', {
									'index' : tempIndex,
									'field' : 'selfCode'
								}).target.val('');*/
								vanFormal_dg.datagrid('getEditor', {
									'index' : tempIndex,
									'field' : 'driverName'
								}).target.val('');
								vanFormal_dg.datagrid('getEditor', {
									'index' : tempIndex,
									'field' : 'driverTel'
								}).target.val('');
								var target = vanFormal_dg.datagrid('getEditor', {
									'index' : tempIndex,
									'field' : 'vehicleNo'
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
		}, {
			title : '车牌号',
			field : 'vehicleNo',
			width : 100,
			sortable : true,
			formatter : function(value, rowData, rowIndex) {
				return rowData.vehicleNoTxt;// 将该id值映射到文本，其中文本字段来自扩展httpContainer对象中
			},
			editor : {
				type : 'combobox',
				options : {
					panelHeight : "300",
					valueField : 'id',
					textField : 'vehicleNo',
					/*
					 * url :
					 * '/fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=厢式车',
					 */
					required : false,
					filter : filterPinYin,
					onShowPanel : function() {
					 	var tempIndex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
					 	var target = vanFormal_dg.datagrid('getEditor', {
									'index' : tempIndex,
									'field' : 'transportCompany'
								}).target;
						var getFleetName = target.combobox('getText');
						$(this).combobox('reload','/fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=冷藏车&fleetName=' + getFleetName);
					},
					onSelect : function(rec) {
						var tempIndex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
					/*	var selfCodeTarget = vanFormal_dg.datagrid('getEditor', {
							'index' : tempIndex,
							'field' : 'selfCode'
						}).target;
						if (rec == undefined) {
							selfCodeTarget.val('');
						} else {
							selfCodeTarget.val(rec.selfCode);
						}*/
						var driverNameTarget = vanFormal_dg.datagrid('getEditor', {
							'index' : tempIndex,
							'field' : 'driverName'
						}).target;
						if (rec == undefined) {
							driverNameTarget.val('');
						} else {
							driverNameTarget.val(rec.driver);
						}
						var driverTelTarget = vanFormal_dg.datagrid('getEditor', {
							'index' : tempIndex,
							'field' : 'driverTel'
						}).target;
						if (rec == undefined) {
							driverTelTarget.val('');
						} else {
							driverTelTarget.val(rec.driverTel);
						}
						/*
						 * $.ajax({ //获取关联的司机 url:
						 * '/fleet-admin/vehicle/getDriverCombox.do?Id=' +
						 * rec.id, dataType: 'json', success: function (data) {
						 * var target = vanFormal_dg.datagrid('getEditor', {
						 * 'index': tempIndex, 'field': 'driverName' }).target;
						 * if (data[0] == undefined) { target.val(''); } else {
						 * target.val(data[0].driver); } } }); $.ajax({
						 * //获取关联的司机电话 url:
						 * '/fleet-admin/vehicle/getDriverTelCombox.do?Id=' +
						 * rec.id, dataType: 'json', success: function (data) {
						 * var target = vanFormal_dg.datagrid('getEditor', {
						 * 'index': tempIndex, 'field': 'driverTel' }).target;
						 * if (data[0] == undefined) { target.val(''); } else {
						 * target.val(data[0].driverTel); } } });
						 */
					},
				}
			}
		},{
			title : '外部车号备注',
			field : 'externalRemark',
			width : 100,
			sortable : true,
			editor : {
				type : 'validatebox',
			}
		}, /*{
			title : '自编号',
			field : 'selfCode',
			width : 60,
			sortable : true,
			editor : {
				type : 'validatebox',
			}
		},*/
		/*
		 * {title : '司机代码',field : 'driverCode',width : 100,sortable : true,
		 * editor : { type : 'validatebox', options : { required : false } } },
		 */
		{
			title : '司机',
			field : 'driverName',
			width : 100,
			sortable : true,
			editor : {
				type : 'text',
			}
		}, {
			title : '司机电话',
			field : 'driverTel',
			width : 100,
			sortable : true,
			editor : {
				type : 'text',
			}
		}, /*{
			title : '商业公司',
			field : 'businessCompany',
			width : 100,
			sortable : true,
			editor : {
				type : 'text',
				options : {}
			}
		},*/ {
			title : '出车日期',
			field : 'transportDate',
			width : 100,
			sortable : true,
			editor : {
				type : 'datebox',
				options : {
					required : false
				}
			}
		},
		/*
		 * {title : '车辆状态',field : 'vehicleStatus',width : 100,sortable : true,
		 * editor : { type : 'validatebox', options : { required : false } } },
		 */
		/*
		 * {title : '车辆额定吨位',field : 'ratedTon',width : 100,sortable : true,
		 * editor : { type : 'validatebox', options : { required : false } } },
		 */
		/*
		 * {title : '客户代码',field : 'clientCode',width : 100,sortable : true,
		 * editor : { type : 'validatebox', options : { required : false } } },
		 */
		{
			field : 'clientName',
			title : '客户',
			width : 60,
			sortable : true,
			halign : 'center',
			formatter : function(value, rowData, rowIndex) {
				return rowData.clientNameTxt;// 将该id值映射到文本，其中文本字段来自扩展httpContainer对象中
			},
			editor : {
				type : 'combobox',
				options : {
					panelHeight : 300,
					panelWidth : 150,
					valueField : 'id',
					textField : 'cname',
					url : '/fleet-admin/contact/getContactCombox.do?type=客户&businessType=冷藏车',
					editable : true,
					required : false,
					filter : filterPinYin,
				}
			}
		}, {
			title : '客户邮箱',
			field : 'clientEmail',
			width : 140,
			sortable : true,
			editor : {
				type : 'validatebox',
				options : {
					required : false
				}
			}
		}, /*{
			title : '出发地点',
			field : 'startFrom',
			width : 100,
			sortable : true,
			editor : {
				type : 'validatebox',
				options : {
					required : false
				}
			}
		},*/
		/*
		 * {title : '是否省外',field : 'isOutside',width : 80,sortable : true,
		 * editor : { type : 'combobox', options : { } } },
		 */
/*		{
			title : '装货方式',
			field : 'isTray',
			width : 80,
			sortable : true,
			editor : {
				type : 'combobox',
				options : {
					panelHeight : "auto",
					valueField : 'text',
					textField : 'text',
					url : '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=332',
					editable : false
				}
			}
		}, {
			title : '单驾/双驾',
			field : 'singleDouble',
			width : 80,
			sortable : true,
			editor : {
				type : 'combobox',
				options : {
					data : [ {
						"value" : "单驾",
						"text" : "单驾"
					}, {
						"text" : "双驾",
						"value" : "双驾"
					} ]
				}
			}
		}, {
			title : '是否副驾',
			field : 'assistant',
			width : 80,
			sortable : true,
			align : 'center',
			editor : {
				type : 'checkbox',
				options : {
					on : '是',
					off : '否'
				}
			}
		},
		
		 * {title : '是否带货',field : 'isCarry',width : 100,sortable : true, editor : {
		 * type : 'validatebox', options : { required : false } } },
		 
		{
			title : '实际里程',
			field : 'realMileage',
			width : 100,
			sortable : true,
			editor : {
				type : 'validatebox',
				options : {
					required : false
				}
			}
		}, {
			title : '实际吨数',
			field : 'realTon',
			width : 100,
			sortable : true,
			editor : {
				type : 'validatebox',
				options : {
					required : false
				}
			}
		}, {
			title : '实际件数',
			field : 'realPiece',
			width : 100,
			sortable : true,
			editor : {
				type : 'validatebox',
				options : {
					required : false
				}
			}
		}, {
			title : '产值',
			field : 'outputValue',
			width : 100,
			sortable : true,
			editor : {
				type : 'validatebox',
				options : {
					required : false
				}
			}
		},
		/*
		 * {title : '是否当月产值',field : 'outputFrom',width : 100,sortable : true,
		 * editor : { type : 'validatebox', options : { required : false } } },
		 */
		/*
		 * {title : '回归日期',field : 'backDate',width : 100,sortable : true,
		 * editor : { type : 'datebox', options : { required : false } } },
		 * {title : '任务结束车辆回是否返回',field : 'isBack',width : 150,sortable : true,
		 * editor : { type : 'validatebox', options : { required : false } } },
		 */

		 {
			title : '温度要求(℃)',
			field : 'temperature',
			width : 100,
			sortable : true,
			editor : {
				type : 'text',
				
			}
		},
		 {
			title : '湿度要求(%RH)',
			field : 'humidity',
			width : 100,
			sortable : true,
			editor : {
				type : 'text',
				
			}
		},
		{
			title : '货物描述',
			field : 'goodsDes',
			width : 100,
			sortable : true,
			editor : {
				type : 'text',
				options : {}
			}
		},
		{
			title : '包装',
			field : 'packing',
			width : 60,
			sortable : true,
			editor : {
				type : 'text',
				options : {}
			}
		},
		{
			title : '规格',
			field : 'specification',
			width : 100,
			sortable : true,
			editor : {
				type : 'text',
				options : {}
			}
		},
		
		{
			title : '其他费用',
			field : 'otherFee',
			width : 60,
			sortable : true,
			formatter : /*
						 * function vanOtherfee(val,row){ return '<img
						 * src="../../easyui/themes/icons/tip.png"
						 * align="absmiddle" onclick="otherfee(\'' + row.id+
						 * '\')"/>\ <a class="l-btn l-btn-plain easyui-tooltips"
						 * href="javascript:void(0)" title="点击这里查看和修改其他费用" \
						 * onclick="otherfee(\'' + row.id+ '\')">其他费用</a>';},
						 */
			function(val, row) {
				if (row.checkSign == '是') {
					return '<img src="../../css/icons/icons/money_yen.png" align="absmiddle"/>\
	            		<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips">其他费用</a> ';
				} else
					return '<img src="../../css/icons/icons/money_yen.png" align="absmiddle"/>\
	            		<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips" \
	            		title="点击这里录入其他费用" \
					onclick="popCostsWin(\'' + row.id + '\',\'' + businessTypeMap[5] + '\',\'' + '0' + '\',\'' + '0' + '\',\'' + row.vehicleNo + '\',\'' + row.vehicleNoTxt + '\',\'' + row.clientName + '\',\'' + row.clientNameTxt + '\',\'' + 'true' + '\',\'' + '0' + '\',\'' + '' + '\')">其他费用</a> ';
			}
		}, {
			title : '任务',
			field : 'task',
			width : 100,
			sortable : true,
			formatter : function vanTask(val, row) {

				if (row.checkSign == '是')
					return '<img src="../../css/icons/icons/tip.png" align="absmiddle"/>\
            		<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips">任务</a> ';
				else
					return '<img src="../../easyui/themes/icons/tip.png" align="absmiddle"/>\
            		<a class="l-btn l-btn-plain easyui-tooltips" href="javascript:void(0)" title="点击这里查看和修改任务" \
            		onclick="task(\'' + row.id + '\')">任务</a>';
			},
		}, {
			title : '备注',
			field : 'remark',
			width : 100,
			sortable : true,
			editor : {
				type : 'validatebox',
				options : {
					required : false
				}
			}
		}, {
			title : '录单日期',
			field : 'entryDate',
			width : 100,
			sortable : true,
			editor : {
				type : 'datebox',
				options : {
					required : false
				}
			}
		}, ] ],
		view : detailview,
		detailFormatter : function(index, row) {
			return '<div style="padding:2px"><table id="ddv-' + index + '"></table></div>';
		},
		onExpandRow : function(index, row) {
			$('#ddv-' + index).datagrid({
				queryParams : {
					queryOption : 'businessId',
					businessId : row.id
				},
				method : "get",
				url : "/fleet-admin/frozenVehicleTask/list.do",
				fitColumns : true,
				singleSelect : true,
				rownumbers : true,
				loadMsg : '',
				height : 'auto',
				columns : [ [ {
					field : 'id',
					title : '厢车id',
					width : 80,
					hidden : true,
					sortable : true,
					halign : 'center',
				},{
					field : 'businessId',
					title : '业务号',
					width : 100,
					sortable : true,
					hidden : true,
					halign : 'center',
				} ,{
					field : 'transportBill',
					title : '运输单号',
					width : 100,
					sortable : true,
					halign : 'center',
				}, {
					field : 'agreement',
					title : '合同号',
					width : 100,
					sortable : true,
				}, {
					field : 'startFrom',
					title : '始发地',
					width : 60,
					sortable : true,
					halign : 'center',
				}, {
					field : 'unloadName',
					title : '目的地',
					width : 60,
					sortable : true,
					halign : 'center',
				},{
					field : 'areaCode',
					title : '商品名称',
					width : 100,
					sortable : true,
					halign : 'center',
				},{
					field : 'orderNum',
					title : '序号',
					width : 100,
					sortable : true,
					halign : 'center',
				}, {
					field : 'startDate',
					title : '起运日期',
					width : 100,
					halign : 'center',
					sortable : true,
					halign : 'center',
				}, {
					field : 'endDate',
					title : '到达日期',
					width : 100,
					halign : 'center',
					sortable : true,
					halign : 'center',
				}, {
					field : 'amount',
					title : '装车件数',
					width : 100,
					halign : 'center',
					sortable : true,
					halign : 'center',
					}, {
					field : 'taskTon',
					title : '任务吨数',
					width : 100,
					halign : 'center',
					halign : 'center',
				}, {
		            field: 'transportType',
		            title: '装运类型',
		            width: 60,
		            halign: 'center',
		            formatter: function(value, rowData, rowIndex) {
		                return rowData.transportType;
		            },
		        },{
					field : 'taskMileage',
					title : '中烟里程',
					width : 100,
					halign : 'center',
				}, {
					field : 'costRate',
					title : '任务费率(收)',
					width : 100,
					halign : 'center',
					formatter:function(val,rec){
						if(val)
						return val.toString().substring(0,4)+'/'+val.toString().substring(4,5)+'.'+val.toString().substring(6,8);
					}
				}, {
					field : 'taskOutput',
					title : '任务运费（收）',
					width : 100,
					halign : 'center',
				}, {
					field : 'standardMileage',
					title : '驾驶员里程',
					width : 100,
					sortable : true,
					halign : 'center',
				}, {
					field : 'standardRate',
					title : '任务费率(付)',
					width : 100,
					halign : 'center',
					formatter:function(val,rec){
						if(val)
						return val.toString().substring(0,4)+'/'+val.toString().substring(4,5)+'.'+val.toString().substring(6,8);
					}
				}, {
					field : 'standardOutput',
					title : '任务运费（付）',
					width : 100,
					halign : 'center',
					editor : {
						type : 'text',
						options : {
							required : false
						}
					}
				}, ] ],
				onResize : function() {
					$('#vanFormal_dg').datagrid('fixDetailRowHeight', index);
				},
				onLoadSuccess : function() {
					setTimeout(function() {
						$('#vanFormal_dg').datagrid('fixDetailRowHeight', index);
					}, 0);
				}
			});
			$('#vanFormal_dg').datagrid('fixDetailRowHeight', index);
		},
		onAfterEdit : function() {
			saveVanFormal();
			vanFormal_dg.datagrid("acceptChanges");
			vanFormal_dg.datagrid("unselectRow", editRow);
			editRow = undefined;
		},
		/*
		 * onRowContextMenu : function(e, rowIndex, rowData) {
		 * e.preventDefault();
		 * $(this).datagrid('rejectChanges');//避免选中数据翻页以后仍然被选中
		 * $(this).datagrid('unselectAll'); $(this).datagrid('selectRow',
		 * rowIndex); $('#menu').menu('show', { left : e.pageX, top : e.pageY
		 * }); },
		 */
		/*
		 * onDblClickRow : function(rowIndex, rowData) {// 双击编辑行 var rows =
		 * vanFormal_dg.datagrid('getSelections'); if (rows[0].checkSign == '是') {
		 * $.messager.show({ title : '提示', msg : '审核通过的数据不允许修改！' }); return; }
		 * if (editRow != undefined) { vanFormal_dg.datagrid('endEdit',
		 * editRow); } if (editRow == undefined) { editRow = rowIndex;
		 * vanFormal_dg.datagrid('unselectAll');
		 * vanFormal_dg.datagrid('selectRow', editRow);//
		 * 选中编辑行，增加用户体验同时可做一些select后的操作 vanFormal_dg.datagrid('beginEdit',
		 * rowIndex); } },
		 */
		onDblClickRow : function(rowIndex, rowData) {// 双击编辑行
			if (rowData.checkSign != '是') {
				$(this).datagrid('beginEdit', rowIndex);
				editRow = rowIndex;
				$(this).datagrid('selectRow', editRow);// 选中编辑行
			}
			if (rowData.checkSign == '是') {
				$.messager.show({
					title : '提示',
					msg : '审核通过的数据不允许修改！'
				});
				return;
			}
		},
		rowStyler : rowStyler,
	});
});

function checkBill() {
	var rows = $("#vanFormal_dg").datagrid("getSelections");
	console.log(rows);
	if (rows[0].checkSign == '是') {
		$.messager.show({
			title : '提示',
			msg : '所选数据已经审核，请重新选择！'
		});
		return;
	}

	for (var i = 0; i < rows.length; i++) {
		if (rows[i].vehicleNo == "" || rows[i].clientName == "") {
			$.messager.show({
				title : '提示',
				msg : '请检查车号、客户是否为空'
			});
			return;
		}
	}
	if (rows.length > 0 && rows[0].checkSign != '是') {
		$.messager.confirm('提示', '您即将审核<span class="label-info">' + rows.length + '</span>条数据，审核后数据将不能修改、删除，您确定执行此操作吗？', function(r) {
			if (r) {
				var ids = new Array();
				for (var i = 0; i < rows.length; i++) {
					ids.push(rows[i].id);
				}
				lockBill(ids);
			}
		});
	}
}
function lockBill(ids) {
	var rows = $("#vanFormal_dg").datagrid("getSelections");
	$.ajax({
		type : 'POST',
		url : baseUrl + 'checkBill.do',
		data : {
			"ids" : ids.join(',')
		},
		success : function(result) {
			if (result == 'success') {
				$.messager.show({
					title : '提示',
					msg : '<span class="label-info">' + rows.length + '</span>条数据审核成功'
				});
				$("#vanFormal_dg").datagrid("reload");
			} else {
				$.messager.show({
					title : '提示',
					msg : '审核失败'
				});
			}
		},error:function(){
			$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
		}
	});
}

function insertVanFormal() {
	// vanFormal_dg.datagrid('endEdit', lastIndex);
	// $('#vanFormal_dg').datagrid('options').singleSelect = true;
	data = {
		//transportCompany : '一洲车队',
		entryDate : todayTimeEn,
	};
	$.ajax({
		url : baseUrl + 'insert.do',
		cache : false,
		dataType : "json",
		success : function(r) {
			if (r.success) {
				// var ret = r.obj.split('&&');
				var ret = r.obj;
				data.id = ret;
				// data.businessId = ret[1];
				vanFormal_dg.datagrid('appendRow', data);
				lastIndex = vanFormal_dg.datagrid('getRows').length - 1;
				vanFormal_dg.datagrid('selectRow', lastIndex);
				vanFormal_dg.datagrid('beginEdit', lastIndex);
				vanFormal_dg.datagrid('getEditor', {index:lastIndex,field:"transportCompany"}).target.combobox('select','3121');//默认添加的是“一洲车队”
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
function removeVanFormal() {// 多行删除
	var rows = vanFormal_dg.datagrid('getSelections');
	if (rows[0].checkSign == '是') {
		$.messager.show({
			title : '提示',
			msg : '审核通过的数据不允许删除！'
		});
		return;
	}
	if (rows.length > 0 && rows[0].checkSign != '是') {
		var billNos = [];
		for (var i = 0; i < rows.length; i++) {
			billNos.push(rows[i].billNo);
		}
		$.messager.confirm('提示', '您确定要删除这' + rows.length + '条记录吗？', function(b) {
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
						vanFormal_dg.datagrid('load');
						vanFormal_dg.datagrid('unselectAll');
						if (r == 'success')
							$.messager.show({
								title : '提示',
								msg : '删除成功！'
							});
						else
							$.messager.show({
								title : '提示',
								msg : '删除失败！'
							});
					},error:function(){
						$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
					}
				});
			}
		});
	} else {
		$.messager.alert('提示', '请选择要删除的记录', 'error');
	}
}
function editVanFormal() {// 单行修改
	var selectedRows = vanFormal_dg.datagrid('getSelections');
	if (selectedRows[0].checkSign == '是') {
		$.messager.show({
			title : '提示',
			msg : '审核通过的数据不允许修改！'
		});
		return;
	}
	if (selectedRows[0].checkSign != '是') {
		if (selectedRows.length == 1) {
			if (editRow != undefined)
				vanFormal_dg.datagrid('endEdit', editRow);
			if (editRow == undefined) {
				var index = vanFormal_dg.datagrid('getRowIndex', selectedRows[0]);// 获取选择行的索引
				vanFormal_dg.datagrid('beginEdit', index);
				editRow = index;
				vanFormal_dg.datagrid('selectRow', editRow);
			}
		} else
			$.messager.show({
				title : '提示',
				msg : '每次只能编辑一行，你可以双击快速修改！'
			});
	}
}
function saveVanFormal() {// 多行保存
	var rows = vanFormal_dg.datagrid('getRows');
	for (var i = 0; i < rows.length; i++) {// 保存之前先结束所有编辑状态
		vanFormal_dg.datagrid('endEdit', i);
	}
	var changeRows = vanFormal_dg.datagrid('getChanges');// 获得发生改变的行
	for (i = 0; i < changeRows.length; i++)
		if (isEmptyObject(changeRows[i])) {
			$.messager.show({
				title : '警告',
				msg : '存在不合法输入'
			});
			return;
		}
	if (changeRows.length) {
		var inserted = vanFormal_dg.datagrid('getChanges', "inserted");
		var updated = vanFormal_dg.datagrid('getChanges', "updated");
		var effectRow = new Object();
		if (inserted.length) {
			effectRow["inserted"] = JSON.stringify(inserted);
		}
		if (updated.length) {
			effectRow["updated"] = JSON.stringify(updated);
		}
		$.post(baseUrl + "save.do", effectRow, function(result) {
			if (result == 'success') {
				$.messager.show({
					title : '提示',
					msg : '保存成功'
				});
				vanFormal_dg.datagrid('reload');
			}
		}, "JSON").error(function() {
			$.messager.show({
				title : '提示',
				msg : '保存失败'
			});
		});
	}
	vanFormal_dg.datagrid('unselectAll');
}
function rejectEdit() {// 取消编辑
	editRow = undefined;
	vanFormal_dg.datagrid('rejectChanges');
	vanFormal_dg.datagrid('unselectAll');
	vanFormal_dg.datagrid('reload');
}

function task(businessId) {// 打开任务窗口
	var stateObject = {};
	var title = "浏览器的地址已经改变但是页面不刷新";
	var newUrl = "/fleet-admin/webpage/frozenVehicle/frozenVehicle-task.html?businessId=" + businessId;
	history.pushState(stateObject, title, newUrl);
	$('#vt').window('refresh', 'frozenVehicle-task.html?businessId=' + businessId);
	$("#vt").window('open');
	vanFormal_dg.datagrid('unselectAll');
}
function otherfee(businessId) {// 打开拖卡费用编辑窗口
	var stateObject = {};
	var title = "浏览器的地址已经改变但是页面不刷新";
	var newUrl = "/fleet-admin/webpage/van/van-fee.html?businessId=" + businessId;
	history.pushState(stateObject, title, newUrl);
	$('#vc').window('refresh', 'van-fee.html?businessId=' + businessId);
	$("#vc").window('open');
	vanFormal_dg.datagrid('unselectAll');
}
/*
 * function goQuery(queryOption) { var selectTimeVal =
 * $("#selectTime").combobox('getValue'); $("#queryOption").val(selectTimeVal);
 * $('#vanFormal_dg').datagrid('load', serializeObject($('#vanSearchForm')));
 * console.info( serializeObject($('#vanSearchForm')) ); }
 */
//查询信息提示
var messagerObj = {
		"timeQueryOption":{
			"transportDate":"出车时间",
			"entryDate":"录单时间"
		},
		"queryOption":{
			"transportDate":"出车时间",
			"fleetName":"车队",
			"clientName":"客户",
			"vehicleNo":"车牌号",
			"selfCode":"自编号",
			"destination":"目的地"
		}
};
function goQuery(queryOption){
	var typeRadio = $('input:radio:checked').val();
	queryOption = (!typeRadio)?"startTime":typeRadio;
	$("#queryOption").attr("value", queryOption);
	if ($("#timeSelectCombo").combobox('getValue') == 'transportDate')
        $("#selectTime").val("transportDate");
    if ($("#timeSelectCombo").combobox('getValue') == 'entryDate')
        $("#selectTime").val("entryDate");
    if($("#timeSelectCombo").combobox('getValue') == '--请选择--'){
    	$('#timeStart').datebox('setValue', '');
        $('#timeEnd').datebox('setValue', '');
        $('#selectTime').val('');
    }
    if ($("#timeSelectCombo").combobox('getValue') != '--请选择--') {
    	 $('#transDate').datebox('setValue', '');
    	 if ($("#timeStart").datebox('getValue') == '') {
             $.messager.show({title:'提示', msg:'请选择起始日期！'});
             return;
         }
    }
    if ($("#timeStart").datebox('getValue') != '') {
    	 $('#transDate').datebox('setValue', '');
    }
    //提示信息
    var currSearchForm = serializeObject($('#frozenVehicleSearchForm'));
    var msgShow = "";
    if(currSearchForm.timeEnd=="")
		currSearchForm.timeEnd = "今天";
	if(currSearchForm.queryText=="")
		currSearchForm.queryText = "全部";
	
    if(currSearchForm.selectTime!=""){//查询时间按时间段
    	if(currSearchForm.queryOption=="startTime"){//单纯地按时间段
    		msgShow+="【"+messagerObj.timeQueryOption[currSearchForm.selectTime]+
			"】："+currSearchForm.timeStart+"--"+currSearchForm.timeEnd;
    	}else{//时间段+其他参数
    		msgShow+="【"+messagerObj.timeQueryOption[currSearchForm.selectTime]+
			"】："+currSearchForm.timeStart+"--"+currSearchForm.timeEnd+"<br/>【"
			+messagerObj.queryOption[currSearchForm.queryOption]+"】："+currSearchForm.queryText;
    	}
    	
    }else{//查询时间按装柜时间
    	if(currSearchForm.queryOption=="startTime")//单纯按装柜时间
    		msgShow += "【出车时间】："+currSearchForm.startTime;
    	else//装柜时间+其他参数
    		msgShow+="【出车时间】："+currSearchForm.startTime+"<br/>【"+messagerObj.queryOption[currSearchForm.queryOption]+"】："+currSearchForm.queryText;
    }
    $.messager.show({
    	title:'提示',
    	msg:'当前选择的查询条件为：<br/>'+msgShow,
    	width:300
    });
    
    $('#vanFormal_dg').datagrid('load',serializeObject($('#frozenVehicleSearchForm')));   
    console.info(serializeObject($('#frozenVehicleSearchForm')));
	
}

function goClear() {
	$("#vehicleNoCombo").combobox('setValue','');
    $('#queryText').val('');
    $('#timeStart').datebox('setValue', '');
    $('#timeEnd').datebox('setValue', '');
    $('#transDate').datebox('setValue', todayTimeEn);
    $("#timeSelectCombo").combobox('setValue', '--请选择--');
    $('#queryOption').val('startTime');
    $("#selectTime").val('');
    $('input[name="queryRadio"]:checked').removeAttr("checked");
    goQuery('startTime');
}

function importVanFormal() {
	$('#uploadFile').window('open');// open fileUpload window to import
	$(function() {
		$('#form1').form({
			success : function(data) {
				if (data == "")
					$.messager.show({
						title : '系统提示',
						msg : '导入成功！'
					});
				else
					$.messager.alert('系统提示', data, 'info');
				vanFormal_dg.datagrid('load');
				$('#uploadFile').window('close');
			}
		});
	});
}
function rejectChooseExcel() {
	$("#uploadFile").window('close');
}

function expand_collapse_toggle() {// 展开折叠当前页任务
	$("#vanFormal_dg").datagrid("selectRow", 0);
	var a = $('tbody')[4].children[1];// 其实这种方式不具有通用性，先将就罢，如果你想像何以琛那样不愿意将就，那我也没办法
	var b = a.attributes["style"];
	var c = b.value;
	var match = new RegExp("none", "g");// 正则匹配，如果style包含“none”则点击展开，否则折叠
	var d = c.match(match);
	var rows = $("#vanFormal_dg").datagrid("getSelections");// 获取当前页所有行
	if (rows.length == 1)
		rows = $("#vanFormal_dg").datagrid("getRows");// 获取当前页所有行
	for (var i = 0; i < rows.length; i++) {
		var rowIndexs = $("#vanFormal_dg").datagrid("getRowIndex", rows[i]);// 遍历行索引
		if (d == "none")
			vanFormal_dg.datagrid('expandRow', rowIndexs);
		else
			vanFormal_dg.datagrid('collapseRow', rowIndexs);
	}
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

function autoOperate() {
    var rows = vanFormal_dg.datagrid('getSelections');
    for (var i = 0; i < rows.length; i++) {
        var rowIndex = vanFormal_dg.datagrid('getRowIndex', rows[i]);
        vanFormal_dg.datagrid('endEdit', rowIndex);
    }
    var rows = vanFormal_dg.datagrid('getSelections');
    var list = [];
/*    var flag1 = true;
    var flag2 = true;*/
    for (var j = 0; j < rows.length; j++) {
        var row = rows[j];
        list.push(row.id);
     /*   var rowIndex = containerCarry_dg.datagrid('getRowIndex', row);
        var clientNameTag = row.clientNameTxt;
        var startAddrTag = row.startAddr;
        var endAddrTag = row.endAddr;
        var putTypeTag = row.putType;
        var startTimeTag = row.startTime;
        var isPinTag = row.isPin;
        var date = new Date(Date.parse(startTimeTag.replace(/-/g, "/")));
        var amountTag = row.amount;
        
        if (clientNameTag != '浙江中烟') {
            if(flag1 == true) $.messager.alert('提示', '只有中烟可以自动计算，请选择确认客户是否为浙江中烟！', 'info');
            flag1 = false;
            continue;
        }
        var checkObj = {
            '始发地': startAddrTag,
            '目的地': endAddrTag,
            '发运时间': startTimeTag,
            '件数': amountTag,
            '装运类型': putTypeTag,
            '是否拼车': isPinTag
        };
        var checkArray = [];
        for (var i in checkObj) {
            var temp = checkObj[i];
            if (temp == "") {
                checkArray.push(i);
            }
        }
        if (checkArray.length != 0) {
        	
            if(flag2 == true) $.messager.alert('提示', '请将【<span style="text-decoration:underline">' + checkArray + '</span>】填写完整再执行计算！');
            flag2 = false;
            continue;
        }
        else{
        	containerCarry_dg.datagrid('beginEdit', rowIndex);
	        var data = {
	            'rowIndex': rowIndex,
	            'startAddr': startAddrTag,
	            'endAddr': endAddrTag,
	            'vehicleType': '集卡',
	            'scatterOrTray': putTypeTag,
	            'startTime': startTimeTag,
	            'pieceCount': amountTag,
	            'isPin': isPinTag
	        };
	        list.push(data);
        }*/
    }
    //console.log("list:" + JSON.stringify(list));
    if(list.length != 0){
	    $.ajax({
	        url: '/fleet-admin/mileage/frozenAutoCal.do',
	        data: JSON.stringify(list),
	        contentType: "application/json;charset=UTF-8",
	        dataType: "json",
	        type: "post",
	        success: function() {
	        	console.log("success");
	        	$.messager.show({
					title : '提示',
					msg : '自动计算完成'
				});
	      /*      for (var n = 0; n < res.length; n++) {
	                var rec = res[n];
	                //console.log("list:" + JSON.stringify(res));
	                //console.log("list:" + JSON.stringify(rec));
	                var milesTag = containerCarry_dg.datagrid('getEditor', {
	                    'index': rec.rowIndex,
	                    'field': 'miles'
	                }).target;
	                var carryTonTag = containerCarry_dg.datagrid('getEditor', {
	                    'index': rec.rowIndex,
	                    'field': 'ton'
	                }).target;
	                var carryRateTag = containerCarry_dg.datagrid('getEditor', {
	                    'index': rec.rowIndex,
	                    'field': 'carryRate'
	                }).target;
	                var moneyTag = containerCarry_dg.datagrid('getEditor', {
	                    'index': rec.rowIndex,
	                    'field': 'money'
	                }).target;
	                milesTag.val(rec.miles);
	                carryTonTag.val(rec.weightCalcualte);
	                carryRateTag.val(rec.price);
	                moneyTag.val(rec.priceFinal);
	                var milesOutTag = containerCarry_dg.datagrid('getEditor', {
	                    'index': rec.rowIndex,
	                    'field': 'milesOut'
	                }).target;
	                var carryTonOutTag = containerCarry_dg.datagrid('getEditor', {
	                    'index': rec.rowIndex,
	                    'field': 'tonOut'
	                }).target;
	                var carryRateOutTag = containerCarry_dg.datagrid('getEditor', {
	                    'index': rec.rowIndex,
	                    'field': 'carryRateOut'
	                }).target;
	                var moneyOutTag = containerCarry_dg.datagrid('getEditor', {
	                    'index': rec.rowIndex,
	                    'field': 'moneyOut'
	                }).target;
	                milesOutTag.val(rec.milesOut);
	                carryTonOutTag.val(rec.weightCalcualteOut);
	                carryRateOutTag.val(rec.priceOut);
	                moneyOutTag.val(rec.priceFinalOut);
	                
	            }*/
	        },
	        error: function() {
	            $.messager.alert('提示', '计算失败，内部错误，请联系管理员！', 'error');
	        }
	    });
    }
}
