var vt_dg;
var businessId = sy.getUrlParam("businessId");
var editRow = undefined;// 行编辑标志
$(function() {
	vt_dg = $('#vt_dg').datagrid({
		url : "/fleet-admin/vanTask/list.do?businessId=" + businessId,
		title : '厢车任务',
		iconCls : 'icon-wrench',
		pagination : true,// 进度条
		pageSize : 10,// 每页显示10条
		pageList : [ 10, 20, 30, 40, 50 ],// 选择每页显示条数
		fit : true,
		fitColumns : false,// 设置false页面变窄时显示横向滚动条
		nowrap : false,// 设置为false表格内容自动折行但是影响性能
		border : false,
		striped : false,
		idField : 'id',// 翻页选择标记（便于多页删除）
		sortName : 'id',
		sortOrder : 'desc',
		remoteSort : false,
		rownumbers : true,
		showFooter : true,
		frozenColumns : [ [ {
			field : 'id',
			checkbox : true,
			hidden : true
		}, {
			field : 'businessId',
			title : '业务号',
			width : 100,
			sortable : true,
			hidden : true
		} ] ],
		columns : [ [ {
			field : 'transportBill',
			title : '运输单号',
			width : 100,
			sortable : true,
			editor : {
				type : 'text'
			}
		}, {
			field : 'agreement',
			title : '合同号',
			width : 100,
			sortable : true,
			editor : {
				type : 'text'
			}
		}, {
			field : 'startFrom',
			title : '始发地',
			width : 60,
			sortable : true,
			halign : 'center',
			editor : {
				type : 'combobox',
				options : {
					valueField : 'startAddr',
					textField : 'startAddr',
					url : '/fleet-admin/mileage/getAddrCombobox.do?businessType=厢车',
					onShowPanel : function() {
						$(this).combobox('setValue', '');
					},
					onSelect : function(rec) {
						var tempIndex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
						$.ajax({
							url : ' /fleet-admin/mileage/getEndAddrCombox.do?businessType=厢车&startAddr=' + rec.startAddr,
							dataType : 'json',
							success : function(data) {
								var target = vt_dg.datagrid('getEditor', {
									'index' : tempIndex,
									'field' : 'unloadName'
								}).target;
								target.combobox('clear');
								target.combobox('loadData', data);
							},error:function(){
								$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
							}
						});
					},
				}
			}
		}, {
			field : 'unloadName',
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
					onShowPanel : function() {
					 	var tempIndex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
					 	var target = vt_dg.datagrid('getEditor', {
									'index' : tempIndex,
									'field' : 'startFrom'
								}).target;
						var getStartAddr = target.combobox('getText');
						if(getStartAddr=="")
							$.messager.alert('操作提示', '请先选择始发地！', 'error');
						else
							$(this).combobox('reload', '/fleet-admin/mileage/getEndAddrCombox.do?businessType=厢车&startAddr=' + getStartAddr);
					},
				}
			}
		},
		// { field:'areaName', title: '地区名称', width: 100, sortable:
		// true,halign:'center',editor : {type : 'text'}},
		// { field:'areaCode', title: '地区代码', width: 100, sortable:
		// true,halign:'center',},
		// { field:'addrName', title: '任务地址', width: 100, sortable:
		// true,halign:'center',editor : {type : 'text'} },
		// { field: 'addrCode', title: '地点代码', width: 100, sortable:
		// true,halign:'center',editor : {type : 'text'} },
		// { field: 'unloadCode', title: '卸货代码', width: 100, sortable:
		// true,halign:'center',},
		{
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
			editor : {
				type : 'datebox'
			}
		}, {
			field : 'endDate',
			title : '到达日期',
			width : 100,
			halign : 'center',
			sortable : true,
			editor : {
				type : 'datebox'
			}
		}, {
			field : 'amount',
			title : '装车件数',
			width : 100,
			halign : 'center',
			sortable : true,
			editor : {
				type : 'text'
			}
		}, {
			field : 'taskTon',
			title : '任务吨数',
			width : 100,
			halign : 'center',
			editor : {
				type : 'text',
				options : {
					required : false
				}
			}
		},    {
            field: 'transportType',
            title: '装运类型',
            width: 60,
            halign: 'center',
            formatter: function(value, rowData, rowIndex) {
                return rowData.transportType;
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
        },
		
		{
			field : 'taskMileage',
			title : '中烟里程',
			width : 100,
			halign : 'center',
			editor : {
				type : 'text',
				options : {
					required : false
				}
			}
		}, {
			field : 'costRate',
			title : '任务费率(收)',
			width : 100,
			halign : 'center',
			editor : {
				type : 'text',
				options : {
					required : false
				}
			},
//			formatter:function(val,rec){
//				if(val)
//				return val.toString().substring(0,4)+'/'+val.toString().substring(4,5)+'.'+val.toString().substring(6,8);
//			}
		}, {
			field : 'taskOutput',
			title : '任务运费（收）',
			width : 100,
			halign : 'center',
			editor : {
				type : 'text',
				options : {
					required : false
				}
			}
		}, {
			field : 'standardMileage',
			title : '驾驶员里程',
			width : 100,
			sortable : true,
			halign : 'center',
			editor : {
				type : 'text'
			}
		}, {
			field : 'standardRate',
			title : '任务费率(付)',
			width : 100,
			halign : 'center',
			editor : {
				type : 'text',
				options : {
					required : false
				}
			},
//			formatter:function(val,rec){
//				if(val)
//				return val.toString().substring(0,4)+'/'+val.toString().substring(4,5)+'.'+val.toString().substring(6,8);
//			}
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
		}, ] ],// 合并单元格
		toolbar : [ {
			text : '增加',
			iconCls : 'icon-add',
			handler : function() {
				add();
			}

		}, '-', {
			text : '删除',
			iconCls : 'icon-remove',
			handler : function() {
				remove();
			}
		}, '-', {
			text : '修改',
			iconCls : 'icon-edit',
			handler : function() {
				edit();
			}
		}, '-', {
			text : '保存',
			iconCls : 'icon-save',
			handler : function() {
				endEdit();
				save();
			}
		}, {
			text : '取消',
			iconCls : 'icon-redo',
			handler : function() {
				redoall();
			}
		}, ],
		onAfterEdit : function() {
			// endEdit();
			save();
			vt_dg.datagrid("acceptChanges");
			vt_dg.datagrid("unselectRow", editRow);
			editRow = undefined;
		},
		onDblClickRow : function(rowIndex, rowData) {// 双击编辑行
			if (editRow != undefined) {
				vt_dg.datagrid('endEdit', editRow);
			}
			if (editRow == undefined) {
				vt_dg.datagrid('beginEdit', rowIndex);
				editRow = rowIndex;
				vt_dg.datagrid('selectRow', editRow);// 选中编辑行
			}
		}
	});
	function endEdit() {
		var rows = vt_dg.datagrid('getRows');
		for (var i = 0; i < rows.length; i++) {
			vt_dg.datagrid('endEdit', i);
		}
	}
	function add() {
		var lastIndex;// 末尾增加行索引
		vt_dg.datagrid('endEdit', lastIndex);
		vt_dg.datagrid('appendRow', {
			businessId : businessId,
		});
		lastIndex = vt_dg.datagrid('getRows').length - 1;
		vt_dg.datagrid('selectRow', lastIndex);
		vt_dg.datagrid('beginEdit', lastIndex);
	}
	function remove() {
		var rows = vt_dg.datagrid('getSelections');// 获得选中项
		if (rows.length > 0) {
			$.messager.confirm('请确认', '您确定要删除当前选择的所有项吗？', function(b) {
				if (b) {
					var ids = [];
					for (var i = 0; i < rows.length; i++) {
						ids.push(rows[i].id);
					}
					console.info(ids.join(','));
					$.ajax({
						url : '/fleet-admin/vanTask/delete.do',
						data : {
							ids : ids.join(',')
						},
						dataType : 'json',
						success : function(r) {
							vt_dg.datagrid('load');
							vt_dg.datagrid('unselectAll');
							$.messager.show({
								title : '提示',
								msg : '删除成功'
							});
						},
						error:function(){
							$.messager.alert('提示', '删除失败，请联系管理员！', 'error');
						}
					});
				}
			});
		} else {
			$.messager.alert('提示', '请选择要删除的记录', 'error');
		}
	}
	function edit() {
		var rows = vt_dg.datagrid('getSelections');
		if (rows.length != 1) {
			$.messager.show({
				msg : '只能择一条信息进行编辑!',
				title : '提示'
			});
		}
		if (rows.length == 1) {
			if (editRow != undefined) {
				vt_dg.datagrid('endEdit', editRow);
			}
			if (editRow == undefined) {
				var index = vt_dg.datagrid('getRowIndex', rows[0]);
				vt_dg.datagrid('beginEdit', index);
				editRow = index;
				vt_dg.datagrid('selectRow', editRow);// 选中编辑行
			}
		}
	}
	function save() {
		var changeRows = vt_dg.datagrid('getChanges');

		for (var i = 0; i < changeRows.length; i++)
			if (isEmptyObject(changeRows[i])) {
				$.messager.show({
					title : '警告',
					msg : '存在不合法输入'
				});
				return;
			}
		if (vt_dg.datagrid('getChanges').length) {
			var inserted = vt_dg.datagrid('getChanges', "inserted");
			var updated = vt_dg.datagrid('getChanges', "updated");
			var effectRow = new Object();
			if (inserted.length) {
				effectRow["inserted"] = JSON.stringify(inserted);
			}
			if (updated.length) {
				effectRow["updated"] = JSON.stringify(updated);
			}
			$.post("/fleet-admin/vanTask/save.do", effectRow, function(data) {
				if (data == 'success') {

					$.messager.show({
						title : '提示',
						msg : '保存成功'
					});
					vt_dg.datagrid('reload');
				}
			}, "JSON").error(function() {
				$.messager.show({
					title : '提示',
					msg : '保存失败，请与系统管理员联系！'
				});
			});
		}
	}
	function redoall() {
		editRow = undefined;
		vt_dg.datagrid('rejectChanges');
		vt_dg.datagrid('reload', {});
		vt_dg.datagrid('unselectAll');
	}
	function redo() {
		var rows = vt_dg.datagrid("getSelections"); // 获取你选择的所有行
		if (rows) {
			$.messager.confirm('请确认', '您确定要取消当前编辑的项吗？', function(b) {
				if (b) {
					for (var i = 0; i < rows.length; i++) {
						var index = vt_dg.datagrid('getRowIndex', rows[i]);// 获取某行的行号
						vt_dg.datagrid('deleteRow', index);
					}
				}
			});
		}
		if (!rows) {
			editRow = undefined;
			vt_dg.datagrid('rejectChanges');
			vt_dg.datagrid('unselectAll');
		}
	}
});