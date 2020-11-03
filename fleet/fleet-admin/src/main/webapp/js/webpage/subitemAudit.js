var nodeId = "";
var nodeText = "";
var rootType = "";
var editRow = undefined;
var operateType = {
		'checkFlag':['check','rebut'],
		'checkText':['审核','驳回'],
		'checkDg':['auditing_dg','audited_dg']
};
var yearData = [];
for(var i = 1995;i<=2105;i++){
	i = ""+i;
	var row = ({value:i,text:i});
	yearData.push(row);
  
}
var monthData = [];
for(var i = 01;i<=12;i++){
	if(i<10)
	    i="0"+i;
	else
	    i=""+i;
	var row = ({value:i,text:i});
	monthData.push(row);
}
var date = new Date;
var currYear = date.getFullYear();
$(function() {
	$("#yearSearch1").combobox('setValue',currYear);
	$("#yearSearch2").combobox('setValue',currYear);
	//中部面板放置审核与未审核数据列表
	$("#centerPanel").panel('close');
	var centerHeiHalf = $("#centerPanel").panel('options').height/2;
	$("#centerNorth").panel({
		height:centerHeiHalf
	});
	$("#centerCenter").panel({
		height:centerHeiHalf
	});

	var value = $('#loading_progressbar').progressbar('getValue');
	if (value < 100){
		value += Math.floor(Math.random() * 10);
		$('#loading_progressbar').progressbar('setValue', value);
		setTimeout(2000);
		$('#searchType').hide();
	}
	
	$.ajax({//树状结构加载
		url:'/fleet-admin/finance/financeGetTree.do?reqId=1,2',
		//url:'vehicleTree.json',
		dataType:'json',
		success:function(treeData){
			$('#searchType').show();
			initVehicleInfo(treeData);
		},error:function(){
			$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
		}
	});
});

function doSearch(value){//查询车辆或客户
		$.ajax({
			url:'/fleet-admin/finance/financeGetTree.do?reqId=1,2&queryText='+value,
			dataType:'json',
			success:function(treeData){
				initVehicleInfo(treeData);
				$("#vehicleTree").tree("expandAll");
				if(value == ""){
					$("#vehicleTree").tree("collapseAll");
				}
			},error:function(){
				$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
			}
		});	
}
function initVehicleInfo(treeData){//树状结构
	$("#vehicleTree").tree({
		data:treeData,
		lines:true,
		checkbox:true,
		onlyLeafCheck:true,
	    onLoadSuccess:function(v,data){
	    	$("#vehicleTree").tree("collapseAll");
	    	$("#loading_progressbar").hide();
		},
		formatter:function(node){
			 var t = node.type;
			 var s = node.text;
			 if(s==null&&node.children!=null)
				 return t;			     
			 else if(node.selfCode!=null)
				 return s+"("+node.selfCode+")";
			 else
				 return s;
			 },
		onCheck:function(node,checked){
			var parentTarget = $('#vehicleTree').tree('getParent',node.target).target;
			var rootNode = $('#vehicleTree').tree('getParent',parentTarget);
			rootType = rootNode.type;
			console.info(rootType);
			var checkFlag = checked;
			$("#vehicleTree").tree("select",node.target);
			nodeId = node.id;
			nodeText = node.text;
			var nodeType = node.type;
			console.info(nodeText,nodeType);
			$("#centerPanel").panel('open');
			showAuditingDg(nodeId,nodeText,nodeType,checkFlag,rootType);//显示datagrid
			showAuditedDg(nodeId,nodeText,nodeType,checkFlag,rootType);
		},		
	});
}

function showAuditingDg(nodeId,nodeText,nodeType,checkFlag,rootType){	
	if(checkFlag == false){ 
		$("#centerPanel").panel('close');
		return $("#auditing_dg").datagrid('loadData', { total: 0, rows: [] });
	}
	/*未选中的数据取消节点checkbox的选中状态，
	 * 实现原理：判断非选中的数据的样式，如果节点div样式为“tree-node”，则设置所属span的样式为未选中*/
	var checkedNode = $("#vehicleTree").tree('getChecked');
	for(var i=0;i<checkedNode.length;i++){
		var checkedNodeCheckBoxCls = checkedNode[i].target.className;
		if(checkedNodeCheckBoxCls == "tree-node"||checkedNodeCheckBoxCls =="tree-node tree-node-last"){
			checkedNode[i].target.childNodes[4].attributes[0].value = "tree-checkbox tree-checkbox0";
		}
	};
	$("#auditing_dg").datagrid({
		title : '<div style=text-align:center; vertical-align:middle; line-height:24px>未审核————当前选择：'+nodeText+'【'+nodeType+'】'+
		'<span style="color:red">当前查询的未审核费用:</span><Label id="unCheckedCostText" style="color:red;"></Label></div>',
		nowrap : true,
		striped : true,
		border : false,
		fit:true,
		fitColumns:true,
		singleSelect : false,
		url : '/fleet-admin/finance/auditList.do?nodeText='+nodeId+'&&rootType='+rootType+'&&checkFlag=0',
		//url : 'costs.json',
		idField : 'id',
		sortName : 'id',
		sortOrder : 'desc',
		remoteSort : false,
		rownumbers : true,
		pagination : true,
		pageSize : 50,// 每页显示10条
		pageList : [ 50,100,200 ],// 选择每页显示条数
		toolbar : '#auditing_dg_tb',
		columns : [ [ 
		              {field : 'id',title : 'id',checkbox:true},
		              {field : 'happenDate',title : '发生日期',width : 100,sortable : true,editor : {
							type : 'datebox',
							options : {
								required : true,
								editable:false
							}
						}},
		              //{field : 'startTime',title : '日期',width : 100,sortable : true,},
		              {field : 'vehicleNo',title : '车牌号',width : 100,sortable : true,formatter : function(value, rowData, rowIndex) {
                          return rowData.vehicleNoTxt;
                      },},
                      {field : 'selfCode',title : '自编号',width : 100,sortable : true},
		              { field: 'fleetName', title: '结算单位', width: 150, sortable: true,formatter : function(value, rowData, rowIndex) {
                          return rowData.fleetNameTxt;
                      },},
		              {field : 'costName',title : '费用名称',width :80,sortable : true,},
		              {field : 'inExp',title:'收付标记',width:60,halign:'center',},
		              {field : 'costMoney',title : '金额',width :60,sortable : true,editor : {
							type : 'numberbox',
							options : {
								precision : 2,
								required : true
							}
						}},
		              {field : 'businessId',title : '出车号（业务id）',width : 100,sortable : true,formatter : function(value, rowData, rowIndex) {
//                          return "<a onClick='showFormalDg("+rowData.businessId+",\""+rowData.businessType+"\")'>"+rowData.businessId+"</a>";
		            	  return rowData.businessId;
                      },},
                      {field : 'businessType',title:'业务类型',width:100,halign:'center',formatter : function(value, rowData, rowIndex) {
                          return convertBusinessType(rowData.businessType);
                      },},
		              {field : 'remark',title:'备注',width:100,halign:'center',},
		              {field : 'checkFlag',title:'审核状态',width:100,halign:'center',hidden:true},
		              
			     ] ],
	    enableHeaderClickMenu: false,        //此属性开启表头列名称右侧那个箭头形状的鼠标左键点击菜单
        enableHeaderContextMenu: false,      //此属性开启表头列名称右键点击菜单
        enableRowContextMenu: false,          //表格右键菜单
        extEditing: true,//触发 beginEdit 事件后，是否构建仿 ext-grid-rowediting 行编辑的“保存”和“取消”按钮面板
        rowTooltip: false,//显示行信息
        onLoadSuccess:function(data){
        	countSum("check");
	    },
        onDblClickRow : function(rowIndex, rowData) {//双击编辑行
        	if(editRow!=undefined){
        		$.messager.show("提示","一次只能修改一行数据，请保存或取消当前编辑的项！");
        	}else{
        		$("#auditing_dg").datagrid('beginEdit', rowIndex);
    			editRow = rowIndex;
    			$("#auditing_dg").datagrid('selectRow', editRow);
        	}
		},
        onAfterEdit : function() {
			auditing_save();
			$("#auditing_dg").datagrid("acceptChanges");//编辑完后切换行自动保存
			$("#auditing_dg").datagrid("unselectAll");
			var data = $("#auditing_dg").datagrid("getData");
			for (var i = 0; i < data.rows.length; i++) {
	           $("#auditing_dg_tb").next().find("input[type=checkbox]")[i+1].checked = false;
	        }
			editRow=undefined;
		},
		onCancelEdit : function(){
			$("#auditing_dg").datagrid("uncheckAll");
			var data = $("#auditing_dg").datagrid("getData");
			for (var i = 0; i < data.rows.length; i++) {
	           $("#auditing_dg_tb").next().find("input[type=checkbox]")[i+1].checked = false;
	        }
			editRow=undefined;
		}
	});	
}

/*function auditing_endEdit() {
	var hpDate = $("#auditing_dg").datagrid('getEditor', {
			index : editRow,
			field : "happenDate"
		}).target.datebox('getValue');
	var costMoney = $("#auditing_dg").datagrid('getEditor', {
			index : editRow,
			field : "costMoney"
		}).target.numberbox('getValue');
	if(isDate(hpDate)==false){
		$.messager.alert("警告","请填写正确的日期格式，例如“2016-5-4；5-4”！");
		return;
	}
	if(hpDate==""||costMoney==""){
		$.messager.alert("警告","“费用”和“发生日期”为必填项！");
		return;
	}
	var reg=/^(\d{1,2})-(\d{1,2})$/;//如果日期不包含年份，则添加相应的年份
	if(reg.test(hpDate)){
		$("#auditing_dg").datagrid('getEditor', {
			index : editRow,
			field : "happenDate"
		}).target.datebox('setValue',new Date().getFullYear()+"-"+hpDate);
	}
	var rows = $("#auditing_dg").datagrid('getRows');
	for (var i = 0; i < rows.length; i++) {
		$("#auditing_dg").datagrid('endEdit', i);
	}
}*/

function auditing_save() {
	//auditing_endEdit();
	var changeRows = $("#auditing_dg").datagrid('getChanges');
	for (var i = 0; i < changeRows.length; i++)
		if (isEmptyObject(changeRows[i])) {
			$.messager.show({
				title : '警告',
				msg : '存在不合法输入'
			});
			return;
		}

	if (changeRows.length) {
		var updated = $("#auditing_dg").datagrid('getChanges', "updated");
		var effectRow = new Object();
		effectRow["updated"] = JSON.stringify(updated);
		$.post("/fleet-admin/costs/save.do", effectRow, function(data) {
			if (data == 'success') {
				//$("#auditing_dg").datagrid('load');
				editRow = undefined;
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

function isDate(strDate){
	var reg=/^(\d{4})-(\d{1,2})-(\d{1,2})$/;
	var reg2=/^(\d{1,2})-(\d{1,2})$/;//只做简单判断，形如“5-4，05-04，05-4，5-04”
		if(reg.test(strDate)||reg2.test(strDate)){
 		return true;
		}
		return false;
}

function convertBusinessType(businessType){
	

	if(businessType == "container")
		return "集卡费";
	
	if(businessType == "bulkVehicle")
		return "散货费";
	
	if(businessType == "van")
		return "厢车费";
	
	if(businessType == "extra")
		return "特殊费用";
	
	if(businessType == "danVehicle")
		return "危化品费";
	
	if(businessType == "frozenVehicle")
		return "冷藏车费";


}

function showAuditedDg(nodeId,nodeText,nodeType,checkFlag,rootType){
	if(checkFlag == false){ 
		$("#centerPanel").panel('close');
		return $("#audited_dg").datagrid('loadData', { total: 0, rows: [] });
	}		
	$("#audited_dg").datagrid({
		title : '<div style=text-align:center; vertical-align:middle; line-height:24px>已审核————当前选择：'+nodeText+'【'+nodeType+'】'+
		'<span style="color:red">当前查询的已审核费用:</span><Label id="checkedCostText" style="color:red;"></Label></div>',
		nowrap : true,
		striped : true,
		border : false,
		fit : true,
		fitColumns:true,
		rownumbers : true,
		pagination : true,
		singleSelect : false,
		url : '/fleet-admin/finance/auditList.do?nodeText='+nodeId+'&&rootType='+rootType+'&&checkFlag=1,9',
		//url : 'costs.json',
		idField : 'id',
		sortName : 'id',
		sortOrder : 'desc',
		remoteSort : false,
		pageSize : 50,// 每页显示10条
		pageList : [ 50,100,200 ],// 选择每页显示条数
		toolbar :'#audited_dg_tb',
		columns : [ [ 
		              {field : 'id',title : 'id',checkbox:true},
		              {field : 'happenDate',title : '发生日期',width : 100,sortable : true,},
		              //{field : 'startTime',title : '日期',width : 100,sortable : true,},
		              {field : 'vehicleNo',title : '车牌号',width : 100,sortable : true,formatter : function(value, rowData, rowIndex) {
                          return rowData.vehicleNoTxt;
                      },},
                      {field : 'selfCode',title : '自编号',width : 100,sortable : true},
		              { field: 'fleetName', title: '结算单位', width: 150, sortable: true,formatter : function(value, rowData, rowIndex) {
                          return rowData.fleetNameTxt;
                      },},
		              {field : 'costName',title : '费用名称',width :80,sortable : true,},
		              {field : 'inExp',title:'收付标记',width:60,halign:'center',},
		              {field : 'costMoney',title : '金额',width :60,sortable : true,},
		              {field : 'businessId',title : '出车号（业务id）',width : 100,sortable : true,},
		              {field : 'businessType',title:'业务类型',width:100,halign:'center',formatter : function(value, rowData, rowIndex) {
                          return convertBusinessType(rowData.businessType);
                      },},
		              {field : 'remark',title:'备注',width:100,halign:'center',},
		              {field : 'checkFlag',title:'审核状态',width:100,halign:'center',hidden:true},
		              {field : 'monthAccountId',title:'月账单id',width:100,halign:'center',hidden:true},
			     ] ],
	    onLoadSuccess:function(data){
	    	countSum("rebut");
	    }	    	
	});
}

/*审核、驳回费用*/
function checkCosts(nodeId,nodeText,rootType,operateText,operateDg,operateFlag){
	var rows = $("#"+operateDg).datagrid("getSelections");
	if(rows.length>0){
		var inTotal = 0;
		var outTotal = 0;
		for (var i = 0; i < rows.length; i++) {
		  if (rows[i].inExp == '收') {
		    inTotal += parseFloat(rows[i].costMoney);
		  } else {
		    outTotal += parseFloat(rows[i].costMoney);
		  }
		}
		$.messager.confirm('提示', '即将'+operateText+rows.length+'条费用，当前共选择<br/>收：'+inTotal+'元；付：'+outTotal+'元，<br/>'+((operateText=='审核')?'费用审核后不能再修改，您确定执行此操作吗？':'确定执行此操作吗？'), function(r){
			if (r){
				var ids = new Array();
				for(var i=0;i<rows.length;i++){
					ids.push(rows[i].id);
				}
				$.ajax({
					  type: 'POST',
					  url: '/fleet-admin/finance/checkCosts.do',
					  data: {
						  "operate":operateFlag,
						  "ids":ids.join(','),
						  "contactId":nodeId,
						  "contactName":nodeText,
						  "contactType":rootType,
						  "checkedRows":JSON.stringify(rows)
						  },
					  success:function(result){
						  if(result=='success'){
							  $.messager.show({
			                               title : '提示',
			                               msg : rows.length+'条数据'+operateText+'成功!'
			                              });
							  $("#auditing_dg").datagrid("reload");
							  $("#audited_dg").datagrid("reload");
							  $("#auditing_dg").datagrid("unselectAll");
							  $("#audited_dg").datagrid("unselectAll");
						  }else if(result == '您选择的费用信息对应的运单已经驳回，请刷新后重试!'){
							  $.messager.show({
	                               title : '提示',
	                               msg : operateText+'失败，您选择的费用信息对应的运单已经驳回，请刷新后重试!'
	                              });
						  }
						  else{
							  $.messager.show({
			                               title : '提示',
			                               msg : operateText+'失败，所选费用月账单已经审核，如需驳回请先在月账单中驳回！'
			                              });
						  }
					  },
					  error:function(){
							 $.messager.alert('提示',operateText+'失败，系统错误','error');
						 }
					});
			}
		});
	}else{
		$.messager.alert('提示','请在'+((operateText == '审核')?'未审核':'已审核')+'列表中勾选后点击'+operateText+'！','error');
	}
}	
	
function selectMonth(type){
	if(type == "check"){
		var yearMonth = $("#yearSearch1").combobox('getValue')+'-'+$('#monthSearch1').combobox('getValue');
		$("#happenDate1").val(yearMonth);
		searchCosts(type);
	}else{
		var yearMonth = $("#yearSearch2").combobox('getValue')+'-'+$('#monthSearch2').combobox('getValue');
		$("#happenDate2").val(yearMonth);
		searchCosts(type);
	}
}


function searchCosts(type){
	if(type=='check'){	      
		console.info('未审核的');
	    $('#auditing_dg').datagrid('load', serializeObject($('#auditingSearchForm')));
		console.info(serializeObject($('#auditingSearchForm'))  );
	}else{
		console.info('已审核的');	
		$('#audited_dg').datagrid('load', serializeObject($('#auditedSearchForm')));
	}
}

//根据查询条件，获取总数，不分页
function countSum(type){
	var checkFlag;
	var subitemSearchForm;
	if(type=="check"){
		checkFlag = "0";
		subitemSearchForm = serializeObject($('#auditingSearchForm'));
	}else{
		checkFlag = "1,9";
		subitemSearchForm = serializeObject($('#auditedSearchForm'));
	}
	$.ajax({
		url:'/fleet-admin/finance/auditList.do?nodeText='+nodeId+'&&rootType='+rootType+'&&checkFlag='+checkFlag,
		dataType:'json',
		data:{
			timeStart:subitemSearchForm.timeStart||"",
			timeEnd:subitemSearchForm.timeEnd||"",
			costName:subitemSearchForm.costName||"",
			businessType:subitemSearchForm.businessType||"",
			inExp:subitemSearchForm.inExp||""
		},
		success:function(count){
			var inSum = 0.0;
	    	var outSum = 0.0;
	    	$.each(count.rows,function(i,row){
	    		if('收' == row.inExp)
	    			inSum += Number(row.costMoney);
	    		else
	    			outSum += Number(row.costMoney);
	    	});
			if(type=="check"){
		    	$("#unCheckedCostText").text('收 '+ inSum.toFixed(2) +'  ;付 ' + outSum.toFixed(2));
			}else{
		    	$("#checkedCostText").text('收 '+ inSum.toFixed(2) +'  ;付 ' + outSum.toFixed(2));
			}
		},error:function(){
			$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
		}
	});
}

function clearSearch(type){
	if(type=='check'){
		$('#auditingSearchForm').form('clear');
		$('#auditing_dg').datagrid('options').queryParams={};
		$('#auditing_dg').datagrid('reload');
	}else{
		$('#auditedSearchForm').form('clear');
		$('#audited_dg').datagrid('options').queryParams={};
		$('#audited_dg').datagrid('reload');
	}
}