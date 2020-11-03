var taskInv_dg;
var editRow = undefined;// 行编辑标志
var lastIndex;
var baseUrl = "/fleet-admin/gwms/";
var taskInv_form;
var otherFee_form;
var fleetForm;
var fleetNoInput;
var fleetDialog;
var vehicleForm;
var vehicleNoInput;
var vehicleDialog;
var clientForm;
var clientNoInput;
var clientDialog;
var otherFleet_form;
var editRow = undefined;
var curr_time = new Date();
var year = curr_time.getFullYear();
var month = curr_time.getMonth() + 1;
var date = curr_time.getDate();
var date2 = curr_time.getDate() + 2;
var tomorrowTime = year + "-" + month + "-" + (date + 1);
var todayTimeCh = year + "年" + month + "月" + date + "日";
var todayTimeEn = year + "-" + month + "-" + date;
var todayTimeEn2 = year + "-" + month + "-" + date2;
var backFlagData = [];
for (var i = 1; i <= 12; i++) {
    backFlagData.push({"text": i + "月"});
}


$(function () {

    fleetForm = $('#fleetForm').form();
    fleetNoInput = fleetForm.find('[name=cname]').validatebox({// cname is
        // validate
        required: true
    });
    fleetDialog = $('#fleetDialog').show().dialog({
        modal: true,
        title: '添加车队信息',
        minimizable: true,
        maximizable: true,
        buttons: [{
            text: '确定',
            iconCls: 'icon-save',
            plain: true,
            handler: function () {

                var cname = $('#fleetFront + span .combo-text').val();
                $('#fleetHidden').val(cname);
                var inserted = serializeObject($('#fleetForm'));
                var insertedStr = "[" + JSON.stringify(inserted) + "]";
                var url = '/fleet-admin/contact/save.do?inserted=' + insertedStr;
                fleetForm.form('submit', {
                    url: url,
                    success: function (data) {
                        console.info(data);
                        var d = $.parseJSON(data);
                        if (d == 'success') {
                            fleetDialog.dialog('close');
                            $.messager.show({
                                msg: '车队信息创建成功！',
                                title: '提示'
                            });
                            taskInv_dg.datagrid('reload');
                            containerCarry_dg.datagrid('reload');
                        } else {
                            $.messager.show({
                                msg: '车队已存在！请检查车队名称和联系电话是否有重复！',
                                title: '提示'
                            });
                        }
                    }
                });
            }
            // }
        }, {
            text: '取消',
            iconCls: 'icon-no',
            plain: true,
            handler: function () {
                $('#fleetDialog').show().dialog('close');
                taskInv_dg.datagrid('unselectAll');// 确保能够双击行编辑，与双击行中selectRow配合使用
            }
        }]
    }).dialog('close');
    clientForm = $('#clientForm').form();
    clientNoInput = clientForm.find('[name=cname]').validatebox({// cname is
        // validate
        required: true
    });
    clientDialog = $('#clientDialog').show().dialog({
        modal: true,
        title: '添加客户信息',
        minimizable: true,
        maximizable: true,
        buttons: [{
            text: '确定',
            iconCls: 'icon-save',
            plain: true,
            handler: function () {

                var cname = $('#clientFront + span .combo-text').val();
                $('#clientHidden').val(cname);
                var inserted = serializeObject($('#clientForm'));
                var insertedStr = "[" + JSON.stringify(inserted) + "]";
                var url = '/fleet-admin/contact/save.do?inserted=' + insertedStr;
                clientForm.form('submit', {
                    url: url,
                    success: function (data) {
                        console.info(data);

                        var d = $.parseJSON(data);
                        if (d == 'success') {
                            clientDialog.dialog('close');
                            $.messager.show({
                                msg: '客户信息创建成功！',
                                title: '提示'
                            });
                            taskInv_dg.datagrid('reload');
                            containerCarry_dg.datagrid('reload');
                        } else {
                            $.messager.show({
                                msg: '客户已存在！请检查客户名称、邮箱、手机和客户名称是否重复！',
                                title: '提示'
                            });
                        }
                    }
                });
            }
            // }
        }, {
            text: '取消',
            iconCls: 'icon-no',
            plain: true,
            handler: function () {
                $('#clientDialog').show().dialog('close');
                taskInv_dg.datagrid('unselectAll');// 确保能够双击行编辑，与双击行中selectRow配合使用
            }
        }]
    }).dialog('close');
    vehicleForm = $('#vehicleForm').form();
    vehicleNoInput = vehicleForm.find('[name=cname]').validatebox({// cname is
        // validate
        required: true
    });
    vehicleDialog = $('#vehicleDialog').show().dialog({
        modal: true,
        title: '添加外部车辆信息',
        minimizable: true,
        maximizable: true,
        buttons: [{
            text: '确定',
            iconCls: 'icon-save',
            plain: true,
            handler: function () {
                /*
                 * if(vehicleForm.find('[name=id]').val()!='') {//如果id不为空则执行修改
                 * var updated = serializeObject($('#vehicleForm')); var
                 * updatedStr=JSON.stringify(updated); var
                 * url='/fleet-admin/vehicle/save.do?updated='+updatedStr;
                 * vehicleForm.form('submit', { url :url , success :
                 * function(data) { vehicleDialog.dialog('close');
                 * $.messager.show({ msg : '车辆信息编辑成功！', title : '提示' });
                 * vehicle_dg.datagrid('reload'); } }); } else {//如果车牌号为空则执行增加
                 */
                var vehicleNo = $('#vehicleFront + span .combo-text').val();
                $('#vehicleHidden').val(vehicleNo);
                var inserted = serializeObject($('#vehicleForm'));
                var insertedStr = JSON.stringify(inserted);
                var url = '/fleet-admin/vehicle/save.do?inserted=' + insertedStr;
                vehicleForm.form('submit', {
                    url: url,
                    success: function (data) {
                        console.info(data);
                        try {
                            var d = $.parseJSON(data);
                            if (d) {
                                vehicleDialog.dialog('close');
                                $.messager.show({
                                    msg: '车辆信息创建成功！',
                                    title: '提示'
                                });

                            }
                        } catch (e) {
                            $.messager.show({
                                msg: '车辆已存在！',
                                title: '提示'
                            });
                        }
                    }
                });
            }
            // }
        }, {
            text: '取消',
            iconCls: 'icon-no',
            plain: true,
            handler: function () {
                $('#vehicleDialog').show().dialog('close');
                taskInv_dg.datagrid('unselectAll');// 确保能够双击行编辑，与双击行中selectRow配合使用
            }
        }]
    }).dialog('close');

    // --------------------------------------------------------------
    $('#dlg').dialog('close');
    taskInv_dg = $('#taskInv_dg').datagrid({
        title: '派车单',
        url: baseUrl + 'inv/list.do',
        queryParams: {
            //timeStart:todayTimeEn,
            //timeEnd:todayTimeEn,
            //queryOption:'transportDate',
            //selectTime:'transportDate'
            queryOption: 'deliverDate',
            deliverDate: todayTimeEn
        },
        pagination: true,// 进度条
        pageSize: 30,// 每页显示10条
        pageList: [30, 40, 50, 100, 200, 400, 1000],// 选择每页显示条数
        fit: true,
        fitColumns: false,// 设置false页面变窄时显示横向滚动条
        nowrap: true,// 设置为false表格内容自动折行但是影响性能
        border: false,
        striped: true,
        idField: 'invId',// 翻页选择标记（便于多页删除）
        sortName: 'invId',
        sortOrder: 'asc',
        toolbar: '#taskInv_tb',
        onLoadSuccess: onLoadSuccess,
        onClickRow: onClickRow,
        rowStyler: rowStyler,
        remoteSort: false,
        frozenColumns: [[{field: 'invId', checkbox: true},
            {field: 'invId', title: '派车单ID', hidden: true},
        ]],
        columns: [[{
            title: 'TMS派车单号',
            field: 'tmsInvSid',
            width: 120,
            sortable: true
        }, {
            title: '运输单位标识',
            field: 'dlvCorpSid',
            width: 100,
            sortable: true,
            hidden: true
        }, {
            title: '运输单位名称',
            field: 'dlvCorpName',
            width: 100,
            sortable: true,
            hidden: true
        }, {
            title: '车牌号',
            field: 'vehicleMark',
            width: 100,
            sortable: true,
            editor: {
                type: 'text',
            }
        }, {
            title: '送货司机',
            field: 'driverName',
            width: 100,
            sortable: true,
            editor: {
                type: 'text',
            }
        }, {
            title: '联系电话',
            field: 'mobileNo',
            width: 100,
            sortable: true,
            editor: {
                type: 'text',
            }
        }, {
            title: '发货日期',
            field: 'deliverDate',
            width: 80,
            sortable: true,
            editor: {
                type: 'datebox',
                options: {
                    required: false
                }
            }
        }, {
            title: '预计送达日期',
            field: 'calArriveDate',
            width: 80,
            sortable: true,
            editor: {
                type: 'datebox',
                options: {
                    required: false
                }
            }
        }, {
            title: '吨位数',
            field: 'tonnage',
            width: 60,
            sortable: true,
            editor: {
                type: 'validatebox',
                options: {
                    required: false
                }
            }
        }, {
            title: '创建日期',
            field: 'createDate',
            width: 80,
            sortable: true
        }, {
            title: '备注',
            field: 'remark1',
            width: 100,
            sortable: true
        }, {
            title: '可配货物',
            field: 'task-inv',
            width: 80,
            sortable: true,
            formatter: function taskInvTask(val, row) {
                // if (row.confirmType == '0')
                //     return '<img src="../../css/icons/icons/glyph-add.png" align="absmiddle"/>\
                // 	<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips">配货</a> ';
                // else
                return '<img src="../../easyui/themes/icons/glyph-add.png" align="absmiddle"/>\
            		<a class="l-btn l-btn-plain easyui-tooltips" href="javascript:void(0)" title="点击这里查看和修改任务" \
            		onclick="taskInv(\'' + row.invId + '\',\'' + row.tmsInvSid + '\')">配货</a>';
            },
        }, {
            title: '已配货物',
            field: 'task-inved',
            width: 80,
            sortable: true,
            formatter: function taskInvedTask(val, row) {
                // if (row.confirmType == '0')
                //     return '<img src="../../css/icons/icons/glyph-check.png" align="absmiddle"/>\
                // 	<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips">已配货</a> ';
                // else
                return '<img src="../../easyui/themes/icons/glyph-check.png" align="absmiddle"/>\
            		<a class="l-btn l-btn-plain easyui-tooltips" href="javascript:void(0)" title="点击这里查看和修改任务" \
            		onclick="taskInved(\'' + row.invId + '\')">已配货</a>';
            },
        }, {
            title: '车辆到达图片',
            field: 'task2',
            width: 80,
            sortable: true,
            formatter: function taskInvTask(val, row) {
                // if (row.confirmType == '0')
                //     return '<img src="../../css/icons/icons/glyph-add.png" align="absmiddle"/>
                // 	<a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips">上传图片</a> ';
                // else
                return '<img src="../../easyui/themes/icons/glyph-add.png" align="absmiddle"/>\
            		<a class="l-btn l-btn-plain easyui-tooltips" href="javascript:void(0)" title="点击这里查看和修改任务" \
            		onclick="uploadpicture(\'' + row.invId + '\')">上传图片</a>';
            },
        }, {
            title: '确认类型',
            field: 'confirmTypeName',
            width: 80,
            sortable: true
        }, {
            title: '确认类型',
            field: 'confirmType',
            hidden: true
        }, {
            title: '确认时间',
            field: 'confirmDate',
            width: 80,
            sortable: true
        }, {
            title: '回单图片',
            field: 'invPhotoData',
            width: 100,
            sortable: true
        }, {
            title: '回单图片日期',
            field: 'invPhotoDataDate',
            width: 100,
            sortable: true

        },]],
        view: detailview,
        detailFormatter: function (index, row) {
            return '<div style="padding:2px"><table id="ddv-' + index + '"></table></div>';
        },
        onExpandRow: function (index, row) {
            $('#ddv-' + index).datagrid({
                queryParams: {
                    queryOption: 'invId',
                    invId: row.invId
                },
                method: "get",
                url: baseUrl + "invItem/listByInvId.do",
                //fitColumns : true,
                singleSelect: true,
                rownumbers: true,
                loadMsg: '',
                height: 'auto',
                columns: [[{
                    field: 'invItemId',
                    title: '派出单ID',
                    width: 80,
                    hidden: true,
                    sortable: true,
                    halign: 'center',
                }, {
                    field: 'taskInvSid',
                    title: '任务单号',
                    width: 100,
                    sortable: true,
                    halign: 'center',
                    // }, {
                    //     field: 'fromCorpSid',
                    //     title: '发货单位标识',
                    //     width: 100,
                    //     sortable: true,
                    //     halign: 'center',

                }, {
                    field: 'fromCorpName',
                    title: '发货单位名称',
                    width: 100,
                    sortable: true,

                    // }, {
                    //     field: 'toCorpSid',
                    //     title: '收货单位标识',
                    //     width: 60,
                    //     sortable: true,
                    //     halign: 'center',
                }, {
                    field: 'toCorpName',
                    title: '收货单位名称',
                    width: 160,
                    sortable: true,
                    halign: 'center',
                }, {
                    field: 'materialName',
                    title: '物料名称',
                    width: 160,
                }, {
                    field: 'quantity',
                    title: '数量',
                    width: 60,
                }, {
                    field: 'quantityUnit',
                    title: '数量单位',
                    width: 60,
                    halign: 'center',
                }, {
                    field: 'quantity2',
                    title: '辅助数量',
                    width: 60,
                    sortable: true,
                    halign: 'center'
                }, {
                    field: 'quantityUnit2',
                    title: '辅助数量单位',
                    width: 80,
                    halign: 'center',
                    // }, {
                    //     field: 'fromStorSid',
                    //     title: '库区标识',
                    //     width: 80,
                    //     sortable: true,
                    //     halign: 'center',
                }, {
                    field: 'fromStorName',
                    title: '库区名称',
                    width: 80,
                    sortable: true,
                    halign: 'center',
                    // }, {
                    //     field: 'fromBuildingSid',
                    //     title: '楼幢标识',
                    //     width: 80,
                    //     sortable: true,
                    //     halign: 'center'
                }, {
                    field: 'fromBuildingName',
                    title: '楼幢名称',
                    width: 80,
                    sortable: true,
                }, {
                    field: 'confirmType',
                    title: '确认类型',
                    width: 80,
                    sortable: true,
                    halign: 'center'
                }, {
                    field: 'confirmDate',
                    title: '确认时间',
                    width: 80,
                    sortable: true,
                    halign: 'center'
                }]],
                onResize: function () {
                    $('#taskInv_dg').datagrid('fixDetailRowHeight', index);
                },
                onLoadSuccess: function () {
                    setTimeout(function () {
                        $('#taskInv_dg').datagrid('fixDetailRowHeight', index);
                    }, 0);
                }
            });
            $('#taskInv_dg').datagrid('fixDetailRowHeight', index);
        },
        onAfterEdit: function () {
            saveTaskInv();
            taskInv_dg.datagrid("acceptChanges");
            taskInv_dg.datagrid("unselectRow", editRow);
            editRow = undefined;
        },
        onDblClickRow: function (rowIndex, rowData) {// 双击编辑行
            if (rowData.confirmType != '0') {
                $(this).datagrid('beginEdit', rowIndex);
                editRow = rowIndex;
                $(this).datagrid('selectRow', editRow);// 选中编辑行
            }
            if (rowData.confirmType == '0') {
                $.messager.show({
                    title: '提示',
                    msg: '审核通过的数据不允许修改！'
                });

            }
        },
        rowStyler: rowStyler,
    });
});

function insertTaskInv() {
    data = {
        //	transportCompany : '一洲车队',
        deliverDate: todayTimeEn,
        calArriveDate: todayTimeEn2,
        createDate: todayTimeEn,
        confirmTypeName: '未确认'
    };
    $.ajax({
        url: baseUrl + 'inv/insert.do',
        cache: false,
        dataType: "json",
        success: function (r) {
            if (r.success) {
                // var ret = r.obj.split('&&');
                var ret = r.obj;
                data.tmsInvSid = ret;
                // data.businessId = ret[1];
                taskInv_dg.datagrid('appendRow', data);
                lastIndex = taskInv_dg.datagrid('getRows').length - 1;
                taskInv_dg.datagrid('selectRow', lastIndex);
                taskInv_dg.datagrid('beginEdit', lastIndex);
                taskInv_dg.datagrid('getEditor', {
                    index: lastIndex,
                    field: "transportCompany"
                }).target.combobox('select', '3121');//默认添加的是“一洲车队”
            } else {
                $.messager.show({
                    msg: '添加托单失败!',
                    title: '提示'
                });
            }
        }, error: function () {
            $.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
        }
    });
}

function removeTaskInv() {// 多行删除派车
    var rows = taskInv_dg.datagrid('getSelections');

    if (rows.length < 1) {
        $.messager.alert('提示', '请选择要删除这些派车记录吗？', "msg");
        return;
    }

    var invIds = [];
    for (var i = 0; i < rows.length; i++) {
        invIds.push(rows[i].invId);

        if (String.toInteger(rows[i].confirmType) == -1 || String.toInteger(rows[i].confirmType) == 11 || String.toInteger(rows[i].confirmType) == 9)
            ;
        else {

            $.messager.alert('提示', '派车单已发送或确认，不能删除', "msg");
            return;
        }
    }

    $.messager.confirm('提示', '您确定要删除这' + rows.length + '条派车记录吗？', function (b) {
        if (b) {
            // var ids = [];
            // for (i = 0; i < rows.length; i++) {
            //     ids.push(rows[i].id);
            // }
            $.ajax({
                url: baseUrl + 'inv/deleteInv.do',
                data: {
                    invIds: invIds.join(',')
                },
                dataType: 'json',
                success: function (r) {
                    taskInv_dg.datagrid('load');
                    taskInv_dg.datagrid('unselectAll');
                    if (r == 'true' || r == true)
                        $.messager.show({
                            title: '提示',
                            msg: '删除派车单成功！'
                        });
                    else
                        $.messager.show({
                            title: '提示',
                            msg: '删除派车单失败！'
                        });
                }
            });
        }
    });

}

function editTaskInv() {// 单行修改
    var rows = taskInv_dg.datagrid('getSelections');

    if (rows.length < 1) {
        $.messager.alert('提示', '请选择修改的派车单！', "msg");
        return false;
    }

    for (var i = 0; i < rows.length; i++) {

        if (String.toInteger(rows[i].confirmType) == -1 || String.toInteger(rows[i].confirmType) == 11 || String.toInteger(rows[i].confirmType) == 9)
            ;
        else {

            $.messager.alert('提示', '派车单已发送或确认，不能修改', "msg");
            return false;
        }

        var index = taskInv_dg.datagrid('getRowIndex', rows[i]);
        taskInv_dg.datagrid('beginEdit', index);
    }


}

function saveTaskInv() {// 多行保存
    var rows = taskInv_dg.datagrid('getRows');
    for (var i = 0; i < rows.length; i++) {// 保存之前先结束所有编辑状态
        taskInv_dg.datagrid('endEdit', i);
    }
    var changeRows = taskInv_dg.datagrid('getChanges');// 获得发生改变的行
    for (i = 0; i < changeRows.length; i++)
        if (isEmptyObject(changeRows[i])) {
            $.messager.show({
                title: '警告',
                msg: '存在不合法输入'
            });
            return;
        }
    if (changeRows.length) {
        var inserted = taskInv_dg.datagrid('getChanges', "inserted");
        var updated = taskInv_dg.datagrid('getChanges', "updated");
        var effectRow = {};
        if (inserted.length) {
            effectRow["inserted"] = JSON.stringify(inserted);
        }
        if (updated.length) {
            effectRow["updated"] = JSON.stringify(updated);
        }
        $.post(baseUrl + "inv/save.do", effectRow, function (result) {
            if (result == 'success') {
                $.messager.show({
                    title: '提示',
                    msg: '保存成功'
                });
                taskInv_dg.datagrid('reload');
            }
        }, "JSON").error(function () {
            $.messager.show({
                title: '提示',
                msg: '保存失败'
            });
        });
    }
    taskInv_dg.datagrid('unselectAll');
}

function rejectEdit() {// 取消编辑
    editRow = undefined;
    taskInv_dg.datagrid('rejectChanges');
    taskInv_dg.datagrid('unselectAll');
    taskInv_dg.datagrid('reload');
}

function taskInv(invId, tmsInvSid) {// 打开任务窗口
    var stateObject = {};
    var title = "浏览器的地址已经改变但是页面不刷新";
    var newUrl = "/fleet-admin/webpage/gwms/task-inv-item.html?invId=" + invId + "&tmsInvSid=" + tmsInvSid;
    history.pushState(stateObject, title, newUrl);
    $('#inv-div').window('refresh', 'task-inv-item.html?invId=' + invId + "&tmsInvSid=" + tmsInvSid);
    $("#inv-div").window('open');
    taskInv_dg.datagrid('unselectAll');
}

function taskInved(invId) {// 打开任务窗口
    var stateObject = {};
    var title = "浏览器的地址已经改变但是页面不刷新";
    var newUrl = "/fleet-admin/webpage/gwms/task-inved-item.html?invId=" + invId;
    history.pushState(stateObject, title, newUrl);
    $('#inved-div').window('refresh', 'task-inved-item.html?invId=' + invId);
    $("#inved-div").window('open');
    taskInv_dg.datagrid('unselectAll');
}

function otherfee(businessId) {// 打开拖卡费用编辑窗口
    var stateObject = {};
    var title = "浏览器的地址已经改变但是页面不刷新";
    var newUrl = "/fleet-admin/webpage/taskInv/taskInv-fee.html?businessId=" + businessId;
    history.pushState(stateObject, title, newUrl);
    $('#vc').window('refresh', 'taskInv-fee.html?businessId=' + businessId);
    $("#vc").window('open');
    taskInv_dg.datagrid('unselectAll');
}

function uploadpicture(invId) {
    console.log(1);
    $("#invId").val(invId);
    $("#uploadPicture").window('open');
}

function rejectup() {
    $("#uploadPicture").window('close');
}

//查询信息提示
var messagerObj = {
    "timeQueryOption": {
        "deliverDate": "发货日期",
        "createDate": "派车时间"
    },
    "queryOption": {
        "deliverDate": "发货日期",
        "fleetName": "车队",
        "clientName": "客户",
        "vehicleMark": "车牌号",
        "selfCode": "自编号",
        "destination": "目的地",
        "transportBill": "运输单号"
    }
};

function goQuery(queryOption) {
    var typeRadio = $('input:radio:checked').val();
    queryOption = (!typeRadio) ? "deliverDate" : typeRadio;
    $("#queryOption").attr("value", queryOption);
    if ($("#timeSelectCombo").combobox('getValue') == 'deliverDate')
        $("#selectTime").val("deliverDate");
    if ($("#timeSelectCombo").combobox('getValue') == 'createDate')
        $("#selectTime").val("createDate");
    if ($("#timeSelectCombo").combobox('getValue') == 'confirmDate')
        $("#selectTime").val("confirmDate");

    if ($("#timeSelectCombo").combobox('getValue') == '--请选择--') {
        $('#timeStart').datebox('setValue', '');
        $('#timeEnd').datebox('setValue', '');
        $('#selectTime').val('');
    }
    if ($("#timeSelectCombo").combobox('getValue') != '--请选择--') {
        $('#transDate').datebox('setValue', '');
        if ($("#timeStart").datebox('getValue') == '') {
            $.messager.show({title: '提示', msg: '请选择起始日期！'});
            return;
        }
    }
    if ($("#timeStart").datebox('getValue') != '') {
        $('#transDate').datebox('setValue', '');
    }
    //提示信息
    var currSearchForm = serializeObject($('#taskInvSearchForm'));
    var msgShow = "";
    if (currSearchForm.timeEnd == "")
        currSearchForm.timeEnd = "今天";
    if (currSearchForm.queryText == "")
        currSearchForm.queryText = "全部";

    if (currSearchForm.selectTime != "") {//查询时间按时间段
        if (currSearchForm.queryOption == "deliverDate") {//单纯地按时间段
            msgShow += "【" + messagerObj.timeQueryOption[currSearchForm.selectTime] +
                "】：" + currSearchForm.timeStart + "--" + currSearchForm.timeEnd;
        } else {//时间段+其他参数
            msgShow += "【" + messagerObj.timeQueryOption[currSearchForm.selectTime] +
                "】：" + currSearchForm.timeStart + "--" + currSearchForm.timeEnd + "<br/>【"
                + messagerObj.queryOption[currSearchForm.queryOption] + "】：" + currSearchForm.queryText;
        }

    } else {//查询时间按装柜时间
        if (currSearchForm.queryOption == "deliverDate")//单纯按装柜时间
            msgShow += "【发货日期】：" + currSearchForm.deliverDate;
        else//装柜时间+其他参数
            msgShow += "【发货日期】：" + currSearchForm.deliverDate + "<br/>【" + messagerObj.queryOption[currSearchForm.queryOption] + "】：" + currSearchForm.queryText;
    }
    $.messager.show({
        title: '提示',
        msg: '当前选择的查询条件为：<br/>' + msgShow,
        width: 300
    });

    $('#taskInv_dg').datagrid('load', serializeObject($('#taskInvSearchForm')));
    console.info(serializeObject($('#taskInvSearchForm')));

}

function goClear() {
    $("#vehicleNoCombo").combobox('setValue', '');
    $('#queryText').val('');
    $('#timeStart').datebox('setValue', '');
    $('#timeEnd').datebox('setValue', '');
    $('#transDate').datebox('setValue', todayTimeEn);
    $("#timeSelectCombo").combobox('setValue', '--请选择--');
    $('#queryOption').val('deliverDate');
    $("#selectTime").val('');
    $('input[name="queryRadio"]:checked').removeAttr("checked");
    goQuery('deliverDate');
}

function importTaskInv() {
    $('#uploadFile').window('open');// open fileUpload window to import
    $(function () {
        $('#form1').form({
            success: function (data) {
                if (data == "")
                    $.messager.show({
                        title: '系统提示',
                        msg: '导入成功！'
                    });
                else
                    $.messager.alert('系统提示', data, 'info');
                taskInv_dg.datagrid('load');
                $('#uploadFile').window('close');
            }
        });
    });
}

function rejectChooseExcel() {
    $("#uploadFile").window('close');
}


function sendTaskInv() {

    var rows = taskInv_dg.datagrid('getSelections');

    if (rows.length < 1) {
        $.messager.alert('提示', '请选择要发送的派车单记录', "msg");
        return;
    }

    var invIds = [];
    for (var i = 0; i < rows.length; i++) {
        invIds.push(rows[i].invId);
        // confirmType = 0,1,2,9,10（取消失败）,12（取消返回待审核） 不能推送派车单信息
        // if (rows[i].confirmType == '0' || rows[i].confirmType == '1' || rows[i].confirmType == '2'
        //     || rows[i].confirmType == '9' || rows[i].confirmType == '10'  || rows[i].confirmType == '12'){
        //
        //     $.messager.alert('提示', '已确认或取消派车单（中烟返回取消失败或待审核），不能再次发送',"msg");
        //     return;
        // }

        if (String.toInteger(rows[i].confirmType) == -1 || String.toInteger(rows[i].confirmType) == 8 || String.toInteger(rows[i].confirmType) == 11)
            ;
        else {

            $.messager.alert('提示', '已确认或取消派车单（中烟返回取消失败或待审核），不能再次发送', "msg");
            return;
        }


    }

    $.messager.confirm('提示', '您确定要发送这' + rows.length + '条派车单记录吗？', function (b) {
        if (b) {
            // var ids = [];
            // for (i = 0; i < rows.length; i++) {
            //     ids.push(rows[i].id);
            // }
            $.ajax({
                url: baseUrl + 'inv/sendInvToGWMS.do',
                data: {
                    invIds: invIds.join(',')
                },
                dataType: 'json',
                success: function (r) {
                    taskInv_dg.datagrid('load');
                    taskInv_dg.datagrid('unselectAll');
                    if (r == true || r == 'ture')
                        $.messager.show({
                            title: '提示',
                            msg: '发送成功！'
                        });
                    else
                        $.messager.show({
                            title: '提示',
                            msg: '发送失败！'
                        });
                }
            });
        }
    });
}


function sendVehicleArriveInfo() {

    var rows = taskInv_dg.datagrid('getSelections');

    if (rows.length < 1) {
        $.messager.alert('提示', '请选择要发送到达的派车单记录', "msg");
        return;
    }

    var invIds = [];
    for (var i = 0; i < rows.length; i++) {
        invIds.push(rows[i].invId);
        //confirmType = 11,不能推送车辆到达信息
        if (rows[i].confirmType == '0' || rows[i].confirmType == '1' || rows[i].confirmType == '2' || rows[i].confirmType == '6')
            ;
        else {

            $.messager.alert('提示', '派车单中烟未确认或未发送，不能发送车辆到达信息！', "msg");
            return;
        }

        if (rows[i].invPhotoData == "" || rows[i].invPhotoData == undefined) {

            $.messager.alert('提示', '回单图片为空，不能再次发送', "msg");
            return;
        }
    }

    $.messager.confirm('提示', '您确定要发送这' + rows.length + '条派车单的到达信息吗？', function (b) {
        if (b) {
            // var ids = [];
            // for (i = 0; i < rows.length; i++) {
            //     ids.push(rows[i].id);
            // }
            $.ajax({
                url: baseUrl + 'inv/sendVehicleArriveInfoTOGWMS.do',
                data: {
                    invIds: invIds.join(',')
                },
                dataType: 'json',
                success: function (r) {
                    taskInv_dg.datagrid('load');
                    taskInv_dg.datagrid('unselectAll');
                    if (r == true || r == 'ture')
                        $.messager.show({
                            title: '提示',
                            msg: '发送成功！'
                        });
                    else
                        $.messager.show({
                            title: '提示',
                            msg: '发送失败！'
                        });
                }
            });
        }
    });
}


function cancelTaskInv() {

    var rows = taskInv_dg.datagrid('getSelections');

    if (rows.length < 1) {
        $.messager.alert('提示', '请选择要发送的派车单记录', "msg");
        return;
    }

    var invIds = [];
    for (var i = 0; i < rows.length; i++) {
        invIds.push(rows[i].invId);

        // confirmType = 0,2,10（取消失败），12（车队取消返回-待审核） 不能取消派车单
        if ( rows[i].confirmType == '0' || rows[i].confirmType == '8' )
        ;
        else{
            $.messager.alert('提示', '派车单未发送或派车已确认或中烟已返回成功取消的派车单，不能再次发送！', "msg");
            return;
        }
    }

    $.messager.confirm('提示', '您确定要发送这' + rows.length + '条派车单记录吗？', function (b) {
        if (b) {
            // var ids = [];
            // for (i = 0; i < rows.length; i++) {
            //     ids.push(rows[i].id);
            // }
            $.ajax({
                url: baseUrl + 'inv/cancelInvToGWMS.do',
                data: {
                    invIds: invIds.join(',')
                },
                dataType: 'json',
                success: function (r) {
                    taskInv_dg.datagrid('load');
                    taskInv_dg.datagrid('unselectAll');
                    if (r == true || r == 'ture')
                        $.messager.show({
                            title: '提示',
                            msg: '发送成功！'
                        });
                    else
                        $.messager.show({
                            title: '提示',
                            msg: '发送失败！'
                        });
                }
            });
        }
    });
}

function lockBill(ids) {
    var rows = $("#taskInv_dg").datagrid("getSelections");
    $.ajax({
        type: 'POST',
        url: baseUrl + 'checkBill.do',
        data: {
            "ids": ids.join(',')
        },
        success: function (result) {
            if (result == 'success') {
                $.messager.show({
                    title: '提示',
                    msg: '<span class="label-info">' + rows.length + '</span>条数据审核成功'
                });
                $("#taskInv_dg").datagrid("reload");
            } else {
                $.messager.show({
                    title: '提示',
                    msg: '审核失败'
                });
            }
            $("#taskInv_dg").datagrid('unselectAll');
        }, error: function () {
            $.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
        }
    });
}

function expand_collapse_toggle() {// 展开折叠当前页任务
    $("#taskInv_dg").datagrid("selectRow", 0);
    var a = $('tbody')[4].children[1];// 其实这种方式不具有通用性，先将就罢，如果你想像何以琛那样不愿意将就，那我也没办法
    var b = a.attributes["style"];
    var c = b.value;
    var match = new RegExp("none", "g");// 正则匹配，如果style包含“none”则点击展开，否则折叠
    var d = c.match(match);
    var rows = $("#taskInv_dg").datagrid("getSelections");// 获取当前页所有行
    if (rows.length == 1)
        rows = $("#taskInv_dg").datagrid("getRows");// 获取当前页所有行
    for (var i = 0; i < rows.length; i++) {
        var rowIndexs = $("#taskInv_dg").datagrid("getRowIndex", rows[i]);// 遍历行索引
        if (d == "none")
            taskInv_dg.datagrid('expandRow', rowIndexs);
        else
            taskInv_dg.datagrid('collapseRow', rowIndexs);
    }
}

function append_fleetName() {
    $('#fleetFront').combobox('reload');
    fleetDialog.dialog('open');
    fleetNoInput.validatebox({
        required: true
    });
    fleetForm.form('clear');
    fleetForm.find('[name=type]').val("车队");
    var data = $('#select_Dic').combobox('getData');
    $('#select_Dic').combobox('select', data[0].value);
}

function append_vehicleNo() {
    $('#ownCompanyComboBox').combobox('reload');
    $('#vehicleFront').combobox('reload');
    vehicleDialog.dialog('open');
    vehicleNoInput.validatebox({
        required: true
    });
    vehicleForm.form('clear');
    vehicleForm.find('[name=isjk]').val("是");
    vehicleForm.find('[name=isDhy]').val("否");
    var data = $('#businessType').combobox('getData');
    $('#businessType').combobox('select', data[0].value);
}

function append_clientName() {
    $('#clientFront').combobox('reload');
    clientDialog.dialog('open');
    clientNoInput.validatebox({
        required: true
    });
    clientForm.form('clear');
    clientForm.find('[name=type]').val("客户");
    var data = $('#clientType').combobox('getData');
    $('#clientType').combobox('select', data[0].value);
}

