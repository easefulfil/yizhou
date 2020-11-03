$(function() {
	$("#auditingPanel").panel('close');
	$("#accountPanel").panel('close');
	$("#auditedPanel").panel('close');
	/*以下设置是为实现内容自适应*/
	var centerRegionHei = $('#centerRegion').offsetParent()[0].clientHeight;
	var auditHei = centerRegionHei*0.472;
	var accountHei = centerRegionHei*0.05;
	$("#auditingPanel").height(auditHei);
	$("#accountPanel").height(accountHei);
	$("#auditedPanel").height(auditHei);
	var value = $('#loading_progressbar').progressbar('getValue');
	if (value < 100){
		value += Math.floor(Math.random() * 10);
		$('#loading_progressbar').progressbar('setValue', value);
		setTimeout(2000);
		$('#searchType').hide();
	}
	
	$.ajax({//树状结构加载
		url:'/fleet-admin/finance/financeGetTree.do?rootType=2&reqId=2',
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
			url:'/fleet-admin/finance/financeGetTree.do?reqId=2&rootType=2&&queryText='+value,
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
	    onLoadSuccess:function(v,data){
	    	$("#vehicleTree").tree("collapseAll");
	    	$("#loading_progressbar").hide();
		},
		formatter:function(node){
			 var t = node.type;
			 var s = node.text;
			 if(s==null&&node.children!=null)
				 return t;			     
			 else
				 return s;
			 },
		onCheck:function(node,checked){
			var node = $("#vehicleTree").tree("getChecked");
			for(var i = 0;i<node.length;i++){
				$("#vehicleTree").tree("select",node[i].target);
			}			
			var nodeTexts = '';
			for(var i=0; i<node.length; i++){
				if (nodeTexts != '') nodeTexts += ',';
				nodeTexts += node[i].text;
			}
			console.info(nodeTexts);
			$("#auditingPanel").panel('open');//将维修的datagrid放在panel中，如果没有选择车辆则隐藏datagrid
			showAuditingDg(nodeTexts);
			$("#accountPanel").panel('open');
			$("#auditedPanel").panel('open');
			showAuditedDg(nodeTexts);
		},		
	});
}

function showAuditingDg(nodeTexts){	
	if(nodeTexts == null || nodeTexts == "undefined"||nodeTexts == ""){ 
		$("#auditingPanel").panel('close');
		$("#accountPanel").panel('close');
		return $("#auditing_dg").datagrid('loadData', { total: 0, rows: [] });
	}
	$("#auditing_dg").datagrid({
		title : '<div style=text-align:center; vertical-align:middle; line-height:24px>待审核列表</div>',
		nowrap : true,
		striped : true,
		border : false,
		fit:true,
		fitColumns:true,
		singleSelect : false,
		url : '/fleet-admin/finance/monthList.do?nodeTexts='+nodeTexts+'&&checkFlag=0',
		idField : 'id',
		sortName : 'id',
		sortOrder : 'desc',
		remoteSort : false,
		rownumbers : true,
		pagination : true,
		toolbar : [ {text : "审核",iconCls : "icon-ok",
			handler : function() {
				checkMonthAccount();
			}
		}],
		columns : [ [ 
		              {field : 'id',title : 'id',checkbox:true},
		              {field : 'invoiceNo',title : '发票号',width : 100,sortable : true,},
		              {field: 'contactName', title: '往来户', width: 150, sortable: true,},
		              {field: 'contactType', title: '往来户类型', width: 150, sortable: true,},
		              {field : 'inTotal',title : '收',width : 100,sortable : true,},
		              {field : 'outTotal',title : '付',width : 100,sortable : true,},
		              //{field : 'businessType',title : '业务类型',width :100,sortable : true,},
		              {field : 'checkFlag',title:'审核状态',width:100,halign:'center',hidden:true},
		              {field : 'checkDate',title:'审核日期',width:100,halign:'center',hidden:true},
		              { field: 'subitem', title: '分项费用', width: 70,halign:'center',align:'center',
		                  formatter:function(val,row){
		              		return '<a href="javascript:void(0)" class="l-btn easyui-tooltips" \
		              		title="点击这里查看分项费用" onclick="popSubitemWin(\'' + row.id +'\')">分项费用</a> ';}
		                  },
			     ] ],
	});
	/*审核费用*/
	function checkMonthAccount(){
		var rows = $('#auditing_dg').datagrid('getSelections');
		if(rows.length>0){
			$.messager.confirm('提示','即将审核'+rows.length+'条费用，是否立即审核？',function(r){
				if(r){
					var ids = [];
					$.each(rows,function(i,n){
						ids.push(rows[i].id);
					});
					$.ajax({
						type:'POST',
						url: '/fleet-admin/finance/checkMonthAccount.do',
						  data: {
							  "operate":"check",
							  "ids":ids.join(',')
							  },
						success:function(result){
							  if(result=='success'){
								  $.messager.show({
				                               title : '提示',
				                               msg : rows.length+'条数据审核成功!'
				                              });
								  $("#audited_dg").datagrid("reload");
								  $("#auditing_dg").datagrid("reload");
							  }else{
								  $.messager.show({
				                               title : '提示',
				                               msg : '审核失败'
				                              });
							  }
						  },
						 error:function(){
							 $.messager.alert('提示','审核失败，系统错误','error');
						 }
					});
				}
			});
		}else{
			$.messager.alert('提示','请在“待审核”表格中勾选后点击审核！','error');
		}
	}
}
function showAuditedDg(nodeTexts){
	if(nodeTexts == null || nodeTexts == "undefined"||nodeTexts == ""){
		$("#auditedPanel").panel('close');
		$("#accountPanel").panel('close');
		return $("#audited_dg").datagrid('loadData', { total: 0, rows: [] });
	}
	$("#audited_dg").datagrid({
		title : '<div style=text-align:center; vertical-align:middle; line-height:24px>已审核列表</div>',
		nowrap : true,
		striped : true,
		border : false,
		fit : true,
		fitColumns:true,
		rownumbers : true,
		pagination : true,
		singleSelect : false,
		url : '/fleet-admin/finance/monthList.do?nodeTexts='+nodeTexts+'&&checkFlag=1',
		idField : 'id',
		sortName : 'id',
		sortOrder : 'desc',
		remoteSort : false,
		toolbar : [ {text : "驳回",iconCls : "icon-no",
			handler : function() {
				rebutMonthAccount();
			}
		}],
		columns : [ [ 
		              {field : 'id',title : 'id',checkbox:true},
		              {field : 'invoiceNo',title : '发票号',width : 100,sortable : true,},
		              {field: 'contactName', title: '往来户', width: 150, sortable: true,},
		              {field: 'contactType', title: '往来户类型', width: 150, sortable: true,},
		              {field : 'inTotal',title : '收',width : 100,sortable : true,},
		              {field : 'outTotal',title : '付',width : 100,sortable : true,},
		              //{field : 'businessType',title : '业务类型',width :100,sortable : true,},
		              {field : 'checkFlag',title:'审核状态',width:100,halign:'center',hidden:true},
		              {field : 'checkDate',title:'审核日期',width:100,halign:'center'},
		              {field: 'subitem', title: '分项费用', width: 70,halign:'center',align:'center',
		                  formatter:function(val,row){
		              		return '<a href="javascript:void(0)" class="l-btn easyui-tooltips" \
		              		title="点击这里查看分项费用" onclick="popSubitemWin(\'' + row.id +"&nodeText=" +row.contactName +"&rootType=" +row.contactType +'\')">分项费用</a> ';}
		                  },
			     ] ],
	});
	/*驳回费用*/
	function rebutMonthAccount(){
		var rows = $('#audited_dg').datagrid('getSelections');
		if(rows.length>0){
			$.messager.confirm('提示','即将驳回'+rows.length+'条费用，是否立即驳回？',function(r){
				if(r){
					var ids = [];
					$.each(rows,function(i,n){
						ids.push(rows[i].id);
					});
					$.ajax({
						type:'POST',
						url: '/fleet-admin/finance/checkMonthAccount.do',
						  data: {
							  "operate":"rebut",
							  "ids":ids.join(',')
							  },
						success:function(result){
							  if(result=='success'){
								  $.messager.show({
				                               title : '提示',
				                               msg : rows.length+'条数据驳回成功!'
				                              });
								  $("#audited_dg").datagrid("reload");
								  $("#auditing_dg").datagrid("reload");
							  }else{
								  $.messager.show({
				                               title : '提示',
				                               msg : '驳回失败'
				                              });
							  }
						  },
						 error:function(){
							 $.messager.alert('提示','驳回失败，系统错误','error');
						 }
					});
				}
			});
		}else{
			$.messager.alert('提示','请在“已审核”表格中勾选后点击驳回！','error');
		}
	}
}

function popSubitemWin(id,nodeText,rootType){
	$('#subitemWin').window('open');
	$("#subitem_dg").datagrid({
		title : '',
		nowrap : true,
		striped : true,
		border : false,
		fit : true,
		fitColumns:true,
		rownumbers : true,
		pagination : true,
		singleSelect : false,
		url : '/fleet-admin/finance/auditList.do?monthAccountId='+id+'&checkFlag=1,9',
		idField : 'id',
		sortName : 'id',
		sortOrder : 'desc',
		remoteSort : false,
		columns : [ [ 
		              {field : 'id',title : 'id',checkbox:true},
		              {field : 'happenDate',title : '发生日期',width : 100,sortable : true,},
		              //{field : 'startTime',title : '日期',width : 100,sortable : true,},
		              {field : 'vehicleNoTxt',title : '车牌号',width : 100,sortable : true,},
		              { field: 'fleetNameTxt', title: '结算单位', width: 150, sortable: true,},
		              {field : 'costName',title : '费用名称',width :100,sortable : true,},
		              {field : 'inExp',title:'收/付',width:60,halign:'center',},
		              {field : 'costMoney',title : '金额',width :100,sortable : true,},
		              //{field : 'businessId',title : '出车号（业务id）',width : 100,sortable : true,},
		              {field : 'remark',title:'备注',width:100,halign:'center',},
		              {field : 'checkFlag',title:'审核状态',width:100,halign:'center',hidden:true},
		              {field : 'monthAccountId',title:'月账单id',width:100,halign:'center',hidden:true},
			     ] ],
	});
}

/*onBeforeCollapseFun和onExpandFun函数用于在折叠左侧west面板的时候实现右侧center中的panel自适应高度和宽度*/
var centerRegionHei = $('#centerRegion').offsetParent()[0].clientHeight;
var auditHei = centerRegionHei*0.472;
var accountHei = centerRegionHei*0.05;
var oriWid = $('#auditingPanel')[0].offsetWidth;
function onBeforeCollapseFun(){
	if($('#auditingPanel').panel('options').closed == true){
		$("#auditingPanel").width(oriWid+28);
    	$("#accountPanel").width(oriWid+28);
    	$("#auditedPanel").width(oriWid+28);
    }else{
        $('#auditingPanel').panel('resize',{width:'auto'});
        $('#accountPanel').panel('resize',{width:'auto'});  
        $('#auditedPanel').panel('resize',{width:'auto'}); 
        $("#auditingPanel").height(auditHei);
    	$("#accountPanel").height(accountHei);
    	$("#auditedPanel").height(auditHei);
    }  	
}
function onExpandFun(){
	var westRegionWid = $('#westRegion').width();
	var oriWidth = $('#auditingPanel').width();
	var changeVal = oriWidth-westRegionWid;
	$('#auditingPanel').panel('resize',{width:changeVal+27});
	$('#accountPanel').panel('resize',{width:changeVal+27});
	$('#auditedPanel').panel('resize',{width:changeVal+27});
	$("#auditingPanel").height(auditHei);
	$("#accountPanel").height(accountHei);
	$("#auditedPanel").height(auditHei);
}