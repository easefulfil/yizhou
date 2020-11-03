var task_dg;
var editRow = undefined;// 行编辑标志
var lastIndex;
var baseUrl = "/fleet-admin/gwms/";
var task_form;

var editRow = undefined;
var curr_time = new Date();
var year = curr_time.getFullYear();
var month = curr_time.getMonth() + 1;
var date = curr_time.getDate();
var tomorrowTime = year + "-" + month + "-" + (date + 1);
var todayTimeCh = year + "年" + month + "月" + date + "日";
var todayTimeEn = year + "-" + month + "-" + date;
var backFlagData = [];
for (var i = 1; i <= 12; i++) {
    backFlagData.push({"text": i + "月"});
}


$(function () {

    // --------------------------------------------------------------
    $('#dlg').dialog('close');
    task_dg = $('#task_dg').datagrid({
        title: '中烟任务单',
        url: baseUrl + 'task/list.do',
        queryParams: {
            //timeStart:todayTimeEn,
            //timeEnd:todayTimeEn,
            //queryOption:'transportDate',
            //selectTime:'transportDate'
            queryOption: 'receiveTime',
            receiveTime: todayTimeEn
        },
        pagination: true,// 进度条
        pageSize: 30,// 每页显示10条
        pageList: [30, 40, 50, 100, 200, 400, 1000],// 选择每页显示条数
        fit: true,
        fitColumns: false,// 设置false页面变窄时显示横向滚动条
        nowrap: true,// 设置为false表格内容自动折行但是影响性能
        border: false,
        striped: true,
        idField: 'taskId',// 翻页选择标记（便于多页删除）
        sortName: 'taskId',
        sortOrder: 'asc',
        toolbar: '#task_tb',
        onLoadSuccess: onLoadSuccess,
        onClickRow: onClickRow,
        rowStyler: rowStyler,
        remoteSort: false,
        frozenColumns: [[{field: 'checkbox', checkbox: true},
            {field: 'taskId', title: 'taskId',hidden:true},
            // {title : '业务号',field : 'businessId',width :
            // 100,sortable : true,},
        ]],
        columns: [[{
            title: '运输任务单号',
            field: 'taskInvSid',
            width: 120,
            sortable: true
        }, {
            title: '发送时间',
            field: 'receiveTime',
            width: 80,
            sortable: true
        },{
            title: '是否取消',
            field: 'isCancel',
            width: 60,
            sortable: true,
            align: 'center',
            formatter: function isCancel(val, row) {
                if (row.isCancel == '0')
                    return 　'未取消';
                else
                    return '已取消';
            },
            // editor: {
            //     type: 'checkbox',
            //     options: {
            //         on: '是',
            //         off: '否'
            //     }
            // }
        }, {
            title: '发货单位标识',
            field: 'fromCorpSid',
            width: 120,
            sortable: true,
            editor: {
                type: 'validatebox',
            }
        }, {
            title: '发货单位名称',
            field: 'fromCorpName',
            width: 100,
            sortable: true
        }, {
            title: '收货单位标识',
            field: 'toCorpSid',
            width: 100,
            sortable: true
        }, {
            title: '收货单位名称',
            field: 'toCorpName',
            width: 100,
            sortable: true
        }, {
            title: '备注1-3',
            field: 'startFrom',
            width: 100,
            sortable: true,
            editor: {
                type: 'validatebox',
                options: {
                    required: false
                }
            }
        },
            /*
             * {title : '是否带货',field : 'isCarry',width : 100,sortable : true, editor : {
             * type : 'validatebox', options : { required : false } } },
             */
            {
                title: '任务总数',
                field: 'taskTotal',
                width: 60,
                sortable: true
            }, {
                title: '已派车任务',
                field: 'taskBeInvTotal',
                width: 80,
                sortable: true
            }, {
                title: '任务状态',
                field: 'invStatus',
                width: 80,
                sortable: true
            }, {
                title: '派车情况',
                field: 'taskInvSid-',
                width: 100,
                sortable: true,
                formatter: function taskInv(val, row) {
                    // if (row.checkSign == '是')
                    //     return '<img src="../../css/icons/icons/tip.png" align="absmiddle"/>\
            		// <a href="javascript:void(0)" class="l-btn l-btn-plain easyui-tooltips">派车情况</a> ';
                    // else
                        return '<img src="../../easyui/themes/icons/tip.png" align="absmiddle"/>\
            		<a class="l-btn l-btn-plain easyui-tooltips" href="javascript:void(0)" title="点击这里查看和修改任务" \
            		onclick="taskInv(\'' + row.taskInvSid + '\')">派车情况</a>';
                },

            }, {
                title: '录单日期',
                field: 'invTime',
                width: 100,
                sortable: true,
                editor: {
                    type: 'datebox',
                    options: {
                        required: false
                    }
                }
            },]],
        view: detailview,
        detailFormatter: function (index, row) {
            return '<div style="padding:2px"><table id="ddv-' + index + '"></table></div>';
        },
        onExpandRow: function (index, row) {
            $('#ddv-' + index).datagrid({
                queryParams: {
                    // queryOption: 'taskId',
                    taskId: row.taskId
                },
                method: "get",
                // url: "/fleet-admin/vanTask/list.do",
                url: baseUrl + "taskDetail/listByTaskId.do",
                //fitColumns : true,
                singleSelect: true,
                rownumbers: true,
                loadMsg: '',
                height: 'auto',

                columns: [[{
                    field: 'materialCode',
                    title: '物料编码',
                    width: 80,
                    halign: 'center',
                    sortable: true,
                }, {
                    field: 'materialName',
                    title: '物料名称',
                    width: 180,
                    halign: 'center',
                    sortable: true,
                // }, {
                //     field: 'materialBatch',
                //     title: '物料批次',
                //     width: 80,
                //     halign: 'center',
                //     sortable: true,
                // }, {
                //     field: 'supplierSid',
                //     title: '物料供应商标识',
                //     width: 100,
                //     halign: 'center',
                }, {
                    field: 'deliverDate',
                    title: '发货日期',
                    width: 60,
                    halign: 'center',
                }, {
                    field: 'quantity',
                    title: '数量',
                    width: 60,
                }, {
                    field: 'invQuantity',
                    title: '已派车数量',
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
                }, {
                    field: 'invQuantity2',
                    title: '已派车辅助数量',
                    width: 60,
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
                    field: 'createDate',
                    title: '创建日期',
                    width: 80,
                    sortable: true,
                    halign: 'center'
                }, {

                    field: 'invStatus',
                    title: '状态',
                    width: 100,
                    halign: 'center',
                }, {

                    field: 'remark11',
                    title: '备注',
                    width: 200,
                    halign: 'center',
                },]],
                onResize: function () {
                    $('#task_dg').datagrid('fixDetailRowHeight', index);
                },
                onLoadSuccess: function () {
                    setTimeout(function () {
                        $('#task_dg').datagrid('fixDetailRowHeight', index);
                    }, 0);
                }
            });
            $('#task_dg').datagrid('fixDetailRowHeight', index);
        },
        onAfterEdit: function () {
            saveVan();
            task_dg.datagrid("acceptChanges");
            task_dg.datagrid("unselectRow", editRow);
            editRow = undefined;
        },
        onDblClickRow: function (rowIndex, rowData) {// 双击编辑行
            if (rowData.checkSign != '是') {
                $(this).datagrid('beginEdit', rowIndex);
                editRow = rowIndex;
                $(this).datagrid('selectRow', editRow);// 选中编辑行
            }
            if (rowData.checkSign == '是') {
                $.messager.show({
                    title: '提示',
                    msg: '审核通过的数据不允许修改！'
                });

            }
        },
        rowStyler: rowStyler,
    });
});

/*
 * function insertVan(){//末尾插入数据，不与后台交互，支持多行
 * //task_dg.datagrid('endEdit',editRow);
 * //task_dg.datagrid('rejectChanges');//新增行之前取消一切正在执行的操作，避免造成页面混乱
 * task_dg.datagrid('appendRow',{ transportCompany:'一洲货运',//这里可以添加一些默认项 });
 * editRow = task_dg.datagrid('getRows').length-1;//行索引从0开始，所以需要减1
 * task_dg.datagrid('selectRow',editRow); task_dg.datagrid('beginEdit',editRow); }
 */
function insertVan() {
    // task_dg.datagrid('endEdit', lastIndex);
    // $('#task_dg').datagrid('options').singleSelect = true;
    data = {
        //	transportCompany : '一洲车队',
        invTime: todayTimeEn,
        receiveTime: todayTimeEn
    };
    $.ajax({
        url: baseUrl + 'insert.do',
        cache: false,
        dataType: "json",
        success: function (r) {
            if (r.success) {
                // var ret = r.obj.split('&&');
                var ret = r.obj;
                data.id = ret;
                // data.businessId = ret[1];
                task_dg.datagrid('appendRow', data);
                lastIndex = task_dg.datagrid('getRows').length - 1;
                task_dg.datagrid('selectRow', lastIndex);
                task_dg.datagrid('beginEdit', lastIndex);
                task_dg.datagrid('getEditor', {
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

function removeVan() {// 多行删除
    var rows = task_dg.datagrid('getSelections');
    if (rows[0].checkSign == '是') {
        $.messager.show({
            title: '提示',
            msg: '审核通过的数据不允许删除！'
        });
        return;
    }
    if (rows.length > 0 && rows[0].checkSign != '是') {
        var billNos = [];
        for (var i = 0; i < rows.length; i++) {
            billNos.push(rows[i].billNo);
        }
        $.messager.confirm('提示', '您确定要删除这' + rows.length + '条记录吗？', function (b) {
            if (b) {
                var ids = [];
                for (i = 0; i < rows.length; i++) {
                    ids.push(rows[i].id);
                }
                $.ajax({
                    url: baseUrl + 'delete.do',
                    data: {
                        ids: ids.join(',')
                    },
                    dataType: 'json',
                    success: function (r) {
                        task_dg.datagrid('load');
                        task_dg.datagrid('unselectAll');
                        if (r == 'success')
                            $.messager.show({
                                title: '提示',
                                msg: '删除成功！'
                            });
                        else
                            $.messager.show({
                                title: '提示',
                                msg: '删除失败！'
                            });
                    }
                });
            }
        });
    } else {
        $.messager.alert('提示', '请选择要删除的记录', 'error');
    }
}

/*
 * if(selectedRows[0].checkSign == '是'){
 * $.messager.alert('提示','审核通过的数据不允许删除，请在运单中驳回后执行后删除!','error'); return; }
 *
 * if (selectedRows.length > 0) {
 * $.messager.confirm('提示','你确定要删除当前选择的所有项吗？',function(y){ if(y){ var ids = [];
 * for(var i=0,length=selectedRows.length;i<length;i++){
 * ids.push(selectedRows[i].id); } $.ajax({ url : baseUrl+'delete.do', data :
 * {ids : ids.join(',')},//逗号分隔id提交后台删除 dataType : 'json', success :
 * function(result){ task_dg.datagrid('reload');//删除成功，刷新数据 if(result=='success')
 * $.messager.show({title:'提示',msg:'删除成功！'}); else
 * $.messager.show({title:'提示',msg:'删除失败！'}); } }); } }); } else {
 * $.messager.alert('提示', '请选择要删除的记录', 'error'); } }
 */

function editVan() {// 单行修改
    var rows = task_dg.datagrid('getSelections');
    if (rows[0].checkSign == '是') {
        $.messager.show({
            title: '提示',
            msg: '审核通过的数据不允许修改！'
        });
        return;
    }
    if (rows[0].checkSign != '是') {
        /*
         * editRowIndex = undefined; var index =dgId.datagrid('getRowIndex',
         * rows[0]); dgId.datagrid('beginEdit', index); editRowIndex = index;
         * dgId.datagrid('selectRow',editRowIndex);
         * autoChange(dgId,editRowIndex);//构建拖卡的大写转换 if(dgId ==
         * "containerCarry_dg"){ setEditing(editRowIndex);//构建带货中烟自动计算的按钮 }
         */
        for (var i = 0; i < rows.length; i++) {
            var index = task_dg.datagrid('getRowIndex', rows[i]);
            task_dg.datagrid('beginEdit', index);
        }
    }

}

function saveVan() {// 多行保存
    var rows = task_dg.datagrid('getRows');
    for (var i = 0; i < rows.length; i++) {// 保存之前先结束所有编辑状态
        task_dg.datagrid('endEdit', i);
    }
    var changeRows = task_dg.datagrid('getChanges');// 获得发生改变的行
    for (i = 0; i < changeRows.length; i++)
        if (isEmptyObject(changeRows[i])) {
            $.messager.show({
                title: '警告',
                msg: '存在不合法输入'
            });
            return;
        }
    if (changeRows.length) {
        var inserted = task_dg.datagrid('getChanges', "inserted");
        var updated = task_dg.datagrid('getChanges', "updated");
        var effectRow = {};
        if (inserted.length) {
            effectRow["inserted"] = JSON.stringify(inserted);
        }
        if (updated.length) {
            effectRow["updated"] = JSON.stringify(updated);
        }
        $.post(baseUrl + "save.do", effectRow, function (result) {
            if (result == 'success') {
                $.messager.show({
                    title: '提示',
                    msg: '保存成功'
                });
                task_dg.datagrid('reload');
            }
        }, "JSON").error(function () {
            $.messager.show({
                title: '提示',
                msg: '保存失败'
            });
        });
    }
    task_dg.datagrid('unselectAll');
}

function rejectEdit() {// 取消编辑
    editRow = undefined;
    task_dg.datagrid('rejectChanges');
    task_dg.datagrid('unselectAll');
    task_dg.datagrid('reload');
}

function taskInv(taskInvSid) {// 打开任务窗口
    var stateObject = {};
    var title = "浏览器的地址已经改变但是页面不刷新";
    var newUrl = "/fleet-admin/webpage/gwms/task-inv-view.html?taskInvSid=" + taskInvSid;
    history.pushState(stateObject, title, newUrl);
    $('#invItem_div').window('refresh', 'task-inv-view.html?taskInvSid=' + taskInvSid);
    $("#invItem_div").window('open');
    task_dg.datagrid('unselectAll');
}

//查询信息提示
var messagerObj = {
    "timeQueryOption": {
        "receiveTime": "接收时间",
        "invTime": "派车时间"
    },
    "queryOption": {
        "receiveTime": "接收时间",
        "invTime": "派车时间",
        "invStatus": "任务状态",
        "taskInvSid": "任务单ID",
        "fromCorpName": "发货单位名称",
        "toCorpName": "收货单位名称"
    }
};

function goQuery(queryOption) {
    //任务单状态
    var invStatus= $('input[name="invStatusRadio"]:radio:checked').val();
    $("#invStatus").attr("value", invStatus);

    $("#queryOption").attr("value", queryOption);
    var typeRadio = $('input[name="queryRadio"]:radio:checked').val();
    queryOption = (!typeRadio) ? "receiveTime" : typeRadio;
    $("#queryOption").attr("value", queryOption);
    if ($("#timeSelectCombo").combobox('getValue') == 'receiveTime')
        $("#selectTime").val("receiveTime");
    if ($("#timeSelectCombo").combobox('getValue') == 'invTime')
        $("#selectTime").val("invTime");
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
    var currSearchForm = serializeObject($('#taskSearchForm'));
    var msgShow = "";
    if (currSearchForm.timeEnd == "")
        currSearchForm.timeEnd = "今天";
    if (currSearchForm.queryText == "")
        currSearchForm.queryText = "全部";

    if (currSearchForm.selectTime != "") {//查询时间按时间段
        if (currSearchForm.queryOption == "receiveTime") {//单纯地按时间段
            msgShow += "【" + messagerObj.timeQueryOption[currSearchForm.selectTime] +
                "】：" + currSearchForm.timeStart + "--" + currSearchForm.timeEnd;
        } else {//时间段+其他参数
            msgShow += "【" + messagerObj.timeQueryOption[currSearchForm.selectTime] +
                "】：" + currSearchForm.timeStart + "--" + currSearchForm.timeEnd + "<br/>【"
                + messagerObj.queryOption[currSearchForm.queryOption] + "】：" + currSearchForm.queryText;
        }

    } else {//查询时间按装柜时间
        if (currSearchForm.queryOption == "receiceTime")//单纯按装柜时间
            msgShow += "【出车时间】：" + currSearchForm.receiveTime;
        else//装柜时间+其他参数
            msgShow += "【出车时间】：" + currSearchForm.receiveTime + "<br/>【" + messagerObj.queryOption[currSearchForm.queryOption] + "】：" + currSearchForm.queryText;
    }
    $.messager.show({
        title: '提示',
        msg: '当前选择的查询条件为：<br/>' + msgShow,
        width: 300
    });

    $('#task_dg').datagrid('load', serializeObject($('#taskSearchForm')));
    console.info(serializeObject($('#taskSearchForm')));

}

function goClear() {
    $("#invStatus").val('' );
    $('#queryText').val('');
    $('#timeStart').datebox('setValue', '');
    $('#timeEnd').datebox('setValue', '');
    $('#transDate').datebox('setValue', todayTimeEn);
    $("#timeSelectCombo").combobox('setValue', '--请选择--');
    $('#queryOption').val('receiveTime');
    $("#selectTime").val('');
    $('input:checked').removeAttr("checked");

    goQuery('receiveTime');
}

function importVan() {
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
                task_dg.datagrid('load');
                $('#uploadFile').window('close');
            }
        });
    });
}

function rejectChooseExcel() {
    $("#uploadFile").window('close');
}

function checkBill() {
    var rows = $("#task_dg").datagrid("getSelections");
    console.log(rows);
    if (rows[0].checkSign == '是') {
        $.messager.show({
            title: '提示',
            msg: '所选数据已经审核，请重新选择！'
        });
        return;
    }

    for (var i = 0; i < rows.length; i++) {
        if (rows[i].vehicleNo == "" || rows[i].clientName == "") {
            $.messager.show({
                title: '提示',
                msg: '请检查车号、客户是否为空'
            });
            return;
        }
    }
    if (rows.length > 0 && rows[0].checkSign != '是') {
        $.messager.confirm('提示', '您即将审核<span class="label-info">' + rows.length + '</span>条数据，审核后数据将不能修改、删除，您确定执行此操作吗？', function (r) {
            if (r) {
                var ids = [];
                for (var i = 0; i < rows.length; i++) {
                    ids.push(rows[i].id);
                }
                lockBill(ids);
            }
        });
    }
}

function lockBill(ids) {
    var rows = $("#task_dg").datagrid("getSelections");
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
                $("#task_dg").datagrid("reload");
            } else {
                $.messager.show({
                    title: '提示',
                    msg: '审核失败'
                });
            }
            $("#task_dg").datagrid('unselectAll');
        }, error: function () {
            $.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
        }
    });
}

function expand_collapse_toggle() {// 展开折叠当前页任务
    $("#task_dg").datagrid("selectRow", 0);
    var a = $('tbody')[4].children[1];// 其实这种方式不具有通用性，先将就罢，如果你想像何以琛那样不愿意将就，那我也没办法
    var b = a.attributes["style"];
    var c = b.value;
    var match = new RegExp("none", "g");// 正则匹配，如果style包含“none”则点击展开，否则折叠
    var d = c.match(match);
    var rows = $("#task_dg").datagrid("getSelections");// 获取当前页所有行
    if (rows.length == 1)
        rows = $("#task_dg").datagrid("getRows");// 获取当前页所有行
    for (var i = 0; i < rows.length; i++) {
        var rowIndexs = $("#task_dg").datagrid("getRowIndex", rows[i]);// 遍历行索引
        if (d == "none")
            task_dg.datagrid('expandRow', rowIndexs);
        else
            task_dg.datagrid('collapseRow', rowIndexs);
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


