var factory_dg;
	var editRow = undefined;
	$(function() {
		factory_dg = $('#factory_dg').datagrid({
			title:'维修厂/供应商信息',
			url : '/fleet-admin/vendorRepfactory/list.do',
			pagination : true,
			pageSize : 30,//每页显示10条
			pageList : [ 30, 40, 50, 100, 200, 400, 1000 ],//选择每页显示条数
			fit : true,
			fitColumns : true,
			nowrap : false,
			border : false,
			idField : 'id',
			sortName : 'id',
			sortOrder : 'desc',
			remoteSort: false,
			columns : [ [ {
				title : '供应商/维修厂id',
				field : 'id',
				width : 100,
				checkbox:true,		
			},{
				title : '名称',
				field : 'name',
				width : 100,
				editor : {
					type : 'validatebox',
					options : {
						required : true
					}
				}
			}, {
				title : '联系人',
				field : 'contact',
				width : 100,
				editor : {
					type : 'validatebox',
				}
			}, {
				title : '联系电话',
				field : 'tel',
				width : 100,
				editor : {
					type : 'validatebox',
				}
			}, {
				title : '邮箱',
				field : 'email',
				width : 100,
				editor : {
					type : 'text',
					options : {
						required : true
					}
				}
			}, {
				title : '地址',
				field : 'addr',
				width : 100,
				editor : {
					type : 'validatebox',
					options : {
						required : false
					}
				}
			},{
				title : '类型(供应商/维修厂)',
				field : 'type',
				width : 100,
				formatter : function(value, rowData, rowIndex) {
					                return rowData.type;
					            },
				                editor:{
							        type:'combobox',
							        options:{
							        	   panelHeight:"auto",
								           valueField:'text',
								           textField:'text',
								           url:'/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=452',
								           editable:false,
								           required : false
							          }        
			    }
			    }, {
				title : '备注',
				field : 'remark',
				width : 100,
				editor : {
					type : 'text',
					options : {
						required : true
					}
				}
			}] ],
			toolbar : [ {
				id : 'RESOURCE_1003560',
				text : '增加',
				iconCls : 'icon-add',
				handler : function() {
				    add();
				}

			}, '-', {
				id : 'RESOURCE_1003590',
				text : '删除',
				iconCls : 'icon-remove',
				handler : function() {
				    removes();
				}
			}, '-', {
				id : 'RESOURCE_1003620',
				text : '修改',
				iconCls : 'icon-edit',
				handler : function() {
					edit();
				}
			}, '-', {
				id : 'RESOURCE_1003650',
				text : '保存',
				iconCls : 'icon-save',
				handler : function() {
					save();
			    }
				}, '-', {
				id : 'RESOURCE_1003680',
				text : '取消',
				iconCls : 'icon-redo',
				handler : function() {
					editRow = undefined;
					factory_dg.datagrid('rejectChanges');
					factory_dg.datagrid('unselectAll');
				}
			}, '-' ],
			onAfterEdit : function(rowIndex, rowData, changes) {
				    save();
					factory_dg.datagrid("acceptChanges");
					factory_dg.datagrid("unselectRow", editRow);
					editRow = undefined;
			},
			onDblClickRow : function(rowIndex, rowData) {
				if (editRow != undefined) {
						if($('.validatebox-invalid').length>0)
							{
							$.messager.show({title:'警告',msg:'必填信息不能为空！'});
							return;
							}
					factory_dg.datagrid('endEdit', editRow);
				}
				if (editRow == undefined) {
					factory_dg.datagrid('beginEdit', rowIndex);
					editRow = rowIndex;
					factory_dg.datagrid('unselectAll');
					factory_dg.datagrid('selectRow',editRow);	
				}
			}
		});
		      function endEdit(){
                var rows = factory_dg.datagrid('getRows');
                for ( var i = 0; i < rows.length; i++) {
                 factory_dg.datagrid('endEdit', i);
                }
               }
              function add(){
					if (editRow != undefined) {
						factory_dg.datagrid('endEdit', editRow);
					}
					factory_dg.datagrid('insertRow', {
						index : 0,
						row : {}
					});
					factory_dg.datagrid('beginEdit', 0);
					editRow = 0;
					factory_dg.datagrid('selectRow',editRow);
              }
              function removes(){
                if($('.datagrid-row-editing').length>0){
                    $.messager.show({title:'提示',msg:'存在未保存数据，不能执行删除操作，取消编辑请点击“取消”！'});
                    return;
                    }
                var rows = factory_dg.datagrid('getSelections');//获得选中项
				if(rows.length>0){
				$.messager.confirm('请确认','您确定要删除当前选择的所有项吗？',function(b){
				if(b){
				var ids=[];
				for(var i=0;i<rows.length;i++){
				ids.push(rows[i].id);
				}
				$.ajax({
                url : '/fleet-admin/vendorRepfactory/delete.do',
                data : {ids : ids.join(',')},
                dataType : 'json',
                success : function(r) {
                    $('#factory_dg').datagrid('load');
                    $('#factory_dg').datagrid('unselectAll');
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
				}else{
				$.messager.alert('提示','请选择要删除的记录','error');
				}
              }
              function edit(){
                  var rows = factory_dg.datagrid('getSelections');
					if (rows.length == 1) {
						if (editRow != undefined) {
							factory_dg.datagrid('endEdit', editRow);
						}
						if (editRow == undefined) {    
							var index =factory_dg.datagrid('getRowIndex', rows[0]);
							factory_dg.datagrid('beginEdit', index);
							editRow = index;
							factory_dg.datagrid('selectRow',editRow);
						}
					}
              }
              function save(){
				    endEdit();
				    var changeRows=factory_dg.datagrid('getChanges');
					for(var i=0;i<changeRows.length;i++)
						if(isEmptyObject(changeRows[i]))
							{
							$.messager.show({title:'警告',msg:'必填信息不能为空！'});
							return;
							}
							
					if (changeRows.length) {
                        var inserted = factory_dg.datagrid('getChanges', "inserted");
                        var updated = factory_dg.datagrid('getChanges', "updated");
                        var effectRow = new Object();
                            if (inserted.length) {                 
                            effectRow["inserted"] = JSON.stringify(inserted);
                            }
                            if (updated.length) {
                            	effectRow["updated"] = JSON.stringify(updated);
                            }
                         $.post("/fleet-admin/vendorRepfactory/save.do", effectRow, function(data) {
                            if(data=='success'){
                             //factory_dg.datagrid('load');
                             $.messager.show({
                               title : '提示',
                               msg : '保存成功！'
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