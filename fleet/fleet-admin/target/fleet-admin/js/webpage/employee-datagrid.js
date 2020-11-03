var datagrid;
var editRow = undefined;// 行编辑标志
$(function() {
	datagrid = $('#datagrid')
			.datagrid(
					{
						// url :
						// '${pageContext.request.contextPath}/employee/list.do',
						url : '/fleet-admin/employee/list.do',
						title : '员工信息',
						iconCls : 'icon-save',
						pagination : true,// 进度条
						pageSize : 30,// 每页显示10条
						pageList : [ 30, 40, 50, 100, 200, 400, 1000 ],// 选择每页显示条数
						fit : true,
						fitColumns : true,// 设置false页面变窄时显示横向滚动条
						striped : true,
						nowrap : false,// 表格内容自动折行
						border : false,
						idField : 'eId',// 翻页选择标记（便于多页删除）
						sortName : 'eId',
						sortOrder : 'desc',// 按递减排序
						remoteSort : false,
						frozenColumns : [ [
								{
									title : '主键id',
									field : 'eId',
									width : 100,
									sortable : true,
									checkbox : true,

								},/*
									 * { title : '员工代码', field : 'eCode', width :
									 * 80, sortable : true, editor : { type :
									 * 'validatebox', options : {
									 * missingMessage:'请输入不超过6位的英文代码',
									 * validType:['english','length[1,6]'],
									 * required : true } } }, { title : '英文姓名',
									 * field : 'eEname', width : 80, sortable :
									 * true, editor : { type : 'validatebox',
									 * options : { missingMessage:'请输入员工英文姓名',
									 * validType:['english','length[1,10]'],
									 * //required : true } } },
									 */
								{
									title : '中文姓名',
									field : 'eCname',
									width : 80,
									sortable : true,
									editor : {
										type : 'validatebox',
										options : {
											missingMessage : '请输入员工中文姓名',
											validType : [ 'chinese',
													'length[2,5]' ],
											required : true
										}
									}

								},

								// title : '登录账号',
								// field : 'userName',
								// width : 100,
								// editor : {
								// type : 'validatebox',
								// options : {
								// missingMessage:'请输入登录账号',
								// validType:['engNum'],
								// //required : true
								// }
								// }
								// },{
								// title : '密码',
								// field : 'password',
								// width : 100,
								// formatter:function(value,rowData,rowIndex){
								// if (value!=null){
								// return '******';}
								// },
								// editor : {
								// type : 'validatebox',
								// options : {
								// //validType:['password'],
								// missingMessage:'请输入密码',
								// //required : true
								// }
								// }
								{
									title : '部门',
									field : 'dptCode',
									width : 80,
									formatter : function(value, rowData,
											rowIndex) {
										return rowData.dptName;
									},
									
									editor : {
										type : 'combobox',
										options : {
											onSelect:function(record){
												var tempIndex = $(this).closest('.datagrid-row').attr('datagrid-row-index'); 
			                                	var temp = datagrid.datagrid('getEditor', {
			                                        'index': tempIndex,
			                                        'field': 'dptName'
			                                    }).target;
			                                	temp.val(record.dptName);
											},
											valueField : 'dptCode',
											textField : 'dptName',
											url : '/fleet-admin/department/getDeptCombox.do',
											editable : false
										// required:true
										}
									}
								},
								{
									title : '部门',
									field : 'dptName',
									width : 80,
									hidden:true,
									editor : {
										type : 'validatebox',
										options : {
										}
									}
								},
								{
									title : '员工职务',
									field : 'employeeType',
									width : 100,
									formatter : function(value, rowData,
											rowIndex) {
										return rowData.employeeType;
									},
									editor : {
										type : 'combobox',
										options : {
											valueField : 'text',
											textField : 'text',
											// url:'/fleet-admin/employee/getemployeeType.do',
											url : '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=252',
											editable : false
										// required:true
										}
									}
								}, ] ],
						columns : [ [ {
							title : '身份证号',
							field : 'idcard',
							width : 140,
							editor : {
								type : 'validatebox',
								options : {
									missingMessage : '请输入合法的身份证号',
									validType : [ 'idCard' ],
								// required : true
								}
							}
						}, {
							title : '手机',
							field : 'tel',
							width : 100,
							editor : {
								type : 'validatebox',
								options : {
									missingMessage : '请输入手机号',
									validType : [ 'mobile' ],
								// required : true
								}
							}
						}, {
							title : '邮箱',
							field : 'email',
							width : 120,
							editor : {
								type : 'validatebox',
								options : {
									validType : [ 'email', 'length[0,20]' ],
								// required : true
								}
							}
						}, {
							title : '入职时间',
							field : 'joinDate',
							width : 80,
							editor : {
								type : 'datebox',
								options : {
									missingMessage : '请选择入职时间',
								// required : true
								}
							}
						}, /*
							 * { title : '驾驶证号', field : 'licenseNo', width :
							 * 80, editor : { type : 'text', options : {
							 * required : true } } },{ title : '驾驶证类型', field :
							 * 'licenseType', width : 80,
							 * formatter:function(value){ for(var i=0; i<license.length;
							 * i++){ if (license[i].licenseType == value) return
							 * license[i].name; } return value; }, editor:{
							 * type:'combobox', options:{
							 * valueField:'licenseType', textField:'name',
							 * data:license, editable:false //required:true } }
							 * },{ title : '驾驶证领取时间', field : 'licenseDate',
							 * width : 100, editor : { type : 'datebox', options : {
							 * //required : true } } },{ title : '所属地区', field :
							 * 'areaName', width : 100,
							 * formatter:function(value){ for(var i=0; i<areas.length;
							 * i++){ if (areas[i].areaName == value) return
							 * areas[i].name; } return value; }, editor:{
							 * type:'combobox', options:{ valueField:'areaName',
							 * textField:'name', data:areas, } } }
							 */] ],// 合并单元格
						toolbar : [
								{
									id : 'RESOURCE_1000860',
									text : '增加',
									iconCls : 'icon-add',
									handler : function() {
										add();
									}

								},
								'-',
								{
									id : 'RESOURCE_1000980',
									text : '导入',
									iconCls : 'icon-standard-page-excel',
									handler : function() {
										importExcel();
									}
								},
								'-',
								{
									id : 'RESOURCE_1000890',
									text : '删除',
									iconCls : 'icon-remove',
									handler : function() {
										remove();
									}
								},
								'-',
								{
									id : 'RESOURCE_1000920',
									text : '修改',
									iconCls : 'icon-edit',
									handler : function() {
										edit();
									}
								},
								'-',
								{
									id : 'RESOURCE_1000950',
									text : '保存',
									iconCls : 'icon-save',
									handler : function() {
										endEdit();
										save();

									}
								},
								'-',
								{
									text : '取消',
									iconCls : 'icon-redo',
									handler : function() {
										editRow = undefined;
										datagrid.datagrid('rejectChanges');
										datagrid.datagrid('reload', {});
										datagrid.datagrid('unselectAll');
									}
								},
								'-',
								{
									id : 'RESOURCE_1001010',
									text : '导出Excel',
									iconCls : 'icon-tableexport',
									handler : function() {
										var rows = datagrid
												.datagrid('getSelections');
										var Ids = [];
										for (var i = 0; i < rows.length; i++) {
											Ids.push(rows[i].eId);
										}
										var url = "/fleet-admin/employee/estaticExcle.do?type=employeeInfo&Id="
												+ Ids.join(',');
										window.location.href = url;
									}
								}, '-' ],
						onLoadSuccess : function(row, data) {
							doCellTips(true);// 截断内容自动显示tips
						},
						onAfterEdit : function(rowIndex, rowData, changes) {
							console.log(changes)
							save();
							datagrid.datagrid("acceptChanges");
							datagrid.datagrid("unselectRow", editRow);
							editRow = undefined;
						},
						onDblClickRow : function(rowIndex, rowData) {// 双击编辑行
							if (editRow != undefined) {
								if ($('.validatebox-invalid').length > 0)// 判断双击行切换编辑的时候是否有必填项为空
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
			$.messager.show({
				title : '提示',
				msg : '必填信息不能为空'
			});
		}
		if (editRow == undefined) {
			datagrid.datagrid('insertRow', {// 首行增加
				index : 0,
				row : {

				}
			});
			datagrid.datagrid('beginEdit', 0);
			editRow = 0;
			datagrid.datagrid('selectRow', editRow);
		}
	}
	function remove() {
		if ($('.datagrid-row-editing').length > 0) {
			$.messager.show({title:'提示', msg:'存在未保存数据，不能执行删除操作，取消编辑请点击“取消”！'});
			return;
		}
		var rows = datagrid.datagrid('getSelections');// 获得选中项
		if (rows.length > 0) {
			$.messager.confirm('请确认', '您确定要删除当前选择的所有项吗？', function(b) {
				if (b) {
					var ids = [];
					for (var i = 0; i < rows.length; i++) {
						ids.push(rows[i].eId);
					}

					$.ajax({
						url : '/fleet-admin/employee/delete.do',
						data : {
							ids : ids.join(',')
						},
						dataType : 'json',
						success : function(r) {
							$('#datagrid').datagrid('load');
							$('#datagrid').datagrid('unselectAll');

							if (r == 'success') {
								$.messager.show({
									title : '提示',
									msg : '删除成功'
								});
							} else
								$.messager.show({
									title : '提示',
									msg : '请选择'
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
		var changeRows = datagrid.datagrid('getChanges');
		for (var i = 0; i < changeRows.length; i++)
			if (isEmptyObject(changeRows[i])) {
				$.messager.show({
					title : '警告',
					msg : '存在不合法输入'
				});
				return;
			}
		if (changeRows.length) {
			var inserted = datagrid.datagrid('getChanges', "inserted");
			// var deleted = datagrid.datagrid('getChanges', "deleted");
			var updated = datagrid.datagrid('getChanges', "updated");
			var effectRow = {};
			if (inserted.length) {
				effectRow["inserted"] = JSON.stringify(inserted);
			}
			/*
			 * if (deleted.length) { effectRow["deleted"] =
			 * JSON.stringify(deleted); }
			 */
			if (updated.length) {
				effectRow["updated"] = JSON.stringify(updated);
			}
			$.post("/fleet-admin/employee/save.do", effectRow, function(data) {
				if (data == 'success') {
					// datagrid.datagrid('load');
					$.messager.show({
						title : '提示',
						msg : '保存成功'
					});
					
				}
				if (data == 'error') {
					 datagrid.datagrid('load');
					$.messager.show({
						title : '提示',
						msg : '已存在此姓名'
					});
				}
			}, "JSON").error(function() {
				$.messager.show({
					title : '提示',
					msg : '保存失败'
				});
			});
		}
	}
});
function searchEmp() {
	$('#datagrid').datagrid('load', serializeObject($('#employeeSearchForm')));
	// console.info( serializeObject($('#employeeSearchForm')) );
}

function clearEmp() {
	$('#employeeSearchForm').form('clear');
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

// 显示单元格截断Tips，使用方式为onclick="doCellTips(true)"只显示截断内容的单元格Tips
// onclick="doCellTips(false)"显示所有单元格的Tips
function doCellTips(onlyShowInterrupt) {
	$('#datagrid').datagrid('doCellTip', {
		onlyShowInterrupt : onlyShowInterrupt,
		position : 'bottom',
		specialShowFields : [ {
			field : 'status',
			showField : 'statusDesc'
		} ],
		tipStyler : {
			'backgroundColor' : '#fff',
			width : '100px',
			borderColor : '#ff0000',
			boxShadow : '1px 1px 3px #292929'
		}
	});
}