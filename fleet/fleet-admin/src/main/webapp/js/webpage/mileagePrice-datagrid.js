    var mileagePrice_dg;
    var editRow = undefined;
    var mileageId = sy.getUrlParam("mileageId");
    $(function() {	
    mileagePrice_dg = $('#mileagePrice_dg').datagrid({
			url : "/fleet-admin/mileagePrice/list.do",
			queryParams:{
            	  mileageId:mileageId
            },
			method:"get",
			pagination : true,
			pageSize : 30,//每页显示10条
			pageList : [ 30, 40, 50, 100, 200, 400, 1000 ],//选择每页显示条数
			fit : true,
			fitColumns : true,
			nowarp : false,
			border : false,
			idField : 'id',
			sortName : 'id',
			sortOrder : 'desc',
			remoteSort: false,//不从服务器端排序
			frozenColumns:[[{title :'编号',field :'id',width : 100,sortable:true,checkbox:true,	
			},
			{title :'里程id',field :'mileageId',width : 100,sortable:true,hidden:true,	
			}]],
			columns : [ [          
            {title :'起始时间',field :'startTime',width : 100,editor:{
            	type:'datebox',
            }
            } , 
            {title :'截止时间',field :'endTime',width : 100,editor:{
            	type:'datebox',
            }
            } ,
            {title :'单价',field :'price',width : 60,editor:{
            	type:'validatebox',
            	options:{
            		validType : [ 'number' ],
					required : true,
					invalidMessage : "请输入数字！"
            	}
            }
            } ,
			{title :'里程',field :'miles',width : 100,editor:{
            	type:'validatebox',
            	options:{
            		required : false,
            	}
            }
            },
            {title : '价格类型',field : 'priceType',width : 50,sortable : true,rowspan:2,editor:{
                type:'combobox',
                options:{
                valueField:'text',
                textField:'text',
                data:[{
                	text:'驾驶员'
                },{
                	text:'中烟'
                },{
                	text:'外部结算'
                }],
                editable:false}
                }
			},
			] ],
			toolbar : [ {
				id : 'RESOURCE_30165360',
				text : '增加',
				iconCls : 'icon-add',
				handler : function() {
					mileagePrice_add();
				}

			}, '-', {
				id : 'RESOURCE_30165390',
				text : '删除',
				iconCls : 'icon-remove',
				handler : function() {
					mileagePrice_remove();
				}
			}, '-', {
				id : 'RESOURCE_30165420',
				text : '修改',
				iconCls : 'icon-edit',
				handler : function() {
					mileagePrice_edit();
				}
			}, '-', {
				id : 'RESOURCE_30165450',
				text : '保存',
				iconCls : 'icon-save',
				handler : function() {
					mileagePrice_save();
				}
			},'-', {
				id : 'RESOURCE_30165480',
				text : '取消',
				iconCls : 'icon-redo',
				handler : function() {
					mileagePrice_reject();
				}
			},],
			
		  onDblClickRow : function(rowIndex, rowData) {//双击打开编辑
			$(this).datagrid('beginEdit', rowIndex);
			editRow = rowIndex;
			$(this).datagrid('selectRow',editRow);//选中编辑行
		  },
		});
	});	
	
    function mileagePrice_add(){
    	mileagePrice_dg.datagrid('insertRow', {//首行增加
			index : 0,
			row : {
				//这里可以填写默认项
				mileageId:mileageId,
				startTime:'9999',
			}
		});
    	mileagePrice_dg.datagrid('beginEdit', 0);
		editRow = 0;
		mileagePrice_dg.datagrid('selectRow', editRow);
    }
	function mileagePrice_edit() {
		var rows = mileagePrice_dg.datagrid('getSelections');
		/*if (rows.length == 1) {
			if (editRow != undefined) {
				mileagePrice_dg.datagrid('endEdit', editRow);
			}
			if (editRow == undefined) {    
				var index = mileagePrice_dg.datagrid('getRowIndex', rows[0]);
				mileagePrice_dg.datagrid('beginEdit', index);
				editRow = index;
			}
		}else{
			$.messager.show({
				title:'提示',
				msg : '每次只能修改一项！'
			});
		}*/
		for(var i = 0;i<rows.length;i++){
			var index = mileagePrice_dg.datagrid('getRowIndex', rows[i]);
			mileagePrice_dg.datagrid('beginEdit', index);
		}
	}
	function mileagePrice_save(){		
		var rows = mileagePrice_dg.datagrid('getRows');
		for ( var i = 0; i < rows.length; i++) {
			mileagePrice_dg.datagrid('endEdit', i);
		}
		var changeRows = mileagePrice_dg.datagrid('getChanges');
		console.info(changeRows);
		for (var i = 0; i < changeRows.length; i++){
			if (isEmptyObject(changeRows[i].price)) {
				$.messager.show({
					title : '警告',
					msg : '存在不合法输入'
				});
				return;
			}
		}
			
		if (changeRows.length) {
			var inserted = mileagePrice_dg.datagrid('getChanges', "inserted");
			var updated = mileagePrice_dg.datagrid('getChanges', "updated");
			var effectRow = new Object();
			if (inserted.length) {
				effectRow["inserted"] = JSON.stringify(inserted);
			}
			if (updated.length) {
				effectRow["updated"] = JSON.stringify(updated);
			}
			$.post("/fleet-admin/mileagePrice/save.do", effectRow,
					function(data) {
						if (data == 'success') {
							$.messager.show({
								title : '提示',
								msg : '保存成功'
							});
							  mileagePrice_dg.datagrid('reload');
						}
					}, "JSON").error(function() {
				$.messager.show({
					title : '提示',
					msg : '保存失败'
				});
			});
		}
	}
	function mileagePrice_remove() {
		var ids = [];
		var rows = mileagePrice_dg.datagrid('getSelections');
		if (rows.length > 0) {
			$.messager.confirm('请确认', '您确定要删除当前选择的所有项吗？', function(r) {
				if (r) {
					for ( var i = 0; i < rows.length; i++) {
						ids.push(rows[i].id);
					}
					$.ajax({
						url : '/fleet-admin/mileagePrice/delete.do',
						data : {
							ids : ids.join(',')
						},
						cache : false,
						dataType : "json",
						success : function(response) {
							mileagePrice_dg.datagrid('unselectAll');
							mileagePrice_dg.datagrid('reload');
							$.messager.show({
								title : '提示',
								msg : '删除成功！'
							});
						},error:function(){
							$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
						}
					});
				}
			});
		} else {
			$.messager.alert('提示', '请选择要删除的记录！', 'error');
		}
	}
	function mileagePrice_reject(){
		mileagePrice_dg.datagrid('rejectChanges');
		mileagePrice_dg.datagrid('unselectAll');
		mileagePrice_dg.datagrid('reload');
		editRow = undefined;
	}