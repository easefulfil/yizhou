var columnNameJSON = {
    "id": "业务号",
    "clientEmail": "●收件邮箱",
    "vehicleStatus": "车辆状态",
    "driverName": "司机名字",
    "driverTel": "车号",
    "driverName": "司机姓名",
    "driverTel": "司机电话",
    "startFrom": "出发地点",
    "realMileage": "实际里程",
    "outputValue": "产值"
};
var baseURL = "";

$(function () {
    $("#transDate").datebox({
        onSelect: function (date) {
            $("#timeStart").datebox("setValue", "");
            $("#timeEnd").datebox("setValue", "");
            $("#timeSelectCombo").combobox('setValue', '--请选择--');
            goQuery('startTime');
        }
    }).datebox('setValue', todayTimeEn);
});

function selectTime() {
    var vs = $('#timeSelectCombo  option:selected').val();
    if (vs == '--请选择--') {
        $("#selectTime").val('');
    }
}


var onLoadSuccess = function (data) {
    if (data.rows.length > 0) {
        //循环判断操作为新增的不能选择
        for (var i = 0; i < data.rows.length; i++) {
            //根据checkSign让某些行不可选
            if (data.rows[i].checkSign == "是") {
                $("input[type='checkbox']")[i + 1].disabled = true;
            }
        }
    }
};
var onClickRow = function (rowIndex, rowData) {
    //加载完毕后获取所有的checkbox遍历
    $("input[type='checkbox']").each(function (index, el) {
        //如果当前的复选框不可选，则不让其选中
        if (el.disabled == true) {
            $('#taskInv_dg').datagrid('unselectRow', index - 1);
        }
    });
};

var rowStyler = function (index, row) {
    if (row.checkSign == "是") {
        return 'background-color:#F4F4F4;color:#9C9C9C;';
    }
};
//根据指定的月份进行审核检查
$(function () {
    $('#cc .calendar-header .calendar-prevmonth').click(function () {
        var options = $('#cc').calendar('options');
        setCalendarCSS(options.year + "-" + options.month, businessType);

    });

    $('#cc .calendar-header .calendar-nextmonth').click(function () {
        var options = $('#cc').calendar('options');
        setCalendarCSS(options.year + "-" + options.month, businessType);

    });

    $('#cc .calendar-header .calendar-prevyear').click(function () {
        var options = $('#cc').calendar('options');
        setCalendarCSS(options.year + "-" + options.month, businessType);

    });

    $('#cc .calendar-header .calendar-nextyear').click(function () {
        var options = $('#cc').calendar('options');
        setCalendarCSS(options.year + "-" + options.month, businessType);

    });


    $('#cc').calendar({
        onSelect: function (date) {
            var notCheck = date.getFullYear() + "-" + (date.getMonth() + 1)
                + "-" + date.getDate();
            $("#transDate").datebox("setValue", notCheck);
            goQuery('startTime');
        }
    });

    $('#costEmail').click(function () {
        //费用邮件发送
        //首先获取费用表中isCarry=0的拖卡费用，然后加载到fieldArray中
        var businessIds = [];
        var rows = $("#taskInv_dg").datagrid("getSelections");
        for (var i = 0; i < rows.length; i++) {
            businessIds.push(rows[i].id);
        }
        $.ajax({
            type: 'POST',
            url: '/fleet-admin/container/getContainerCosts.do',
            data: {"businessIds": businessIds.join(',')},
            success: function (costs) {
                console.info(costs);
                var costsArray = [];
                for (var i = 0; i < costs.length; i++) {
                    costsArray.push("结算单位:" + costs[i].fleetName + ";" +
                        "发生日期:" + costs[i].happenDate + ";" +
                        "收/付:" + costs[i].inExp + ";" +
                        "费用:" + costs[i].costName + ";" +
                        "金额:" + costs[i].money + ";" +
                        "备注:" + costs[i].remark + ".");
                }
                console.info(costsArray);
                for (var i = 1; i <= costsArray.length; i++) {//将费用标上序号
                    if ("" != costsArray[i - 1]) {
                        costsArray[i - 1] = "【" + i + "】" + "." + costsArray[i - 1];
                    }
                }
                costs = costsArray.join("\n");
                console.info(costs);
                fieldArray = ['clientEmail', 'id', 'driverName', 'startFrom', 'realMileage', 'outputValue'];
                var emailName = ['费用'];
                sendEmail('#emailDialog', '#emailForm', fieldArray, emailName, costsArray);
            }, error: function () {
                $.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
            }
        });
    });

    $('#docEmail').click(function () {
        //出车信息邮件发送
        var fieldArray = ['clientEmail', 'id', 'driverTel', 'driverName', 'startFrom', 'realMileage', 'outputValue'];
        emailName = ['出车信息'];
        costsArray = [];
        sendEmail('#emailDialog', '#emailForm', fieldArray, emailName, costsArray);
    });

    $('#otherEmail').click(function () {
        //其他邮件发送（可选字段）
        var fieldArray = ['clientEmail', 'id'];
        var emailName = ['运单信息'];
        costsArray = [];
        sendEmail('#otherEmailDialog', '#otherEmailForm', fieldArray, emailName, costsArray);
    });

    $('.checkFields').click(function () {
        //复选框选择字段
        var fieldArray = ['clientEmail', 'id'];
        var emailName = ['运单信息'];
        costsArray = [];
        $(".checkFields").each(function (index) {
            if (this.checked) {
                fieldArray.push(this.value);
            }
        });
        sendEmail('#otherEmailDialog', '#otherEmailForm', fieldArray, emailName, costsArray);
    });

    $('#sendWeixin').click(function () {
        //微信发送
        var fieldArray = ['driverTel', 'id', 'vehicleStatus', 'driverName', 'startFrom', 'realMileage', 'outputValue'];
        sendWeixin('#weixinDialog', '#weixinForm', fieldArray);
    });

    $('#docSms').click(function () {
        //短信发送
        var fieldArray = ['driverTel', 'id', 'vehicleStatus', 'realMileage', 'startFrom', 'outputValue'];
        sendSms('#smsDialog', '#smsForm', fieldArray);
    });

    $('#viewSms').click(function () {
        //查看每个手机号的短信
        var rows = taskInv_dg.datagrid('getSelections');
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
        var newUrl = "/fleet-admin/webpage/taskInv/recentSms.html?incomingNum=" + rows[0].driverTel;
        history.pushState(stateObject, title, newUrl);
        $('#popWindow').empty();
        $('#popWindow').window({
            modal: true,
            collapsible: false,
            width: 830,
            height: 450,
            href: 'recentSms.html?incomingNum=' + rows[0].driverTel,
            title: '查看最新短信',
            onClose: function () {
                taskInv_dg.datagrid('unselectAll');
            },
            onMinimize: function () {
                taskInv_dg.datagrid('unselectAll');
            },
        });
    });

    $('#historySms').click(function () {
        //查询历史短信
        $('#popWindow').empty();
        $('#popWindow').window({
            modal: true,
            collapsible: false,
            width: 830,
            height: 450,
            href: 'historySms.html',
            title: '查询历史短信',
            onClose: function () {
                taskInv_dg.datagrid('unselectAll');
            },
        });
    });

    // 导出出车信息Excel
    $('#docExcel').click(function () {
        exportDocExcel();
    });
    // 导出费用Excel
    $('#costExcel').click(function () {
        exportCostExcel();
    });
});

//邮件内容加载
function sendEmail(dialogID, formID, fieldArray, emailName, costsArray) {
    /*	searchEmailCookie();*///加载发件邮箱cookie
    var rows = taskInv_dg.datagrid('getSelections');
    if (rows.length > 0) {
        var businessIds = [];
        var contents = [];
        for (var i = 0; i < rows.length; i++) {
            businessIds.push(rows[i].id);
        }
        $.each(rows, function (i, row) {
            var msg = '';
            $.each(fieldArray, function (i, value) {
                msg += columnNameJSON[value] + ":" + row[value] + ";";
            });
            contents.push(msg);
            //$(formID).form('clear');
            $(formID).form('load', {
                employeeName: $.cookie("userName"),
                businessId: businessIds.join(','),
                subject: todayTimeCh + emailName,
                content: contents.join('\r\n') + costsArray.join(';'),//+costsArray[i]
                emailtips: rows.length,
            });
        });
        fEmailDialog(dialogID, formID).dialog('open');
    } else {
        $.messager.show({
            msg: '请选择需要发送的邮件！',
            title: '提示'
        });
    }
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
            handler: function () {
                $.messager.progress();	// 显示进度条
                $(formID).form('submit', {
                    url: '/fleet-webservice/v1/mail/sendMail.do',
                    onSubmit: function () {
                        var fromEmail = document.getElementById("baseEmailAddr").value;
                        var emailPassword = document.getElementById("baseEmailPassword").value;
                        addCookie("fromEmail", fromEmail, 7, "/");
                        addCookie("emailPassword", emailPassword, 7, "/");
                        var isValid = $(this).form('validate');
                        if (!isValid) {
                            $.messager.progress('close');	// 如果表单是无效的则隐藏进度条
                        }
                        return isValid;	// 返回false终止表单提交
                    },
                    success: function (result) {
                        console.info(result);
                        if (result == '{"errorCode":"500","errorMsg":"INTERNAL_SERVER_ERROR"}') {
                            $.messager.alert('提示', '收件邮箱不符合邮箱格式（请注意邮箱前后的符号分隔），发送失败！', 'error');
                            $.messager.progress('close');
                            return;
                        }
                        var data = eval(result);//后台返回的是json字符串，应该通过eval将其对象化
                        var resultStr = "";
                        for (var i = 0; i < data.length; i++) {
                            resultStr += "邮箱:" + data[i].address + "，结果:" + data[i].result + "<br/>";
                        }
                        if (result == "") {
                            $.messager.progress('close');	// 如果提交成功则隐藏进度条
                            $(formID).form('clear');
                            $.messager.alert('提示', resultStr);
                            emailDialog.dialog('close');
                        } else {
                            $.messager.progress('close');	// 如果表单是无效的则隐藏进度条
                            $.messager.alert('提示', resultStr);
                            emailDialog.dialog('close');
                        }
                    },
                    error: function (result) {
                        console.info(result);
                    }
                });
            }
        }, {
            text: '取消',
            iconCls: 'icon-redo',
            handler: function () {
                emailDialog.dialog('close');
                $(formID).form('clear');
                taskInv_dg.datagrid('rejectChanges');
                taskInv_dg.datagrid('unselectAll');
            }
        }]
    }).dialog('close');

}
//微信内容加载
function sendWeixin(dialogID, formID, fieldArray) {
    var rows = taskInv_dg.datagrid('getSelections');
    if (rows.length > 0) {
        var phones = [];
        var contents = [];
        for (var i = 0; i < rows.length; i++) {
            phones.push(rows[i].driverTel);
        }
        $.each(rows, function (i, row) {
            var msg = '';
            $.each(fieldArray, function (i, value) {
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
        fWeixinDialog(dialogID, formID).dialog('open');
    } else {
        $.messager.show({
            msg: '请选择需要发送的信息！',
            title: '提示'
        });
    }
}

//微信发送定义及功能实现 '#weixinDialog'
function fWeixinDialog(dialogID, formID) {
    return weixinDialog = $(dialogID).show().dialog({
        modal: true,
        width: 800,
        height: 300,
        title: '发送微信',
        iconCls: 'icon-weixin',
        buttons: [{
            text: '发送',
            iconCls: 'icon-ok',
            handler: function () {
                $.messager.progress();	// 显示进度条
                $.ajax({
                    type: "POST",
                    url: '/fleet-welive/weixinTemplateMessage/sendTaskToDriver.do',
                    data: {
                        content: $("#wxContent").val(),
                        employeeName: $.cookie("userName")
                    },
                    dataType: "json",
//		        crossDomain: true, 
                    success: function (result) {
                        console.info(result);//result就是后台的result
                        var data = eval(result);//后台返回的是json字符串，应该通过eval将其对象化
                        var resultStr = "";
                        for (var i = 0; i < data.length; i++) {
                            resultStr += "手机号:" + data[i].phone + "，结果:" + data[i].result + "<br/>";
                        }
                        console.info(resultStr);
                        if (result == "") {
                            $.messager.progress('close');	// 如果提交成功则隐藏进度条
                            $(formID).form('clear');
                            $.messager.alert('提示', resultStr);
                            weixinDialog.dialog('close');
                        } else {
                            $.messager.progress('close');	// 如果表单是无效的则隐藏进度条
                            $.messager.alert('提示', resultStr);
                            weixinDialog.dialog('close');
                            //$.messager.show({ title : '提示',msg : d});
                        }

                    },
                    error: function (XMLHttpRequest, textStatus, errorThrown) {
                        //通常情况下textStatus和errorThrown只有其中一个包含信息
                        this;   //调用本次ajax请求时传递的options参数
                        //weixinDialog.dialog('close');
                        $.messager.progress('close');
                        $.messager.alert('提示', '内部错误');
                    }
                });
            }
        }, {
            text: '取消',
            iconCls: 'icon-redo',
            handler: function () {
                weixinDialog.dialog('close');
                taskInv_dg.datagrid('rejectChanges');
                taskInv_dg.datagrid('unselectAll');
            }
        }]
    }).dialog('close');

}
//短信内容加载
function sendSms(dialogID, formID, fieldArray) {
    var rows = taskInv_dg.datagrid('getSelections');
    if (rows.length > 0) {
        var phones = [];
        var contents = [];
        for (var i = 0; i < rows.length; i++) {
            phones.push(rows[i].driverTel);
        }
        $.each(rows, function (i, row) {
            var msg = '';
            $.each(fieldArray, function (i, value) {
                msg += columnNameJSON[value] + ":" + row[value] + ";";
            });
            contents.push(msg);
            $(formID).form('load', {
                username: 'zy87302728',
                Password: '1C1D28F7C44F322A142D1126A003A588',
                employeeName: $.cookie("userName"),
                Phones: phones.join(','),
                Content: contents.join('\r\n'),
                emailtips: rows.length,
            });
        });
        fSmsDialog(dialogID, formID).dialog('open');
    } else {
        $.messager.show({
            msg: '请选择需要发送的信息！',
            title: '提示'
        });
    }
}

//短信发送定义及功能实现 '#smsDialog'
function fSmsDialog(smsDialogID, formID) {
    $(".tr").css('display', 'none');//不显示用户名和密码
    return smsDialog = $(smsDialogID).show().dialog({
        modal: true,
        width: 800,
        height: 300,
        title: '短信发送',
        buttons: [{
            text: '发送',
            iconCls: 'icon-ok',
            handler: function () {
                $.messager.progress();	// 显示进度条
                $(formID).form('submit', {
                    //url: 'http://www.tosms.cn/Api/SendSms.ashx',
                    url: '/fleet-webservice/v1/Message/sendMessage.do',
                    onSubmit: function () {
                        var isValid = $(this).form('validate');
                        if (!isValid) {
                            $.messager.progress('close');	// 如果表单是无效的则隐藏进度条
                        }
                        return isValid;	// 返回false终止表单提交
                    },
                    success: function (result) {
                        if (result == '{"errorCode":"500","errorMsg":"INTERNAL_SERVER_ERROR"}') {
                            $.messager.alert('提示', '手机号不符合格式（请注意手机号前后的符号分隔），发送失败！', 'error');
                            $.messager.progress('close');
                            return;
                        }
                        console.info(result);//result就是后台的result
                        var data = eval(result);//后台返回的是json字符串，应该通过eval将其对象化
                        var resultStr = "";
                        for (var i = 0; i < data.length; i++) {
                            resultStr += "手机号:" + data[i].phone + "，结果:" + data[i].result + "<br/>";
                        }
                        if (result == "") {
                            $.messager.progress('close');	// 如果提交成功则隐藏进度条
                            $(formID).form('clear');
                            $.messager.alert('提示', resultStr);
                            smsDialog.dialog('close');
                        } else {
                            $.messager.progress('close');	// 如果表单是无效的则隐藏进度条
                            $.messager.alert('提示', resultStr);
                            smsDialog.dialog('close');
                        }

                    }
                });
            }
        }, {
            text: '取消',
            iconCls: 'icon-redo',
            handler: function () {
                smsDialog.dialog('close');
                taskInv_dg.datagrid('rejectChanges');
                taskInv_dg.datagrid('unselectAll');
            }
        }]
    }).dialog('close');

}
function exportDocExcel() {//导出出车信息
    var rows = taskInv_dg.datagrid('getSelections');
    if (rows.length == 0) {
        $.messager.show({title: '提示', msg: '请选择要导出的出车信息！'});
        return;
    }
    $.messager.confirm('提示', '您当前共选择<span style="color:red">' + rows.length + '</span>条记录，是否立即导出？', function (b) {
        if (b) {
            var Ids = [];
            for (var i = 0; i < rows.length; i++) {
                Ids.push(rows[i].id);
            }
            var url = "/fleet-admin/employee/estaticExcle.do?type=taskInvInfo&Id=" + Ids.join(',');
            window.location.href = url;
        }
    });

}

function exportCostExcel() {//导出费用
    var rows = taskInv_dg.datagrid('getSelections');
    if (rows.length == 0) {
        $.messager.show({title: '提示', msg: '请选择要导出的费用！'});
        return;
    }
    $.messager.confirm('提示', '您当前共选择<span style="color:red">' + rows.length + '</span>条记录，是否立即导出？', function (b) {
        if (b) {
            var Ids = [];
            for (var i = 0; i < rows.length; i++) {
                Ids.push(rows[i].id);
            }
            var url = "/fleet-admin/employee/estaticExcle.do?type=taskInvFee&Id=" + Ids.join(',');
            window.location.href = url;
        }
    });
}

//textarea内容禁止手动换行
function checkEnter(e) {
    var et = e || window.event;
    var keycode = et.charCode || et.keyCode;
    if (keycode == 13) {
        if (window.event)
            window.event.returnValue = false;
        else
            e.preventDefault();//for firefox
    }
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
function popcalender(type) {// open calender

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
        success: function (result) {//result is map,key is date,value is count of unchecked container item.
            $('.calendar-day').css('background-color', '');
            for (var key in result) {
                //设置为审核日期的样式
                $("#cc td[abbr='" + key + "']").css('background-color', '#FF7373');
            }
        }, error: function () {
            $.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
        }
    });
}

function containerOtherCosts(businessId) {// 打开拖卡费用编辑窗口
    var stateObject = {};
    var title = "浏览器的地址已经改变但是页面不刷新";
    var newUrl = "/fleet-admin/webpage/manage/fee.html?businessId=" + businessId;
    history.pushState(stateObject, title, newUrl);
    $('#w').window('refresh', 'fee.html?businessId=' + businessId);
    $("#w").window('open');
}

function carryManage(businessId) {// 打开带货信息窗口
    /*下面四行代码是将浏览器的地址改为一个可以用“？”传递参数的地址，但页面实际上不会发生刷新，便于接收参数，可单独查看该页面显示效果，^_^*/
    var stateObject = {};
    var title = "浏览器的地址已经改变但是页面不刷新";
    var newUrl = "/fleet-admin/webpage/manage/carrymanage.html?businessId=" + businessId;
    history.pushState(stateObject, title, newUrl);
    taskInv_dg.datagrid('unselectAll');//select current row when click
    $('#cm').window('refresh', 'carrymanage.html?businessId=' + businessId);
    $("#cm").window('open');
}

function containerLog() {
    //打开单证日志窗口
    row = taskInv_dg.datagrid("getSelected");
    rows = taskInv_dg.datagrid("getSelections");
    if (row == null) {
        $.messager.show({title: '提示', msg: '请选择要追踪的一条托单！'});
        return;
    }
    if (rows.length > 1) {
        $.messager.show({title: '提示', msg: '一次只能查看一条托单的跟踪信息！'});
        return;
    }
    var stateObject = {};
    var title = "浏览器的地址已经改变但是页面不刷新";
    var newUrl = "/fleet-admin/webpage/taskInv/taskInv-log.html?businessId=" + row.id;
    history.pushState(stateObject, title, newUrl);
    $('#popWindow').empty();
    $('#popWindow').window({
        modal: true,
        collapsible: false,
        width: 830,
        height: 450,
        href: 'taskInv-log.html?businessId=' + row.id,
        title: '单证追踪',
        onClose: function () {
            taskInv_dg.datagrid('unselectAll');
        },
    });
}

$(function () {// 设置datebox默认时间，使用方式指定id
    $('#timeSelectCombo').combobox({
        onSelect: function () {
            var selectTime = $(this).combobox('getValue');
            if (selectTime == 'receiveTime' || selectTime == 'deliverDate' || selectTime == 'createDate') {
                $("#timeEnd").datebox("setValue", tomorrowTime);
            } else if (selectTime == 'invTime') {
                $("#timeEnd").datebox("setValue", todayTimeEn);
            } else
                $('#timeEnd').datebox('clear');
        }
    });
});

function taskInvLog() {

    //打开单证日志窗口
    row = taskInv_dg.datagrid("getSelected");
    rows = taskInv_dg.datagrid("getSelections");
    if (row == null) {
        $.messager.show({title: '提示', msg: '请选择要追踪的一条托单！'});
        return;
    }
    if (rows.length > 1) {
        $.messager.show({title: '提示', msg: '一次只能查看一条托单的跟踪信息！'});
        return;
    }
    var stateObject = {};
    var title = "浏览器的地址已经改变但是页面不刷新";
    var newUrl = "/fleet-admin/webpage/gwms/taskInv-log.html?tmsInvSid=" + row.tmsInvSid;
    history.pushState(stateObject, title, newUrl);
    $('#popWindow').empty();
    $('#popWindow').window({
        modal: true,
        collapsible: false,
        width: 830,
        height: 450,
        href: 'taskInv-log.html?tmsInvSid=' + row.tmsInvSid,
        title: row.tmsInvSid+'单证追踪',
        onClose: function () {
            taskInv_dg.datagrid('unselectAll');
        },
    });
}

