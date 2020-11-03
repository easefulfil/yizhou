var editRow = undefined;//判定单行增加
var repId = sy.getUrlParam("id");
$(function() {
	//阻止历史配件中回车查询，避免报错
	$('#accName').keypress(function(event){
		if(event.keyCode == '13')
			return false;
	});
	$("#rep_acc_dg").datagrid({
		nowrap : true,
		striped : true,
		border : false,
		pagination : true,
		pageSize : 20,
		pageList : [ 20, 40, 60 ],
		singleSelect : false,
		url : '/fleet-admin/RepairAccessory/list.do?repId='+repId,
		fitColumns : true,
		idField : 'id',
		sortName : 'id',
		sortOrder : 'desc',
		remoteSort : false,
		fit : true,
		toolbar : [ {text : "新增自有",iconCls : "icon-add",
			handler : function() {
				rep_acc_own_add();
			}
		},'-', {text : "新增外购",iconCls : "icon-add",
			handler : function() {
				rep_acc_other_add();
			}
		},'-', {text : "删除",iconCls : "icon-remove",
			handler : function() {
				rep_acc_del();
			}
		},'-', /*{text : "修改",iconCls : "icon-edit",
			handler : function() {
				rep_acc_edit();
			}
		},'-',*/ {text : "保存",iconCls : "icon-save",
			handler : function() {
				endEdit();
				rep_acc_save();
			}
		},'-', {text : "取消",iconCls : "icon-redo",
			handler : function() {
				editRow = undefined;
				$("#rep_acc_dg").datagrid('rejectChanges');
				$("#rep_acc_dg").datagrid('reload',{});
				$("#rep_acc_dg").datagrid('unselectAll');
			}
		},'-', {text : "历史外购",iconCls : "icon-search",id : "historyAccBtn",
			handler : function() {
				initAccessoryOtherDg();				
			}
		},'-'],
		columns : [ [ 
		              {field : 'id',title : 'id',checkbox:true},
		              {field : 'accFrom',title : '配件来源',width:80,sortable : true,
		              },
		              {field : 'repId',title : '维修Id',width : 80,sortable : true,}, 
					  {field : 'accName',title : '配件名称',width : 80,sortable : true,editor:{
						  type : 'validatebox',
						  options : {
		                     
						  }
					  }},
					  {field : 'productCode',title : '产品编号',width : 80,sortable : true,editor:{
						  type : 'validatebox',
					  }},
		              {field : 'price',title : '价格',width : 100,sortable : true,editor : {
							type : 'numberbox',
							options : {
								//disabled :true,
								min:0,    
							    precision:2,
							}
						}}, 
						{field : 'num',title : '维修数量',width : 100,sortable : true,editor : {
							type : 'numberbox',
							options : {
								//disabled :true,
							}
						}},
					    {field : 'total',title : '总价',width : 100,sortable : true,editor : {
							type : 'numberbox',
							options : {
								disabled :true,
								min:0,    
							    precision:2,
							}
						}}, 
						{field : 'model',title : '供应商',width : 100,sortable : true,editor : {
							type : 'combobox',
							options : {
							}
						}},
					    {field : 'remark',title : '备注',width : 100,sortable : true,editor : {
							type : 'validatebox',
						}},
						{field : 'nowNum',title : '库存数量',width : 100,sortable : true,hidden:true,editor : {
							type : 'numberbox',
							options : {
								disabled :true,
							}
						}},
						{field : 'stockId',title : '库存Id',width : 100,sortable : true,hidden : true ,editor:{
							type : 'numberbox',
							options : {
								disabled : true,
							}
						}}, 
			     ] ],
			     /*onDblClickRow : function(rowIndex, rowData) {//双击编辑行
			if (editRow != undefined) {
			    if($('.validatebox-invalid').length>0)//判断双击行切换编辑的时候是否有必填项为空
						{
						$.messager.show('警告','必填信息不能为空！');
						return;
						}
			    $("#rep_acc_dg").datagrid('endEdit', editRow);
			}
			if (editRow == undefined) {
				var rows = $("#rep_acc_dg").datagrid('getRows');
				$("#rep_acc_dg").datagrid('beginEdit', rowIndex);
				editRow = rowIndex;
				$("#rep_acc_dg").datagrid('unselectAll');
				$("#rep_acc_dg").datagrid('selectRow',editRow);
				//setEditing();
			}
		},onAfterEdit : function() {
			rep_acc_save();
		    $("#rep_acc_dg").datagrid("acceptChanges");
		    $("#rep_acc_dg").datagrid("unselectRow", editRow);
			editRow = undefined;
	},*/
	});
	
});
function initAccessoryOwnDg(){
	//自有配件datagrid数据列表初始化
	$("#accessory_own_dg").datagrid({
		nowrap : true,
		striped : true,
		width : 810,
		//fit : true,
		pagination : true,
		pageSize : 20,
		pageList : [ 20, 40, 60 ],
		url : '/fleet-admin/stock/list1.do',
		fitColumns : true,
		idField : 'id',
		sortName : 'id',
		sortOrder : 'desc',
		remoteSort : false,
		singleSelect : true,
		toolbar : "#accessory_own_dg_tb",
		columns : [ [ 
	                  {field : 'id',title : '选择',width : 80,sortable : true,checkbox:true}, 	
	                  {field : 'accType',title : '配件类型',width : 80,sortable : true,}, 	
					  {field : 'accName',title : '配件名称',width : 80,sortable : true,},
					  {field : 'model',title : '型号',width : 80,sortable : true,}, 
					  {field : 'productCode',title : '产品编号',width : 80,sortable : true,},
		              {field : 'price',title : '价格',width : 100,sortable : true,}, 
					  {field : 'nowNum',title : '库存数量',width : 100,sortable : true,},
					  {field : 'remark',title : '供应商',width : 100,sortable : true,},
					  //{field : 'total',title : '总价',width : 100,sortable : true,}, 
			     ] ],
	    onLoadSuccess:function(){$("#accessory_own_dg").datagrid('unselectAll');},
	});
	//自有配件dialog初始化
	$('#accessory_own_dialog').show().dialog({
		title : '自有配件',
		minimizable:false,
		maximizable:false,
		closable : false,
		modal : true,
		buttons : [ {
			text : '确定',
			iconCls : 'icon-save',
			plain : true,
			handler : function() {
				accessory_own_save();
			}
		} ,{
		text:'取消',
		iconCls :'icon-no',
		plain : true,
		handler:function(){
	     $("#rep_acc_dg").datagrid('rejectChanges');      
		 $('#accessory_own_dialog').show().dialog('close');
		 $('#typeSearchForm').form('clear');
		 $("#accessory_own_dg").datagrid('load', {});
		 editRow = undefined;
		}
		}]
	}).dialog('close');
	
}
function initAccessoryOtherDg(){
	//外购配件datagrid数据列表初始化
	$("#accessory_other_dg").datagrid({
		nowrap : true,
		striped : true,
		width : 810,
		//fit : true,
		singleSelect : true,
		pagination : true,
		pageSize : 20,
		pageList : [ 20, 40, 60 ],
		url : '/fleet-admin/accessoryOther/list.do',
		fitColumns : true,
		idField : 'id',
		sortName : 'id',
		sortOrder : 'desc',
		remoteSort : false,
		toolbar : '#accessory_other_dg_tb',
		columns : [ [ 
		              {field : 'id',checkbox:true,},
					  {field : 'accName',title : '配件名称',width : 80,sortable : true,},
		              {field : 'price',title : '价格',width : 100,sortable : true,}, 
					  {field : 'num',title : '维修数量',width : 100,sortable : true,}, 
					  {field : 'total',title : '总价',width : 100,sortable : true,},
					  {field : 'model',title : '型号',width : 100,sortable : true,}, 
					  {field : 'productCode',title : '产品编号',width : 100,sortable : true,}, 
					  {field : 'remark',title : '备注',width : 100,sortable : true,}, 
					  {field : 'insertTime',title : '添加时间',width : 80,sortable : true,},
					  {field : 'repAccId',title : '最近维修id',width : 80,sortable : true,},
			     ] ],
		onLoadSuccess:function(){$("#accessory_other_dg").datagrid('unselectAll');},	
	});
	//外购配件dialog初始化
	$('#accessory_other_dialog').show().dialog({
		title : '外购配件',
		minimizable:false,
		maximizable:false,
		closable : false,
		modal : true,
		buttons : [ {
			text : '确定',
			iconCls : 'icon-save',
			plain : true,
			handler : function() {
				accessory_other_save();
			}
		} ,{
		text:'取消',
		iconCls :'icon-no',
		plain : true,
		handler:function(){   
			 $('#accessory_other_dialog').show().dialog('close');
			 cancelSearchHistoryAcc();
		}
		}]
	}).dialog('close');
	
	//下面是处理在编辑状态和非编辑状态下历史外购配件自动搜索的
	//即如果当前没有编辑，则只是打开历史配件，不能执行配件填充，可以手动搜索
	//如果当前是添加的外部配件，则允许自动搜索并选择填充
	var selectedRow = $('#rep_acc_dg').datagrid('getSelected');
	var selectedIndex = $("#rep_acc_dg").datagrid('getRowIndex', selectedRow);
	var otheraccnameEditor = $("#rep_acc_dg").datagrid('getEditor',{index : selectedIndex,field : 'accName'});
	if(otheraccnameEditor!=null){					
		var otheraccname= otheraccnameEditor.target.val();
		$('#accessory_other_dialog').dialog('open');
		$('#accName').val(otheraccname);
	}else if(otheraccnameEditor==null){
		$('#rep_acc_dg').datagrid('unselectAll');	
		$('#accessory_other_dialog').dialog('open');
		$('#accessory_other_name').val('');
	}	
}

/*增加自有维修明细*/
function rep_acc_own_add() {
	initAccessoryOwnDg();//初始化自有库存配件
	$('#rep_acc_dg').datagrid('options').onBeforeEdit=function(){//自有配件单价不可改
		$("#rep_acc_dg").datagrid('getColumnOption','price').editor.options = {
		disabled :true,
	    };
		$("#rep_acc_dg").datagrid('getColumnOption','model').editor.options = {//自有配件供应商不可改
			disabled :true,
		    };
	};
	$('#historyAccBtn').linkbutton('disable');//新增自有配件的时候历史外购配件不允许选择
	if (editRow != undefined) {
		$.messager.show({
			title : '提示',
			msg : '每次只能增加一条数据！'
		});
		return;
	}
	    $("#rep_acc_dg").datagrid('unselectAll');
	    $('#accessory_own_dialog').dialog('open');
		$("#rep_acc_dg").datagrid('insertRow', {//首行增加
		    index : 0,
		    row : {
		    	repId:repId,
		    	accFrom : '自有',
		        total : 0,
		    }
	    });
	    $("#rep_acc_dg").datagrid('beginEdit', 0);
	    $("#rep_acc_dg").datagrid('selectRow', 0);
	    editRow = 0;	    
	    setEditing();
}
/*增加外购维修明细*/
function rep_acc_other_add() {
	$('#rep_acc_dg').datagrid('options').onBeforeEdit = function(){//外购配件单价可改
		$("#rep_acc_dg").datagrid('getColumnOption','price').editor.options = {
		disabled :false,
		min:0,    
	    precision:2,
	    };
		$("#rep_acc_dg").datagrid('getColumnOption','model').editor.options = {//外购配件供应商可改
			disabled :false,
			valueField:'name',
            textField:'name',
            url:'/fleet-admin/stock/getNameCombox.do?type=供应商',
		};
	};
	$('#historyAccBtn').linkbutton('enable');//历史外购按钮可用
	if (editRow != undefined) {
		$.messager.show({
			title : '提示',
			msg : '每次只能增加一条数据！'
		});
		return;
	}
	$("#rep_acc_dg").datagrid('unselectAll');
		$("#rep_acc_dg").datagrid('insertRow', {//首行增加
		    index : 0,
		    row : {
		    	repId:repId,
		    	stockId:75,
		    	accFrom : '外购',
		    	total : 0,
		    	nowNum : 10000,
		    }
	    });
	    $("#rep_acc_dg").datagrid('beginEdit', 0);
	    $("#rep_acc_dg").datagrid('selectRow', 0);
	    editRow = 0;
	    
	    setEditing();
}
/*多行删除*/
function rep_acc_del(){
    if($('.datagrid-row-editing').length>0){
        $.messager.show({title:'提示',msg:'存在未保存数据，不能执行删除操作，取消编辑请点击“取消”！'});
        return;
        }
    var rows = $("#rep_acc_dg").datagrid('getSelections');//获得选中项
    if (rows.length > 0) {
    $.messager.confirm('请确认', '您确定要删除当前选择的所有项吗？', function(b) {
	if (b) {
		var ids = [];
		for (var i = 0; i < rows.length; i++) {
			ids.push(rows[i].id);
		}
		$.ajax({
			url : '/fleet-admin/RepairAccessory/delete.do',
			data : {
				ids : ids.join(',')
			},
			dataType : 'json',
			success : function(r) {
				$("#rep_acc_dg").datagrid('load');
				$("#rep_acc_dg").datagrid('unselectAll');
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
function rep_acc_edit() {
	var rows = $("#rep_acc_dg").datagrid('getSelections');
	if (rows.length == 1) {
		if (editRow != undefined) {
			$("#rep_acc_dg").datagrid('endEdit', editRow);
		}
		if (editRow == undefined) {
			var index = $("#rep_acc_dg").datagrid('getRowIndex', rows[0]);
			$("#rep_acc_dg").datagrid('beginEdit', index);
			editRow = index;
			$("#rep_acc_dg").datagrid('selectRow',editRow);
			setEditing();
		}
	}
	else
		$.messager.show({title:'提示',msg:'请选择一行进行修改！'});
}

/*保存之前需结束编辑状态*/
function endEdit() {
	var rows = $("#rep_acc_dg").datagrid('getRows');
	for ( var i = 0; i < rows.length; i++) {
		$("#rep_acc_dg").datagrid('endEdit', i);
	}
}
/*保存配件*/
function rep_acc_save() {
	$("#rep_acc_dg").datagrid('selectRow',editRow);
	var selectedRow = $("#rep_acc_dg").datagrid('getSelected');
	if(parseInt(selectedRow.num)>parseInt(selectedRow.nowNum)){
		$.messager.alert('警告','所选配件大于库存数，请重新填写！当前所选配件库存数为：<font color="red">'+selectedRow.nowNum+'</font>','error');
		$("#rep_acc_dg").datagrid('beginEdit', editRow);
		setEditing();
		return;
	}else if(selectedRow.num==""&&selectedRow.nowNum!=10000){
		$.messager.alert('警告','请填写维修配件数量！当前所选配件库存数为：<font color="red">'+selectedRow.nowNum+'</font>','error');
		$("#rep_acc_dg").datagrid('beginEdit', editRow);
		setEditing();
		return;
	}else if($("#rep_acc_dg").datagrid('getSelected').accFrom == "外购"){//外购配件先保存需要保存到外购配件表中
		endEdit();
	    var inserted = $("#rep_acc_dg").datagrid('getChanges', "inserted");
	    var updated = $("#rep_acc_dg").datagrid('getChanges', "updated");
		var effectRow = new Object();
		if (inserted.length) {
				effectRow["inserted"] = JSON.stringify(inserted);
			}
		if (updated.length) {
				effectRow["updated"] = JSON.stringify(updated);
			}
		$.post("/fleet-admin/accessoryOther/save.do", effectRow, function(data) {
			if (data == 'success') {
					$.messager.show({
						title : '提示',
						msg : '保存成功'
					});
					$("#rep_acc_dg").datagrid('reload');
				}
			}, "JSON").error(function() {
				$.messager.show({
					title : '提示',
					msg : '保存失败'
				});
			});
			$("#rep_acc_dg").datagrid('unselectAll');
	    }
	    /*保存自有及外购配件*/
		endEdit();
			var inserted = $("#rep_acc_dg").datagrid('getChanges', "inserted");
			var updated = $("#rep_acc_dg").datagrid('getChanges', "updated");
			var effectRow = new Object();
			if (inserted.length) {
				effectRow["inserted"] = JSON.stringify(inserted);
			}
			if (updated.length) {
				effectRow["updated"] = JSON.stringify(updated);
			}
			$.post("/fleet-admin/RepairAccessory/save.do", effectRow, function(data) {
				if (data == 'success') {
					$.messager.show({
						title : '提示',
						msg : '保存成功'
					});
					$("#rep_acc_dg").datagrid('reload');
					editRow = undefined;
				}
			}, "JSON").error(function() {
				$.messager.show({
					title : '提示',
					msg : '保存失败'
				});
			});
			$("#rep_acc_dg").datagrid('unselectAll');
  }
/*确定按钮添加自有配件到维修配件中*/
function accessory_own_save(){
	//选中自有配件
	var selectedRow1 = $('#rep_acc_dg').datagrid('getSelected');
	var selectedIndex1 = $("#rep_acc_dg").datagrid('getRowIndex', selectedRow1);
	//选中编辑的配件
	var selectedRow2 = $('#accessory_own_dg').datagrid('getSelected');
	//var selectedIndex2 = $("#accessory_own_dg").datagrid('getRowIndex', selectedRow2);
	if(selectedRow2==null){
		$.messager.alert('警告','请选择一个库存配件！','info');
		return;
	}else{
		//获得自有配件内容
		var accName = selectedRow2.accName;
		var productCode = selectedRow2.productCode;
		var price = selectedRow2.price;
		var nowNum = selectedRow2.nowNum;
		var stockId = selectedRow2.id;
		var model = selectedRow2.remark;//供应商
		//var total = selectedRow2.total;
		//填充自有配件到配件中
		$("#rep_acc_dg").datagrid('getEditor',{index : selectedIndex1,field : 'accName'}).target.val(accName);
		$("#rep_acc_dg").datagrid('getEditor',{index : selectedIndex1,field : 'productCode'}).target.val(productCode);
		$("#rep_acc_dg").datagrid('getEditor',{index : selectedIndex1,field : 'price'}).target.numberbox('setValue',price);
		$("#rep_acc_dg").datagrid('getEditor',{index : selectedIndex1,field : 'nowNum'}).target.numberbox('setValue',nowNum);
		$("#rep_acc_dg").datagrid('getEditor',{index : selectedIndex1,field : 'stockId'}).target.numberbox('setValue',stockId);
		$("#rep_acc_dg").datagrid('getEditor',{index : selectedIndex1,field : 'model'}).target.combobox('setValue',model);
		//$("#rep_acc_dg").datagrid('getEditor',{index : selectedIndex1,field : 'total'}).target.numberbox('setValue',total);
		$('#accessory_own_dialog').dialog('close');
		$('#typeSearchForm').form('clear');
		$("#accessory_own_dg").datagrid('load', {});
	}
}

/*确定按钮添加外购配件到维修配件中*/
function accessory_other_save(){
	//选中外购配件
	var selectedRow1 = $('#rep_acc_dg').datagrid('getSelected');	
	var selectedIndex1 = $("#rep_acc_dg").datagrid('getRowIndex', selectedRow1);
	//选中编辑的配件
	var selectedRow2 = $('#accessory_other_dg').datagrid('getSelected');
	//var selectedIndex2 = $("#accessory_other_dg").datagrid('getRowIndex', selectedRow2);
	if(selectedRow1!=null){
		//获得外购配件内容
		var accName = selectedRow2.accName;
		var productCode = selectedRow2.productCode;
		var price = selectedRow2.price;
		var num = selectedRow2.num;
		var total = selectedRow2.total;
		//填充外购配件到配件中
	    $("#rep_acc_dg").datagrid('getEditor',{index : selectedIndex1,field : 'accName'}).target.val(accName);
	    $("#rep_acc_dg").datagrid('getEditor',{index : selectedIndex1,field : 'productCode'}).target.val(productCode);
	    $("#rep_acc_dg").datagrid('getEditor',{index : selectedIndex1,field : 'price'}).target.numberbox('setValue',price);
	    $("#rep_acc_dg").datagrid('getEditor',{index : selectedIndex1,field : 'num'}).target.numberbox('setValue',num);
	    $("#rep_acc_dg").datagrid('getEditor',{index : selectedIndex1,field : 'total'}).target.numberbox('setValue',total);
	    $('#accessory_other_dialog').dialog('close');
	    cancelSearchHistoryAcc();
	}else
		$.messager.alert('提示','您当前没有选择增加配件！','info');
}
/*列运算*/
function setEditing(){
	var editors = $("#rep_acc_dg").datagrid('getEditors', editRow);
	var priceEditor = editors[2];
	var amountEditor = editors[3];
	var costEditor = editors[4];
	priceEditor.target.bind('change', function(){
		calculate();
	}).bind("keyup", function(){
		calculate();
    });
	amountEditor.target.bind('change', function(){
		calculate();
	}).bind("keyup", function(){
		calculate();
    });
	function calculate(){
		var cost = priceEditor.target.val() * amountEditor.target.val();
		$(costEditor.target).numberbox('setValue',cost);
	}
}
/*按类型查询自有配件*/
/*function searchType() {
	var accType="";
    $("input[name=accType]").each(function() {
        if($(this)[0].checked) {
        	accType += $(this).val()+',';
        }
    });  	
	$('#accessory_own_dg').datagrid('load', serializeObject($('#typeSearchForm')));
	console.info(  serializeObject($('#typeSearchForm'))  );
}*/

//自有配件查询
function searchAcc() {	
	$('#accessory_own_dg').datagrid('load', serializeObject($('#typeSearchForm')));
}

//清空查询自有配件
function clearAcc(){
	$('#typeSearchForm').form('clear');
	$('#accessory_own_dg').datagrid('load', serializeObject($('#typeSearchForm')));
}


function searchHistoryAcc(){//查找历史配件
	$('#accessory_other_dg').datagrid('load', serializeObject($('#accOtherSearchForm')));
	console.info(  serializeObject($('#accOtherSearchForm'))  );
}
function cancelSearchHistoryAcc(){//清空查询条件
	$('#accOtherSearchForm').form('clear');
	$('#accessory_other_dg').datagrid('reload',{});
}
