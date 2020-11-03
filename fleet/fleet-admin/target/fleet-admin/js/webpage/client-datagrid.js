var datagrid;
var editRow = undefined; // 行编辑标志
$(function() {
	datagrid = $('#datagrid').datagrid(
					{
						//由于type司机客户在一张表用tag区别下list。客户管理中还有类型搜索
						url : '/fleet-admin/contact/list.do?tag=客户管理',
						title : '客户信息',
						pagination : true, // 进度条
						pageSize : 30, // 每页显示10条
						pageList : [ 30, 50, 100, 200, 400, 1000 ], // 选择每页显示条数
						fit : true,
						fitColumns : true, // 设置false页面变窄时显示横向滚动条
						nowrap : false, // 表格内容自动折行
						border : false,
						idField : 'id', // 翻页选择标记（便于多页删除）
						sortName : 'id',
						sortOrder : 'desc',
						remoteSort : false,
						frozenColumns : [ [ {
							title : '客户id',
							field : 'id',
							width : 100,
							sortable : true,
							checkbox : true,
						}] ],
						columns : [ [
								
								{
									title : '客户id',
									field : 'idcode',
									width : 60,
									sortable : true,
									formatter : function(value, rowData,
											rowIndex) {
										return rowData.id;
									},
								},

								{
									title : '客户名称',
									field : 'cname',
									width : 100,
									sortable : true,
									editor : {
										type : 'validatebox',
										options : {
											missingMessage : '请填写客户名称',
											required : true
										}
									}
								},
								{
									title : '所属地区',
									field : 'areaName',
									width : 100,
									sortable : true,
									formatter : function(value, rowData,
											rowIndex) {
										return rowData.areaName;
									},
									editor : {
										type : 'combobox',
										options : {
											valueField : 'text',
											textField : 'text',
											// url:'/fleet-admin/contact/getArea.do',
											url : '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=107',
											editable : false
										}
									}
								},
								{
									title : '联系电话',
									field : 'tel',
									width : 100,
									editor : {
										type : 'numberbox',
										options : {
											required : {
												type : 'numberbox',
												options : {
													precision : 0
												}
											}
										}
									}
								},
								{
									title : '联系地址',
									field : 'addr',
									width : 100,
									editor : {
										type : 'text',
										options : {
											missingMessage : '请填写联系地址',
											required : true
										}
									}
								},
								{
									title : '结算账号',
									field : 'clearingAccount',
									width : 100,
									editor : {
										type : 'text',
										options : {
											missingMessage : '请填写结算账号',
											required : true
										}
									}
								},
								{
									title : '邮箱',
									field : 'email',
									width : 100,
									editor : {
										type : 'text',
										options : {
											missingMessage : '请填写邮箱',
											required : true
										}
									}
								},
								{
									title : '客户类型',
									field : 'type',
									width : 100,
									sortable : true,
									formatter : function(value, rowData,
											rowIndex) {
										return rowData.type;
									},
									editor : {
										type : 'combobox',
										options : {
											panelHeight : 'auto',
											valueField : 'text',
											textField : 'text',
											url : '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=242', // 242为客户类型ID
											editable : false,
											required : true
										}
									}
								},
								{
									title : '集卡业务',
									field : 'isjk',
									width : 60,
									sortable : true,
									editor : {
										type : 'combobox',
										options : {
											panelHeight : 'auto',
											valueField : 'text',
											textField : 'text',
											url : '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=272', // 242为客户类型ID
											editable : false,
											required : false
										}
									}
								},
								{
									title : '厢车业务',
									field : 'isxc',
									width : 60,
									sortable : true,
									editor : {
										type : 'combobox',
										options : {
											panelHeight : 'auto',
											valueField : 'text',
											textField : 'text',
											url : '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=272', // 242为客户类型ID
											editable : false,
											required : false
										}
									}
								},
								{
									title : '散货业务',
									field : 'issh',
									width : 60,
									sortable : true,
									editor : {
										type : 'combobox',
										options : {
											panelHeight : 'auto',
											valueField : 'text',
											textField : 'text',
											url : '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=272', // 242为客户类型ID
											editable : false,
											required : false
										}
									}
								},
								{
									title : '冷藏业务',
									field : 'islc',
									width : 60,
									sortable : true,
									editor : {
										type : 'combobox',
										options : {
											panelHeight : 'auto',
											valueField : 'text',
											textField : 'text',
											url : '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=272', // 242为客户类型ID
											editable : false,
											required : false
										}
									}
								},
								{
									title : '危化品业务',
									field : 'iswhp',
									width : 60,
									sortable : true,
									editor : {
										type : 'combobox',
										options : {
											panelHeight : 'auto',
											valueField : 'text',
											textField : 'text',
											url : '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=272', // 242为客户类型ID
											editable : false,
											required : false
										}
									}
								},
								{
									// 先不管id
									title : '车队负责人',
									field : 'empName',
									width : 80,
									/*
									 * formatter : function(value, rowData,
									 * rowIndex) { return rowData.empName; },
									 */
									editor : {
										type : 'combobox',
										options : {
											panelHeight : 300,
											/*
											 * valueField:'code',
											 * textField:'text',
											 * url:'/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=242',//242为客户类型ID
											 */
											valueField : 'eCname',
											textField : 'eCname',
											url : '/fleet-admin/employee/getEmployeeCombox.do?employeeType=车队负责人',
											required : false
										}
									}
								},
								{
									title : '运费增减',
									field : 'costChange',
									width : 100,
									editor : {
										type : 'numberbox',
										options : {								
											required : false,
											precision : 0
										}
									}
								}
								] ], // 合并单元格
						toolbar : [ {
							id : 'RESOURCE_1002660',
							text : '增加',
							iconCls : 'icon-add',
							handler : function() {
								add();
							}
						}, '-', {
							id : 'RESOURCE_1002810',
							text : '导入',
							iconCls : 'icon-standard-page-excel',
							handler : function() {
								importExcel();
							}
						}, '-', {
							id : 'RESOURCE_1002690',
							text : '删除',
							iconCls : 'icon-remove',
							handler : function() {
								removes();
							}
						}, '-', {
							id : 'RESOURCE_1002720',
							text : '修改',
							iconCls : 'icon-edit',
							handler : function() {
								edit();
							}
						}, '-', {
							id : 'RESOURCE_1002750',
							text : '保存',
							iconCls : 'icon-save',
							handler : function() {
								save();
								
							}
						}, '-', {
							id : 'RESOURCE_1002780',
							text : '取消',
							iconCls : 'icon-redo',
							handler : function() {
								editRow = undefined;
								datagrid.datagrid('rejectChanges');
								datagrid.datagrid('unselectAll');
							}
						}, '-' ],
						onAfterEdit : function(rowIndex, rowData, changes) {
							save();
							datagrid.datagrid('acceptChanges');
							datagrid.datagrid('unselectRow', editRow);
							editRow = undefined;
						},
						onDblClickRow : function(rowIndex, rowData) { // 双击编辑行
							if (editRow != undefined) {
								if ($('.validatebox-invalid').length > 0) // 判断双击行切换编辑的时候是否有必填项为空
								{
									$.messager.show({title:'警告', msg:'必填信息不能为空！'});
									return;
								}
								datagrid.datagrid('endEdit', editRow);
							}
							if (editRow == undefined) {
								datagrid.datagrid('beginEdit', rowIndex);
								editRow = rowIndex;
								datagrid.datagrid('unselectAll');
								datagrid.datagrid('selectRow', editRow);
							}
						}
					});
	function endEdit() {
		var rows = datagrid.datagrid('getRows');
		for (var i = 0; i < rows.length; i++) {
			datagrid.datagrid('endEdit', i);
		}
	}
	function add() {
		if (editRow != undefined) {
			datagrid.datagrid('endEdit', editRow);
		}
		datagrid.datagrid('insertRow', { // 首行增加
			index : 0,
			row : {}
		});
		datagrid.datagrid('beginEdit', 0);
		editRow = 0;
		datagrid.datagrid('selectRow', editRow);
		// }
	}
	function removes() {
		if ($('.datagrid-row-editing').length > 0) {
			$.messager.show({
				title : '提示',
				msg : '存在未保存数据，不能执行删除操作，取消编辑请点击“取消”！'
			});
			return;
		}
		var rows = datagrid.datagrid('getSelections'); // 获得选中项
		if (rows.length > 0) {
			$.messager.confirm('请确认', '您确定要删除当前选择的所有项吗？', function(b) {
				if (b) {
					var ids = [];
					for (var i = 0; i < rows.length; i++) {
						ids.push(rows[i].id);
					}
					$.ajax({
						url : '/fleet-admin/contact/delete.do',
						data : {
							ids : ids.join(',')
						},
						dataType : 'json',
						success : function(r) {
							$('#datagrid').datagrid('load');
							$('#datagrid').datagrid('unselectAll');
							$.messager.show({
								title : '提示',
								msg : '删除成功'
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
	function edit() {
		var rows = datagrid.datagrid('getSelections');
		if (rows.length == 1) {
			if (editRow != undefined) {
				datagrid.datagrid('endEdit', editRow);
			}
			if (editRow == undefined) {
				var index = datagrid.datagrid('getRowIndex', rows[0]);
				datagrid.datagrid('beginEdit', index);
				editRow = index;
				datagrid.datagrid('selectRow', editRow);
			}
		}
	}
	function save() {
		endEdit();
		var changeRows = datagrid.datagrid('getChanges');
		for (var i = 0; i < changeRows.length; i++)
			if (isEmptyObject(changeRows[i])) {
				
				$.messager.alert('警告', '必填信息不能为空！');
				return;
			}
		if (changeRows.length) {
			var inserted = datagrid.datagrid('getChanges', 'inserted');
			// var deleted = datagrid.datagrid('getChanges', "deleted");
			var updated = datagrid.datagrid('getChanges', 'updated');
			var effectRow = new Object();
			if (inserted.length) {
				effectRow['inserted'] = JSON.stringify(inserted);
			}
			/*
			 * if (deleted.length) { effectRow["deleted"] =
			 * JSON.stringify(deleted); }
			 */

			if (updated.length) {
				effectRow['updated'] = JSON.stringify(updated);
			}
			$.post('/fleet-admin/contact/save.do', effectRow, function(data) {
				if (data == 'success') {
					// datagrid.datagrid('load');
					$.messager.show({
						title : '提示',
						msg : '保存成功'
					});
				}
				else{
					$.messager.show({
						title : '提示',
						msg : '客户名称，手机号或邮箱已存在！'
					});
				}
				
				datagrid.datagrid('load');
			}, 'JSON').error(function() {
				$.messager.show({
					title : '提示',
					msg : '保存失败'
				});
			});
			
		}
	}
	
});
function searchClient() {
	$('#datagrid').datagrid('load', serializeObject($('#clientSearchForm')));
	// console.info( serializeObject($('#employeeSearchForm')) );
}
function clearclient() {
	$('#clientSearchForm').form('clear');
	datagrid.datagrid('load', {});
}

function importExcel() {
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
				datagrid.datagrid('load');
				$('#uploadFile').window('close');
			}
		});
	});
}
function rejectChooseExcel() {
	$("#uploadFile").window('close');
}