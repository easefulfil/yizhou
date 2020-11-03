var dt_dg;
		var accId = sy.getUrlParam("id");
		var editRow = undefined;//行编辑标志
		$(function() {
			dt_dg = $('#dt_dg').datagrid({
			    method : 'get',
				url : "/fleet-admin/stock/list.do?accId="+accId,
				title : '',
				iconCls : 'icon-wrench',
				pagination : true,//进度条
				pageSize : 30,//每页显示10条
				pageList : [ 30, 40, 50, 100, 200, 400, 1000 ],//选择每页显示条数
				fit : true,
				fitColumns : true,//设置false页面变窄时显示横向滚动条
				nowrap : true,//设置为false表格内容自动折行但是影响性能
				border : false,
				striped : true,
				idField : 'id',//翻页选择标记（便于多页删除）
				sortName : 'id',
				sortOrder : 'desc',
				remoteSort : false,
                rownumbers: true,
				showFooter: true,
				frozenColumns: [[
                { field: 'id', checkbox: true},
                { field: 'accId', title: '配件Id', width: 80, sortable: true ,hidden:true}	                        
            ]],
				columns : [ [ {
					title : '入库时间',
					field : 'time',
					width : 80,
					sortable : true,
					editor : {
						type : 'datebox',
						options : {
							required : false
						}
					}
				}, {
				     title : '配件类型',
					 field : 'accType',
				     width : 80,
					 sortable : true,
					 hidden : true,
				},{
				     title : '配件名称',
					 field : 'accName',
				     width : 80,
					 sortable : true,
					 hidden : true,
				},{
					title : '型号',
					field : 'model',
					width : 80,
					sortable : true,
					hidden : true,
				}, {
				     title : '产品编号',
					 field : 'productCode',
				     width : 80,
					 sortable : true,
					 editor : {
						type : 'validatebox',
						options : {
							required : false
						}
					}
				}, {
					title : '价格',
					field : 'price',
					width : 80,
					sortable : true,
                    editor : {
						type : 'numberbox',
						options : {
						    precision:2,
							required : false
						}
					}
				} , {
				     title : '购入总数',
					 field : 'purchaseNum',
				     width : 80,
					 sortable : true,
					 editor : {
						type : 'numberbox',
						options : {
							required : false
						}
					}
				}, {
				     title : '总价',
					 field : 'total',
				     width : 80,
					 sortable : true,
					 editor : {
						type : 'numberbox',
						options : {
						    precision:2,
						    disabled : true,
							required : false
						}
					}
				} , {
				     title : '库存数量',
					 field : 'nowNum',
				     width : 80,
					 sortable : true,
					 editor : {
						type : 'numberbox',
						options : {
						    disabled : true,
							required : false
						}
					}
				},    /* {
				     title : '供应商/维修厂ID',
					 field : 'venRepId',
				     width : 100,
					 sortable : true,
					 editor : {
						type : 'validatebox',
						options : {
							required : true
						}
					}
				}, */  {
				     title : '经办人',
					 field : 'operator',
				     width : 80,
					 sortable : true,
					 editor : {
						type : 'validatebox',
						options : {
							required : false
						}
					}
				}, {
				     title : '供应商',
					 field : 'remark',
				     width : 80,
					 sortable : true,
					 editor:{
                             type:'combobox',
                             options:{
                             panelHeight:"auto",
	                         valueField:'name',
	                         textField:'name',
	                         url:'/fleet-admin/stock/getNameCombox.do?type=供应商',
	                         editable:false,
	                         required:true,
	                         }
	                         }
				}
				] ],//合并单元格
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
				}, '-' ,{
					text : '取消',
					iconCls : 'icon-redo',
					handler : function() {
						redoall();
					}
				},],
				onAfterEdit : function() {
				    endEdit();
					save();
					dt_dg.datagrid("acceptChanges");
					dt_dg.datagrid("unselectRow", editRow);
					editRow = undefined;
				},
				onDblClickRow : function(rowIndex, rowData) {//双击编辑行
					if (editRow != undefined) {
						dt_dg.datagrid('endEdit', editRow);
					}
					if (editRow == undefined) {
						dt_dg.datagrid('beginEdit', rowIndex);
						editRow = rowIndex;
						dt_dg.datagrid('unselectAll');
						dt_dg.datagrid('selectRow',editRow);//选中编辑行
						setEditing();
						changeNowNumber();
					}
				}
			});			
		});
        function endEdit() {
				var rows = dt_dg.datagrid('getRows');
				for ( var i = 0; i < rows.length; i++) {
					dt_dg.datagrid('endEdit', i);
				}
			}

		function add() {
			/* var lastIndex;//末尾增加行索引
			dt_dg.datagrid('endEdit', lastIndex);
						dt_dg.datagrid('appendRow',{
							accId:accId,
						});
						lastIndex = dt_dg.datagrid('getRows').length-1;
						dt_dg.datagrid('selectRow', lastIndex);
						dt_dg.datagrid('beginEdit', lastIndex);	 */
			if (editRow != undefined) {
				$.messager.show({
					title : '提示',
					msg : '每次只能增加一条数据！'
				});
				return;
			}
			dt_dg.datagrid('insertRow', {//首行增加
				index : 0,
				row : {
					accId : accId,
				}
			});
			dt_dg.datagrid('beginEdit', 0);
			editRow = 0;
			dt_dg.datagrid('selectRow', editRow);
			setEditing();
			/*新增的时候库存配件数等于总数*/
			var editors = $("#dt_dg").datagrid('getEditors', editRow);
			var amountEditor = editors[3];
			var nowNumEditor = editors[5];
			amountEditor.target.bind('change', function() {
				var firstAddNum = amountEditor.target.val();
				$(nowNumEditor.target).numberbox('setValue', firstAddNum);
			}).bind("keyup", function() {
				var firstAddNum = amountEditor.target.val();
				$(nowNumEditor.target).numberbox('setValue', firstAddNum);
			});
		}
		function remove() {
			var rows = dt_dg.datagrid('getSelections');//获得选中项
			for(var i=0;i<rows.length;i++){
			    if(parseInt(rows[i].purchaseNum)>parseInt(rows[i].nowNum)){
		          $.messager.alert('警告','当前所选配件已出库，不允许删除！','error');
		          return;
	            }
			}
			if (rows.length > 0) {
				$.messager.confirm('请确认', '您确定要删除当前选择的所有项吗？', function(b) {
					if (b) {
						var ids = [];
						for ( var i = 0; i < rows.length; i++) {
							ids.push(rows[i].id);
						}
						console.info(ids.join(','));
						$.ajax({
							url : '/fleet-admin/stock/delete.do',
							data : {
								ids : ids.join(',')
							},
							dataType : 'json',
							success : function(r) {
								dt_dg.datagrid('load');
								dt_dg.datagrid('unselectAll');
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
			var rows = dt_dg.datagrid('getSelections');
			if (rows.length != 1 && rows.length != 0) {
				$.messager.show({
					msg : '只能择一条信息进行编辑!',
					title : '提示'
				});
			}
			if (rows.length == 1) {
				if (editRow != undefined) {
					dt_dg.datagrid('endEdit', editRow);
				}
				if (editRow == undefined) {
					var index = dt_dg.datagrid('getRowIndex', rows[0]);
					dt_dg.datagrid('beginEdit', index);
					editRow = index;
					dt_dg.datagrid('selectRow', editRow);//选中编辑行
					setEditing();
					changeNowNumber();
				}
			}
		}
		function save() {
			if ($('.validatebox-invalid').length >= 1) {
				$.messager.alert('警告', '请填写配件供应商！', 'error');
				return;
			} else {
				var changeRows = dt_dg.datagrid('getChanges')
				if (dt_dg.datagrid('getChanges').length) {
					var inserted = dt_dg.datagrid('getChanges', "inserted");
					var updated = dt_dg.datagrid('getChanges', "updated");
					var effectRow = new Object();
					if (inserted.length) {
						effectRow["inserted"] = JSON.stringify(inserted);
					}
					if (updated.length) {
						effectRow["updated"] = JSON.stringify(updated);
					}
					$.post("/fleet-admin/stock/save.do", effectRow,
							function(data) {
								if (data == 'success') {

									$.messager.show({
										title : '提示',
										msg : '保存成功'
									});
									//dt_dg.datagrid('reload');
								}
							}, "JSON").error(function() {
						$.messager.show({
							title : '提示',
							msg : '保存失败'
						});
					});
				}
			}

		}
		function redoall() {
			editRow = undefined;
			dt_dg.datagrid('rejectChanges');
			dt_dg.datagrid('reload', {});
			dt_dg.datagrid('unselectAll');
		}
		function redo() {
			var rows = dt_dg.datagrid("getSelections"); //获取你选择的所有行
			if (rows) {
				$.messager.confirm('请确认', '您确定要取消当前编辑的项吗？', function(b) {
					if (b) {
						for (i = 0; i < rows.length; i++) {
							var index = dt_dg.datagrid('getRowIndex', rows[i]);//获取某行的行号     
							dt_dg.datagrid('deleteRow', index);
						}
					}
				})
			}
			if (!rows) {
				editRow = undefined;
				dt_dg.datagrid('rejectChanges');
				dt_dg.datagrid('unselectAll');
			}
		}
		/*列运算*/
		function setEditing() {
			var editors = $("#dt_dg").datagrid('getEditors', editRow);
			var priceEditor = editors[2];
			var amountEditor = editors[3];
			var costEditor = editors[4];
			var nowNumEditor = editors[5];
			priceEditor.target.bind('change', function() {
				calculate();
			}).bind("keyup", function() {
				calculate();
			});
			amountEditor.target.bind('change', function() {
				calculate();
			}).bind("keyup", function() {
				calculate();
			});
			function calculate() {
				var cost = priceEditor.target.val() * amountEditor.target.val();
				$(costEditor.target).numberbox('setValue', cost);
			}
		}
		/*修改购入总数的时候库存数量随之变动*/
		function changeNowNumber() {
			var originPNum = $("#dt_dg").datagrid('getSelected').purchaseNum;//修改前的购买总数
			var nowNum = $("#dt_dg").datagrid('getSelected').nowNum;//修改前的库存数
			//var nowNum = nowNumEditor.target.val();//随着购入总数改变的库存数量         
			var editors = $("#dt_dg").datagrid('getEditors', editRow);
			var amountEditor = editors[3];
			var nowNumEditor = editors[5];
			amountEditor.target.bind("change", function() {
				updateNowNum();
			}).bind("keyup", function() {
				updateNowNum();
			});
			function updateNowNum() {//计算改变库存数量
				var amount = amountEditor.target.val();//正在修改的购入总数
				var changedNum = parseInt(amount) - parseInt(originPNum);//计算正在修改的和之前的差值
				var updateNowNum = parseInt(nowNum) + parseInt(changedNum);//重新计算库存
				$(nowNumEditor.target).numberbox('setValue', updateNowNum);//更新库存
			}
		}