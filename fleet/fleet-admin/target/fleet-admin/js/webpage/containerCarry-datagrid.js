var containerCarry_dg;
var editRow2 = undefined;
var backFlagData = [];
for(var i=1;i<=12;i++){
	backFlagData.push({"text":i+"月"});
}
$(function() {
    containerCarry_dg = $("#containerCarry_dg").datagrid({
        title: '带货总单',
        width: 1200,
        height: 400,
        fit: true,
        border: false,
        method: "get",
        url: "/fleet-admin/container/list.do?businessType=containerCarry",
        queryParams: {
            queryOption: 'startTime',
            startTime: $('#carryTime').datebox('getValue')
        },
        idField: 'id',
        remoteSort: false,
        multiSort: true,
        pagination: true,
        pageSize: 30,
        //每页显示10条
        pageList: [30, 40, 50, 100, 200, 400],
        //选择每页显示条数
        sortName: 'id',
        sortOrder: 'asc',
        //按业务号递增排序
        pagination: true,
        rownumbers: true,
//        onBeginEdit: function(rowIndex, rowData) {
//            var fleetNameValue = rowData.fleetNameTxt;
//            if (fleetNameValue == undefined) {
//                fleetNameValue = "一洲车队";
//            }
//            $.ajax({
//                url: ' /fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=集卡&fleetName=' + fleetNameValue,
//                dataType: 'json',
//                success: function(data) {
//                    var target = containerCarry_dg.datagrid('getEditor', {
//                        'index': rowIndex,
//                        'field': 'vehicleNo'
//                    }).target;
//                    target.combobox('loadData', data);
//                },error:function(){
//    				$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
//    			}
//            });
//        },
        toolbar: "#containerCarry_tb",
        frozenColumns: [[
        {field:'checkbox',checkbox:true},
        {field: 'id',title:'id'},
        {
            field: 'checkSign',
            title: '审核签字',
            width: 60,
            sortable: true,
            halign: 'center',
            hidden: true,
        },
        ]],
        columns: [[
{
    field: 'fleetName',
    title: '车队',
    width: 100,
    sortable: true,
    halign: 'center',
    formatter: function(value, rowData, rowIndex) {
        return rowData.fleetNameTxt;
    },
    editor: {
        type: 'combobox',
        options: {
            panelHeight: 300,
            valueField: 'id',
            textField: 'cname',
            url: '/fleet-admin/contact/getContactCombox.do?type=车队&businessType=集卡',
            //%2B是避免“+”号被处理为空
            editable: true,
            required: false,
            filter: filterPinYin,
            onSelect: function(rec) {
                var tempIndex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
                var ed = containerCarry_dg.datagrid('getEditor', {
                    index: tempIndex,
                    field: 'fleetName'
                });
                if (ed.target.combobox('getValue') == "外部车队") {
                    containerCarry_dg.datagrid('unselectAll');
                    containerCarry_dg.datagrid('selectRow', tempIndex);
                    var row = containerCarry_dg.datagrid('getSelected');
                    openOtherFleetDialog(containerCarry_dg, row, tempIndex);
                }
            	
				//设置默认的车队名
				if(rec == undefined)
					fleetName = '一洲车队';
				else
					fleetName =rec.cname;


                $.ajax({
                    url: ' /fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=集卡&fleetName=' + fleetName,
                    dataType: 'json',
                    success: function(data) {
                    	var temp;
                    	temp = containerCarry_dg.datagrid('getEditor', {
                            'index': tempIndex,
                            'field': 'selfCode'
                        }).target;
                    	if(temp == '' || temp == '0'){
                    		temp.val('');
                    	}
                    	
                    	temp = containerCarry_dg.datagrid('getEditor', {
                            'index': tempIndex,
                            'field': 'driverName'
                        }).target;
                        if(temp == '' || temp == '0'){
                    		temp.val('');
                    	}
                        
                        temp = containerCarry_dg.datagrid('getEditor', {
                            'index': tempIndex,
                            'field': 'driverTel'
                        }).target;
                        if(temp == '' || temp == '0'){
                    		temp.val('');
                    	}
                        var target = containerCarry_dg.datagrid('getEditor', {
                            'index': tempIndex,
                            'field': 'vehicleNo'
                        }).target;
                        target.combobox('clear');
                        target.combobox('loadData', data);
                    },error:function(){
        				$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
        			}
                });
            }
        }
    }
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
    editor: {
        type: 'combobox',
        options: {
            panelHeight: "300",
            valueField: 'id',
            textField: 'vehicleNo',
            url: '/fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=重型半挂车',
            required: false,
            filter : filterPinYin,
            onShowPanel : function() {
			 	var tempIndex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
			 	var target = containerCarry_dg.datagrid('getEditor', {
							'index' : tempIndex,
							'field' : 'fleetName'
						}).target;
				var getFleetName = target.combobox('getText');
				$(this).combobox('reload', ' /fleet-admin/vehicle/getVehicleNoCombox.do?vehicleType=集卡&fleetName=' + getFleetName);
			},
            onSelect: function(rec) { //选择车号的时候关联司机及司机手机号
                var tempIndex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
                var selfCodeTarget = containerCarry_dg.datagrid('getEditor', {
                    'index': tempIndex,
                    'field': 'selfCode'
                }).target;
                if (rec == undefined) {
                    selfCodeTarget.val('');
                } else {
                    selfCodeTarget.val(rec.selfCode);
                }

                var driverNameTarget = containerCarry_dg.datagrid('getEditor', {
                    'index': tempIndex,
                    'field': 'driverName'
                }).target;
                //if(driverNameTarget.val() == '' || driverNameTarget.val() == '0'){
                    if (rec == undefined) {
                        driverNameTarget.val('');
                    } else {
                        driverNameTarget.val(rec.driver);
                    }
                //}
                var driverTelTarget = containerCarry_dg.datagrid('getEditor', {
                    'index': tempIndex,
                    'field': 'driverTel'
                }).target;
                //if(driverTelTarget.val() == '' || driverTelTarget.val() == '0'){
                    if (rec == undefined) {
                        driverTelTarget.val('');
                    } else {
                        driverTelTarget.val(rec.driverTel);
                    }
                //}
            },
        }
    }
},
{
    field: 'selfCode',
    title: '自编号',
    width: 80,
    sortable: true,
    halign: 'center',
    editor: {
        type: 'text',
    }
},
{
    field: 'driverName',
    title: '司机',
    width: 80,
    sortable: true,
    halign: 'center',
    editor: {
        type: 'text',
    }
},
{
    field: 'driverTel',
    title: '司机电话',
    width: 100,
    sortable: true,
    halign: 'center',
    editor: {
        type: 'text',
    }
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
            editor: {
                type: 'combobox',
                options: {
                    panelHeight: 300,
                    panelWidth: 150,
                    valueField: 'id',
                    textField: 'cname',
                    url: '/fleet-admin/contact/getContactCombox.do?type=客户&businessType=集卡',
                    editable: true,
                    required: false,
                    filter: filterPinYin,
                    onSelect: function(rec) {
                        var rindex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
                        var clientEmailTarget = containerCarry_dg.datagrid('getEditor', {
                            'index': rindex,
                            'field': 'clientEmail'
                        }).target;
                        if (rec == undefined) {
                            clientEmailTarget.val('');
                        } else {
                            clientEmailTarget.val(rec.email);
                        }
                        var clientTelTarget = containerCarry_dg.datagrid('getEditor', {
                            'index': rindex,
                            'field': 'clientTel'
                        }).target;
                        if (rec == undefined) {
                            clientTelTarget.val('');
                        } else {
                            clientTelTarget.val(rec.tel);
                        }
                    },
                }
            }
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
            editor: {
                type: 'combobox',
                options: {
                    panelHeight: "auto",
                    valueField: 'text',
                    textField: 'text',
                    url: '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=306',
                    editable: false,
                    missingMessage: '请填写带货类型',
                    required: true
                }
            }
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
            editor: {
                type: 'combobox',
                options: {
                    panelHeight: "auto",
                    valueField: 'text',
                    textField: 'text',
                    url: '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=312',
                    onShowPanel: function() {
                        $(this).combobox("options").data.push({
                            "id": "",
                            "name": ""
                        });
                    },
                    editable: true
                }
            }
        },
        {
            field: 'startAddr',
            title: '始发地',
            width: 60,
            sortable: true,
            halign: 'center',
            editor: {
                type: 'combobox',
                options: {
                    valueField: 'startAddr',
                    textField: 'startAddr',
                    url: '/fleet-admin/mileage/getAddrCombobox.do?businessType=集卡',
                    onShowPanel: function() {
                        $(this).combobox('setValue', '');
                    },
                    onSelect: function(rec) {
                        var tempIndex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
                        $.ajax({
                            url: ' /fleet-admin/mileage/getEndAddrCombox.do?businessType=集卡&startAddr=' + rec.startAddr,
                            dataType: 'json',
                            success: function(data) {
                                var target = containerCarry_dg.datagrid('getEditor', {
                                    'index': tempIndex,
                                    'field': 'endAddr'
                                }).target;
                                target.combobox('clear');
                                target.combobox('loadData', data);
                            },error:function(){
                				$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
                			}
                        });
                    },
                }
            }
        },
        {
            field: 'endAddr',
            title: '目的地',
            width: 60,
            sortable: true,
            halign: 'center',
            editor: {
                type: 'combobox',
                options: {
                    valueField: 'endAddr',
                    textField: 'endAddr',
                    filter: filterPinYin,
                    onShowPanel : function() {
					 	var tempIndex = $(this).closest('.datagrid-row').attr('datagrid-row-index');
					 	var target = containerCarry_dg.datagrid('getEditor', {
									'index' : tempIndex,
									'field' : 'startAddr'
								}).target;
						var getStartAddr = target.combobox('getText');
						if(getStartAddr=="")
							$.messager.alert('操作提示', '请先选择始发地！', 'error');
						else
							$(this).combobox('reload', '/fleet-admin/mileage/getEndAddrCombox.do?businessType=集卡&startAddr=' + getStartAddr);
					},
                }
            }
        },
        {
            field: 'startTime',
            title: '发运时间',
            width: 120,
            sortable: true,
            halign: 'center',
            editor: {
                type: 'datetimebox',
                options: {
                    editable: false,
                    required: false
                }
            }
        },
        {
            field: 'endTime',
            title: '到货时间',
            width: 120,
            sortable: true,
            halign: 'center',
            editor: {
                type: 'datetimebox',
                options: {
                    editable: false,
                    required: false
                }
            }
        },
        {
            field: 'amount',
            title: '件数(吨)',
            width: 60,
            sortable: true,
            halign: 'center',
            editor: {
                type: 'text'
            }
        },
        {
            field: 'putType',
            title: '装运类型',
            width: 60,
            halign: 'center',
            formatter: function(value, rowData, rowIndex) {
                return rowData.putType;
            },
            editor: {
                type: 'combobox',
                options: {
                    panelHeight: "auto",
                    valueField: 'text',
                    textField: 'text',
                    url: '/fleet-admin/codeLibrary/getCodeLibraryCombox.do?pId=332',
                    editable: false
                }
            }
        },
        {
            field: 'isPin',
            title: '是否拼车',
            width: 60,
            halign: 'center',
            editor: {
                type: 'combobox',
                options: {
                    panelHeight: "auto",
                    valueField: 'text',
                    textField: 'text',
                    data: [{
                        'text': '是'
                    },
                    {
                        'text': '否'
                    }],
                    editable: false
                }
            }
        },
        {
            field: 'miles',
            title: '公里数(收)',
            width: 60,
            sortable: true,
            halign: 'center',
            editor: {
                type: 'text',
            }
        },
        {
            field: 'ton',
            title: '吨位(收)',
            width: 60,
            sortable: true,
            halign: 'center',
            editor: {
                type: 'text'
            }
        },
        {
            field: 'carryRate',
            title: '运价率(收)',
            width: 60,
            sortable: true,
            halign: 'center',
            editor: {
                type: 'text'
            }
        },
        {
            field: 'money',
            title: '运费(收)',
            width: 80,
            sortable: true,
            halign: 'center',
            editor: {
                type: 'text',
                options: {
                    //required: true
                }
            }
        },
        {
            field: 'milesOut',
            title: '公里数(付)',
            width: 60,
            sortable: true,
            halign: 'center',
            editor: {
                type: 'text',
            }
        },
        {
            field: 'tonOut',
            title: '吨位(付)',
            width: 60,
            sortable: true,
            halign: 'center',
            editor: {
                type: 'text'
            }
        },
        {
            field: 'carryRateOut',
            title: '运价率(付)',
            width: 60,
            sortable: true,
            halign: 'center',
            editor: {
                type: 'text'
            }
        },
        {
            field: 'moneyOut',
            title: '运费(付)',
            width: 80,
            sortable: true,
            halign: 'center',
            editor: {
                type: 'text',
                options: {
                    //required: true
                }
            }
        },
        {
            field: 'remark',
            title: '备注',
            width: 150,
            halign: 'center',
            editor: {
                type: 'text',
                options: {
                    required: false
                }
            }
        },
        {
            field: 'otherCost',
            title: '其他费用',
            width: 100,
            sortable: true,
            halign: 'center',
            align: 'center',
            formatter: function(val, row) {
                if (row.checkSign == '是') {
                    return '<img src="../../css/icons/icons/money_yen.png" align="absmiddle"/>\
	            		<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips">其他费用</a> ';
                } else return '<img src="../../css/icons/icons/money_yen.png" align="absmiddle"/>\
        		<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips" \
        		title="点击这里录入带货其他费用" \
        		onclick="popCostsWin(\'' + row.id + '\',\'' + businessTypeMap[1] + '\',\'' + '0' + '\',\'' + '1' + '\',\'' + row.vehicleNo + '\',\'' + row.vehicleNoTxt + '\',\'' + row.clientName + '\',\'' + row.clientNameTxt + '\',\'' + 'true' + '\',\'' + '0' + '\',\'' + '' + '\')">其他费用</a> ';
            }
        },
        {
            field: 'backFlag',
            title: '回单回收',
            width: 60,
            halign: 'center',
            /*formatter: statusFormatter,
            editor: {
                type: 'checkbox',
                options: {
                    on: '1',
                    off: '0'
                }
            }*/
            editor: {
                type: 'combobox',
                options: {
                    panelHeight: "auto",
                    valueField: 'text',
                    textField: 'text',
                    data:backFlagData,
                    editable: false
                }
            }
        },
        {
            field: 'clientEmail',
            title: '客户邮箱',
            width: 100,
            sortable: true,
            halign: 'center',
            editor: {
                type: 'text',
            }
        },
        {
            field: 'clientTel',
            title: '客户电话',
            width: 100,
            sortable: true,
            halign: 'center',
            editor: {
                type: 'text',
            }
        },
        ]],
        onLoadSuccess: onLoadSuccess,
        onClickRow: onClickRow,
        onDblClickRow: function(rowIndex, rowData) {
            /*if (editRow2 != undefined) {
                containerCarry_dg.datagrid('endEdit', editRow2);
            }
            if (editRow2 == undefined && rowData.checkSign != '是') {
                editRow2 = rowIndex;
                containerCarry_dg.datagrid('unselectAll');
                containerCarry_dg.datagrid('selectRow', editRow2);
                containerCarry_dg.datagrid('beginEdit', rowIndex);
                //setEditing(editRow2);
            }*/
        	if (rowData.checkSign != '是') {
                $(this).datagrid('beginEdit', rowIndex);
                editRow2 = rowIndex;
                $(this).datagrid('selectRow', editRow2);//选中编辑行
                //autoChange($(this),editRow2);
            }
            if (rowData.checkSign == '是') {
                $.messager.show({
                    title: '提示',
                    msg: '审核通过的数据不允许修改！'
                });
                return;
            }
        },
        onAfterEdit:function(){
        	$(this).datagrid("unselectAll");
        	$(this).datagrid("uncheckAll");
        	editRow2 = undefined;
        },
        rowStyler: rowStyler,
    });
});

function checkBill(dgId) {
    var rows = dgId.datagrid("getSelections");
    if (rows[0].checkSign == '是') {
        $.messager.show({
            title: '提示',
            msg: '所选数据已经审核，请重新选择！'
        });
        return;
    }
    if (rows.length > 0 && rows[0].checkSign != '是') {
        console.log(rows);
        //vehicleNoTxt billNo boxNo sealNo clientNameTxt
        for (var i = 0; i < rows.length; i++) {
            if (rows[i].vehicleNoTxt == "" || rows[i].clientNameTxt == "") {
                $.messager.show({
                    title: '提示',
                    msg: '请检查车号、客户是否为空'
                });
                return;
            }
        }

        $.messager.confirm('提示', '您即将审核<span class="label-info">' + rows.length + '</span>条数据，审核后数据将不能修改、删除，您确定执行此操作吗？',
        function(r) {
            if (r) {
                var ids = new Array();
                for (var i = 0; i < rows.length; i++) {
                    ids.push(rows[i].id);
                }
                lockBill(dgId, ids);
            }
        });
    }
}

function carrymanage_otherCostManage(businessId, id) { // 打开带货费用窗口   
    var stateObject = {};
    var title = "浏览器的地址已经改变但是页面不刷新";
    var newUrl = "/fleet-admin/webpage/container/container-carryfee.html?businessId=" + businessId;
    history.pushState(stateObject, title, newUrl);
    if (sy.getUrlParam("id") == "undefined") {
        $.messager.alert('操作提示', '请先保存正在编辑的数据！', 'error');
        return false;
    } else {
        $('#cf').window('refresh', 'container-carryfee.html?businessId=' + businessId);
        $('#cf').window('open');
        containerCarry_dg.datagrid('unselectAll'); //only select current row when click
    }
}
function statusFormatter(value) {
    if (value == 1) {
        return "<div style='font-weight:700;color:yellow;background-color:green;margin:0px;padding:0px;'>回单</div>";
    } else {
        return "<div style='font-weight:700;color:red;background-color:#CCCCCC;text-decoration:line-through'>未回单</div>";
    }
}
function autoOperate() {
    var rows = containerCarry_dg.datagrid('getSelections');
    for (var i = 0; i < rows.length; i++) {
        var rowIndex = containerCarry_dg.datagrid('getRowIndex', rows[i]);
        containerCarry_dg.datagrid('endEdit', rowIndex);
    }
    var rows = containerCarry_dg.datagrid('getSelections');
    var list = [];
    var flag1 = true;
    var flag2 = true;
    for (var j = 0; j < rows.length; j++) {
        var row = rows[j];
        list.push(row.id);
//        var rowIndex = containerCarry_dg.datagrid('getRowIndex', row);
//        var clientNameTag = row.clientNameTxt;
//        var startAddrTag = row.startAddr;
//        var endAddrTag = row.endAddr;
//        var putTypeTag = row.putType;
//        var startTimeTag = row.startTime;
//        var isPinTag = row.isPin;
//        var date = new Date(Date.parse(startTimeTag.replace(/-/g, "/")));
//        var amountTag = row.amount;
//        var contactId = row.clientName;
//        var vehicleId = row.vehicleNo;
//		var businessId = row.id;
////        if (clientNameTag != '浙江中烟') {
////            if(flag1 == true) $.messager.alert('提示', '只有中烟可以自动计算，请选择确认客户是否为浙江中烟！', 'info');
////            flag1 = false;
////            continue;
////        }
//        var checkObj = {
//            '始发地': startAddrTag,
//            '目的地': endAddrTag,
//            '发运时间': startTimeTag,
//            '件数': amountTag,
//            '装运类型': putTypeTag,
//            '是否拼车': isPinTag
//        };
//        var checkArray = [];
//        for (var i in checkObj) {
//            var temp = checkObj[i];
//            if (temp == "") {
//                checkArray.push(i);
//            }
//        }
//        if (checkArray.length != 0) {
//        	
//            if(flag2 == true) $.messager.alert('提示', '请将【<span style="text-decoration:underline">' + checkArray + '</span>】填写完整再执行计算！');
//            flag2 = false;
//            continue;
//        }
//        else{
//        	containerCarry_dg.datagrid('beginEdit', rowIndex);
//	        var data = {
//	        	'contactId': contactId,
//	        	'vehicleId' : vehicleId,
//				'businessId' : businessId,
//				'businessType' : 'container',
//				'isFormal' : '0',
//	            'rowIndex': rowIndex,
//	            'startAddr': startAddrTag,
//	            'endAddr': endAddrTag,
//	            'vehicleType': '集卡',
//	            'scatterOrTray': putTypeTag,
//	            'startTime': startTimeTag,
//	            'pieceCount': amountTag,
//	            'isPin': isPinTag
//	        };
//	        list.push(data);
//        }
    }
    //console.log("list:" + JSON.stringify(list));
    if(list.length != 0){
	    $.ajax({
//	        url: '/fleet-admin/mileage/getMileageMilesAndPrice.do',
	        url: '/fleet-admin/container/autoCalculateCost.do',
	        data: JSON.stringify(list),
	        contentType: "application/json;charset=UTF-8",
	        dataType: "json",
	        type: "post",
	        success: function(res) {
	        	
	        	$.messager.show({
					title : '提示',
					msg : '自动计算结果：'+res,
					height:'100%'
				});
				
				containerCarry_dg.datagrid("reload");
				
//	            for (var n = 0; n < res.length; n++) {
//	                var rec = res[n];
//	                //console.log("list:" + JSON.stringify(res));
//	                //console.log("list:" + JSON.stringify(rec));
//	                var milesTag = containerCarry_dg.datagrid('getEditor', {
//	                    'index': rec.rowIndex,
//	                    'field': 'miles'
//	                }).target;
//	                var carryTonTag = containerCarry_dg.datagrid('getEditor', {
//	                    'index': rec.rowIndex,
//	                    'field': 'ton'
//	                }).target;
//	                var carryRateTag = containerCarry_dg.datagrid('getEditor', {
//	                    'index': rec.rowIndex,
//	                    'field': 'carryRate'
//	                }).target;
//	                var moneyTag = containerCarry_dg.datagrid('getEditor', {
//	                    'index': rec.rowIndex,
//	                    'field': 'money'
//	                }).target;
//	                milesTag.val(rec.miles);
//	                carryTonTag.val(rec.weightCalcualte);
//	                carryRateTag.val(rec.price);
//	                moneyTag.val(rec.priceFinal);
//	                var milesOutTag = containerCarry_dg.datagrid('getEditor', {
//	                    'index': rec.rowIndex,
//	                    'field': 'milesOut'
//	                }).target;
//	                var carryTonOutTag = containerCarry_dg.datagrid('getEditor', {
//	                    'index': rec.rowIndex,
//	                    'field': 'tonOut'
//	                }).target;
//	                var carryRateOutTag = containerCarry_dg.datagrid('getEditor', {
//	                    'index': rec.rowIndex,
//	                    'field': 'carryRateOut'
//	                }).target;
//	                var moneyOutTag = containerCarry_dg.datagrid('getEditor', {
//	                    'index': rec.rowIndex,
//	                    'field': 'moneyOut'
//	                }).target;
//	                milesOutTag.val(rec.milesOut);
//	                carryTonOutTag.val(rec.weightCalcualteOut);
//	                carryRateOutTag.val(rec.priceOut);
//	                moneyOutTag.val(rec.priceFinalOut);
//	            }
	        },
	        error: function() {
	            $.messager.alert('提示', '计算失败，没有找到对应的运价率，请联系管理员！', 'error');
	        }
	    });
    }
}

//查询信息提示
var messagerObj2 = {
		"startTime":"发运时间",
		"queryOption":{
			"startTime":"发运时间",
			"fleetName":"车队",
			"clientName":"客户",
			"vehicleNo":"车牌号",
			"selfCode":"自编号",
			"endAddr":"目的地"
		}
};

function goQuery2(queryOption){
	var typeRadio = $('input[name=queryRadio2]:checked').val();
	queryOption = (!typeRadio)?"startTime":typeRadio;
	$("#queryOption2").attr("value", queryOption);
	if($("#timeStart2").datebox('getValue') != ''){
		$("#timeQueryOption2").val("startTime");
		$('#carryTime').datebox('setValue', '');
	}
    //提示信息
    var currSearchForm2 = serializeObject($('#containerSearchForm2'));
    var msgShow = "";
    if(currSearchForm2.timeEnd=="")
		currSearchForm2.timeEnd = "今天";
	if(currSearchForm2.queryText=="")
		currSearchForm2.queryText = "全部";
	
    if(currSearchForm2.timeQueryOption!=""){//查询时间按时间段
    	if(currSearchForm2.queryOption=="startTime"){//单纯地按时间段
    		msgShow+="【"+messagerObj2.startTime+
			"】："+currSearchForm2.timeStart+"--"+currSearchForm2.timeEnd;
    	}else{//时间段+其他参数
    		msgShow+="【"+messagerObj2.startTime+
			"】："+currSearchForm2.timeStart+"--"+currSearchForm2.timeEnd+"<br/>【"
			+messagerObj2.queryOption[currSearchForm2.queryOption]+"】："+currSearchForm2.queryText;
    	}
    	
    }else{//查询时间按发运时间
    	if(currSearchForm2.queryOption=="startTime")//单纯按装柜时间
    		msgShow += "【发运时间】："+currSearchForm2.startTime;
    	else//发运时间+其他参数
    		msgShow+="【发运时间】："+currSearchForm2.startTime+"<br/>【"+messagerObj2.queryOption[currSearchForm2.queryOption]+"】："+currSearchForm2.queryText;
    }
    $.messager.show({
    	title:'提示',
    	msg:'当前选择的查询条件为：<br/>'+msgShow,
    	width:300
    });
    
    $('#containerCarry_dg').datagrid('load', serializeObject($('#containerSearchForm2')));  
    console.info(serializeObject($('#containerSearchForm2')));
	
}

function goClear2() {
	$("#vehicleNoCombo2").combobox('setValue','');
    $('#queryText2').val('');
    $('#timeStart2').datebox('setValue', '');
    $('#timeEnd2').datebox('setValue', '');
    $('#carryTime').datebox('setValue', todayTimeEn);
    $('#queryOption2').val('startTime');
    $("#timeQueryOption2").val('');
    $('input[name="queryRadio2"]:checked').removeAttr("checked");
    goQuery2('startTime');
}
