var business_dg;
var curDateStr;
var beforeDateStr;
var curr_time = new Date();
var before_time = curr_time;
before_time -= 30 * 24 * 3600 * 1000;
beforeDateStr = formatTime(new Date(before_time));
curDateStr = formatTime(curr_time);
var checkedNode = undefined;//左侧选中的节点，用于切换业务的查询带入
var vehicleId = "";
var contactId = "";
function zeroFormatter(value, rowData, rowIndex) { //datagrid中数据库int类型值为空显示0处理
  if (value == "") return "";
  else return value;
}

$(function() {
  initTreeStructure();//初始化树状结构
  changeBusinessType("container");//默认显示拖卡
  $('#business_dg').datagrid({//设置dg基本样式
		width: 1200,
	    height: 400,
	    fit: true,
	    border: false
	});
});
function initTreeStructure() {
  $.ajax({ //左侧树状结构加载
    url: '/fleet-admin/finance/financeGetTree.do?reqId=1,2',
    dataType: 'json',
    success: function(treeData) {
      $('#searchType').show();
      initVehicleInfo(treeData);
    }
  });
}
function doSearch(value) { //查询车辆或往来户
  $.ajax({
    url: '/fleet-admin/finance/financeGetTree.do?reqId=1,2&queryText=' + value,
    dataType: 'json',
    success: function(treeData) {
      initVehicleInfo(treeData);
      $("#vehicleTree").tree("expandAll");
      if (value == "") {
        $("#vehicleTree").tree("collapseAll");
      }
    },
    error: function() {
      $.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
    }
  });
}

//将时间format为YY-mm-dd
function formatTime(date) {
  var year = date.getFullYear();
  var month = date.getMonth() + 1;
  var day = date.getDate();
  if (month < 10) {
    month = "0" + month;
  }
  if (day < 10) {
    day = "0" + day;
  }
  return year + "-" + month + "-" + day;
}

function task(businessId) { // 打开任务窗口
  var stateObject = {};
  var title = "浏览器的地址已经改变但是页面不刷新";
  var newUrl = "/fleet-admin/webpage/van/van_task.html?businessId=" + businessId;
  history.pushState(stateObject, title, newUrl);
  $('#*.js').window('refresh', 'van_task.html?businessId=' + businessId);
  $("#vt").window('open');
  business_dg.datagrid('unselectAll');
}

//利用数据加载车辆、往来户树状结构
function initVehicleInfo(treeData) {
  $("#vehicleTree").tree({
    data: treeData,
    lines: true,
    checkbox: true,
    onlyLeafCheck: true,
    formatter: function(node) {
      var t = node.type;
      var s = node.text;
      if (s == null && node.children != null) return t += '&nbsp;<span style=\'color:blue\'>(' + '共' + node.children.length + '项' + ')</span>';
      else if(node.selfCode!=null)
			 return s+"("+node.selfCode+")";
      else return s;
    },
    onLoadSuccess: function(v, data) {
      $("#vehicleTree").tree("collapseAll");
      $("#loading_progressbar").hide();
    },
    onCheck: function(node, checked) {
      checkedNode=node;
      $("#vehicleTree").tree("select", node.target);
      goQueryTreeNode(node,checked);
    },
  });
}
//根据左侧车辆客户选中查询
function goQueryTreeNode(node,checked){ 
	/*未选中的数据取消节点checkbox的选中状态，
     * 实现原理：判断非选中的数据的样式，如果节点div样式为“tree-node”，则设置所属span的样式为未选中*/
  var checkedNodes = $("#vehicleTree").tree('getChecked');
  for (var i = 0; i < checkedNodes.length; i++) {
    var checkedNodeCheckBoxCls = checkedNodes[i].target.className;
    if (checkedNodeCheckBoxCls == "tree-node" || checkedNodeCheckBoxCls == "tree-node tree-node-last") {
      checkedNodes[i].target.childNodes[4].attributes[0].value = "tree-checkbox tree-checkbox0";
    }
  };
  if(checked){
	  var nodeText = node.text;
	  var nodeParent = $("#vehicleTree").tree("getParent",node.target);
	  var nodeRoot = $("#vehicleTree").tree("getParent",nodeParent.target);
	  /*if(nodeParent.type=="厢车"){//按厢车业务查询
		  if(document.getElementById('vanRadio').checked===false)
				$($('#vanRadio').eq(0)).prop('checked',true);
		  if(document.getElementById('vehicleNoRadio').checked===false)
				$($('#vehicleNoRadio').eq(0)).prop('checked',true);
		  $('#queryText').val(nodeText);
		  goQuery('vehicleNo');
	  }*/
	  $('#queryText').val(nodeText);
	  if(nodeRoot.text=="车辆"){//按车辆查询
		  if(document.getElementById('vehicleNoRadio').checked===false)
				$($('#vehicleNoRadio').eq(0)).prop('checked',true);  
		  goQuery('vehicleNo');
	  }
	  if(nodeParent.type=="车队"){
		  if(document.getElementById('fleetNameRadio').checked===false)
				$($('#fleetNameRadio').eq(0)).prop('checked',true);
		  goQuery('fleetName');
	  }
	  if(nodeParent.type=="客户"){
		  if(document.getElementById('clientNameRadio').checked===false)
				$($('#clientNameRadio').eq(0)).prop('checked',true);
		  goQuery('clientName');
	  }
	  if(nodeParent.type=="司机"){
		  if(document.getElementById('driverNameRadio').checked===false)
				$($('#driverNameRadio').eq(0)).prop('checked',true);
		  goQuery('driverName');
	  }
	  if(nodeParent.type=="车队+客户"){
		  $.messager.alert("提示","请选择“客户”或“车队”按钮查询");
	  }
  }
}

function isEmpty(str) {
  return str == null || str == "";
}

function getVehicleNo(row) {
  return isEmpty(row.vehicleNo) ? vehicleId: row.vehicleNo;
}

//通过判断是否自有车辆：如果是，则取司机；如果否，则取外部车队，给费用增加的时候自动选择
function getContactId(row) {
	//return isEmpty(row.clientName) ? contactId: row.clientName;
	var businessTypeSelected = $("input[name=businessType]:checked").val();//当前选择的项
	if(businessTypeSelected=="vanRadio"||businessTypeSelected=="frozenRadio"){
		return row.isDhy=="是" ? row.driverName : row.transportCompany;//厢车和冷藏的车队字段为transportCompany
	}else{
		return row.isDhy=="是" ? row.driverName : row.fleetName;
	}
}

var vehicleType = {
		'container':'container',
		'containerCarry':'container',
		'van':'van',
		'frozen':'frozenvehicle',
		'dan':'danvehicle',
		'bulk':'bulkvehicle'
};
//读取查询表单的模板，根据业务显示不同的查询
function changeBusinessType(businessType){
	var tmp = document.querySelector('#searchTable_tpl');
	if($("#searchFormTable").children.length!=0)
		$("#searchFormTable").find("tr").remove();
	document.getElementById("searchFormTable").appendChild(tmp.content.cloneNode(true));
	$("#timeStart").datebox({}).datebox("setValue",beforeDateStr);
	$("#timeEnd").datebox({}).datebox("setValue", curDateStr);
	$("#searchBtn").linkbutton({
	    iconCls: 'icon-search'   
	});
	$("#clearBtn").linkbutton({    
	    iconCls: 'icon-undo'   
	});
	$('#vehicleNoCombo').combobox({    
		valueField:'id',
		textField:'vehicleNo',
		url:'/fleet-admin/vehicle/list.do?business='+vehicleType[businessType],
		loadFilter:function(data){return data.rows;},
		filter:filterPinYin,
		onSelect:function(record){
			$('#queryText').val(record.vehicleNo);
			if(document.getElementById('vehicleNoRadio').checked===false)
				$($('#vehicleNoRadio').eq(0)).prop('checked',true);
			goQuery('vehicleNo');
			$(this).combobox('setValue','');
		}  
	});
	
	if(businessType=="container"){
		$("#selfCodeLabel").remove();
		$("#destinationLabel").remove();
		$("#endAddrLabel").remove();
	}
	if(businessType!="container"){
		$("#billNoLabel").remove();
		$("#boxNoLabel").remove();
	}
	if(businessType!="containerCarry"&&businessType!="bulk"&&businessType!="dan"){
		$("#endAddrLabel").remove();
	}
	if(businessType=="containerCarry"||businessType=="bulk"||businessType=="dan"){
		$("#destinationLabel").remove();
	}
	if(businessType=="frozen"||businessType=="bulk"||businessType=="dan"){
		$("#selfCodeLabel").remove();
	}
	if(businessType=="van"||businessType=="frozen"){
		$("#timeChange").text("出车时间：");
	}else if(businessType=="container"){
		$("#timeChange").text("装柜时间：");
	}else{
		$("#timeChange").text("发运时间：");
	}
	ChangeDgColums(businessType);
	//切换业务后判断是左侧是否有选中的节点，以便确定是否立即重新根据此节点执行查询
	if(checkedNode!=undefined){
		$("#queryText").val(checkedNode.text);
		//①取消当前选择的节点，不立即执行查询
		/*$("#vehicleTree").tree('uncheck',checkedNode.target);
		 * checkedNode=undefined;*/
		
		//②重载数据前如果不进行别的操作，会造成数据缓存，查询的结果还是最开始的结果，因此采用计时器实现
		/*$.messager.confirm('确认', '是否立即查询', function(r){
		if (r){
			goQueryTreeNode(checkedNode,'true');
		}
		});*/
		$.messager.progress({
			title:'数据查询',
			msg:'查询中，请稍等。。。'
		});
		setTimeout(function(){
			$.messager.progress('close');
			goQueryTreeNode(checkedNode,'true');
		},1000);
		
	}	
}
//查询信息提示
var messagerObj = {
		"businessType":{
			"containerRadio":"【集卡-拖卡运单】",
			"containerCarryRadio":"【集卡-带货运单】",
			"vanRadio":"【厢车运单】",
			"bulkRadio":"【散货运单】",
			"frozenRadio":"【冷藏运单】",
			"danRadio":"【危化品运单】"
		},
		"queryOption":{
			"billNo":"提单号",
			"boxNo":"箱号",
			"fleetName":"车队",
			"clientName":"客户",
			"vehicleNo":"车牌号",
			"selfCode":"自编号",
			"transportDate":"出车时间",
			"destination":"目的地",
			"endAddr":"目的地",
			"driverName":"司机",
			"businessId":"业务ID号"
		}
};
//查询
function goQuery(queryOption){
	var businessTypeSelected = $("input[name=businessType]:checked").val();//当前选择的项
	var typeRadio = $('input[name=queryRadio]:checked').val();
	queryOption = (!typeRadio)?"startTime":typeRadio;
	var msgShow = "";
	if(businessTypeSelected=="vanRadio"||businessTypeSelected=="frozenRadio"){//厢车、冷藏车查询
		$("#queryOption").attr("value", queryOption);
		$('#selectTime').val('transportDate');
		var currSearchForm = serializeObject($('#businessSearchForm'));
	    if(currSearchForm.timeEnd=="")
			currSearchForm.timeEnd = "今天";
		if(currSearchForm.queryText=="")
			currSearchForm.queryText = "全部";
	    if(currSearchForm.queryOption=="startTime"){//单纯地按时间段
	    	msgShow+="【出车时间】："+currSearchForm.timeStart+"--"+currSearchForm.timeEnd;
	    }else{//时间段+其他参数
	    	msgShow+="【出车时间】："+currSearchForm.timeStart+"--"+currSearchForm.timeEnd+"<br/>【"
				+messagerObj.queryOption[currSearchForm.queryOption]+"】："+currSearchForm.queryText;
	    	}
	}else{//其他查询
		var timeTxt = (businessTypeSelected=="containerRadio")?"装柜时间":"发运时间";
		$("#queryOption").attr("value", queryOption);
		$("#timeQueryOption").attr("value","startTime");
		var currSearchForm = serializeObject($('#businessSearchForm'));
	    if(currSearchForm.timeEnd=="")
			currSearchForm.timeEnd = "今天";
		if(currSearchForm.queryText=="")
			currSearchForm.queryText = "全部";
	    if(currSearchForm.queryOption=="startTime"){//单纯地按时间段
	    	msgShow+="【"+timeTxt+
				"】："+currSearchForm.timeStart+"--"+currSearchForm.timeEnd;
	    }else{//时间段+其他参数
	    	msgShow+="【"+timeTxt+
				"】："+currSearchForm.timeStart+"--"+currSearchForm.timeEnd+"<br/>【"
				+messagerObj.queryOption[currSearchForm.queryOption]+"】："+currSearchForm.queryText;
	    } 
	}
	$.messager.show({
    	title:'提示',
    	msg:'当前选择的查询条件为'+messagerObj.businessType[businessTypeSelected]+'：<br/>'+msgShow,
    	width:300,
    	showType:'show'
    });
    $('#business_dg').datagrid('load',serializeObject($('#businessSearchForm')));	
    console.info(serializeObject($('#businessSearchForm')));
}
function goClear(){//取消查询
	var businessTypeSelected = $("input[name=businessType]:checked").val();//当前选择的项
	if(businessTypeSelected=="vanRadio"||businessTypeSelected=="frozenRadio"){
	    $("#timeQueryOption").val('');
	    $("#selectTime").val('transportDate');
	}else{
	    $("#timeQueryOption").val('startTime');
	    $("#selectTime").val('');
	}
	$("#vehicleNoCombo").combobox('setValue','');
    $('#queryText').val('');
    $('#timeStart').datebox('setValue', beforeDateStr);
    $('#timeEnd').datebox('setValue', curDateStr);
    $('#queryOption').val('startTime');
    $('input[name="queryRadio"]:checked').removeAttr("checked");
    goQuery('startTime');
	if(checkedNode!=undefined){
		$("#vehicleTree").tree('uncheck',checkedNode.target);
		$('#vehicleTree').find('.tree-node-selected').removeClass('tree-node-selected');
		checkedNode=undefined;
	}
}
/**费用录入所需参数，通过popCostsWin打开后带入
 * 参数包括：
 * businessId：业务id，对应总单的id，运单的businessId
 * businessType:业务类型，包括container(集卡拖卡和带货),van(厢车)，bulkVehicle（散货），frozenVehicle（冷藏），danVehicle(危化)，extra(特殊费用)
 * carryType：带货类型
 * isCarry：是否带货（是1；否0）
 * vehicleId：车辆id
 * vehicleName：车牌
 * contactId：客户id 
 * contactName：客户名称
 * disableCombox：判断当前客户是否存在
 * isFormal：是否运单（1，""）
 * formalId ：运单id
 * */
function ChangeDgColums(businessType){//根据不同的业务类型切换显示不同的dg列
	//var disableCombox = !isEmpty(contactId); //如果客户id不为空，则禁用combox
	switch (businessType) {
	  case "container":
	    $('#business_dg').datagrid({
	    	title:'拖卡运单明细',
	    	url: "/fleet-admin/containerFormal/list.do?businessType=container",
	        queryParams: {
	        	queryOption:'startTime',
	        	timeQueryOption: 'startTime',
	            timeStart: beforeDateStr,
	            timeEnd:curDateStr
	        },
	        idField: 'id',
	        remoteSort: false,
	        multiSort: false,
	        pagination: true,
	        pageSize: 30,
	        pageList: [30, 40, 50, 100, 200, 400],
	        rownumbers: true,
	        sortName: 'id',
	        sortOrder: 'asc',
	       frozenColumns:
	    	   [[
	             {
	            	 field:'id',
	            	 hidden: true
	             }]],
	      columns:
	      [[
	      {
	        field: 'otherCost',
	        title: '业务费用',
	        width: 70,
	        sortable: true,
	        halign: 'center',
	        align: 'center',
	        formatter: function(val, row) {
	          return '<img src="../../css/icons/icons/money_yen.png" align="absmiddle"/>\
	            		<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips" \
	            		title="点击这里录入业务费用" \
      					onclick="popCostsWin(\'' + row.businessId + '\',\'' +
      							businessTypeMap[0] + '\' ,\'' + 
      							row.carryType + '\',\'' + 
      							0 + '\' ,\'' + 
      							getVehicleNo(row) + '\',\'' +
      							row.vehicleNoTxt + '\',\'' + 
      							getContactId(row) + '\',\'' + 
      							row.clientNameTxt + '\',\'' + 
      							'true' +'\',\'' + 
      							1 + '\' ,\'' + 
      							row.id+'\')">业务费用</a> ';
	        }
	      },
	      {
	        field: 'fleetName',
	        title: '车队',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.fleetNameTxt;
	        },
	      },
	      {
	        field: 'vehicleNo',
	        title: '车号',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.vehicleNoTxt;
	        },
	      },
	      {
	            field: 'selfCode',
	            title: '自编号',
	            width: 80,
	            sortable: true,
	            halign: 'center',
	            hidden:true
	        },
	      {
	        field: 'driverName',
	        title: '司机',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'driverTel',
	        title: '司机电话',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'clientName',
	        title: '客户',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.clientNameTxt;
	        },
	      },
	      {
	        field: 'clientEmail',
	        title: '客户邮箱',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'clientTel',
	        title: '客户手机',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'billNo',
	        title: '提单号',
	        width: 120,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'boxNo',
	        title: '箱号',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'sealNo',
	        title: '封号',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'boxType',
	        title: '箱型',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.boxType;
	        },
	      },
	      {
	        field: 'startAddr',
	        title: '装柜地点',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'startTime',
	        title: '装柜时间',
	        width: 120,
	        sortable: true,
	        halign: 'center',
	      },

	      {
	        field: 'money',
	        title: '托卡费',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },

	      {
	        field: 'whiteCon',
	        title: '白卡',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	        align: 'center',
	        hidden: true
	      },
	      {
	        field: 'waybillStatus',
	        title: '任务状态',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	        align: 'center',
	        formatter: function statusFormatter(value) {
	          if (value == "任务接收") {
	            return "<div style='font-weight:700;color:yellow;background-color:green;margin:0px;padding:0px;'>已接收</div>";
	          } else {
	            return "<div style='font-weight:700;color:red;background-color:#CCCCCC;text-decoration:line-through'>未接收</div>";
	          }
	        }
	      },
	      {
	        field: 'remark',
	        title: '备注',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'closingDate',
	        title: '截关日',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'reachTime',
	        title: '到厂时间',
	        width: 120,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'leaveTime',
	        title: '出厂时间',
	        width: 120,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'entryTime',
	        title: '进港时间',
	        width: 120,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'factoryTel',
	        title: '工厂联系电话',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        formatter: zeroFormatter,
	        hidden: true
	      },
	      {
	        field: 'ton',
	        title: '吨位',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'cube',
	        title: '体积',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'amount',
	        title: '件数',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'entryAddr',
	        title: '进港地址',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'vessel',
	        title: '船名航次',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      }, 
	      {
		    field:'businessId',
		    title:'业务ID'
		  }
	      ]]
	    });
	    break;
	  case "containerCarry":
		  $('#business_dg').datagrid({
			    title:'带货运单明细',
			    url: "/fleet-admin/containerFormal/list.do?businessType=containerCarry",
		        queryParams: {
		        	queryOption:'startTime',
		        	timeQueryOption: 'startTime',
		            timeStart: beforeDateStr,
		            timeEnd:curDateStr
		        },
		        idField: 'id',
		        remoteSort: false,
		        multiSort: false,
		        pagination: true,
		        pageSize: 30,
		        pageList: [30, 40, 50, 100, 200, 400],
		        rownumbers: true,
		        sortName: 'id',
		        sortOrder: 'asc',
		        frozenColumns:
			    	   [[
			             {
			            	 field:'id',
			            	 hidden: true
			             }]],
	      columns:
	      [[
	      {
	        field: 'otherCost',
	        title: '业务费用',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        align: 'center',
	        formatter: function(val, row) {
		          return '<img src="../../css/icons/icons/money_yen.png" align="absmiddle"/>\
		            		<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips" \
		            		title="点击这里录入业务费用" \
	      					onclick="popCostsWin(\'' + row.businessId + '\',\'' +
	      							businessTypeMap[1] + '\' ,\'' + 
	      							row.carryType + '\',\'' + 
	      							1 + '\' ,\'' + 
	      							getVehicleNo(row) + '\',\'' +
	      							row.vehicleNoTxt + '\',\'' + 
	      							getContactId(row) + '\',\'' + 
	      							row.clientNameTxt + '\',\'' + 
	      							'true' +'\',\'' + 
	      							1 + '\' ,\'' + 
	      							row.id+'\')">业务费用</a> ';
		        }
	      },
	      {
	        field: 'fleetName',
	        title: '车队',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.fleetNameTxt;
	        },
	      },
	      {
	        field: 'vehicleNo',
	        title: '车号',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.vehicleNoTxt;
	        },
	      },
	      {
	            field: 'selfCode',
	            title: '自编号',
	            width: 80,
	            sortable: true,
	            halign: 'center',
	        },
	      {
	        field: 'driverName',
	        title: '司机',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'driverTel',
	        title: '司机电话',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'clientName',
	        title: '客户',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.clientNameTxt;
	        },
	      },
	      {
	        field: 'clientEmail',
	        title: '客户邮箱',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'clientTel',
	        title: '客户电话',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'carryType',
	        title: '类型',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.carryType;
	        },
	        hidden: true
	      },
	      {
	        field: 'product',
	        title: '产品',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.product;
	        },
	        hidden: true
	      },
	      {
	        field: 'startAddr',
	        title: '始发地',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'endAddr',
	        title: '目的地',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'startTime',
	        title: '发运时间',
	        width: 120,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'endTime',
	        title: '到货时间',
	        width: 120,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'amount',
	        title: '件数',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'putType',
	        title: '装运类型',
	        width: 60,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.putType;
	        },
	      },
	      {
	        field: 'isPin',
	        title: '是否拼车',
	        width: 60,
	        halign: 'center',
	      },
	      {
	        field: 'miles',
	        title: '公里数',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'ton',
	        title: '吨位',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'carryRate',
	        title: '运价率',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'money',
	        title: '运费',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'remark',
	        title: '备注',
	        width: 150,
	        halign: 'center',
	      },

	      {
	        field: 'backFlag',
	        title: '回单回收',
	        width: 60,
	        halign: 'center',
	        /*formatter: function(value) {
		          if (value == 1) {
		            return "<div style='font-weight:700;color:yellow;background-color:green;margin:0px;padding:0px;'>回单</div>";
		          } else {
		            return "<div style='font-weight:700;color:red;background-color:#CCCCCC;text-decoration:line-through'>未回单</div>";
		          }
		    },*/
	      },
	      {
		    field:'businessId',
		    title:'业务ID'
		  }
	      ]]
	    });
	    break;
	  case "van":
		  $('#business_dg').datagrid({
			    title:'厢车运单明细',
			    url: "/fleet-admin/vanFormal/list.do",
		        queryParams: {
		        	queryOption:'startTime',
		        	selectTime: 'startTime',
		            timeStart: beforeDateStr,
		            timeEnd:curDateStr
		        },
		        idField: 'id',
		        remoteSort: false,
		        multiSort: false,
		        pagination: true,
		        pageSize: 30,
		        pageList: [30, 40, 50, 100, 200, 400],
		        rownumbers: true,
		        sortName: 'id',
		        sortOrder: 'asc',
		        frozenColumns:
			    	   [[
			             {
			            	 field:'id',
			            	 hidden: true
			             }]],
	      columns:
	      [[
	      {
	        title: '业务费用',
	        field: 'otherFee',
	        width: 100,
	        sortable: true,
	        formatter: function(val, row) {
	        	return '<img src="../../css/icons/icons/money_yen.png" align="absmiddle"/>\
        		<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips" \
        		title="点击这里录入业务费用" \
	  			onclick="popCostsWin(\'' + row.businessId + '\',\'' + 
	  			businessTypeMap[2] + '\',\'' + 
	  			'0' + '\',\'' + 
	  			'0' + '\',\'' + 
	  			row.vehicleNo + '\',\'' + 
	  			row.vehicleNoTxt + '\',\'' + 
	  			getContactId(row) + '\',\'' + 
	  			row.clientNameTxt + '\',\'' + 
	  			'true' + '\',\'' +
	  			'1' + '\',\'' +
	  			row.id + '\')">其他费用</a> ';
		        },
	      },

	      {
	        title: '任务',
	        field: 'task',
	        width: 100,
	        sortable: true,
	        formatter: function vanTask(val, row) {
	          return '<img src="../../easyui/themes/icons/tip.png" align="absmiddle"/>\
	    	            		<a class="l-btn l-btn-plain easyui-tooltips" href="javascript:void(0)" title="点击这里查看和修改任务" \
	    	            		onclick="task(\'' + row.businessId + '\')">任务</a>';
	        },
	      },
	      {
	        field: 'transportCompany',
	        title: '运输公司',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.transportCompanyTxt;
	        },
	      },
	      {
	        title: '自编号',
	        field: 'selfCode',
	        width: 60,
	        sortable: true,
	      },
	      {
	        title: '车牌号',
	        field: 'vehicleNo',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.vehicleNoTxt; //将该id值映射到文本，其中文本字段来自扩展httpContainer对象中
	        },
	        width: 100,
	        sortable: true,
	      },
	      
	      {
	        title: '司机',
	        field: 'driverName',
	        width: 100,
	        sortable: true,
	      },
	      {
	        title: '司机电话',
	        field: 'driverTel',
	        width: 100,
	        sortable: true,
	      },
	      {
	        title: '商业公司',
	        field: 'businessCompany',
	        width: 100,
	        sortable: true,
	      },
	      {
	        title: '出车日期',
	        field: 'transportDate',
	        width: 100,
	        sortable: true,
	      },
	      {
	        title: '客户名字',
	        field: 'clientName',
	        width: 100,
	        sortable: true,
	      },
	      {
	        title: '客户邮箱',
	        field: 'clientEmail',
	        width: 140,
	        sortable: true,
	        hidden: true
	      },
	      {
	        title: '出发地点',
	        field: 'startFrom',
	        width: 100,
	        sortable: true,
	        hidden: true
	      },
	      {
	        title: '装货方式',
	        field: 'isTray',
	        width: 80,
	        sortable: true,
	        hidden: true
	      },
	      {
	        title: '单驾/双驾',
	        field: 'singleDouble',
	        width: 80,
	        sortable: true,
	        hidden: true
	      },
	      {
	        title: '是否副驾',
	        field: 'assistant',
	        width: 80,
	        sortable: true,
	        align: 'center',
	        hidden: true
	      },
	      {
	        title: '实际里程',
	        field: 'realMileage',
	        width: 100,
	        sortable: true,
	        hidden: true
	      },
	      {
	        title: '实际吨数',
	        field: 'realTon',
	        width: 100,
	        sortable: true,
	        hidden: true
	      },
	      {
	        title: '实际件数',
	        field: 'realPiece',
	        width: 100,
	        sortable: true,
	        hidden: true
	      },
	      {
	        title: '产值',
	        field: 'outputValue',
	        width: 100,
	        sortable: true,
	        hidden: true
	      },
	      {
	        title: '备注',
	        field: 'remark',
	        width: 100,
	        sortable: true,
	      },
	      {
	        title: '录单日期',
	        field: 'entryDate',
	        width: 100,
	        sortable: true,
	        hidden: true
	      },
	      {
			field:'businessId',
			title:'业务ID'
	      },
	      {
		        field: 'isBack',
		        title: '回单回收',
		        width: 60,
		        halign: 'center',
		      },
	      ]]
	    });
	    break;
	  case "bulk":
		  $('#business_dg').datagrid({
			    title:'散货运单明细',
			    url: "/fleet-admin/BulkVehicleFormal/list.do",
		        queryParams: {
		        	queryOption:'startTime',
		        	timeQueryOption: 'startTime',
		            timeStart: beforeDateStr,
		            timeEnd:curDateStr
		        },
		        idField: 'id',
		        remoteSort: false,
		        multiSort: false,
		        pagination: true,
		        pageSize: 30,
		        pageList: [30, 40, 50, 100, 200, 400],
		        rownumbers: true,
		        sortName: 'id',
		        sortOrder: 'asc',
		        frozenColumns:
			    	   [[
			             {
			            	 field:'id',
			            	 hidden: true
			             }]],
	      columns:
	      [[
	      {
	        field: 'otherCost',
	        title: '业务费用',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        align: 'center',
	        formatter: function(val, row) {
	          return '<img src="../../css/icons/icons/money_yen.png" align="absmiddle"/>\
	          			<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips" \
	          			title="点击这里录入带货业务费用" \
	          			onclick="popCostsWin(\'' + row.businessId + '\',\'' + 
	          			businessTypeMap[4] + '\',\'' + 
	          			'0' + '\',\'' + 
	          			'0' + '\',\'' + 
	          			row.vehicleNo + '\',\'' + 
	          			row.vehicleNoTxt + '\',\'' + 
	          			getContactId(row) + '\',\'' + 
	          			row.clientNameTxt + '\',\'' + 
	          			'true' + '\',\'' + 
	          			'1' + '\',\'' + 
	          			row.id + '\')">业务费用</a> ';
	        }
	      },
	      {
	        field: 'checkSign',
	        title: '审核签字',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	        hidden: true,
	      },
	      {
	        field: 'fleetName',
	        title: '车队',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.fleetNameTxt;
	        },
	      },
	      {
	        field: 'vehicleNo',
	        title: '车号',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.vehicleNoTxt;
	        },
	      },
	      {
	        field: 'selfCode',
	        title: '外部车号备份',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'driverName',
	        title: '司机',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'driverTel',
	        title: '司机电话',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'clientName',
	        title: '客户',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.clientNameTxt;
	        },
	      },
	      {
	        field: 'clientEmail',
	        title: '客户邮箱',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'clientTel',
	        title: '客户电话',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'carryType',
	        title: '类型',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.carryType;
	        },
	      },
	      {
	        field: 'startAddr',
	        title: '始发地',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'endAddr',
	        title: '目的地',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'startTime',
	        title: '发运时间',
	        width: 120,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'endTime',
	        title: '到货时间',
	        width: 120,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'shortStopBox',
	        title: '数量描述',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'amount',
	        title: '件数(吨)',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'carryRate',
	        title: '运价率(收)',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'miles',
	        title: '公里数(收)',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'money',
	        title: '运费(收)',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'carryRateOut',
	        title: '运价率(付)',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'milesOut',
	        title: '公里数(付)',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'moneyOut',
	        title: '运费(付)',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'remark',
	        title: '备注',
	        width: 150,
	        halign: 'center',
	      },
	      {
	        field: 'backFlag',
	        title: '回单回收',
	        width: 50,
	        halign: 'center',
	        formatter: function(value) {
	          if (value == 1) {
	            return "<div style='font-weight:700;color:yellow;background-color:green;margin:0px;padding:0px;'>回单</div>";
	          } else {
	            return "<div style='font-weight:700;color:red;background-color:#CCCCCC;text-decoration:line-through'>未回单</div>";
	          }
	        },
	      },
	      {
			field:'businessId',
			title:'业务ID'
		  }
	      ]]
	    });
	    break;
	  case "frozen":
		  $('#business_dg').datagrid({
			    title:'冷藏运单明细',
			    url: "/fleet-admin/FrozenVehicleFormal/list.do",
		        queryParams: {
		        	queryOption:'startTime',
		        	selectTime: 'startTime',
		            timeStart: beforeDateStr,
		            timeEnd:curDateStr
		        },
		        idField: 'id',
		        remoteSort: false,
		        multiSort: false,
		        pagination: true,
		        pageSize: 30,
		        pageList: [30, 40, 50, 100, 200, 400],
		        rownumbers: true,
		        sortName: 'id',
		        sortOrder: 'asc',
		        frozenColumns:
			    	   [[
			             {
			            	 field:'id',
			            	 hidden: true
			             }]],
	      columns:
	      [[
	      {
	        title: '业务费用',
	        field: 'otherFee',
	        width: 100,
	        sortable: true,
	        formatter:
	        function(val, row) {
	        	return '<img src="../../css/icons/icons/money_yen.png" align="absmiddle"/>\
        		<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips" \
        		title="点击这里录入其他费用" \
                onclick="popCostsWin(\'' + 
                row.businessId + '\',\'' + 
                businessTypeMap[5] + '\',\'' + 
                '0' + '\',\'' + 
                '0' + '\',\'' + 
                row.vehicleNo + '\',\'' + 
                row.vehicleNoTxt + '\',\'' + 
                getContactId(row) + '\',\'' + 
                row.clientNameTxt + '\',\'' + 
                'true' + '\',\'' + 
                '1' + '\',\'' + 
                row.id + '\')">其他费用</a> ';
	        	}
	      },
	      {
	        title: '任务',
	        field: 'task',
	        width: 100,
	        sortable: true,
	        formatter: function vanTask(val, row) {
	          return '<img src="../../easyui/themes/icons/tip.png" align="absmiddle"/>\
	    		<a class="l-btn l-btn-plain easyui-tooltips" href="javascript:void(0)" title="点击这里查看和修改任务" \
	    		onclick="task(\'' + row.businessId + '\')">任务</a>';
	        },
	      },
	      {
	        title: '运输公司',
	        field: 'transportCompany',
	        width: 100,
	        sortable: true,
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.transportCompanyTxt; // 将该id值映射到文本，其中文本字段来自扩展httpContainer对象中
	        },
	      },
	      {
	        title: '车牌号',
	        field: 'vehicleNo',
	        width: 100,
	        sortable: true,
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.vehicleNoTxt; // 将该id值映射到文本，其中文本字段来自扩展httpContainer对象中
	        },
	      },
	      {
	        title: '外部车号备注',
	        field: 'externalRemark',
	        width: 100,
	        sortable: true,
	      },
	      {
	        title: '司机',
	        field: 'driverName',
	        width: 100,
	        sortable: true,
	      },
	      {
	        title: '司机电话',
	        field: 'driverTel',
	        width: 100,
	        sortable: true,
	        hidden: true
	      },
	      {
	        title: '出车日期',
	        field: 'transportDate',
	        width: 100,
	        sortable: true,
	      },
	      {
	        field: 'clientName',
	        title: '客户',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.clientNameTxt; // 将该id值映射到文本，其中文本字段来自扩展httpContainer对象中
	        },
	      },
	      {
	        title: '客户邮箱',
	        field: 'clientEmail',
	        width: 140,
	        sortable: true,
	        hidden: true
	      },
	      {
	        title: '温度要求(℃)',
	        field: 'temperature',
	        width: 100,
	        sortable: true,
	        hidden: true
	      },
	      {
	        title: '湿度要求(%RH)',
	        field: 'humidity',
	        width: 100,
	        sortable: true,
	        hidden: true
	      },
	      {
	        title: '货物描述',
	        field: 'goodsDes',
	        width: 100,
	        sortable: true,
	      },
	      {
	        title: '包装',
	        field: 'packing',
	        width: 60,
	        sortable: true,
	        hidden: true
	      },
	      {
	        title: '规格',
	        field: 'specification',
	        width: 100,
	        sortable: true,
	        hidden: true
	      },
	      {
	        title: '备注',
	        field: 'remark',
	        width: 100,
	        sortable: true,
	      },
	      {
	        title: '录单日期',
	        field: 'entryDate',
	        width: 100,
	        sortable: true,
	      },
	      {
			field:'businessId',
			title:'业务ID'
		  }
	      ]]
	    });
	    break;
	  case "dan":
		  $('#business_dg').datagrid({
			    title:'危化运单明细',
			    url: "/fleet-admin/danVehicleFormal/list.do?businessType=danVehicleCarry",
		        queryParams: {
		        	queryOption:'startTime',
		        	timeQueryOption: 'startTime',
		            timeStart: beforeDateStr,
		            timeEnd:curDateStr
		        },
		        idField: 'id',
		        remoteSort: false,
		        multiSort: false,
		        pagination: true,
		        pageSize: 30,
		        pageList: [30, 40, 50, 100, 200, 400],
		        rownumbers: true,
		        sortName: 'id',
		        sortOrder: 'asc',
		        frozenColumns:
			    	   [[
			             {
			            	 field:'id',
			            	 hidden: true
			             }]],
	      columns:
	      [[
	      {
	        field: 'otherCost',
	        title: '业务费用',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        align: 'center',
	        formatter: function(val, row) {
	          return '<img src="../../css/icons/icons/money_yen.png" align="absmiddle"/>\
	          			<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips" \
	          			title="点击这里录入带货业务费用" \
	          			onclick="popCostsWin(\'' + row.businessId + '\',\'' + 
	          			businessTypeMap[7] + '\',\'' + 
	          			'0' + '\',\'' + 
	          			'0' + '\',\'' + 
	          			row.vehicleNo + '\',\'' + 
	          			row.vehicleNoTxt + '\',\'' + 
	          			getContactId(row) + '\',\'' + 
	          			row.clientNameTxt + '\',\'' + 
	          			'true' + '\',\'' + 
	          			'1' + '\',\'' + 
	          			row.id + '\')">业务费用</a> ';
	        }
	      },
	      {
	        field: 'fleetName',
	        title: '车队',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.fleetNameTxt;
	        },
	      },
	      {
	        field: 'vehicleNo',
	        title: '车号',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.vehicleNoTxt;
	        },
	      },
	      {
	        field: 'selfCode',
	        title: '外部车号备份',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'driverName',
	        title: '司机',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'driverTel',
	        title: '司机电话',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'clientName',
	        title: '客户',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.clientNameTxt;
	        },
	      },
	      {
	        field: 'clientEmail',
	        title: '客户邮箱',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'clientTel',
	        title: '客户电话',
	        width: 100,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'carryType',
	        title: '货物类别',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        formatter: function(value, rowData, rowIndex) {
	          return rowData.carryType;
	        },
	        hidden: true
	      },
	      {
	        field: 'danRank',
	        title: '危险级别',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'product',
	        title: '货名',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'pack',
	        title: '包装',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'standard',
	        title: '规格',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'lot',
	        title: '批次',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'startAddr',
	        title: '始发地',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'endAddr',
	        title: '目的地',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'startTime',
	        title: '发运时间',
	        width: 120,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'endTime',
	        title: '到货时间',
	        width: 120,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'amount',
	        title: '数量(桶/袋)',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'cube',
	        title: '体积(立方米)-装车时',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'ton',
	        title: '重量(吨)-装车时',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'unloadCube',
	        title: '体积(立方米)-卸车时',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'unloadTon',
	        title: '重量(吨)-卸车时',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	      },
	      {
	        field: 'carryRate',
	        title: '运价率(收)',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'miles',
	        title: '公里数(收)',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'money',
	        title: '运费(收)',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'carryRateOut',
	        title: '运价率(付)',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'milesOut',
	        title: '公里数(付)',
	        width: 60,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'moneyOut',
	        title: '运费(付)',
	        width: 80,
	        sortable: true,
	        halign: 'center',
	        hidden: true
	      },
	      {
	        field: 'remark',
	        title: '备注',
	        width: 150,
	        halign: 'center',
	      },
	      {
	        field: 'backFlag',
	        title: '回单回收',
	        width: 50,
	        halign: 'center',
	        formatter: function(value) {
	          if (value == 1) {
	            return "<div style='font-weight:700;color:yellow;background-color:green;margin:0px;padding:0px;'>回单</div>";
	          } else {
	            return "<div style='font-weight:700;color:red;background-color:#CCCCCC;text-decoration:line-through'>未回单</div>";
	          }
	        },
	      },
	      {
			field:'businessId',
			title:'业务ID'
		  }
	      ]]
	    });
	    break;
	  default:
	    break;
	  }
}