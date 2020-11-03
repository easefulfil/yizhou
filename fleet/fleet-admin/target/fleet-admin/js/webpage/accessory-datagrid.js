var asy_dg;
		var editRow = undefined;//行编辑标志
		$(function() {
			asy_dg = $('#asy_dg').datagrid({
				url :'/fleet-admin/accessory/list.do',
				title : '',
				iconCls : 'icon-save',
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
				columns : [ [ {
					title : '配件ID',
					field : 'id',
					width : 100,
					sortable : true,
					checkbox : true,
				},{
					title : '配件名称',
					field : 'name',
					width : 100,
					sortable : true,
					editor : {
						type : 'validatebox',
						options : {
							required : false
						}
					}
				},{
					title : '型号',
					field : 'model',
					width : 100,
					sortable : true,
					editor : {
						type : 'validatebox',
						options : {
							required : false
						}
					}
				},{
					title : '库存数',
					field : 'nowNum',
					width : 100,
					sortable : true,
					editor : {
						type : 'numberbox',
						options : {
						    disabled : true,
							required : false
						}
					}
				},{
					title : '配件类型',
					field : 'type',
					width : 100,
					sortable : true,
					editor : {
						type : 'combobox',
						options:{
								valueField:'text',
								textField:'text',
								url:'/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=492',
								editable:false
						}
					}
				},{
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
				},{
					title : '入库明细',
					field : 'detail',
					width : 100,
					sortable : true,
					formatter:function accessorydetail(val,row){
            		//return '<img src="../../easyui/themes/icons/tip.png" width="16" height="16" align="absmiddle" /><a href="javascript:void(0)" class="easyui-tooltips" title="点击这里查看和修改入库明细" onclick="detail(\'' + row.id+ '\')"><font color="#969696">入库明细</font></a>'},
				    return '<img src="../../easyui/themes/icons/tip.png" align="absmiddle"/><a class="l-btn l-btn-plain easyui-tooltips" title="点击这里查看和修改入库明细" onclick="detail(\'' + row.id+ '\')" href="javascript:void(0)">入库明细</a>'},
				}
				]],
			toolbar : "#tb",
            view: detailview,
            detailFormatter:function(index,row){
              return '<div style="padding:2px"><table id="ddv-' + index + '"></table></div>';
            },
            onExpandRow: function(index,row){
              $('#ddv-'+index).datagrid({
                queryParams:{
                  	accId:row.id
                  },
                method: "get",
                url: "/fleet-admin/stock/list.do",
                fitColumns:true,
                singleSelect:true,
                rownumbers:true,
                loadMsg:'',
                height:'auto',
                columns: [[
                           { field:'id', title: '库存id', width: 80, hidden:true,sortable: true,halign:'center',},
                           { field: 'accId', title: '配件Id', width: 80, sortable: true ,hidden:true},	                        
                           { field:'time', title: '入库时间', width: 80, sortable: true,halign:'center',},
                           { field: 'productCode', title: '产品编号', width: 60, sortable: true,halign:'center'},        
                           { field:'price', title: '价格', width: 80, sortable: true,halign:'center',},
                           { field: 'purchaseNum', title: '购入总数', width: 120, sortable: true,halign:'center', },
                           { field:'total', title: '总价', width: 60, sortable: true,halign:'center',},                          
                           { field: 'nowNum', title: '库存数量', width: 120, sortable: true,halign:'center',},
                           { field: 'operator', title: '经办人', width: 80, sortable: true,halign:'center',},                          
           				   { field:'remark',title:'供应商/维修厂',width:150,halign:'center',},
                       ]],
                onResize:function(){
                           $('#asy_dg').datagrid('fixDetailRowHeight',index);
                },
                onBeforeLoad:function(){
                    if($('#ddv-'+index).datagrid('options').queryParams.accId == undefined){
                      $.messager.alert('提示','当前有未保存的数据，展开数据获取失败','error');
                      return false;
                     };
                },
                onLoadSuccess:function(){
                           setTimeout(function(){
                           $('#asy_dg').datagrid('fixDetailRowHeight',index);
                        },0);
                }
              });
              $('#asy_dg').datagrid('fixDetailRowHeight',index);            
            },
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
				},'-',{
					text : '取消',
					iconCls : 'icon-redo',
					handler : function() {
						redoall();
					}
				},'-',{
				    text : "展开/折叠",
				    iconCls : "icon-hamburg-category",
			        handler : expand_collapse_toggle,
		        },'-' ],
				onAfterEdit : function() {
					save();
					asy_dg.datagrid("acceptChanges");
					asy_dg.datagrid("unselectRow", editRow);
					editRow = undefined;
				},
				onDblClickRow : function(rowIndex, rowData) {//双击编辑行
					if (editRow != undefined) {
						asy_dg.datagrid('endEdit', editRow);
					}
					if (editRow == undefined) {
						var rows = asy_dg.datagrid('getRows');
						asy_dg.datagrid('beginEdit', rowIndex);
						editRow = rowIndex;
						asy_dg.datagrid('selectRow',editRow);//选中编辑行
					}
				}
			});
			
		    function endEdit() {
				var rows = asy_dg.datagrid('getRows');
				for ( var i = 0; i < rows.length; i++) {
					asy_dg.datagrid('endEdit', i);
				}
			}

			function add() {
				if (editRow != undefined) {
					$.messager.show({
						title : '提示',
						msg : '每次只能增加一条数据！'
					});
					return;
				}
				asy_dg.datagrid('rejectChanges');//避免在某些行展开的时候新增的时候导致页面混乱
				asy_dg.datagrid('insertRow', {//首行增加
					index : 0,
					row : {

					}

				});
				var rows = asy_dg.datagrid('getRows');
				asy_dg.datagrid('beginEdit', 0);
				asy_dg.datagrid('selectRow', 0);
				editRow = 0;
			}
			function remove() {
				var rows = asy_dg.datagrid('getSelections');
				if (rows.length > 0) {
					$.messager.confirm('请确认', '您确定要删除当前选择的所有项吗？', function(b) {
						if (b) {
							var ids = [];
							for (var i = 0; i < rows.length; i++) {
								ids.push(rows[i].id);
							}
							$.ajax({
								url : '/fleet-admin/accessory/delete.do',
								data : {
									ids : ids.join(',')
								},
								dataType : 'json',
								success : function(r) {
									asy_dg.datagrid('load');
									asy_dg.datagrid('unselectAll');
									$.messager.show({
										title : '提示',
										msg : '删除成功!'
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
				var rows = asy_dg.datagrid('getSelections');
				if (rows.length != 1 && rows.length != 0) {
					var dptNames = [];
					for ( var i = 0; i < rows.length; i++) {
						dptNames.push(rows[i].dptName);
					}
					$.messager.show({
						msg : '只能择一条信息进行编辑!',
						title : '提示'
					});
				}
				if (rows.length == 1) {
					if (editRow != undefined) {
						asy_dg.datagrid('endEdit', editRow);
					}
					if (editRow == undefined) {
						var index = asy_dg.datagrid('getRowIndex', rows[0]);
						asy_dg.datagrid('beginEdit', index);
						editRow = index;
						asy_dg.datagrid('selectRow', editRow);//选中编辑行
					}
				}
			}
			function save() {
				var changeRows = asy_dg.datagrid('getChanges');
				for (var i = 0; i < changeRows.length; i++)
					if (isEmptyObject(changeRows[i])) {
						$.messager.show({
							title : '警告',
							msg : '存在不合法输入'
						});
						return;
					}
				if (asy_dg.datagrid('getChanges').length) {
					var inserted = asy_dg.datagrid('getChanges', "inserted");
					var updated = asy_dg.datagrid('getChanges', "updated");
					var effectRow = new Object();
					if (inserted.length) {
						effectRow["inserted"] = JSON.stringify(inserted);
					}
					if (updated.length) {
						effectRow["updated"] = JSON.stringify(updated);
					}
					$.post("/fleet-admin/accessory/save.do", effectRow,
							function(data) {
								if (data) {								  
		                           asy_dg.datagrid('updateRow', {//id后台返回
										index : 0,
										row : {
											id : data.id,

										}
									});

									$.messager.show({
										title : '提示',
										msg : '保存成功'
									});
									//asy_dg.datagrid('reload', {});
								}
							}, "JSON").error(function() {
						$.messager.show({
							title : '提示',
							msg : '保存失败'
						});
					});
				}
			}
			function redoall() {
				editRow = undefined;
				asy_dg.datagrid('rejectChanges');
				asy_dg.datagrid('reload', {});
				asy_dg.datagrid('unselectAll');
			}

		});
		/*展开/折叠配件入库明细*/
		function expand_collapse_toggle() {
			var a = $('tbody')[5].children[1];
			var b = a.attributes["style"];
			var c = b.value;
			var match = new RegExp("none", "g");//正则匹配，如果style包含“none”则点击展开，否则折叠
			var d = c.match(match);
			var rows = asy_dg.datagrid("getRows");//获取当前页所有行
			for ( var i = 0; i < rows.length; i++) {
				var rowIndexs = asy_dg.datagrid("getRowIndex", rows[i]);//遍历行索引
				if (d == "none")
					asy_dg.datagrid('expandRow', rowIndexs);
				else
					asy_dg.datagrid('collapseRow', rowIndexs);
			}
		}

		function detail(id, name) {
			if (id == "undefined") {
				$.messager.alert('提示',
						'您必须保存本条配件信息后才能添加入库，如您已经保存了本条配件，请刷新当前页面再点击此处！', 'info',
						function() {
							asy_dg.datagrid('selectRow', 0);
						});
				return;
				/* asy_dg.datagrid('endEdit', editRow);
				asy_dg.datagrid('acceptChanges');
				asy_dg.datagrid('updateRow', {//id后台返回
					index : 0,
					row : {
						id : '',

					}
				});
				asy_dg.datagrid('selectRow', 0);
				var row = asy_dg.datagrid('getSelected');
				var stateObject = {};
				var title = "浏览器的地址已经改变但是页面不刷新";
				var newUrl = "/fleet-admin/webpage/vehicle/acc-stock.html?id="+ row.id + "&name=" + name;
				history.pushState(stateObject, title, newUrl);
				$('#ad').window('refresh','acc-stock.html?id=' + row.id + "&name=" + name);
				$("#ad").window('open'); */
			} else {
				var stateObject = {};
				var title = "浏览器的地址已经改变但是页面不刷新";
				var newUrl = "/fleet-admin/webpage/vehicle/acc-stock.html?id="
						+ id;
				history.pushState(stateObject, title, newUrl);
				$('#ad').window('refresh', 'acc-stock.html?id=' + id);
				$("#ad").window('open');
				asy_dg.datagrid('unselectAll');
			}
		}
		function searchAcc() {
			$('#asy_dg').datagrid('load',
					serializeObject($('#accessorySearchForm')));
		}
		function clearAcc() {
			//$('#accessorySearchForm').form('clear');
			$('#name').val('');
			$('#type').combobox('clear');
			asy_dg.datagrid('load', {});
		}