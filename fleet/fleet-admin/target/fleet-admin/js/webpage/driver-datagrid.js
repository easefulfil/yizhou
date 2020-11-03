	var driver_dg;
	var editRow = undefined;//行编辑标志
	$(function() {
		driver_dg = $('#driver_dg').datagrid({
			url : '/fleet-admin/contact/list.do?tag=司机管理',
			title : '司机信息',
			iconCls : 'icon-save',
			pagination : true,//进度条
			pageSize : 30,//每页显示10条
			pageList : [ 30, 40, 50, 100, 200, 400, 1000 ],//选择每页显示条数
			fit : true,
			fitColumns : false,//设置false页面变窄时显示横向滚动条
			striped:true,
			nowrap : false,//表格内容自动折行
			border : false,
			idField : 'id',//翻页选择标记（便于多页删除）
			sortName : 'id',
			sortOrder : 'desc',//按递减排序
			remoteSort: false,
			frozenColumns:[[{
                title : '主键id',
                field : 'id',
                width : 100,
                sortable:true,
                checkbox:true,
			//}, {
			//	title : '代码',
			//	field : 'code',
			//	width : 65,
			//	sortable : true,
			//	editor : {
			//		type : 'validatebox',
			//		options : {
			//		    missingMessage:'请输入员工英文姓名',
			//		    validType:['english','length[1,10]'],
			//		}
			//	}
			//}, {
			//	title : '英文名',
			//	field : 'ename',
			//	width : 65,
			//	sortable : true,
			//	editor : {
			//		type : 'validatebox',
			//		options : {
			//		    missingMessage:'请输入员工英文姓名',
			//		    validType:['english','length[1,10]'],
			//		}
			//	}
			},    ]],
			columns : [ [  
			               {
				title : '中文姓名',
				field : 'cname',
				width : 60,
				sortable : true,
				editor : {
					type : 'validatebox',
					options : {
					    missingMessage:'请输入员工中文姓名',
					    validType:['chinese','length[2,5]'],
						required : true
					}
				}
			},  {
				title : '公司',
				field : 'remark',
				width : 60,
				editor : {
					type : 'text',
					options : {
					}
				}
			},{
				title : '身份证号',
				field : 'idcard',
				width : 180,
				editor : {
					type : 'validatebox',
					options : {
					    missingMessage:'请输入合法的身份证号',
					    validType:['idCard'],
						required : false
					}
				}
			}, {
				title : '手机',
				field : 'tel',
				width : 100,
				editor : {
					type : 'validatebox',
					options : {
					    missingMessage:'请输入手机号',
					    validType:['mobile'],
						required : false
					}
				}
			}, {
				title : '备用手机1',
				field : 'tel1',
				width : 100,
				editor : {
					type : 'validatebox',
					options : {
					    missingMessage:'请输入手机号',
					    validType:['mobile'],
						required : false
					}
				}
			}, {
				title : '联系地址',
				field : 'addr',
				width : 100,
				sortable : true,
				editor : {
					type : 'validatebox',
				}
			},  {
				title : '邮箱',
				field : 'email',
				width : 120,
				editor : {
					type : 'validatebox',
					options : {
					    validType:['email','length[0,100]'],
					}
				}
			},  {
				title : '入职时间',
				field : 'joinDate',
				width : 80,
				editor : {
					type : 'datebox',
					options : {
					    missingMessage:'请选择入职时间',
					}
				}
			},  {
				title : '离职时间',
				field : 'dimissionDate',
				width : 80,
				editor : {
					type : 'datebox',
					options : {
					    missingMessage:'请选择离职时间',
					}
				}
			},  {
				title : '在职状态',
				field : 'onJob',
				width : 80,
				formatter: function(row){
					var rowData = {
							'0':'离职',
							'1':'在职'
					};
					return rowData[row];
				},
				editor : {
					type : 'combobox',
					options : {
						valueField: 'id',
						textField: 'value',
						data: [{
							id: 1,
							value: '在职'
						},{
							id: 0,
							value: '离职'
						}],
					}
				}
			},  {
				title : '档案号',
				field : 'licenseNo',
				width : 150,
				editor : {
					type : 'text',
					options : {
						required : true
					}
				}
			},{
				title : '驾驶证类型',
				field : 'licenseType',
				width : 80,
				formatter : function(value, rowData, rowIndex) {
					return rowData.licenseType;
				},
						editor:{
							type:'combobox',
							options:{
								valueField:'text',
								textField:'text',
								url:'/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=117',
								editable:false
							}
						}
			},{
				title : '驾驶证领取时间',
				field : 'licenseDate',
				width : 100,
				editor : {
					type : 'datebox',
				}
			},{
				title : '司机驾照年检时间',
				field : 'licenseExaminationDate',
				width : 110,
				editor : {
					type : 'datebox',
				}
			},{
				title : '从业资格证年检时间',
				field : 'qualificationExaminationDate',
				width : 120,
				editor : {
					type : 'datebox',
				}
			},{
				title : '所属地区',
				field : 'areaName',
				width : 50,
				formatter : function(value, rowData, rowIndex) {
					return rowData.areaName;
				},
				editor:{
					type:'combobox',
					options:{
						valueField:'text',
						textField:'text',
						url:'/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=107',
						editable:false
					}
				}
			},   {
				title : '担保人',
				field : 'ename',
				width : 60,
				sortable : true,
				editor : {
					type : 'text'
				}
			},{
		        title: '类型',
		        field: 'type',
		        width: 100,
		        //hidden:true
		        } 
			] ],
			toolbar : [ {
				id : 'RESOURCE_1001760',
				text : '增加',
				iconCls : 'icon-add',
				handler : function() {
					add();
				}

			}, '-', {
				id : 'RESOURCE_1001880',
		          text: '导入',
		          iconCls: 'icon-standard-page-excel',
		          handler: function () {
		            importExcel();
		          }
		        }, '-',{
		        id : 'RESOURCE_1001790',
				text : '删除',
				iconCls : 'icon-remove',
				handler : function() {
					remove();
				}
			}, '-', {
				id : 'RESOURCE_1001820',
				text : '修改',
				iconCls : 'icon-edit',
				handler : function() {
					edit();
				}
			}, '-', {
				id : 'RESOURCE_1001850',
				text : '保存',
				iconCls : 'icon-save',
				handler : function() {
					endEdit();
					save();

				}
			}, '-', {
				text : '取消',
				iconCls : 'icon-redo',
				handler : function() {
					editRow = undefined;
					driver_dg.datagrid('rejectChanges');
					driver_dg.datagrid('reload',{});
					driver_dg.datagrid('unselectAll');
				}
			}, '-' ,{ 
				id : 'RESOURCE_1001910',
			    text : '导出Excel',
                iconCls : 'icon-tableexport',
                handler : function() {
					var rows = driver_dg.datagrid('getSelections');
					var Ids=[];
					for(var i=0;i<rows.length;i++){
						Ids.push(rows[i].id);
					}
					var url = "/fleet-admin/employee/estaticExcle.do?type=driverInfo&Id=" +Ids.join(',');
					window.location.href = url;
                }
            },'-', {
            	id : 'RESOURCE_1001940',
				text : '司机驾照年检提醒',
				iconCls : 'icon-hamburg-full-time',
				handler : function() {
					licenseExam();					
				}
			},'-', {
				id : 'RESOURCE_1001970',
				text : '从业资格证年检提醒',
				iconCls : 'icon-hamburg-full-time',
				handler : function() {
					qualificationExam();					
				}
			},'-', {
				id : 'RESOURCE_1002000',
				text : '信息发送',
				iconCls : 'icon-weixin',
				handler : function() {
					sendMsg();					
				}
			},],
			onLoadSuccess : function(row, data) {
				doCellTips(true);//截断内容自动显示tips
			},
			onAfterEdit : function() {
				    save();
					driver_dg.datagrid("acceptChanges");
					driver_dg.datagrid("unselectRow", editRow);
					editRow = undefined;
			},
			onDblClickRow : function(rowIndex, rowData) {//双击编辑行
				if (editRow != undefined) {
				    if($('.validatebox-invalid').length>0)//判断双击行切换编辑的时候是否有必填项为空
							{
							$.messager.show({title:'警告',msg:'必填信息不能为空！'});
							return;
							}
					driver_dg.datagrid('endEdit', editRow);
				}
				if (editRow == undefined) {
                        editRow = rowIndex;
						driver_dg.datagrid('unselectAll');
						driver_dg.datagrid('selectRow',editRow);	
						driver_dg.datagrid('beginEdit', rowIndex);
				}
			}
		});
		function endEdit() {
			var rows = driver_dg.datagrid('getRows');
			for ( var i = 0; i < rows.length; i++) {
				driver_dg.datagrid('endEdit', i);
			}
		}
		function add() {
		if (editRow != undefined) {
			driver_dg.datagrid('endEdit', editRow);
		}
		if (editRow == undefined) {
		driver_dg.datagrid('insertRow', {//首行增加
			index : 0,
			row : {
				onJob:1
			}
		});
		driver_dg.datagrid('beginEdit', 0);
		editRow = 0;
		driver_dg.datagrid('selectRow', editRow);
		}
	    }
	    function remove() {
	        if($('.datagrid-row-editing').length>0){
                    $.messager.show({title:'提示',msg:'存在未保存数据，不能执行删除操作，取消编辑请点击“取消”！'});
                    return;
                    }
		    var rows = driver_dg.datagrid('getSelections');//获得选中项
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
							$('#driver_dg').datagrid('load');
							$('#driver_dg').datagrid('unselectAll');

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
		var rows = driver_dg.datagrid('getSelections');
		if (rows.length > 1){
		    $.messager.show({title:'提示',msg:'一次只能修改一条数据！'});
		    return;
		}
		if (rows.length == 1) {
			if (editRow != undefined) {
			driver_dg.datagrid('endEdit', editRow);
		    }
		    if (editRow == undefined) {
			var index = driver_dg.datagrid('getRowIndex', rows[0]);
			driver_dg.datagrid('beginEdit', index);
			editRow = index;
			driver_dg.datagrid('selectRow',editRow);
		    }
		  }
	    }
	    function save() {
		var changeRows = driver_dg.datagrid('getChanges');
		for (var i = 0; i < changeRows.length; i++)
			if (isEmptyObject(changeRows[i])) {
				$.messager.show({
					title : '警告',
					msg : '存在不合法输入'
				});
				return;
			}
		if (changeRows.length) {
			var inserted = driver_dg.datagrid('getChanges', "inserted");
			var updated = driver_dg.datagrid('getChanges', "updated");
            for (var eachObj in inserted) {
                inserted[eachObj].type = '司机';
            }
			var effectRow = {};
			if (inserted.length) {
				effectRow["inserted"] = JSON.stringify(inserted);
			}
			if (updated.length) {
				effectRow["updated"] = JSON.stringify(updated);
			}
			$.post("/fleet-admin/contact/save.do", effectRow, function(data) {
				if (data == 'success') {
					driver_dg.datagrid('reload');
					$.messager.show({
						title : '提示',
						msg : '保存成功'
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
	function licenseExam(){
		$('#remindWindow').empty();
		$('#remindWindow').window({ 
		modal:true,
		collapsible:false,
		width:700, 
		height:450,
		href:'licenseExam.html',
		title:'司机驾照年检计划提醒', 
		iconCls:'icon-tip',
		}); 
	  }
	function qualificationExam(){
		$('#remindWindow').empty();
		$('#remindWindow').window({ 
		modal:true,
		collapsible:false,
		width:700, 
		height:450,
		href:'qualificationExam.html',
		title:'从业资格证年检计划提醒', 
		iconCls:'icon-tip',
		}); 
	  }
	function searchEmp() {
		$('#driver_dg').datagrid('load',
				serializeObject($('#driverSearchForm')));
	}
	function clearEmp() {
		$('#driverSearchForm').form('clear');
		driver_dg.datagrid('load', {});
	}
	function importExcel() {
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
	            	driver_dg.datagrid('load');
	                $('#uploadFile').window('close');  
	            }  
	        });  
	    });
	}
	function rejectChooseExcel(){
		$("#uploadFile").window('close');
	}
	
	//显示单元格截断Tips，使用方式为onclick="doCellTips(true)"只显示截断内容的单元格Tips
	//onclick="doCellTips(false)"显示所有单元格的Tips
		function doCellTips(onlyShowInterrupt){
			$('#driver_dg').datagrid('doCellTip',   
			{   
				onlyShowInterrupt:onlyShowInterrupt,   
				position:'bottom',
                specialShowFields:[{field:'status',showField:'statusDesc'}],
				tipStyler:{'backgroundColor':'#fff', width:'100px',borderColor:'#ff0000', boxShadow:'1px 1px 3px #292929'}
			}); 
		}