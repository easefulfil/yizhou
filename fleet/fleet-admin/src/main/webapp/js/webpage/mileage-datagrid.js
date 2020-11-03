var mileage_dg;
var editRow = undefined;
$(function() {
	mileage_dg = $('#mileage_dg').datagrid({
		url : "/fleet-admin/mileage/list.do",
		method : "get",
	    queryParams: {
	    	vehicleType:'集卡',
	      },
		title : '运输里程表',
		iconCls : 'icon-map',
		pagination : true,
		pageSize : 30,// 每页显示10条
		pageList : [ 30, 40, 50, 100, 200, 400, 1000 ],// 选择每页显示条数
		fit : true,
		fitColumns : true,
		nowarp : false,
		border : false,
		idField : 'id',
		sortName : 'id',
		sortOrder : 'asc',
		remoteSort : false,
		frozenColumns : [ [ {
			title : '编号',
			field : 'id',
			width : 100,
			sortable : true,
			checkbox : true,
		} ] ],
		columns : [ [ {
			title : '出发地',
			field : 'startAddr',
			sortable : true,
			rowspan : 2,
			editor : {
				type : 'validatebox',
				options : {
					required : true,
				}
			}
		}, {
			title : '目的地',
			colspan : 3
		}, {
			title : '省内/省外',
			field : 'inOrOut',
			width : 50,
			sortable : true,
			rowspan : 2,
			editor : {
				type : 'combobox',
				options : {
					valueField : 'text',
					textField : 'text',
					url : '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=318',
					editable : false
				}
			}
		}, {
			title : '车辆类型',
			field : 'vehicleType',
			width : 50,
			sortable : true,
			rowspan : 2,
			editor : {
				type : 'combobox',
				options : {
					valueField : 'text',
					textField : 'text',
					// url:'/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=282',
					data : [ {
						text : '集卡'
					}, {
						text : '厢车'
					}, {
						text : '散货'
					}, {
						text : '冷藏'
					}, {
						text : '危化品'
					} ],
					editable : false
				}
			}
		}, {
			title : '是否拼车',
			field : 'isPin',
			width : 50,
			sortable : true,
			rowspan : 2,
			editor : {
				type : 'combobox',
				options : {
					valueField : 'text',
					textField : 'text',
					data : [ {
						text : '是'
					}, {
						text : '否'
					} ],
					editable : false
				}
			}
		}, {
			title : '保底吨位',
			field : 'baseTon',
			width : 50,
			sortable : true,
			rowspan : 2,
			editor : {
				type : 'text',
			}
		}, {
			title : '装运类型',
			field : 'scatterOrTray',
			width : 50,
			sortable : true,
			rowspan : 2,
			editor : {
				type : 'combobox',
				options : {
					valueField : 'text',
					textField : 'text',
					url : '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=332',
					editable : false,
					onSelect : function(rec) {
						var rindex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
						var target = mileage_dg.datagrid('getEditor', {
							'index' : rindex,
							'field' : 'scale'
						}).target;
						if ($(this).combobox('getValue') == '托盘') {
							target.val(30);
						} else {
							target.val(50);
						}
					},
				}
			}
		}, {
			title : '件吨比',
			field : 'scale',
			width : 50,
			sortable : true,
			rowspan : 2,
			editor : {
				type : 'text',
			}
		}, /*{
			title : '驾驶员里程',
			field : 'miles',
			width : 50,
			sortable : true,
			rowspan : 2,
			editor : {
				type : 'text',
			}
		}, {
			title : '中烟里程',
			field : 'zyMiles',
			width : 50,
			sortable : true,
			rowspan : 2,
			editor : {
				type : 'text',
			}
		}, */{
			title : '单价',
			field : 'price',
			width : 50,
			align : 'center',
			rowspan : 2,
			formatter : function(value, row, index) {
				return '<img src="../../easyui/themes/icons/tip.png" align="absmiddle" onclick="mileagePrice(\'' + row.id + '\')"/><span class="l-btn l-btn-plain easyui-tooltips" onclick="mileagePrice(\'' + row.id + '\')">单价</span>';
			}
		}, ], [ {
			title : '省份',
			field : 'province',
			width : 50,
			sortable : true,
			editor : {
				type : 'text',
			}
		}, {
			title : '城市',
			field : 'city',
			width : 50,
			sortable : true,
			editor : {
				type : 'text',
			}
		}, {
			title : '到站仓库',
			field : 'endAddr',
			width : 50,
			sortable : true,
			editor : {
				type : 'text',
			}
		},

		] ],
		toolbar : [ {
			id : 'RESOURCE_1005360',
			text : '增加',
			iconCls : 'icon-add',
			handler : function() {
				mileage_add();
			}

		}, '-', {
			id : 'RESOURCE_1005390',
			text : '删除',
			iconCls : 'icon-remove',
			handler : function() {
				mileage_remove();
			}
		}, '-', {
			id : 'RESOURCE_1005420',
			text : '修改',
			iconCls : 'icon-edit',
			handler : function() {
				mileage_edit();
			}
		}, '-', {
			id : 'RESOURCE_1005450',
			text : '保存',
			iconCls : 'icon-save',
			handler : function() {
				mileage_save();
			}
		}, '-', {
			id : 'RESOURCE_1005480',
			text : '取消',
			iconCls : 'icon-redo',
			handler : function() {
				mileage_reject();
			}
		}, ],
		view : detailview,
		detailFormatter : function(index, row) {
			return '<div style="padding:2px"><table id="ddv-' + index + '"></table></div>';
		},
		onExpandRow : function(index, row) {
			$('#ddv-' + index).datagrid({
				queryParams : {
					mileageId : row.id
				},
				method : "get",
				url : "/fleet-admin/mileagePrice/list.do",
				fitColumns : true,
				singleSelect : true,
				rownumbers : true,
				loadMsg : '',
				height : 'auto',
				columns : [ [ {
					field : 'id',
					title : '费率id',
					width : 80,
					hidden : true,
					sortable : true,
				}, {
					field : 'mileageId',
					title : '里程id',
					width : 80,
					hidden : true,
					sortable : true,
				}, {
					field : 'startTime',
					title : '起始时间',
					width : 80,
					sortable : true,
				}, {
					field : 'endTime',
					title : '截止时间',
					width : 100,
					sortable : true,
				}, {
					field : 'price',
					title : '单价',
					width : 60,
					sortable : true,
				}, {
					field : 'miles',
					title : '里程',
					width : 100,
					sortable : true,
				}, {
					field : 'priceType',
					title : '价格类型',
					width : 100,
					sortable : true,
				}, ] ],
				onResize : function() {
					mileage_dg.datagrid('fixDetailRowHeight', index);
				},
				onBeforeLoad : function() {
					if ($('#ddv-' + index).datagrid('options').queryParams.mileageId == undefined) {
						$.messager.alert('提示', '当前有未保存的数据，展开数据获取失败', 'error');
						return false;
					}
					;
				},
				onLoadSuccess : function() {
					setTimeout(function() {
						mileage_dg.datagrid('fixDetailRowHeight', index);
					}, 0);
				}
			});
			mileage_dg.datagrid('fixDetailRowHeight', index);
		},
		onDblClickRow : function(rowIndex, rowData) {// 双击打开编辑
			$(this).datagrid('beginEdit', rowIndex);
			editRow = rowIndex;
			$(this).datagrid('selectRow', editRow);// 选中编辑行
		},
	});
});

function mileage_add() {
	var lastIndex;// 末尾增加行索引
	var vehicleType = $('input[name="vehicleType"]:checked').val();
	;
	mileage_dg.datagrid('appendRow', {
		vehicleType : vehicleType
	// 这里可以填写一些默认项
	});
	lastIndex = mileage_dg.datagrid('getRows').length - 1;
	mileage_dg.datagrid('selectRow', lastIndex);
	mileage_dg.datagrid('beginEdit', lastIndex);
}
function mileage_edit() {
	var rows = mileage_dg.datagrid('getSelections');
	// 单行编辑
	/*
	 * if (rows.length == 1) { if (editRow != undefined) {
	 * mileage_dg.datagrid('endEdit', editRow); } if (editRow == undefined) {
	 * var index = mileage_dg.datagrid('getRowIndex', rows[0]);
	 * mileage_dg.datagrid('beginEdit', index); editRow = index; } }else{
	 * $.messager.show({ title:'提示', msg : '每次只能修改一项！' }); }
	 */
	// 多行编辑
	for (var i = 0; i < rows.length; i++) {
		var index = mileage_dg.datagrid('getRowIndex', rows[i]);
		mileage_dg.datagrid('beginEdit', index);
	}
}
function mileage_save() {
	var rows = mileage_dg.datagrid('getRows');
	for (var i = 0; i < rows.length; i++) {
		mileage_dg.datagrid('endEdit', i);
	}
	var changeRows = mileage_dg.datagrid('getChanges');
	console.info(changeRows);
	for (var i = 0; i < changeRows.length; i++)
		if (isEmptyObject(changeRows[i])) {
			$.messager.show({
				title : '警告',
				msg : '存在不合法输入'
			});
			return;
		}
	if (changeRows.length) {
		var inserted = mileage_dg.datagrid('getChanges', "inserted");
		var updated = mileage_dg.datagrid('getChanges', "updated");
		

		var effectRow = new Object();
		if (inserted.length ) {
			effectRow["inserted"] = JSON.stringify(inserted);
		}
		if (updated.length) {
			
			if(updated[0].id == undefined)
				effectRow["inserted"] = JSON.stringify(updated);
			else
				effectRow["updated"] = JSON.stringify(updated);
			
		
		}
		$.post("/fleet-admin/mileage/save.do", effectRow, function(data) {
			if (data == 'success') {
				$.messager.show({
					title : '提示',
					msg : '保存成功'
				});
				mileage_dg.datagrid('reload');
			}
		}, "JSON").error(function() {
			$.messager.show({
				title : '提示',
				msg : '保存失败'
			});
		});
	}
}
function mileage_remove() {
	var ids = [];
	var rows = mileage_dg.datagrid('getSelections');
	if (rows.length > 0) {
		$.messager.confirm('请确认', '您确定要删除当前选择的所有项吗？', function(r) {
			if (r) {
				for (var i = 0; i < rows.length; i++) {
					ids.push(rows[i].id);
				}
				$.ajax({
					url : '/fleet-admin/mileage/delete.do',
					data : {
						ids : ids.join(',')
					},
					cache : false,
					dataType : "json",
					success : function(response) {
						mileage_dg.datagrid('unselectAll');
						mileage_dg.datagrid('reload');
						$.messager.show({
							title : '提示',
							msg : '删除成功！'
						});
					},
					error : function() {
						$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
					}
				});
			}
		});
	} else {
		$.messager.alert('提示', '请选择要删除的记录！', 'error');
	}
}
function mileage_reject() {
	mileage_dg.datagrid('rejectChanges');
	mileage_dg.datagrid('unselectAll');
	mileage_dg.datagrid('reload');
	editRow = undefined;
}

function mileagePrice(id) {
	var stateObject = {};
	var title = "浏览器的地址已经改变但是页面不刷新";
	var newUrl = "/fleet-admin/webpage/information/mileagePrice.html?mileageId=" + id;
	history.pushState(stateObject, title, newUrl);
	if (sy.getUrlParam("mileageId") == "undefined") {
		$.messager.alert('操作提示', '请先保存正在编辑的数据！', 'error');
		return false;
	} else {
		$('#mileagePrice_win').window('refresh', 'mileagePrice.html?mileageId=' + id);
		$("#mileagePrice_win").window('open');
		mileage_dg.datagrid('unselectAll');
	}
}

function searchMileage() {
	$('#mileage_dg').datagrid('load', serializeObject($('#mileageSearchForm')));
	console.info(serializeObject($('#mileageSearchForm')));
}

function clearSearchMileage() {
	$('#mileageSearchForm').form('clear');
	mileage_dg.datagrid('load', {});
}