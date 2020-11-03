var editRow = undefined;
$(function() {
	var value = $('#loading_progressbar').progressbar('getValue');
	if (value < 100){
		value += Math.floor(Math.random() * 10);
		$('#loading_progressbar').progressbar('setValue', value);
		setTimeout(2000);
		$('#searchType').hide();
	}
	$.ajax({//树状结构加载
		url:'/fleet-admin/vehicle/getTree.do',
		dataType:'json',
		success:function(treeData){
			$('#searchType').show();
			initVehicleInfo(treeData);
		},error:function(){
			$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
		}
	});
});
function doSearch(value,name){//查询车辆
	var vehicleNo = $("input[name='vehicleNo']").val();
		$.ajax({
			url:'/fleet-admin/vehicle/getTree.do?vehicleNo='+vehicleNo,
			dataType:'json',
			success:function(treeData){
				initVehicleInfo(treeData);
			},error:function(){
				$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
			}
		});	
	//$('#vehicleTree').tree('reload', serializeObject($('#vehicleSearchForm')));
	//console.info(  serializeObject($('#vehicleSearchForm'))  );
}
function initVehicleInfo(treeData){//树状结构
	$("#vehicleTree").tree({
		data:treeData,
		lines:true,
		checkbox:true,
		formatter:function(node){
			 var t = node.type;
			 var s = node.text;
			 if(s==null&&node.children!=null)
				 return t += '&nbsp;<span style=\'color:blue\'>(' +'共'+ node.children.length+'辆' + ')</span>';			     
			 else
				 return s;
			 },
	    onLoadSuccess:function(v,data){
	    	$("#vehicleTree").tree("collapseAll");
	    	$("#loading_progressbar").hide();
			if(data[0].id!=0){ 
				//var node= $('#vehicleTree').tree('find', data[0].id);
				//$("#vehicleTree").tree("select",node.target);
				showRepairinfo();
			}
		},
		onCheck:function(node,checked){
			if(editRow!=undefined)
				rejectEdit();
			var node = $("#vehicleTree").tree("getChecked");
			for(var i = 0;i<node.length;i++){
				$("#vehicleTree").tree("select",node[i].target);
			}			
			var vehicleNos = '';
			var vehicleTypes = '';
			for(var i=0; i<node.length; i++){
				if (vehicleNos != '') vehicleNos += ',';
				vehicleNos += node[i].text;
				if (vehicleTypes != '') vehicleTypes += ',';
				vehicleTypes += node[i].type;
			}
			console.info(vehicleNos,vehicleTypes);
			$("#repairPanel").panel('open');//将维修的datagrid放在panel中，如果没有选择车辆则隐藏datagrid
			var productCode = $("input[name='productCode']").val();
			showRepairinfo(vehicleNos,vehicleTypes,productCode);
		},
	});
}

function showRepairinfo(vehicleNos,vehicleTypes,productCode){
	if(vehicleNos == null || vehicleNos == "undefined"||vehicleNos == ""){ 
		$("#repairPanel").panel('close');//将维修的datagrid放在panel中，如果没有选择车辆则隐藏datagrid
		return $("#repairinfo_dg").datagrid('loadData', { total: 0, rows: [] });
	}		
	$("#repairinfo_dg").datagrid({
		nowrap : true,
		striped : true,
		border : false,
		pagination : true,
		pageSize : 20,
		pageList : [ 20, 40, 60 ],
		singleSelect : false,
		url : '/fleet-admin/repair/list.do?vehicleNos='+vehicleNos+'&&productCode='+productCode,
		fitColumns : true,
		idField : 'id',
		sortName : 'id',
		sortOrder : 'desc',
		remoteSort : false,
		fit : true,
		view: detailview,
        detailFormatter:function(index,row){
          return '<div style="padding:2px"><table id="ddv-' + index + '"></table></div>';
        },
        onExpandRow: function(index,row){
          $('#ddv-'+index).datagrid({
            queryParams:{
              	repId:row.id
              },
            method: "get",
            url : '/fleet-admin/RepairAccessory/list.do',
            fitColumns:true,
            singleSelect:true,
            rownumbers:true,
            loadMsg:'',
            height:'auto',
            idField : 'id',
    		sortName : 'id',
    		sortOrder : 'desc',
    		remoteSort : false,
            columns : [ [ 
   		              {field : 'id',title : 'id',hidden:true},
   		              {field : 'accFrom',title : '配件来源'},
   		              {field : 'repId',title : '维修Id',width : 80,sortable : true,}, 
   		              {field : 'stockId',title : '库存Id',width : 100,sortable : true,}, 
   		              {field : 'accName',title : '配件名称',width : 100,sortable : true,}, 
   		              {field : 'productCode',title : '产品编号',width : 80,sortable : true,},
   		              {field : 'price',title : '价格',width : 100,sortable : true,}, 
   					  {field : 'num',title : '维修数量',width : 100,sortable : true,}, 
   					  {field : 'total',title : '总价',width : 100,sortable : true,}, 
   					  //{field : 'remark',title : '备注',width : 100,sortable : true,}, 
   			     ] ],
            onResize:function(){
                       $('#repairinfo_dg').datagrid('fixDetailRowHeight',index);
            },
            onBeforeLoad:function(){
                if($('#ddv-'+index).datagrid('options').queryParams.repId == undefined){
                  $.messager.alert('提示','当前有未保存的数据，展开数据获取失败','error');
                  return false;
                 };
            },
            onLoadSuccess:function(){
                       setTimeout(function(){
                       $('#repairinfo_dg').datagrid('fixDetailRowHeight',index);
                    },0);
                       //搜索轮胎编号高亮显示
                       var field = 'productCode', val = $("input[name='productCode']").val();
                       $('#ddv-'+index).datagrid("livesearch", field ? { field: field, value: val } : val);
            },
            enableHeaderClickMenu: false,        //此属性开启表头列名称右侧那个箭头形状的鼠标左键点击菜单
            enableHeaderContextMenu: false,      //此属性开启表头列名称右键点击菜单
            enableRowContextMenu: false,          //表格右键菜单
            extEditing: false,//触发 beginEdit 事件后，是否构建仿 ext-grid-rowediting 行编辑的“保存”和“取消”按钮面板
            rowTooltip: false,//显示行信息
          });
          $('#repairinfo_dg').datagrid('fixDetailRowHeight',index);            
        },
		toolbar : [ {text : "新增",iconCls : "icon-add",
			handler : function() {
				add(vehicleNos,vehicleTypes);
			}
		},'-', {text : "删除",iconCls : "icon-remove",
			handler : function() {
				del();
			}
		},'-', {text : "修改",iconCls : "icon-edit",
			handler : function() {
				edit();
			}
		},'-', {text : "保存",iconCls : "icon-save",
			handler : function() {
				endEdit();
				save();
			}
		},'-', {text : "取消",iconCls : "icon-redo",
			handler : function() {
				rejectEdit();
			}
		},'-', {text : "展开/折叠",iconCls : "icon-hamburg-category",
			handler : expand_collapse_toggle,
		},'-', {text : "查询：<input id='searchRepAcc'>"
		},'-'],
		columns : [ [ 
		              {field : 'id',title : 'id',checkbox:true},
		              {field : 'vehicleType',title : '车辆类型',width : 80,sortable : true,},
		              {field : 'vehicleNo',title : '车牌号',width : 100,sortable : true,},
		              {field : 'type',title : '类型(维修/保养/...)',width : 120,sortable : true,editor : {
							type : 'validatebox',
							options : {
							   
							}
						}},
					  
		              {field : 'name',title : '维修人',width : 80,sortable : true,editor : {
							type : 'validatebox',
						}}, 
					  {field : 'tel',title : '维修人电话',width : 110,editor : {
							type : 'validatebox',
						}},
		              {field : 'factory',title : '维修厂',width : 100,sortable : true,editor : {
							type : 'combobox',
							options : {
		                         valueField:'name',
		                         textField:'name',
		                         url:'/fleet-admin/stock/getNameCombox.do?type=维修厂',
		                         editable:false,
		                         required:true,
							}
						}}, 
					  //{field : 'venRepId',title : '维修厂Id',width : 100,sortable : true,},  
					  {field : 'startTime',title : '开始时间',width : 100,sortable : true,editor : {
							type : 'datebox',
						}},
					  {field : 'endTime',title : '结束时间',width : 100,sortable : true,editor : {
							type : 'datebox',
						}},
						{field : 'repairCost',title : '维修费用',width : 80,sortable : true,editor : {
							type : 'validatebox',
						}},
					  {field : 'accCost',title : '配件费用',width : 80,sortable : true,editor : {
							type : 'numberbox',
							options : {
								precision:'2',
								disabled : true,
							}
						}},
					  {field : 'detail',title : '配件明细',width : 80,
							formatter:function repairdetail(val,row){
			            		return '<img src="../../easyui/themes/icons/tip.png" align="absmiddle" onclick="detail(\'' + row.id+ '\')"/><a class="l-btn l-btn-plain easyui-tooltips" href="javascript:void(0)" title="点击这里查看和修改车辆维修明细" onclick="detail(\'' + row.id+ '\')">配件明细</a>'
			            		//return '<img src="../../easyui/themes/icons/tip.png" align="absmiddle"/><span title="点击这里查看和修改车辆维修明细">配件明细</span>'
			            		},
					  },
					  {field : 'remark',title : '备注',width : 100,sortable : true,editor : {
							type : 'validatebox',
						}},				  
			     ] ],
	    /*onClickCell:function(rowIndex,field,value){//采用点击单元格的方式弹出框，操作更便捷
			    	 if(field=="detail"&&id!="undefined"){
			    		 $("#repairinfo_dg").datagrid('unselectAll');
			    		 $("#repairinfo_dg").datagrid('selectRow',rowIndex);//这两行代码为了保证获得点击行的id正确对应
			    		 var currRow = $("#repairinfo_dg").datagrid('getSelected');
			    		 var id = currRow.id;
			    		 detail(id);
			    	 }
			     },*/
		onDblClickRow : function(rowIndex, rowData) {//双击编辑行
			if (editRow != undefined) {
			    if($('.validatebox-invalid').length>0)//判断双击行切换编辑的时候是否有必填项为空
						{
						$.messager.show({title:'警告',msg:'必填信息不能为空！'});
						return;
						}
			    $("#repairinfo_dg").datagrid('endEdit', editRow);
			}
			if (editRow == undefined) {
				$("#repairinfo_dg").datagrid('beginEdit', rowIndex);
				editRow = rowIndex;
				$("#repairinfo_dg").datagrid('unselectAll');
				$("#repairinfo_dg").datagrid('selectRow',editRow);
			}
		},
		onAfterEdit : function() {
		    save();
		    $("#repairinfo_dg").datagrid("acceptChanges");
		    $("#repairinfo_dg").datagrid("unselectRow", editRow);
			editRow = undefined;
	    },
	    onLoadSuccess : function(){
	    	$("#searchRepAcc").searchbox({
	    		menu:'#searchType',
				searcher:function(value,name){//查询配件 
					var productCode = $("input[name='productCode']").val();
					$("#repairinfo_dg").datagrid('options').url='/fleet-admin/repair/list.do?vehicleNos='+vehicleNos+'&&productCode='+productCode;
					$("#repairinfo_dg").datagrid('reload');
					$("#repairinfo_dg").datagrid('options').onLoadSuccess=function(){
							var rows = $("#repairinfo_dg").datagrid("getRows");//获取当前页所有行
							for(var i=0;i<rows.length;i++){
								var rowIndexs = $("#repairinfo_dg").datagrid("getRowIndex",rows[i]);//遍历行索引
								if(productCode!="")
									$("#repairinfo_dg").datagrid('expandRow',rowIndexs);
								else
									$("#repairinfo_dg").datagrid('collapseRow',rowIndexs);
							}
					};
			    }
			});
	    },
	    enableHeaderClickMenu: false,        //此属性开启表头列名称右侧那个箭头形状的鼠标左键点击菜单
        enableHeaderContextMenu: false,      //此属性开启表头列名称右键点击菜单
        enableRowContextMenu: false,          //表格右键菜单
        extEditing: false,//触发 beginEdit 事件后，是否构建仿 ext-grid-rowediting 行编辑的“保存”和“取消”按钮面板
        rowTooltip: false,//显示行信息
	});
	
	/*多行增加*/
	function add(vehicleNos,vehicleTypes) {
		if (editRow != undefined) {
			$.messager.show({
				title : '提示',
				msg : '每次只能增加一条数据！'
			});
			return;
		}
		$("#repairinfo_dg").datagrid('rejectChanges');//避免在某些行展开的时候新增的时候导致页面混乱
		    var node = $("#vehicleTree").tree("getChecked");
	    	var vehicleNos = '';
	    	var vehicleTypes = '';
			for(var i=0; i<node.length; i++){
				if(node[i].text==null&&node.length==2){
					vehicleNos = node[1].text;
					vehicleTypes = node[1].type;
					node.length = node.length-1;
				}else{
					if (vehicleNos != '') vehicleNos += ',';
					vehicleNos += node[i].text;
					if (vehicleTypes != '') vehicleTypes += ',';
					vehicleTypes += node[i].type;
				}				
			}
		    if(node.length!=1){
		    	$.messager.alert('警告','每次只能添加一辆车的维修信息，您当前已选择车牌号为【'+vehicleNos+'】的'+node.length+'辆车，请重新选择！','error');
		    	return;
		    }
		    else{
		    	$("#repairinfo_dg").datagrid('insertRow', {//首行增加
				    index : 0,
				    row : {
				    	vehicleNo:vehicleNos,
				    	vehicleType:vehicleTypes,
				    	accCost : 0
				    }
			    });
			    $("#repairinfo_dg").datagrid('beginEdit', 0);	    
			    editRow = 0;
			    $("#repairinfo_dg").datagrid('selectRow', editRow);
		    }			
	}
	/*多行删除*/
	function del(){
	    if($('.datagrid-row-editing').length>0){
	        $.messager.show({title:'提示',msg:'存在未保存数据，不能执行删除操作，取消编辑请点击“取消”！'});
	        return;
	        }
	    var rows = $("#repairinfo_dg").datagrid('getSelections');//获得选中项
	    if (rows.length > 0) {
	    $.messager.confirm('请确认', '您确定要删除当前选择的所有项吗？', function(b) {
		if (b) {
			var ids = [];
			for (var i = 0; i < rows.length; i++) {
				ids.push(rows[i].id);
			}
			$.ajax({
				url : '/fleet-admin/repair/delete.do',
				data : {
					ids : ids.join(',')
				},
				dataType : 'json',
				success : function(r) {
					$("#repairinfo_dg").datagrid('load');
					$("#repairinfo_dg").datagrid('unselectAll');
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
	/*编辑，一次只能编辑一行*/
	function edit() {
		var rows = $("#repairinfo_dg").datagrid('getSelections');
		if (rows.length == 1) {
			if (editRow != undefined) {
				$("#repairinfo_dg").datagrid('endEdit', editRow);
			}
			if (editRow == undefined) {
				var index = $("#repairinfo_dg").datagrid('getRowIndex', rows[0]);
				$("#repairinfo_dg").datagrid('beginEdit', index);
				editRow = index;
				$("#repairinfo_dg").datagrid('selectRow',editRow);
			}
		}
		else
			$.messager.show({title:'提示',msg:'请选择一行进行修改！'});
	}
	/*保存之前需结束编辑状态*/
	function endEdit() {
		var rows = $("#repairinfo_dg").datagrid('getRows');
		for ( var i = 0; i < rows.length; i++) {
			$("#repairinfo_dg").datagrid('endEdit', i);
		}
	}
	/*保存多行*/
	function save() {
		endEdit();
		var changeRows = $("#repairinfo_dg").datagrid('getChanges');
		for (var i = 0; i < changeRows.length; i++)
			if (isEmptyObject(changeRows[i])) {
				$.messager.show({
					title : '警告',
					msg : '存在不合法输入'
				});
				return;
			}
		if (changeRows.length) {
			var inserted = $("#repairinfo_dg").datagrid('getChanges', "inserted");
			var updated = $("#repairinfo_dg").datagrid('getChanges', "updated");
			var effectRow = new Object();
			if (inserted.length) {
				effectRow["inserted"] = JSON.stringify(inserted);
			}
			if (updated.length) {
				effectRow["updated"] = JSON.stringify(updated);
			}
			$.post("/fleet-admin/repair/save.do", effectRow, function(data) {
				if (data == 'success') {
					$.messager.show({
						title : '提示',
						msg : '保存成功'
					});
					$("#repairinfo_dg").datagrid('reload');
				}
			}, "JSON").error(function() {
				$.messager.show({
					title : '提示',
					msg : '保存失败'
				});
			});
			$("#repairinfo_dg").datagrid('unselectAll');
			$('#repairinfo_dg').datagrid('updateRow',{
				index: 0,
				row: {
					
				}
			});
		}
	  }
	
}

function rejectEdit(){
	editRow = undefined;
	$("#repairinfo_dg").datagrid('rejectChanges');
	$("#repairinfo_dg").datagrid('reload',{});
	$("#repairinfo_dg").datagrid('unselectAll');
}

/*展开/折叠维修配件明细*/
function expand_collapse_toggle(){
	var a =$('tbody')[4].children[1];
	var b = a.attributes["style"];
	var c = b.value;
	var match = new RegExp("none","g");//正则匹配，如果style包含“none”则点击展开，否则折叠
	var d = c.match(match);
	var rows = $("#repairinfo_dg").datagrid("getRows");//获取当前页所有行
	for(var i=0;i<rows.length;i++){
		var rowIndexs = $("#repairinfo_dg").datagrid("getRowIndex",rows[i]);//遍历行索引
		if(d== "none")	
			$("#repairinfo_dg").datagrid('expandRow',rowIndexs);
		else
			$("#repairinfo_dg").datagrid('collapseRow',rowIndexs);
	}
}
/*打开维修配件明细*/
function detail(id) {
	if(id=="undefined"){
		$.messager.alert('提示','您必须保存本条维修明细后才能添加配件！','info',function(){
			$("#repairinfo_dg").datagrid('selectRow',editRow);
		});
		return;
	}else{
		var stateObject = {};
	    var title = "浏览器的地址已经改变但是页面不刷新";
	    var newUrl = "/fleet-admin/webpage/vehicle/rep-acc.html?id="+ id;
	    history.pushState(stateObject,title,newUrl); 
	    $('#rep_acc_win').window('refresh', 'rep-acc.html?id=' +id); 
	    $("#rep_acc_win").window('open');
	    $("#repairinfo_dg").datagrid('unselectAll');
	}    
}