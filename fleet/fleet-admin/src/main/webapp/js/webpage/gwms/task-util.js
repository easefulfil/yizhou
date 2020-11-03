var columnNameJSON = {
    "taskId": "业务号",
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
            $('#task_dg').datagrid('unselectRow', index - 1);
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
});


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
    task_dg.datagrid('unselectAll');//select current row when click
    $('#cm').window('refresh', 'carrymanage.html?businessId=' + businessId);
    $("#cm").window('open');
}

function containerLog() {
    //打开单证日志窗口
    row = task_dg.datagrid("getSelected");
    rows = task_dg.datagrid("getSelections");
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
    var newUrl = "/fleet-admin/webpage/van/van-log.html?businessId=" + row.id;
    history.pushState(stateObject, title, newUrl);
    $('#popWindow').empty();
    $('#popWindow').window({
        modal: true,
        collapsible: false,
        width: 830,
        height: 450,
        href: 'van-log.html?businessId=' + row.id,
        title: '单证追踪',
        onClose: function () {
            task_dg.datagrid('unselectAll');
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

function vanLog(type) {

    //打开单证日志窗口
    row = task_dg.datagrid("getSelected");
    rows = task_dg.datagrid("getSelections");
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
    var newUrl = "/fleet-admin/webpage/van/van-log.html?businessId=" + row.id + '&type=' + type;
    history.pushState(stateObject, title, newUrl);
    $('#popWindow').empty();
    $('#popWindow').window({
        modal: true,
        collapsible: false,
        width: 830,
        height: 450,
        href: 'van-log.html?businessId=' + row.id + '&type=' + type,
        title: '单证追踪',
        onClose: function () {
            van_dg.datagrid('unselectAll');
        },
    });
}

