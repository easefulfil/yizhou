var curr_time = new Date();
var year = curr_time.getFullYear();
var month = curr_time.getMonth() + 1;
var date = curr_time.getDate();
var tomorrowTime = year + "-" + month + "-" + (date + 1);
var todayTimeCh = year + "年" + month + "月" + date + "日";
var todayTimeEn = year + "-" + month + "-" + date;
var businessType = 'container';
$("#tomorrow").datebox({
    onSelect: function(date) {
        $('#timeStart').datebox('setValue', '');
        $('#timeEnd').datebox('setValue', '');
        $("#selectTime").combobox('setValue', '--请选择--');
        $('#timeQueryOption').val('');
        goQuery('startTime');
    }
}).datebox("setValue", tomorrowTime);
var tabId = $('#container_tabs').tabs('getSelected').context.id;
var dgId = $('#' + tabId + '_dg'); //初始化获取当前选择的dg对象
$('#container_tabs').tabs({
    onSelect: function() {
        $('#calender').window('close');
        /*var tab = $('#container_tabs').tabs('getSelected');
        var url = $(tab.panel('options').content).attr('href');
        $('#container_tabs').tabs('update', {
            tab: tab,
            options: {
                href: url
            }
        });*/
        var selectedTab = $('#container_tabs').tabs('getSelected').context;
        var dgIdTemp = selectedTab.id + "_dg"; //获取当前操作（选择）的dg的id并构造对应的dg对象
        tabId = selectedTab.id;
        dgId = $("#" + dgIdTemp);

    }
});

var onLoadSuccess = function(data) {
    if (data.rows.length > 0) {
        //循环判断操作为新增的不能选择
        for (var i = 0; i < data.rows.length; i++) {
            //根据checkSign让某些行不可选
            if (data.rows[i].checkSign == "是") {
            	$("#container_tb").next().find("input[type=checkbox]")[i+1].disabled = true;
                //$("input[type='checkbox']")[i + 1].disabled = true;
            }
        }
    }
};
var onClickRow = function(rowIndex, rowData) {
    //加载完毕后获取所有的checkbox遍历
	//由于easyui布局后DOM中不能取得dg所在的table的id，因此通过兄弟节点查找table中对应的checkbox项
	$("#container_tb").next().find("input[type=checkbox]").each(function(index, el) {
        //如果当前的复选框不可选，则不让其选中
        if (el.disabled == true) {
            dgId.datagrid('unselectRow', index - 1);
        }
    });
};

var rowStyler = function(index, row) {
    if (row.checkSign == "是") {
        return 'background-color:#F4F4F4;color:#9C9C9C;';
    }
};
var columnNameJSON = {
    "id": "业务号",
    "clientEmail": "●收件邮箱",
    "billNo": "提单号",
    "fleetNameTxt": "车队",
    "vehicleNo": "车号",
    "driverName": "司机姓名",
    "driverTel": "驾驶员电话",
    "clientTel": "客户电话",
    "boxNo": "箱号",
    "sealNo": "封号",
    "startAddr": "装柜地点",
    "startTime": "装柜（发运）时间",
    "reachTime": "到厂时间",
    "factoryTel": "工厂联系电话",
    "money": "托卡费",
    "whiteCon": "白卡"
};
var baseURL = "/fleet-admin/container/";

//根据指定的月份进行审核检查
$(function() {
    $('#cc').calendar({
        onSelect: function(date) {
            var notCheck = date.getFullYear() + "-" + (date.getMonth() + 1) + "-" + date.getDate();
            if (tabId == 'container') { //判断当前是拖卡还是带货
                $("#tomorrow").datebox("setValue", notCheck);
                goQuery('startTime');
            } else {
                $("#carryTime").datebox("setValue", notCheck);
                goQuery2('startTime');
            }
        }
    });
    $('#cc .calendar-header .calendar-prevmonth').click(function() {
        var options = $('#cc').calendar('options');
        //根据当前月份查找未审核的日前
        setCalendarCSS(options.year + "-" + options.month, businessType);

    });

    $('#cc .calendar-header .calendar-nextmonth').click(function() {
        var options = $('#cc').calendar('options');
        //alert(options.year + ":" + options.month);
        //根据当前月份查找未审核的日前
        setCalendarCSS(options.year + "-" + options.month, businessType);

    });

    $('#cc .calendar-header .calendar-prevyear').click(function() {
        var options = $('#cc').calendar('options');
        //alert(options.year + ":" + options.month);
        //根据当前月份查找未审核的日前
        setCalendarCSS(options.year + "-" + options.month, businessType);

    });

    $('#cc .calendar-header .calendar-nextyear').click(function() {
        var options = $('#cc').calendar('options');
        //alert(options.year + ":" + options.month);
        //根据当前月份查找未审核的日前
        setCalendarCSS(options.year + "-" + options.month, businessType);

    });

    $('#costEmail').click(function() {
        //费用邮件发送
        //首先获取费用表中isCarry=0的拖卡费用，然后加载到fieldArray中
        var businessIds = [];
        var rows = dgId.datagrid("getSelections");
        for (var i = 0; i < rows.length; i++) {
            businessIds.push(rows[i].id);
        }
        $.ajax({
            type: 'POST',
            url: baseUrl + 'getContainerCosts.do',
            data: {
                "businessIds": businessIds.join(',')
            },
            success: function(costs) {
                fieldArray = ['clientEmail', 'id', 'billNo', 'boxNo', 'sealNo'];
                var emailName = ['费用'];
                sendEmail('#emailDialog', '#emailForm', fieldArray, emailName, costs);
            },error:function(){
				$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
			}
        });
    });

    $('#docEmail').click(function() {
        //出车信息邮件发送
        var fieldArray = ['clientEmail', 'id', 'driverTel', 'billNo', 'boxNo', 'sealNo', 'startAddr'];
        emailName = ['出车信息'];
        costs = [];
        sendEmail('#emailDialog', '#emailForm', fieldArray, emailName, costs);
    });

    $('#otherEmail').click(function() {
        //其他邮件发送（可选字段）
        var fieldArray = ['clientEmail', 'id'];
        var emailName = ['运单信息'];
        costs = [];
        sendEmail('#otherEmailDialog', '#otherEmailForm', fieldArray, emailName, costs);
    });

    $('.checkFields').click(function() {
        //复选框选择字段
        var fieldArray = ['clientEmail', 'id'];
        var emailName = ['运单信息'];
        costs = [];
        $(".checkFields").each(function(index) {
            if (this.checked) {
                fieldArray.push(this.value);
            }
        });
        sendEmail('#otherEmailDialog', '#otherEmailForm', fieldArray, emailName, costs);
    });

    $('#sendWeixin').click(function() {
        //微信发送
        var fieldArray = ['driverTel', 'id', 'fleetNameTxt', 'driverName', 'billNo', 'startAddr', 'startTime'];
        sendWeixin(dgId, '#weixinDialog', '#weixinForm', fieldArray);
    });

    $('#docSms').click(function() {
        //短信发送
        var fieldArray = ['driverTel', 'id', 'billNo', 'startAddr', 'startTime'];
        sendSms(dgId, '#smsDialog', '#smsForm', fieldArray);
    });

    $('#sendWeixinSms').click(function() {
        //客户短信、微信发送
        var selectRows = dgId.datagrid('getSelections');
        if (selectRows.length == 0) {
            $.messager.alert('提示', '请选择需要发送的手机号！', 'error');
            return;
        }
        var fieldArray = ['clientTel', 'id', 'driverName', 'driverTel', 'billNo', 'boxNo', 'sealNo', 'startAddr', 'whiteCon'];
        sendWeixinSms(dgId, '#commonMsgDialog', '#commonMsgForm', fieldArray);
    });

    $('#viewSms').click(function() {
        //查看每个手机号的短信
        var rows = dgId.datagrid('getSelections');
        if (rows.length == 0) {
            $.messager.show({
                title: '提示',
                msg: '请选择一条托单中驾驶员手机号对应的短信！'
            });
            return;
        }
        if (rows.length > 1) {
            $.messager.show({
                title: '提示',
                msg: '每次只能查看一条，如需查询所有历史短信，请选择“查询历史短信”菜单！'
            });
            return;
        }
        var stateObject = {};
        var title = "浏览器的地址已经改变但是页面不刷新";
        var newUrl = "/fleet-admin/webpage/container/recentSms.html?incomingNum=" + rows[0].driverTel;
        history.pushState(stateObject, title, newUrl);
        $('#popWindow').empty();
        $('#popWindow').window({
            modal: true,
            collapsible: false,
            width: 830,
            height: 450,
            href: 'recentSms.html?incomingNum=' + rows[0].driverTel,
            title: '查看最新短信',
            onClose: function() {
                dgId.datagrid('unselectAll');
            },
            onMinimize: function() {
                dgId.datagrid('unselectAll');
            },
        });
    });

    $('#historySms').click(function() {
        //查询历史短信
        //var $parent = self.parent.$; //在父窗体弹出
        //$parent('#popWindow').empty();
        //$parent('#popWindow').window({
        $('#popWindow').empty();
        $('#popWindow').window({
            modal: true,
            collapsible: false,
            width: 830,
            height: 450,
            href: 'historySms.html',
            title: '查询历史短信',
            onClose: function() {
                dgId.datagrid('unselectAll');
            },
        });
    });

    // 导出出车信息Excel
    $('#docExcel').click(function() {
        exportDocExcel(tabId);
    });
    // 导出费用Excel
    $('#costExcel').click(function() {
        exportCostExcel(tabId);
    });
});

//邮件内容加载
function sendEmail(dialogID, formID, fieldArray, emailName, costs) {
    searchEmailCookie(); //加载发件邮箱cookie
    var rows = dgId.datagrid('getSelections');
    if (rows.length > 0) {
        var businessIds = [];
        var contents = [];
        for (var i = 0; i < rows.length; i++) {
            businessIds.push(rows[i].id);
        }
        $.each(rows,
        function(i, row) {
            var msg = '';
            var businessId = '';
            $.each(fieldArray,
            function(i, value) {
                if (value == 'id') businessId = row[value];
                msg += columnNameJSON[value] + ":" + row[value] + ";";
            });
            //获取费用邮件
            msg = msg + getCostsArray(businessId, costs);
            contents.push(msg);
            $(formID).form('load', {
                employeeName: $.cookie("userName"),
                businessId: businessIds.join(','),
                subject: todayTimeCh + emailName,
                content: contents.join('\r\n'),
                emailtips: rows.length,
            });
            //$(formID).form('clear');
        });
        fEmailDialog(dialogID, formID).dialog('open');
    } else {
        $.messager.show({
            msg: '请选择需要发送的邮件！',
            title: '提示'
        });
    }
}

function getCostsArray(businessId, costs) { //发送费用的时候根据businessId匹配费用
    var s = '';
    $.each(costs,
    function(i, cost) {
        if (businessId == costs[i].businessId) s += "结算单位:" + costs[i].fleetName + ";" + "发生日期:" + costs[i].happenDate + ";" + "收/付:" + costs[i].inExp + ";" + "费用:" + costs[i].costName + ";" + "金额:" + costs[i].money + ";" + "备注:" + costs[i].remark + ".";
    });
    s = s.split("."),
    len = s.length;
    for (var i = 1; i <= len; i++) { //将费用表上序号，增加可读性
        if ("" != s[i - 1]) {
            s[i - 1] = "【" + i + "】" + s[i - 1];
        }
    }
    t = s.join(".");
    return t;
}

//邮件发送定义及功能实现 '#emailDialog'
function fEmailDialog(emailDialogID, formID) {
    return emailDialog = $(emailDialogID).show().dialog({
        modal: true,
        width: 800,
        height: 320,
        title: '邮件发送',
        buttons: [{
            text: '发送',
            iconCls: 'icon-ok',
            handler: function() {
                $.messager.progress(); // 显示进度条
                $(formID).form('submit', {
                    url: '/fleet-webservice/v1/mail/sendMail.do',
                    onSubmit: function() {
                        var fromEmail = document.getElementById("baseEmailAddr").value;
                        var emailPassword = document.getElementById("baseEmailPassword").value;
                        addCookie("fromEmail", fromEmail, 7, "/");
                        addCookie("emailPassword", emailPassword, 7, "/");
                        var isValid = $(this).form('validate');
                        if (!isValid) {
                            $.messager.progress('close'); // 如果表单是无效的则隐藏进度条
                        }
                        return isValid; // 返回false终止表单提交
                    },
                    success: function(result) {
                        console.info(result);
                        if (result == '{"errorCode":"500","errorMsg":"INTERNAL_SERVER_ERROR"}') {
                            $.messager.alert('提示', '收件邮箱不符合邮箱格式（请注意邮箱前后的符号分隔），发送失败！', 'error');
                            $.messager.progress('close');
                            return;
                        }
                        var data = eval(result); //后台返回的是json字符串，应该通过eval将其对象化
                        var resultStr = "";
                        for (var i = 0; i < data.length; i++) {
                            resultStr += "邮箱:" + data[i].address + "，结果:" + data[i].result + "<br/>";
                        }
                        if (result == "") {
                            $.messager.progress('close'); // 如果提交成功则隐藏进度条
                            $(formID).form('clear');
                            $.messager.alert('提示', resultStr);
                            emailDialog.dialog('close');
                        } else {
                            $.messager.progress('close'); // 如果表单是无效的则隐藏进度条
                            $.messager.alert('提示', resultStr);
                            emailDialog.dialog('close');
                        }
                    },
                    error: function(result) {
                        console.info(result);
                    }
                });
            }
        },
        {
            text: '取消',
            iconCls: 'icon-redo',
            handler: function() {
                emailDialog.dialog('close');
                $(formID).form('clear');
                dgId.datagrid('rejectChanges');
                dgId.datagrid('unselectAll');
            }
        }]
    }).dialog('close');

};

//微信内容加载
function sendWeixin(dgId, dialogID, formID, fieldArray) {
    console.info(dgId);
    var rows = dgId.datagrid('getSelections');
    if (rows.length > 0) {
        var phones = [];
        var contents = [];
        for (var i = 0; i < rows.length; i++) {
            phones.push(rows[i].driverTel);
        }
        $.each(rows,
        function(i, row) {
            var msg = '';
            $.each(fieldArray,
            function(i, value) {
                msg += columnNameJSON[value] + ":" + row[value] + ";";
            });
            contents.push(msg);
            $(formID).form('load', {
                employeeName: $.cookie("userName"),
                phone: phones.join(','),
                content: contents.join('\r\n'),
                smstips: rows.length,
            });
        });
        fWeixinDialog(dgId, dialogID, formID).dialog('open');
    } else {
        $.messager.show({
            msg: '请选择需要发送的信息！',
            title: '提示'
        });
    }
}

//微信发送定义及功能实现 '#weixinDialog'
function fWeixinDialog(dgId, dialogID, formID) {
    return weixinDialog = $(dialogID).show().dialog({
        modal: true,
        width: 800,
        height: 300,
        title: '发送微信',
        iconCls: 'icon-weixin',
        buttons: [{
            text: '发送',
            iconCls: 'icon-ok',
            handler: function() {
                $.messager.progress(); // 显示进度条
                $.ajax({
                    type: "POST",
                    url: '/fleet-welive/weixinTemplateMessage/sendTaskToDriver.do',
                    data: {
                        content: $("#wxContent").val(),
                        employeeName: $.cookie("userName")
                    },
                    dataType: "json",
                    //                    crossDomain: true,
                    success: function(result) {
                        console.info(result); //result就是后台的result
                        var data = eval(result); //后台返回的是json字符串，应该通过eval将其对象化
                        var resultStr = "";
                        for (var i = 0; i < data.length; i++) {
                            resultStr += "手机号:" + data[i].phone + "，结果:" + data[i].result + "<br/>";
                        }
                        console.info(resultStr);
                        if (result == "") {
                            $.messager.progress('close'); // 如果提交成功则隐藏进度条
                            $(formID).form('clear');
                            $.messager.alert('提示', resultStr);
                            weixinDialog.dialog('close');
                        } else {
                            $.messager.progress('close'); // 如果表单是无效的则隐藏进度条
                            $.messager.alert('提示', resultStr);
                            weixinDialog.dialog('close');
                            //$.messager.show({ title : '提示',msg : d});
                        }

                    },
                    error: function(XMLHttpRequest, textStatus, errorThrown) {
                        //通常情况下textStatus和errorThrown只有其中一个包含信息
                        this; //调用本次ajax请求时传递的options参数
                        //weixinDialog.dialog('close');
                        $.messager.progress('close');
                        $.messager.alert('提示', '内部错误');
                    }
                });
            }
        },
        {
            text: '取消',
            iconCls: 'icon-redo',
            handler: function() {
                $(formID).form('clear');
                weixinDialog.dialog('close');
                dgId.datagrid('unselectAll');
            }
        }]
    }).dialog('close');

};

//客户微信、短信内容加载
function sendWeixinSms(dgId, dialogID, formID, fieldArray) {
    var rows = dgId.datagrid('getSelections');
    var contents = [];
    $.each(rows,
    function(i, row) {
        var msg = '';
        $.each(fieldArray,
        function(i, value) {
            msg += columnNameJSON[value] + ":" + row[value] + ";";
        });
        contents.push(msg);
        $(formID).form('load', {
            employeeName: $.cookie("userName"),
            Content: contents.join('\r\n'),
            smstips: rows.length,
        });
    });
    fWeixinSmsDialog(dgId, dialogID, formID).dialog('open');
}
//客户微信、短信发送定义及功能实现
function fWeixinSmsDialog(dgId, dialogID, formID) {
    return commonMsgDialog = $(dialogID).show().dialog({
        modal: true,
        width: 800,
        height: 320,
        title: '发送短信/微信',
        iconCls: 'icon-weixin',
        buttons: [{
            text: '发送短信',
            iconCls: 'icon-sms',
            handler: function() {
                $.messager.progress(); // 显示进度条
                $(formID).form('submit', {
                    url: '/fleet-webservice/v1/Message/sendMessageCommon.do',
                    onSubmit: function() {
                        var isValid = $(this).form('validate');
                        if (!isValid) {
                            $.messager.progress('close'); // 如果表单是无效的则隐藏进度条
                        }
                        return isValid; // 返回false终止表单提交
                    },
                    success: function(result) {
                        console.info(result); //result就是后台的result
                        if (result == '{"errorCode":"500","errorMsg":"INTERNAL_SERVER_ERROR"}') {
                            $.messager.alert('提示', '手机号不符合格式（请注意手机号前后的符号分隔），发送失败！', 'error');
                            $.messager.progress('close');
                            return;
                        }
                        var data = eval(result); //后台返回的是json字符串，应该通过eval将其对象化
                        var resultStr = "";
                        for (var i = 0; i < data.length; i++) {
                            resultStr += "手机号:" + data[i].phone + "，结果:" + data[i].result + "<br/>";
                        }
                        $.messager.progress('close'); // 如果提交成功则隐藏进度条
                        $(formID).form('clear');
                        $.messager.alert('提示', resultStr);
                        commonMsgDialog.dialog('close');
                    }
                });
            }
        },
        {
            text: '发送微信',
            iconCls: 'icon-weixin',
            handler: function() {
                $.messager.progress(); // 显示进度条
                $.ajax({
                    type: "POST",
                    url: '/fleet-welive/weixinTemplateMessage/sendTaskToDriver.do',
                    data: {
                        content: $("#commentContent").val(),
                        //employeeName:$.cookie("userName")
                    },
                    dataType: "json",
                    //crossDomain: true,
                    success: function(result) {
                        console.info(result); //result就是后台的result
                        var data = eval(result); //后台返回的是json字符串，应该通过eval将其对象化
                        var resultStr = "";
                        for (var i = 0; i < data.length; i++) {
                            resultStr += "手机号:" + data[i].phone + "，结果:" + data[i].result + "<br/>";
                        }
                        console.info(resultStr);
                        $.messager.progress('close'); // 如果提交成功则隐藏进度条
                        $(formID).form('clear');
                        $.messager.alert('提示', resultStr);
                        commonMsgDialog.dialog('close');
                    },
                    error: function(XMLHttpRequest, textStatus, errorThrown) {
                        //通常情况下textStatus和errorThrown只有其中一个包含信息
                        this; //调用本次ajax请求时传递的options参数
                        $.messager.progress('close');
                        $.messager.alert('提示', '内部错误');
                    }
                });
            }
        },
        {
            text: '取消',
            iconCls: 'icon-redo',
            handler: function() {
                $(formID).form('clear');
                commonMsgDialog.dialog('close');
                dgId.datagrid('unselectAll');
            }
        }]
    }).dialog('close');
};

//短信内容加载
function sendSms(dgId, dialogID, formID, fieldArray) {
    var rows = dgId.datagrid('getSelections');
    if (rows.length > 0) {
        var phones = [];
        var contents = [];
        for (var i = 0; i < rows.length; i++) {
            phones.push(rows[i].driverTel);
        }
        $.each(rows,
        function(i, row) {
            var msg = '';
            $.each(fieldArray,
            function(i, value) {
                msg += columnNameJSON[value] + ":" + row[value] + ";";
            });
            contents.push(msg);
            $(formID).form('load', {
                username: 'zy87302728',
                Password: '1C1D28F7C44F322A142D1126A003A588',
                employeeName: $.cookie("userName"),
                Phones: phones.join(','),
                Content: contents.join('\r\n'),
                smstips: rows.length,
            });
        });
        fSmsDialog(dgId, dialogID, formID).dialog('open');
    } else {
        $.messager.show({
            msg: '请选择需要发送的信息！',
            title: '提示'
        });
    }
}
//短信发送定义及功能实现 '#smsDialog'
function fSmsDialog(dgId, DialogID, formID) {
    $(".tr").css('display', 'none'); //不显示用户名和密码
    return smsDialog = $(DialogID).show().dialog({
        modal: true,
        width: 800,
        height: 300,
        title: '发送短信',
        iconCls: 'icon-sms',
        buttons: [{
            text: '发送',
            iconCls: 'icon-ok',
            handler: function() {
                $.messager.progress(); // 显示进度条
                $(formID).form('submit', {
                    url: '/fleet-webservice/v1/Message/sendMessage.do',
                    onSubmit: function() {
                        var isValid = $(this).form('validate');
                        if (!isValid) {
                            $.messager.progress('close'); // 如果表单是无效的则隐藏进度条
                        }
                        return isValid; // 返回false终止表单提交
                    },
                    success: function(result) {
                        console.info(result); //result就是后台的result
                        if (result == '{"errorCode":"500","errorMsg":"INTERNAL_SERVER_ERROR"}') {
                            $.messager.alert('提示', '手机号不符合格式（请注意手机号前后的符号分隔），发送失败！', 'error');
                            $.messager.progress('close');
                            return;
                        }
                        var data = eval(result); //后台返回的是json字符串，应该通过eval将其对象化
                        var resultStr = "";
                        for (var i = 0; i < data.length; i++) {
                            resultStr += "手机号:" + data[i].phone + "，结果:" + data[i].result + "<br/>";
                        }
                        if (result == "") {
                            $.messager.progress('close'); // 如果提交成功则隐藏进度条
                            $(formID).form('clear');
                            $.messager.alert('提示', resultStr);
                            smsDialog.dialog('close');
                        } else {
                            $.messager.progress('close'); // 如果表单是无效的则隐藏进度条
                            $.messager.alert('提示', resultStr);
                            smsDialog.dialog('close');
                            //$.messager.show({ title : '提示',msg : d});
                        }

                    }
                });
            }
        },
        {
            text: '取消',
            iconCls: 'icon-redo',
            handler: function() {
                smsDialog.dialog('close');
                dgId.datagrid('unselectAll');
            }
        }]
    }).dialog('close');

};

function exportDocExcel(tabId) { //导出出车信息
    var businessType = "";
    if (tabId == "container") {
        businessType = "containerInfo";
    } else {
        businessType = "containerCarryInfo";
    }
    var rows = dgId.datagrid('getSelections');
    if (rows.length == 0) {
        $.messager.show({title:'提示', msg:'请选择要导出的出车信息！'});
        return;
    }
    $.messager.confirm('提示', '您当前共选择<span style="color:red">' + rows.length + '</span>条记录，是否立即导出？',
    function(b) {
        if (b) {
            var Ids = [];
            for (var i = 0; i < rows.length; i++) {
                Ids.push(rows[i].id);
            }
            var url = "/fleet-admin/employee/estaticExcle.do?type=" + businessType + "&Id=" + Ids.join(',');
            window.location.href = url;
        }
    });

}

/*
 *  增加函数参数tabId
 */
function exportCostExcel(tabId) { //导出费用
    var businessType = "";
    if (tabId == "container") {
        businessType = "containerFee";
    } else {
        businessType = "containerCarryFee";
    }
    var rows = dgId.datagrid('getSelections');
    var Ids = [];
    for (var i = 0; i < rows.length; i++) {
        Ids.push(rows[i].id);
    }
    if (rows.length == 0) {
        $.messager.show({title:'提示', msg:'请选择要导出的费用！'});
        return;
    }
    $.ajax({
        type: 'GET',
        url: "/fleet-admin/employee/estaticExcle.do?type=" + businessType + "&Id=" + Ids.join(','),
        data: {
            Id: Ids.join(','),
        },
        success: function(result) {
            if (result == "error") {
                $.messager.show({title:'提示', msg:'所选托单没有费用可以导出！'});
                return;
            } else {
                $.messager.confirm('提示', '您当前共选择<span style="color:red">' + rows.length + '</span>条记录，是否立即导出？',
                function(b) {
                    if (b) {
                        var url = "/fleet-admin/employee/estaticExcle.do?type=containerFee&Id=" + Ids.join(',');
                        window.location.href = url;
                    }
                });
            }
        },error:function(){
			$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
		}
    });
}

//textarea内容禁止手动换行
function checkEnter(e) {
    var et = e || window.event;
    var keycode = et.charCode || et.keyCode;
    if (keycode == 13) {
        if (window.event) window.event.returnValue = false;
        else e.preventDefault(); //for firefox
    }
}
//文本内空格自动消除
function ignoreSpaces(string) {
    var temp = "";
    string = '' + string;
    splitstring = string.split(" ");
    for (var i = 0; i < splitstring.length; i++) temp += splitstring[i];
    return temp;
}
/**实现功能，保存发件邮箱和密码信息到cookie中。当发送窗口被打开时，就查询cookie**/
function searchEmailCookie() {
    var emailValue = getCookieValue("fromEmail");
    document.getElementById("baseEmailAddr").value = emailValue;
    document.getElementById("otherEmailAddr").value = emailValue;
    var passwordValue = getCookieValue("emailPassword");
    document.getElementById("baseEmailPassword").value = passwordValue;
    document.getElementById("otherEmailPassword").value = passwordValue;
}
// 审核检查
function popcalender(type) { // open calender
    businessType = type;
    // 获得日的年月份
    var options = $('#cc').calendar('options');
    var currYearmonth = options.year + "-" + options.month;
    // to-do 根据年月调用后台获取具有未审核记录的日前数,
    setCalendarCSS(currYearmonth, type);

    $('#calender').window('open');
}

//设置有未审核记录的日期样式
function setCalendarCSS(currYearmonth, type) {

    $.ajax({
        type: 'GET',
        url: baseUrl + 'auditCheck.do',
        dataType: "json",
        data: {
            option: currYearmonth,
            businessType: type
        },
        success: function(result) { //result is map,key is date,value is count of unchecked container item.
            $('.calendar-day').css('background-color', '');
            for (var key in result) {
                //设置为审核日期的样式
                $("#cc td[abbr='" + key + "']").css('background-color', '#FF7373');
            }
        },error:function(){
			$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
		}
    });
}

function zeroFormatter(value, rowData, rowIndex) { //datagrid中数据库int类型值为空显示0处理
    if (value == "") return "";
    else return value;
}
function containerOtherCosts(businessId) { // 打开拖卡费用编辑窗口
    var stateObject = {};
    var title = "浏览器的地址已经改变但是页面不刷新";
    var newUrl = "/fleet-admin/webpage/container/container-costs.html?businessId=" + businessId;
    history.pushState(stateObject, title, newUrl);
    $('#moneyWin').window('refresh', 'container-costs.html?businessId=' + businessId);

    $("#moneyWin").window('open');
    dgId.datagrid('unselectAll');
}
function carryManage(businessId, clerkName) { // 打开带货信息窗口,传递businessId及客户
    /*下面四行代码是将浏览器的地址改为一个可以用“？”传递参数的地址，但页面实际上不会发生刷新，便于接收参数，可单独查看该页面显示效果，^_^*/
    var stateObject = {};
    var title = "浏览器的地址已经改变但是页面不刷新";
    var newUrl = "/fleet-admin/webpage/container/container-carry.html?businessId=" + businessId;
    history.pushState(stateObject, title, newUrl);
    $('#cm').window('refresh', 'container-carry.html?businessId=' + businessId);
    $("#cm").window('open');
    dgId.datagrid('unselectAll'); //only select current row when click
}
function containerLog(type) {

    //打开单证日志窗口
    row = dgId.datagrid("getSelected");
    rows = dgId.datagrid("getSelections");
    if (row == null) {
        $.messager.show({title:'提示', msg:'请选择要追踪的一条托单！'});
        return;
    }
    if (rows.length > 1) {
        $.messager.show({title:'提示', msg:'一次只能查看一条托单的跟踪信息！'});
        return;
    }
    var stateObject = {};
    var title = "浏览器的地址已经改变但是页面不刷新";
    var newUrl = "/fleet-admin/webpage/container/container-log.html?businessId=" + row.id + '&type=' + type;
    history.pushState(stateObject, title, newUrl);
    $('#popWindow').empty();
    $('#popWindow').window({
        modal: true,
        collapsible: false,
        width: 830,
        height: 450,
        href: 'container-log.html?businessId=' + row.id + '&type=' + type,
        title: '单证追踪',
        onClose: function() {
            dgId.datagrid('unselectAll');
        },
    });
}
