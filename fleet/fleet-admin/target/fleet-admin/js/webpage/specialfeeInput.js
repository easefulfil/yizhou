var nodeType = "";
var checkFlag = "";
var costs_dg;
var curDateStr;
var beforeDateStr;
var curVehicleIds;
var curContactId;
var sfForm;
var sfDialog;
var editRow = undefined;//行编辑标志
var inExp = [{inExp:'收',name:'收'},{inExp:'付',name:'付'}];
var curr_time = new Date();
var before_time = curr_time;
before_time -= 30 * 24 * 3600 * 1000;
beforeDateStr = formatTime(new Date(before_time));
curDateStr = formatTime(curr_time);
var checkedNodes = [];
var queryOption = "";
//扩展验证功能
function extendValidator() {
    $.extend($.fn.validatebox.defaults.rules, {
        costValidate: {
            validator : function (value) {
                //return /^\-{0,1}[0-9]{1,}$/.test(value);
            	return /^[0-9]+([.][0-9]{1,2}){0,1}$/.test(value);
                //test函数返回一个布尔值，用于指示在所搜索的字符串中是否存在正则表达式模式对应的匹配
            },
            message : '费用请输入整数或小数（最多两位小数）'
        },
        dateValidate: {
            validator : function (value) {
                return /((^((1[8-9]\d{2})|([2-9]\d{3}))([-\/\._])(10|12|0?[13578])([-\/\._])(3[01]|[12][0-9]|0?[1-9])$)|(^((1[8-9]\d{2})|([2-9]\d{3}))([-\/\._])(11|0?[469])([-\/\._])(30|[12][0-9]|0?[1-9])$)|(^((1[8-9]\d{2})|([2-9]\d{3}))([-\/\._])(0?2)([-\/\._])(2[0-8]|1[0-9]|0?[1-9])$)|(^([2468][048]00)([-\/\._])(0?2)([-\/\._])(29)$)|(^([3579][26]00)([-\/\._])(0?2)([-\/\._])(29)$)|(^([1][89][0][48])([-\/\._])(0?2)([-\/\._])(29)$)|(^([2-9][0-9][0][48])([-\/\._])(0?2)([-\/\._])(29)$)|(^([1][89][2468][048])([-\/\._])(0?2)([-\/\._])(29)$)|(^([2-9][0-9][2468][048])([-\/\._])(0?2)([-\/\._])(29)$)|(^([1][89][13579][26])([-\/\._])(0?2)([-\/\._])(29)$)|(^([2-9][0-9][13579][26])([-\/\._])(0?2)([-\/\._])(29)$))/ig.test(value);
            },
            message : '请输入正确的日期'
        }
    });
}
//数组去重
Array.prototype.unique = function()
{
	this.sort();
	var re=[this[0]];
	for(var i = 1; i < this.length; i++)
	{
		if( this[i] !== re[re.length-1])
		{
			re.push(this[i]);
		}
	}
	return re;
};

function showMessage(msg) {
    $.messager.show({
        title : '提示',
        msg : msg
    });
}

$(function () {
    //扩展验证功能
    extendValidator();
    //初始化树状结构
    sfForm = $('#sfForm').form();
    sfDialog = $('#sfDialog').show().dialog({
        modal : true,
        title : '特殊费用',
        minimizable:true,
        maximizable:true,
        buttons : [ {
            text : '确定',
            iconCls : 'icon-save',
            plain : true,
            handler : function() {
                var isValid = $("#sfForm").form("validate");
                if (!isValid) {
                    showMessage('输入的格式不正确');
                    return;
                }
                var inserted = serializeObject($('#sfForm'));
                var vehicleIds = [];
                if (inserted.vehicleId == null || inserted.vehicleId == "") {
//                    showMessage('输入的车牌号不正确');
//                    return;
                	vehicleIds = [-1];
                }else
                	vehicleIds = inserted.vehicleId.split(",");
                
                var insertedArr = [];
                for (var i = 0; i < vehicleIds.length; i++) {
                    var x = JSON.parse(JSON.stringify(inserted));
                    x.vehicleId = vehicleIds[i];
                    x.businessType = 'extra';
                    x.checkFlag = '0';
                    insertedArr.push(x);
                }
                var insertedStr=JSON.stringify(insertedArr);
                var effectRow = new Object();
                effectRow["inserted"] = insertedStr;
                $.post("/fleet-admin/costs/save.do", effectRow, function(data) {
                    if(data=='success'){
                        $('#costs_dg').datagrid('reload');
                        showMessage('保存成功');
                    } else {
                        showMessage('保存失败');
                    }
                }, "JSON").error(function() {
                    showMessage('保存失败');
                });
                fee_endEdit();
                $('#sfDialog').show().dialog('close');
            }
        } ,{
            text:'取消',
            iconCls :'icon-no',
            plain : true,
            handler:function(){
                $('#sfDialog').show().dialog('close');
                costs_dg.datagrid('unselectAll');//确保能够双击行编辑，与双击行中selectRow配合使用
            }
        }]
    }).dialog('close');
    initTreeStructure();
    initDataGrid();
});

function fee_endEdit() {
    var rows = costs_dg.datagrid('getRows');
    for (var i = 0; i < rows.length; i++) {
        costs_dg.datagrid('endEdit', i);
    }
}

function initTreeStructure() {
    $.ajax({//树状结构加载
        url:'/fleet-admin/finance/financeGetTree.do?reqId=1,2',
        dataType:'json',
        success:function(treeData){
            $('#searchType').show();
            initVehicleInfo(treeData);
        },error:function(){
			$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
		}
    });
}

function statusFormatter(value){
    if(value==0){
    	return "<div style='font-weight:700;color:red;background-color:#CCCCCC;text-decoration:line-through'>未审核</div>";
    }else{
    	return "<div style='font-weight:700;color:yellow;background-color:green;margin:0px;padding:0px;'>已审核</div>";   
    }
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

//初始化DataGrid数据
function initDataGrid() {
    initTimeControl(beforeDateStr, curDateStr);
    costs_dg = $("#costs_dg").datagrid({
        title: '特殊费用录入',
        width: 1200,
        height: 400,
        fit:true,
        border:false,
        method: "get",
        url: "/fleet-admin/costs/specialFeeList.do",
        idField: 'id',
        remoteSort: false,
        multiSort: false,
        pagination: true,
        pageSize: 30,
        pageList: [30, 40, 50, 100, 200, 400],
        rownumbers: true,
        sortName: 'id',
        sortOrder: 'desc',
        queryParams:{
            timeStart:beforeDateStr,
            timeEnd:curDateStr
        },
        rownumbers:true,
        sortName : 'id',
        sortOrder : 'desc',
        extEditing: false,
        frozenColumns: [[
            { field: 'id', hidden:true},
            { field: 'businessId', title: '业务号', width: 100, sortable: true ,hidden:true
            }
        ]],
        columns: [[
            { field: 'fleetName', title: '结算单位', width: 150, sortable: true,halign:'center',
                formatter : function(value, rowData, rowIndex) {
                    if (rowData.fleetNameTxt) {
                        return rowData.fleetNameTxt;
                    }
                    return "";
                },
                editor : {
                    type:'combobox',
                    options:{
                        panelHeight:300,
                        valueField:'id',
                        textField:'cname',
                        url:'/fleet-admin/contact/getContactCombox.do?type=车队,司机,往来户',//%2B是避免“+”号被处理为空
                        editable:true,
                        required : true,
                        filter:filterPinYin
                    }
                }
            },
            { field: 'vehicleId', title: '车牌号', width: 100, sortable: true ,formatter : function(value, rowData, rowIndex) {
                return rowData.vehicleNoTxt;
            }
            },
            { field: 'chargeName', title: '负责人', width: 60, sortable: true,halign:'center',hidden:true,
                editor : {
                    type : 'combobox',
                    options:{
                        valueField:'chargeName',
                        textField:'chargeName',
                        required : false
                    }
                }
            },
            { field:'inExp',title:'选择收付',width:60,halign:'center',
                formatter:function(value){
                    for(var i=0; i<inExp.length; i++){
                        if (inExp[i].inExp == value) return inExp[i].name;
                    }
                    return value;
                },
                editor : {type : 'combobox',options : {valueField:'inExp',
                    textField:'name',
                    panelHeight:"auto",
                    data:inExp,
                    editable:false,
                    required:true}}
            },
            { field:'costName',title:'费用名称',width:80,halign:'center',
                formatter : function(value, rowData, rowIndex) {
                    return rowData.costName;
                },
                editor:{
                    type:'combobox',
                    options:{
                        panelHeight:"300",
                        valueField:'text',
                        textField:'text',
                        url:'/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=101',
                        editable:true,
                        filter : filterPinYin,
                    }
                }

            },
            { field: 'costMoney', title: '费用金额', width: 100, sortable: true,halign:'center',editor : {type : 'numberbox',options : {required : true,precision:'2'}} },
            { field:'happenDate',title:'发生日期',width:80,halign:'center',sortable: true,editor : {type : 'datebox',options:{required:true} } },
            { field:'remark',title:'备注',width:100,halign:'center',editor : {type : 'text',options : {required : true}} },
            { field:'checkFlag',title:'审核',width:50,halign:'center',formatter:statusFormatter,/*editor:{type:'checkbox',options:{on:'1',off:'0'}}*/ },
            { field:'verificat',title:'核销',width:60,halign:'center',editor : {type : 'text',options : {required : false}},hidden:true },
            { field:'isCarry',title:'是否带货费',width:60,halign:'center',editor : {type : 'text',options : {required : false}},hidden:true }
        ]],
        toolbar : [{
            text:'增加',
            iconCls:'icon-add',
            handler:function(){
                fee_add();
            }
        },'-',{
            text:'删除',
            iconCls:'icon-remove',
            handler:function(){
                fee_remove();
            }

        },'-',{
            text:'修改',
            iconCls:'icon-edit',
            handler:function(){
                fee_edit();
            }
        },'-',{
            text:'保存',
            iconCls:'icon-save',
            handler:function(){
                fee_endEdit();
                fee_save();
            }
        },'-',{
            text:'取消',
            iconCls:'icon-redo',
            handler:function(){
                editRow = undefined;
                costs_dg.datagrid('rejectChanges');
                costs_dg.datagrid('unselectAll');
            }
        },'-',{
            text:'<b><span style="color:red">当前条件下特殊费用合计：</span>'+
                '<label id="sumCostText" style="color:red;"></label></b>',
        }],
        onDblClickRow : function(rowIndex, rowData) {//单击编辑行
        	if (rowData.checkFlag == '1'||rowData.checkFlag == '9') {
				$.messager.show({
					title : '警告',
					msg : '不允许编辑已审核的费用'
				});
				return;
			}
            if (editRow != undefined) {
                costs_dg.datagrid('endEdit', editRow);
            }
            if (editRow == undefined) {
                costs_dg.datagrid('beginEdit', rowIndex);
                editRow = rowIndex;
                costs_dg.datagrid('selectRow',editRow);
            }
            if (eval(disableCombox)) {
                costs_dg.datagrid('getEditor', {index:0,field:"fleetName"}).target.combobox('disable');
            }
        },
        onAfterEdit : function() {
            fee_save();
            costs_dg.datagrid("acceptChanges");//编辑完后切换行自动保存
            costs_dg.datagrid("unselectRow", editRow);
            editRow = undefined;
        },
        onLoadSuccess:function(){countSum();},
        enableHeaderClickMenu: false,        //此属性开启表头列名称右侧那个箭头形状的鼠标左键点击菜单
        enableHeaderContextMenu: false,      //此属性开启表头列名称右键点击菜单
        enableRowContextMenu: false,          //表格右键菜单
        extEditing: false,//触发 beginEdit 事件后，是否构建仿 ext-grid-rowediting 行编辑的“保存”和“取消”按钮面板
        rowTooltip: false,//显示行信息
        singleEditing: true,//同时只允许编辑一行
    });
}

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

//查询按钮点击事件
function goQuery() {
    $('#costs_dg').datagrid('load',serializeObject($('#costsSearchForm')));	
    console.info(serializeObject($('#costsSearchForm')));
}
//取消查询
function goClear(){
	$("#queryOption").val("");
	$("#queryText").val("");	
	//$('#vehicleTree').find('.tree-checkbox tree-checkbox1').removeClass('tree-checkbox tree-checkbox1');
	//取消勾选
	var currChecked = $('#vehicleTree').tree("getChecked");
	if(currChecked.length!=0){
		for(var i=0;i<currChecked.length;i++){
			var eachNode = $('#vehicleTree').tree('find', currChecked[i].id);
			$('#vehicleTree').tree('uncheck', eachNode.target);
		}
	}
	$('#vehicleTree').find('.tree-node-selected').removeClass('tree-node-selected');
	$('#costsSearchForm').form('clear');
	initTimeControl(beforeDateStr, curDateStr);
	goQuery();
}

//根据查询条件，获取总数，不分页
function countSum(){
	var costsSearchForm = serializeObject($('#costsSearchForm'));;
	$.ajax({
		url:"/fleet-admin/costs/specialFeeList.do",
		dataType:'json',
		data:{
			queryOption:costsSearchForm.queryOption||"",
			queryText:costsSearchForm.queryText||"",
			timeStart:costsSearchForm.timeStart||"",
			timeEnd:costsSearchForm.timeEnd||"",
			costName:costsSearchForm.costName||"",
			inExp:costsSearchForm.inExp||""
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
		    	$("#sumCostText").text('收 '+ inSum.toFixed(2) +'  ;付 ' + outSum.toFixed(2));
		},error:function(){
			$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
		}
	});
}

//利用数据加载车辆树状结构
function initVehicleInfo(treeData){
    $("#vehicleTree").tree({
        data:treeData,
        lines:true,
        checkbox:true,
        onlyLeafCheck:false,
        formatter:function(node){
            var t = node.type;
            var s = node.text;
            if(s==null&&node.children!=null)
                return t += '&nbsp;<span style=\'color:blue\'>(' +'共'+ node.children.length+'项' + ')</span>';
            else if(node.selfCode!=null)
   			 	return s+"("+node.selfCode+")";
            else
                return s;
        },
        onLoadSuccess:function(v,data){
            $("#vehicleTree").tree("collapseAll");
            $("#loading_progressbar").hide();
            //车辆多选，客户单选
            var clientRoot = $("#vehicleTree").tree("getRoots")[1];
            clientRoot.target.childNodes[2].attributes[0].value="";
            for(var i = 0;i<clientRoot.children.length;i++){
                clientRoot.children[i].target.childNodes[3].attributes[0].value="";
            }
        },
        onCheck:function(node,checked){
        	checkedNodes.push(node);
            $("#vehicleTree").tree("select",node.target);
            setQueryOpt(node,checked);
        }
    });
}

function fee_add() {//一次只能增加一项
    sfDialog.dialog('open');
    sfForm.form('clear');
    $("#inExpCombo").combobox("setValue","付");//默认新增为付
}

function fee_edit(){
    var rows = costs_dg.datagrid('getSelections');
    if (rows.length == 1) {
        if (rows[0].checkFlag == '1'||rows[0].checkFlag == '9') {
            $.messager.show({
                title : '警告',
                msg : '不允许修改已审核的费用'
            });
            return;
        }
        if (editRow != undefined) {
            $('#costs_dg').datagrid('endEdit', editRow);
        }
        if (editRow == undefined) {
            var index =costs_dg.datagrid('getRowIndex', rows[0]);
            costs_dg.datagrid('beginEdit', index);
            editRow = index;
        }
    }
}

function fee_remove(){
    var rows = $('#costs_dg').datagrid('getSelections');//获得选中项
    if(rows.length>0){
        $.messager.confirm('请确认','您确定要删除当前选择的所有项吗？',function(b){
            if(b){
                var ids=[];
                for(var i=0;i<rows.length;i++){
                    if (rows[i].checkFlag == '1'||rows[i].checkFlag == '9') {
                        $.messager.show({
                            title : '警告',
                            msg : '不允许删除已审核的费用'
                        });
                        return;
                    }
                    ids.push(rows[i].id);
                }
                $.ajax({
                    url : '/fleet-admin/costs/delete.do',
                    data : {ids : ids.join(',')},
                    dataType : 'json',
                    success : function(r) {
                        $('#costs_dg').datagrid('load');
                        $('#costs_dg').datagrid('unselectAll');
                        $.messager.show({
                            title : '提示',
                            msg : '删除成功'
                        });
                        editRow =undefined;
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

function fee_save(){
    var changeRows=costs_dg.datagrid('getChanges');
    for(var i=0;i<changeRows.length;i++)
        if(isEmptyObject(changeRows[i]))
        {
            $.messager.show({
                title : '警告',
                msg : '存在不合法输入'
            });
            return;
        }

    if (changeRows.length) {
        var updated = costs_dg.datagrid('getChanges', "updated");
        var effectRow = new Object();
        if (updated.length) {
            effectRow["updated"] = JSON.stringify(updated);
        }
        $.post("/fleet-admin/costs/save.do", effectRow, function(data) {
            if(data=='success'){
                $('#costs_dg').datagrid('reload');
                editRow=undefined;
                $.messager.show({
                    title : '提示',
                    msg : '保存成功'
                });
            }
        }, "JSON").error(function() {
            //editRow=undefined;
            $.messager.show({
                title : '提示',
                msg : '保存失败'
            });
        });
    }
}

/**
 * 处理checkbox选中的状态控制，即往来户单选，车辆多选
 * @param checkedNode tree中选择的节点数组
 * @return boolean 选中的是车辆还是客户
 */
function handleCheckboxSelectState(checkedNode) {
    var isClient = false;
    var clientNode = [];//选中的是客户
    var vehicleNode = [];//选中的是车辆，分开处理
    var parentVehicleNodes = [];//车辆叶子节点的父节点
    for(var i = 0;i<checkedNode.length;i++){
        var parent = $("#vehicleTree").tree("getParent",checkedNode[i].target);
        if (parent != null) {
            var grandParent = $("#vehicleTree").tree("getParent", parent.target);
            if (grandParent != null) {//选择的是往来户
                if (grandParent.iconCls != "icon-lorryadd") {
                    var checkedNodeCheckBoxCls = checkedNode[i].target.className;
                    //判断当前节点不是当前选择的节点
                    if (checkedNodeCheckBoxCls == "tree-node" || checkedNodeCheckBoxCls == "tree-node tree-node-last") {
                        checkedNode[i].target.childNodes[4].attributes[0].value = "tree-checkbox tree-checkbox0";
                    } else {
                        isClient = true;
                        clientNode.push(checkedNode[i]);
                    }
                } else {
                    vehicleNode.push(checkedNode[i]);
                }
            } else {
                parentVehicleNodes.push(checkedNode[i]);
            }
        }
    }
    if (clientNode.length > 0) {
        for (var i = 0; i < vehicleNode.length; i++) {
            vehicleNode[i].target.childNodes[4].attributes[0].value = "tree-checkbox tree-checkbox0";
        }
        if (vehicleNode.length > 0) {
            for (var i = 0; i < parentVehicleNodes.length; i++) {
                var parent = parentVehicleNodes[i];
                parent.target.childNodes[3].attributes[0].value = "tree-checkbox tree-checkbox0";
            }
            if (parentVehicleNodes.length > 0) {
                var grandParent = $("#vehicleTree").tree("getParent", parentVehicleNodes[0].target);
                if (grandParent != null) {
                    grandParent.target.childNodes[2].attributes[0].value = "tree-checkbox tree-checkbox0";
                }
            }
        }
    }
    return isClient;
}

//初始化装柜时间等控件
function initTimeControl(startTime, endTime) {
    $("#timeStart").datebox("setValue",startTime);
    $("#timeEnd").datebox("setValue",endTime);
}

//nodeType:clientName或者是vehicleNo
function setQueryOpt(node,checked){
    curVehicleIds = "";
    curContactId = "";
    /*未选中的数据取消节点checkbox的选中状态，
     * 实现原理：判断非选中的数据的样式，如果节点div样式为“tree-node”，则设置所属span的样式为未选中*/
    var checkedNode = $("#vehicleTree").tree('getChecked');
    var isClient = handleCheckboxSelectState(checkedNode);
    checkedNode = $("#vehicleTree").tree('getChecked');
    var vehicleIds = "";
    var contactId = "";
    if (!isClient) {
        for (var i = 0; i < checkedNode.length; i++) {
            var curnode = checkedNode[i];
            if (curnode.iconCls == "icon-search") {
                vehicleIds += (curnode.id + ",");
            }
        }
        if (vehicleIds != "")
            vehicleIds = vehicleIds.substring(0,vehicleIds.length - 1);
    } else {
        contactId += checkedNode[0].id;
    }
/*
 * 勾选不同类型，触发不同的筛选查询*/   
    var nodeText = node.text;
	var nodeStrTemp = [];
    if(checked){//选中的时候触发
  	  if(!isClient){//按车辆查询
  		//如果选中父节点，则取其下面的所有子节点
  		if($("#vehicleTree").tree("isLeaf",node.target)==false){
  			if(node.text=="车辆"){//“车辆”根节点
  				for(var i=0;i<node.children.length;i++){
  					for(var j=0;j<node.children[i].children.length;j++){
  						checkedNodes.push(node.children[i].children[j]);
  					}
  				}
  			}else{
  				for(var i=0;i<node.children.length;i++){
  	  				checkedNodes.push(node.children[i]);
  	  			}
  			}  			
  		}
  		//总的选中的节点
  		for(var i=0;i<checkedNodes.length;i++){
  	  		nodeStrTemp.push(checkedNodes[i].text);
  	  	}
  		var nodeStr = nodeStrTemp.unique();
  		nodeStr = $.grep(nodeStr, function(n) {return $.trim(n).length > 0;});//移除空值  	    
  		var queryText = nodeStr.join(",");	  
    	$('#queryText').val(queryText);
    	$('#queryOption').val('vehicle');
  		goQuery();	  
  	  }
  	  else{//按往来户查询
  		  checkedNodes.length=0;//清空已选项，避免二次查询累加
  		  $('#queryText').val(nodeText);
  		  $('#queryOption').val('contact');
  		  goQuery();
  	  }
    }else{//不选中的时候触发
    	checkedNodes = $("#vehicleTree").tree("getChecked");
    	if(!isClient){//按车辆查询
      		for(var i=0;i<checkedNodes.length;i++){
      	  		nodeStrTemp.push(checkedNodes[i].text);
      	  	}
      		var nodeStr = nodeStrTemp.unique();
      		nodeStr = $.grep(nodeStr, function(n) {return $.trim(n).length > 0;});//移除空值
      		var queryText = nodeStr.join(",");	  
        	$('#queryText').val(queryText);
        	$('#queryOption').val('vehicle');
      		goQuery();  
      	  }
      	else{
      		$('#queryText').val(nodeText);
      		$('#queryOption').val('contact');
      		goQuery();
      	}
    }
}