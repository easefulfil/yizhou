var editRow;
	var treegrid;
	
	$(function() {

		treegrid = $('#treegrid').treegrid({
			url : '/fleet-admin/codeLibrary/getTreegrid.do',
			toolbar : [ {
				text : '展开',
				iconCls : 'icon-redo',
				handler : function() {
					expand();
				}
			}, '-', {
				text : '折叠',
				iconCls : 'icon-undo',
				handler : function() {
					collapse();
				}
			}, '-', {
				text : '刷新',
				iconCls : 'icon-reload',
				handler : function() {
					editRow = undefined;
					treegrid.treegrid('reload');
				}
			}, '-', {
				id : 'RESOURCE_1004460',
				text : '增加',
				iconCls : 'icon-add',
				handler : function() {
					append();
				}
			}, '-', {
				id : 'RESOURCE_1004490',
				text : '删除',
				iconCls : 'icon-remove',
				handler : function() {
					removes();
				}
			}, '-', {
				id : 'RESOURCE_1004520',
				text : '编辑',
				iconCls : 'icon-edit',
				handler : function() {
					edit();
				}
			}, '-', {
				id : 'RESOURCE_1004550',
				text : '保存',
				iconCls : 'icon-save',
				handler : function() {
					if (editRow) {
						treegrid.treegrid('endEdit', editRow.codeId);
					}
				}
			}, '-', {
				id : 'RESOURCE_1004580',
				text : '取消',
				iconCls : 'icon-undo',
				handler : function() {
					treegrid.treegrid('unselectAll');
					if (editRow) {
						treegrid.treegrid('cancelEdit', editRow.codeId);
						editRow = undefined;
					}
				}
			}, '-' /* , {
				text : '显示截断',
				iconCls : 'icon-tip',
				handler : function() {
					doCellTips(true);
				}
			}, '-' */],
			title : '基础信息列表',
			iconCls : '',
			fit : true,
			fitColumns : true,
			nowrap : true,
			animate : true,
			border : false,
			idField : 'codeId',
			treeField : 'text',
			frozenColumns : [ [ {
				title : 'codeId',
				field : 'codeId',
				width : 50,
				//hidden : true
			}, {
				field : 'text',
				title : '名称',
				width : 200,
				editor : {
					type : 'validatebox',
					options : {
						required : true
					}
				},
				formatter : function(value) {
					 if (value) {
						return sy.fs('<span title="{0}">{1}</span>', value, value);
					} 
				}
			} ] ],
			columns : [ [ {
				field : 'code',
				title : '代码',
				width : 150,
				editor : {
					type : 'text'
				},
				formatter : function(value) {
					 if (value) {
						return sy.fs('<span title="{0}">{1}</span>', value, value);
					} 
				}
			}, {
				field : 'seq',
				title : '排序',
				width : 50,
				editor : {
					type : 'numberbox',
					options : {
						min : 0,
						max : 999,
						required : true
					}
				}
			}, {
				field : 'codePid',
				title : '类别',
				width : 150,
				formatter : function(value, rowData, rowIndex) {
					return rowData.pText;
				},
				editor : {
					type : 'combotree',
					options : {
						url : '/fleet-admin/codeLibrary/getTree.do',
						animate : false,
						//lines : !sy.isLessThanIe8(),
						onLoadSuccess : function(node, data) {
							var t = $(this);
							if (data) {
								$(data).each(function(index, d) {
									t.tree('collapseAll');
									/*if (this.state == 'closed') {
										t.tree('expandAll');
									}*/
								});
							}
						}
					}
				}
			}, /* {
				field : 'iconCls',
				title : '图标',
				width : 100,
				editor : {
					type : 'combobox',
					options : {
						valueField : 'iconcls',
						textField : 'text',
						panelHeight : '200',
						data : iconData,
						formatter : function(v) {
							return sy.fs('<span class="{0}" style="display:inline-block;vertical-align:middle;width:16px;height:16px;"></span>{1}', v.iconcls, v.text);
						}
					}
				}
			}, */  {
				field : 'descript',
				title : '备注',
				width : 150,
				editor : {
					type : 'text'
				}
			}] ],
			onDblClickRow : function(row) {
				if (editRow) {
					$.messager.show({
						msg : '您没有结束之前编辑的数据，请先保存或取消编辑！',
						title : '提示'
					});
				} else {
					treegrid.treegrid('beginEdit', row.codeId);
					editRow = row;
				}
			},
			onAfterEdit : function(row, changes) {
				if (row.codePid != row.codeId) {
					$.ajax({
						url : '/fleet-admin/codeLibrary/save.do',
						data : row,
						cache : false,
						dataType : "json",
						success : function(r) {
							if (r.success) {
								$.messager.show({
									msg : r.msg,
									title : '提示'
								});
								//treegrid.treegrid('reload');
								editRow = undefined;
							} else {
								$.messager.show({
									msg : '保存失败!',
									title : '提示'
								});
							}
						},error:function(){
							$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
						}
					});
					//新增节点重载节点数据
						if(row.codePid!=""){
							$(this).treegrid('remove',row.codeId);//表面删除，为了避免重载数据
							$(this).treegrid('append',{  
				                parent: row.codePid,  // 这里指定父级标识就可以了  
				                data: [row]  
				            }); 
							$(this).treegrid('reload',row.codePid);
						}
						$(this).treegrid('expand',row.codePid);					
				} else {
					$.messager.show({
						msg : '保存失败，信息类别不可以是自己!',
						title : '提示'
					});
				}
			},
			onContextMenu : function(e, row) {
				e.preventDefault();
				$(this).treegrid('unselectAll');
				$(this).treegrid('select', row.codeId);
				$('#menu').menu('show', {
					left : e.pageX,
					top : e.pageY
				});
			},
			onLoadSuccess : function(row, data) {
			doCellTips(true);//截断内容自动显示tips
			    //默认初始化时展开
				/* var t = $(this);
				if (data) {
					$(data).each(function(index, d) {
						if (this.state == 'closed') {
							t.treegrid('expandAll');
						}
					});
				} */
			},
			onExpand : function(row) {
				treegrid.treegrid('unselectAll');
			},
			onCollapse : function(row) {
				treegrid.treegrid('unselectAll');
			}
		});
	});
	function expand() {
					var node = treegrid.treegrid('getSelected');
					if (node) {
						treegrid.treegrid('expandAll', node.codeId);
					} else {
						treegrid.treegrid('expandAll');
					}
				}
	function collapse(){
					var node = treegrid.treegrid('getSelected');
					if (node) {
						treegrid.treegrid('collapseAll', node.codeId);
					} else {
						treegrid.treegrid('collapseAll');
					}
				}

	function edit() {
		if (editRow) {
			$.messager.show({
				msg : '您没有结束之前编辑的数据，请先保存或取消编辑！',
				title : '提示'
			});
		} else {
			var node = treegrid.treegrid('getSelected');
			if (node && node.codeId) {
				treegrid.treegrid('beginEdit', node.codeId);
				editRow = node;
			}
		}
	}
	function append() {
		if (editRow) {
			$.messager.show({
				msg : '您没有结束之前编辑的数据，请先保存或取消编辑！',
				title : '提示'
			});
		} else {
			var node = treegrid.treegrid('getSelected');
			var data = [ {
				codeId : '',
				text : '',
				code:'',
				seq:999,
				descript : '备注信息',
				codePid : (node ? node.codeId : '')
			} ];
			var opts = {
				parent : data[0].codePid,
				data : data
			};
			$.ajax({
				url : '/fleet-admin/codeLibrary/insert.do',
				data : data[0],
				cache : false,
				dataType : "json",
				success : function(r) {
					if (r.success) {
					    opts.data[0].codeId=r.obj;
						treegrid.treegrid('append', opts);
						treegrid.treegrid('beginEdit', r.obj);
						editRow = data[0];
					} else {
						$.messager.show({
							msg : '添加信息失败!',
							title : '提示'
						});
					}
				},error:function(){
					$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
				}
			});
		}
	}
	function removes() {
		var node = treegrid.treegrid('getSelected');
		if (node) {
			$.messager.confirm('询问', '您确定要删除【' + node.text + '】信息？', function(b) {
				if (b) {
					$.ajax({
						url : '/fleet-admin/codeLibrary/delete.do',
						data : {
							codeId : node.codeId
						},
						cache : false,
						dataType : "json",
						success : function(r) {
							if (r.success) {
								treegrid.treegrid('remove',node.codeId);
								//treegrid.treegrid('reload');
								treegrid.treegrid('unselectAll');
								$.messager.show({
									msg : r.msg,
									title : '提示'
								});
								editRow = undefined;
							} else {
								$.messager.show({
									msg : '该类别含有子目录信息，请先删除子目录!',
									title : '提示'
								});
							}
						},error:function(){
							$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
						}
					});
				}
			});
		}
		else{$.messager.alert('提示','请选择要删除的记录','error');}
	}
	
	//显示单元格截断Tips，使用方式为onclick="doCellTips(true)"只显示截断内容的单元格Tips
	//onclick="doCellTips(false)"显示所有单元格的Tips
		function doCellTips(onlyShowInterrupt){
			$('#treegrid').treegrid('doCellTip',   
			{   
				onlyShowInterrupt:onlyShowInterrupt,   
				position:'bottom',
                specialShowFields:[{field:'status',showField:'statusDesc'}],
				tipStyler:{'backgroundColor':'#fff', width:'200px',borderColor:'#ff0000', boxShadow:'1px 1px 3px #292929'}
			}); 
		}