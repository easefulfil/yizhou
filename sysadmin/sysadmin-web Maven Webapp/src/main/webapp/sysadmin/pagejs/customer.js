
var BASE_URL = "/cnscecms-admin/customer/";		
var datagrid;
var editRow = undefined;//行编辑标志

var targetJSON =[{"target" : "了解新技术 "}, {"target" : "了解新产品"},{"target" : "看样、采购产品"}
,{"target" : "推销配套产品"},{"target" : "产品代理 "},{"target" : "求技术与项目合作"},{"target" : "其他"}]

$(function() {
			
	init_datagrid();
	
	
	$(".rankLevel").click(function(){

		var row = datagrid.datagrid("getChecked");
		
		if(row.length !=1)
			return alert("请选择一个客户！三");
			
		setRank(row[0].customerId,$(this).val());

		$('#dialog_rank_set').dialog('close');
		
	});
	
	$(".type").click(function(){

		var rows = datagrid.datagrid("getChecked");
		
		if(rows.length < 1)
			return;
		
		var ids = [];
		for (i = 0; i < rows.length; i++) {
			ids.push(rows[i].customerId);
		}
		
		setCustomerType(ids,$(this).val());

		$('#dialog_VIP_set').dialog('close');
		
	});

});

			
function init_datagrid(){
	
	datagrid = $('#datagrid').datagrid({
		title : '',
		iconCls : 'icon-save',
	    pagination : true,//进度条
		pageSize : 10,//每页显示10条
		pageList : [ 10, 20, 30, 40, 50 ],//选择每页显示条数 
     	fit : true,
		fitColumns : true,//设置false页面变窄时显示横向滚动条
		nowrap : true,//设置为false表格内容自动折行但是影响性能
		border : false,
		striped : true,
		idField : 'customerId',//翻页选择标记（便于多页删除）
		sortName:'customerId',
		sortOrder:'desc',
		remoteSort : false,
		url : BASE_URL + 'list.do',
		columns : [ [{
			title : '选择框',
			field : 'box',
			width : 90,
			checkbox:true,	
		 }, {
			field:"customerId",title:'客户编号',width:100,sortable:true,hidden:true,
//		}, {
//			field:"customerCompany",title:'公司名称',width:200,sortable:true,editor:{type:'text'}
		}, {
			field:"customerName",title:'姓名',width:80,sortable:true,editor:{type:'validatebox',
				options : {
					required : true
				} }
		}, {
			title : '性别',
			field : 'sex',
			width : 40,
			sortable : true,
			editor : {
				type : 'combobox',
				options : {
					data : [ {
						"sex" : "男"
					}, {
						"sex" : "女"
					} ],
					valueField : "sex",
					textField : "sex"
				}
			}
		}, {
			title : '身份证号',
			field : 'identifier',
			width : 120,
			sortable : true,
			editor:{type:'validatebox',options:{validType:['idCard']}}
		},{
			field:"duties",title:'职务',width:60,sortable:true,editor:{type:'text'}
		}, {
			field:"companyName",title:'单位名称',width:80,sortable:true,editor:{type:'validatebox',
				options : {
					required : true
				} }
		},{
			field:"cellPhone",title:'手机',width:120,sortable:true,editor: {type:'validatebox',
				options : {
					validType : ['mobile'],
					required:true
				}}
		},{
			field:"officePhone",title:'电话',width:120,sortable:true,editor:{type:'text'}
		},{
			field:"email",title:'邮箱',width:120,sortable:true,editor:{type:'validatebox',options:{validType:['email']}}
		},{
			field:"qq",title:'QQ',width:120,sortable:true,editor:{type:'text'}
		},{
			title : '感兴趣产品',
			field : 'interestedProducts',
			width : 100,
			sortable : true,
			editor : {
				type : 'validatebox',
				options : {
					
				}
			}
		},{
          title: '参观目的',
          field: 'target',
          width: 100,
          align: 'center',
          editor : {
				type : 'combobox',
				options : {
					data : targetJSON,
					valueField : "target",
					textField : "target"
				}
			}
        },{
			field:"cuonterManName",title:'负责人',width:80,sortable:true
		},{
			field:"type",title:'客户类型',width:80,sortable:true
//		},{
//		   field:"customerCreator",title:'录入人',width:80,sortable:true,editor:{type:'text'}
//		},{
//		   field:"customerAccessGroup",title:'权限组',width:80,sortable:true,editor:{type:'text'}
//		},{
//		   field:"customerCreationTime",title:'录入时间',width:150,sortable:true, 
//		},{
//		   field:"customerStatus",title:'状态',width:60,sortable:true,editor:{type:'text'}
		},{
			field:"comment",title:'备注',width:120,sortable:true,editor:{type:'validatebox',options : {
				validType : ['number']
			}}
		} ] ],//合并单元格
		toolbar : [ {
			id:"RESOURCE_4050200",
			text : '增加',
			iconCls : 'icon-add',
			handler : function() {
				add();
			}

		}, '-', {
			id:"RESOURCE_4050400",
			text : '删除',
			iconCls : 'icon-remove',
			handler : function() {
				remove();
			}
		}, '-', {
			id:"RESOURCE_4050300",
			text : '修改',
			iconCls : 'icon-edit',
			handler : function() {
				edit();
			}
		},  '-', {
//			id : '4050300',
			text : '保存',
			iconCls : 'icon-save',
			handler : function() {
				endEdit();
				save();
			}
		},'-', {
			id:"RESOURCE_4050500",
			text : '更改负责人',
			iconCls : 'icon-head1',
			handler : function() {
				
//				alert("更改负责");
				var rows = datagrid.datagrid("getChecked");
				
				if(rows.length < 1){

					$.messager.show({
						title : '提示',
						msg : "请选择客户！"
					});
					return;
				}
				show_dialog_countman();
				
			}
		},'-', {
			id:"RESOURCE_4050600",
			text : 'VIP设置',
			iconCls : 'icon-vip',
			handler : function() {
				var rows = datagrid.datagrid('getSelections');
				
				if(rows.length <1){
					$.messager.alert('提示','请选择设置的客户','error');// ///////////////
					return;
				}
				
				$('#dialog_VIP_set').dialog({
					title: '设置VIP',
					width: 300,
					height:150,
					closed: false,
					cache: false,
					modal: true
					});
				
			}
//		},'-', {
//			id:"RESOURCE_4050700",
//			text : 'A-F等级设置',
//			iconCls : 'icon-level2',
//			handler : function() {
//				var rows = datagrid.datagrid('getSelections');
//				
//				if (rows.length == 1) {
//					if (editRow != undefined) {
//						datagrid.datagrid('endEdit', editRow);
//					}
//					show_dialog_rank(rows[0].customerId,"ABCDEF");
//				}
//				else if(rows.length>1){                                   
//					$.messager.alert('提示','一次只能修改一条记录，请重新选择','error');
//					datagrid.datagrid('unselectAll');                     
//				}else{                                                   
//					$.messager.alert('提示','请选择要修改的记录','error');        
//				}
//			}
//		},'-', {
//			id:"RESOURCE_4050800",
//			text : 'C-F等级设置',
//			iconCls : 'icon-level1',
//			handler : function() {
//				
//				var rows = datagrid.datagrid('getSelections');
//				
//				if (rows.length == 1) {
//					if (editRow != undefined) {
//						datagrid.datagrid('endEdit', editRow);
//					}
//					show_dialog_rank(rows[0].customerId,"CDEF");
//				}
//				else if(rows.length>1){                                    // ///////////////////////
//					$.messager.alert('提示','一次只能修改一条记录，请重新选择','error');// ///////////////
//					datagrid.datagrid('unselectAll');                      // ///////////////
//				}else{                                                     // ///////////////
//					$.messager.alert('提示','请选择要修改的记录','error');         // ///////////////
//				}
//
//						
//			}

		}, '-',   {
			text : '取消',
			iconCls : 'icon-undo',
			handler : function() {
				redoall();
			}
		}, '-' , {
			text : '导出Excel',
			iconCls : 'icon-down',
			handler : function() {
				exportExcel();
			}
		}, '-', {
			text : '发送短信',
			iconCls : 'icon-smssend',
			handler : function() {
			
				showPopWindow(SMS_DIV,"发送短信",450,300);
			}
		}, '-'  ],
		//onClickRow:autoChange,
		onAfterEdit : function() {
			//endEdit();
			save();
			datagrid.datagrid("acceptChanges");
			datagrid.datagrid("unselectRow", editRow);
			editRow = undefined;
		},
		onDblClickRow : function(rowIndex, rowData) {//双击编辑行
			if (editRow != undefined) {
			    if($('.validatebox-invalid').length>0)//判断双击行切换编辑的时候是否有必填项为空
					{
					$.messager.show('警告','必填信息不能为空！');
					return;
					}
				datagrid.datagrid('endEdit', editRow);
		}
			if (editRow == undefined) { 
				//var rows = datagrid.datagrid('getRows');
				datagrid.datagrid('beginEdit', rowIndex);
				editRow = rowIndex ;
				datagrid.datagrid('selectRow',editRow);//选中编辑行
				
				bindBlurToCellRow(editRow);
				
				
			}
		}
	});
}

function exportExcel() {

	var queryPara =  sy
	.serializeObject($('#searchForm'));
	
	var url = BASE_URL+"exportExcel.do?queryPara=" + JSON.stringify(queryPara) ;
	window.location.href = url;
}

function smsSend(){
	
	
	doSmsSend( getSelectionCellPhones());
	
}

function getSelectionCellPhones(){
	
	if($('.datagrid-row-editing').length>0){
        $.messager.show('提示','存在未保存数据，不能执行该操作，取消编辑请点击“取消”！');
        return;
    }
	
	var rows = datagrid.datagrid('getSelections');//获得选中项
	
	if (rows.length == 0) {
		return [];
	}
	
	var mobiles = [];
	for (var i = 0; i < rows.length; i++) {
		if(rows[i].cellPhone == "" || rows[i].cellPhone == undefined)
		;
		else
			mobiles.push(rows[i].cellPhone);
	}
	
	return mobiles;
}



function setCustomerType(customerIds,type){
	

	$.ajax({
		type : 'POST',
		url : BASE_URL + 'setvip.do',
		data : {
			customerIds:customerIds.join(','),
			type:type		
		},
		dataType : 'json',
		success : function(result) {
			
			
//			datagrid.datagrid('load');
			$('#datagrid').datagrid('reload');
			$('#datagrid').datagrid('unselectAll');
			$.messager.show({
				title : '提示',
				msg : result
			});
		}
	});
	

}

function bindBlurToCellRow(rowIndex){
	datagrid.datagrid('selectRow',rowIndex);//选中编辑行

 $( datagrid.datagrid('getEditors', rowIndex)).each(function(index,editor){
 	
 	//邦定 姓名列单元格事件
 	if(editor.field == "customerName" ){
 	
 		editor.target.bind('blur',function () {
 			
 			var customerName = editor.target.val();
 			if(customerName.length > 2 && isExistCustomerByName(customerName)){
 				
 				alert(customerName+ "客户名已存在！");
 				editor.target.val("");
 				editor.target.focus();
 			}
 		   
 	
 		 });
 	}
 	if( editor.field == "cellPhone"){
 	
 		editor.target.bind('blur',function () {

 			var cellPhone = editor.target.val();
 			if(cellPhone.length == 11 && isExistCustomerByCellPhone(cellPhone)){
				
 				
				alert(cellPhone + "手机号已存在！");
				editor.target.val("");
 				editor.target.focus();
			}
		   
	

 		 });
 	}
 		
	});
}

//设置已存在的报名者信息
function isExistCustomerByName(customerName){

	var customerJSON = $.util.requestAjaxData(BASE_URL + 'getByCustomerName.do',{"customerName":customerName});
	if($.isEmptyObject(customerJSON) )
		return false;
	else{}
		return true;
}

//设置已存在的报名者信息
function isExistCustomerByCellPhone(cellPhone){

	var customerJSON = $.util.requestAjaxData(BASE_URL + 'getByCellPhone.do',{"cellPhone":cellPhone});
	if($.isEmptyObject(customerJSON) )
		return false;
	else
		return true;
}

		function endEdit() {
			var rows = datagrid.datagrid('getRows');
			for ( var i = 0; i < rows.length; i++) {
				datagrid.datagrid('endEdit', i);
			}
		}
	
		
		function add() {
			if (editRow != undefined)  {
			    datagrid.datagrid('endEdit', editRow);
			    $.messager.show({
						title : '提示',
						msg : '必填信息不能为空'
					});
			}
			//datagrid.datagrid('appendRow', {//末尾增加

			//});
			if (editRow == undefined) {//判断一次只能增加一行
			datagrid.datagrid('insertRow', {//首行增加
				index : 0,
				row : {

				}

			});
			var rows = datagrid.datagrid('getRows');
			//datagrid.datagrid('beginEdit', rows.length - 1);//开启行编辑模式，在末尾插入index索引从零开始，因此减1
			datagrid.datagrid('beginEdit', 0);
			editRow = 0;
			bindBlurToCellRow(editRow);
			/*datagrid.datagrid('selectRow',editRow);//选中编辑行
					var ed = $('#datagrid').datagrid('getEditors', editRow);
			        for (var i = 0; i < ed.length; i++)
			        {
				        var e = ed[i];
				        if(e.field == "dptCode")
				        {
					        $(e.target).bind("keyup",function(){
	                 	        return toUpper($(this));
	            	        }).bind("change", function(){
	                 	        return toUpper($(this));
	            	        });
				        }
			        }*/
		    }
		}
		function remove() {
			if($('.datagrid-row-editing').length>0){
                $.messager.show('提示','存在未保存数据，不能执行删除操作，取消编辑请点击“取消”！');
                return;
                }
			var rows = datagrid.datagrid('getSelections');//获得选中项
			 
			if (rows.length > 0) {
				$.messager.confirm('请确认', '删除客户（嘉宾或客商）时，于其相关的报名信息也会被删除，您确定要删除吗？', function(b) {
					if (b) {
						var ids = [];
						for (i = 0; i < rows.length; i++) {
							ids.push(rows[i].customerId);
						}
//						console.info(ids.join(','));
						$.ajax({
							url : BASE_URL + 'delete.do',
							data : {
								ids : ids.join(',')
							},
							dataType : 'json',
							success : function(r) {
								datagrid.datagrid('load');
								datagrid.datagrid('unselectAll');
								$.messager.show({
									title : '提示',
									msg : '删除成功'
								});
							}
						});
					}
				});
				//console.info(rows)
			} else {
				$.messager.alert('提示', '请选择要删除的记录', 'error');
			}
		}
		function edit() {
			var rows = datagrid.datagrid('getSelections');
			if (rows.length > 1){
			    $.messager.show('提示','一次只能修改一条数据！');
			    return;
			}
		 
			if (rows.length == 1) {
				if (editRow != undefined) {
					datagrid.datagrid('endEdit', editRow);
				}
				if (editRow == undefined) {    
					var index =datagrid.datagrid('getRowIndex', rows[0]);
					datagrid.datagrid('beginEdit', index);
					editRow = index;
					datagrid.datagrid('unselectAll');
					bindBlurToCellRow(editRow);
					
				}
			}
      }
		
		function save() {
			var changeRows = datagrid.datagrid('getChanges');

			if($('.validatebox-invalid').length!=0){
					$.messager.alert('警告','请按照提示输入正确信息！','error');
					return false;
				}
			
			if (datagrid.datagrid('getChanges').length) {
				var inserted = datagrid.datagrid('getChanges', "inserted");
				var updated = datagrid.datagrid('getChanges', "updated");
				var effectRow = new Object();
				if (inserted.length) {
					effectRow["inserted"] = JSON.stringify(inserted);
				}
				if (updated.length) {
					effectRow["updated"] = JSON.stringify(updated);
				}
				$.post(BASE_URL + "save.do", effectRow,
						function(data) {
//							if (data == 'success') {
								$.messager.show({
									title : '提示',
									msg : data//'保存成功'
								}); 
								datagrid.datagrid('reload');
//							}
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
			datagrid.datagrid('rejectChanges');
			datagrid.datagrid('reload',{});
			datagrid.datagrid('unselectAll');
		}
		function redo() {
			var rows = datagrid.datagrid("getSelections"); //获取你选择的所有行
			if (rows) {
				$.messager.confirm('请确认', '您确定要取消当前编辑的项吗？', function(b) {
					if (b) {
						for (i = 0; i < rows.length; i++) {
							var index = datagrid.datagrid('getRowIndex',rows[i]);//获取某行的行号     
							datagrid.datagrid('deleteRow', index);
						}
					}
				})
			}
			if (!rows) {
				editRow = undefined;
				datagrid.datagrid('rejectChanges');
				datagrid.datagrid('unselectAll');
			}
		}
		
	
		/**
		 * 查询，将查询参数不为空的放入JSON传入后台,该写法支持模糊查询
		 */
		function serchCustom(){
			$('#datagrid').datagrid('load', sy.serializeObject($('#searchForm')));
		
		
		}
		
		/**
		 * 点击清空按钮触发事件，注意将查询JSON置为空
		 */
		function clearCustom(){
		    $('#searchForm').form('clear');
		    $('#datagrid').datagrid({url:BASE_URL + 'list.do',});
		    $('#datagrid').datagrid('load', {});
		}
		
function show_dialog_countman(customerId){ // 打开任务窗口
			
			$('#dialog_counterman_set').dialog({
				title: '更改负责人',
				width: 400,
				height: 500,
				closed: false,
				cache: false,
				modal: true
				});
			
			$('#customer_counterman').datagrid({
						//url : "van_task.json",/* ?userId="+userId, */
						title : '',
						iconCls : 'icon-save',
						//pagination : true,// 进度条
						//		pageSize : 10,// 每页显示10条
						//		pageList : [ 10, 20, 30, 40, 50 ],// 选择每页显示条数
						fit : true,
//						width : 300,
						fitColumns : false,// 设置false页面变窄时显示横向滚动条
						nowarp : false,// 表格内容自动折行
						border : false,
						sortName:"employeeId",
						singleSelect:true,
//						idField : 'id',// 翻页选择标记（便于多页删除）
						remoteSort : false,// 定义是否从服务器给数据排序。
						striped : true,// 为true是交替显示行背景
						url : '/cnscecms-admin/employee/listAll.do',
						columns : [ [ {
							title : '选择框',
							field : 'checked',
							width : 30,
							// sortable:true,
							checkbox : true,

						}, {
							field : "employeeId",
							title : '员工Id',
							sortable:true,
							width : 60,
//							hidden : true
						}, {
							field : "employeeName",
							title : '员工姓名',
							sortable:true,
							width : 80,
						}, {
							field : "departmentName",
							title : '部门',
							sortable:true,
							width : 200
						} ] ],
						toolbar : [{
//							id:"RESOURCE_112",
							text : '保存',
							iconCls : 'icon-edit',
							handler : function() {
								
								var row = $("#customer_counterman").datagrid("getChecked");
								if(row.length <1){
									$.messager.show({
										title : '提示',
										msg : "请选择员工！"
									});
									
									return;
									
								}
								setCountermane(row[0].employeeId);
							}
					
						}]
					});

	}
		

function setCountermane(employeeId){

	
	var rows = datagrid.datagrid("getChecked");
	
	var customerIds = [];
	for (i = 0; i < rows.length; i++) {
		customerIds.push(rows[i].customerId);
	}
	
	$.ajax({
		type : 'POST',
		url : '/cnscecms-admin/customer/setCounterman.do',
		data : {
			customerIds:customerIds.join(','),
			employeeId:employeeId		
		},
		dataType : 'json',
		success : function(result) {
			
			
//			datagrid.datagrid('load');
			$('#datagrid').datagrid('reload');
			$('#datagrid').datagrid('unselectAll');
			$('#dialog_counterman_set').dialog('close');
			
			$.messager.show({
				title : '提示',
				msg : result
			});
		}
	});
	
	
}
		
		


	
