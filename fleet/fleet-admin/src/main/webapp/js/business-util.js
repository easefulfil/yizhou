/**
 * 业务的公共操作代码 包括：1、短信、邮件、微信发送/接收； 2、excel导出； 3、审核检查，操作日志追踪 4、费用窗口的打开和参数传递 brucefu
 * 2015.7.2
 */
var businessTypeMap = [ 'container', 'containerCarry', 'van', 'bulkVehicle', 'bulkVehicleCarry', 'frozenVehicle', 'danVehicle', 'danVehicleCarry' ];
var businessDgId = "";
var moneyWinTitle = "";
var $dgId = undefined;
var moneyWinHref = "";
function switchBusiness(businessId, businessType, carryType, isCarry, vehicleId, vehicleName, contactId, contactName, disableCombox, isFormal, formalId) {
	switch (businessType) {
	case "container":// 集卡业务
		businessDgId = "container_dg";
		moneyWinTitle = "集卡-拖卡业务费用";
		moneyWinHref = '/fleet-admin/webpage/finance/costs.html?businessId=' + businessId + "&businessType=" + businessType + "&isFormal=" + isFormal + "&formalId=" + formalId + "&vehicleId=" + vehicleId + "&vehicleName=" + vehicleName + "&contactId=" + contactId + "&contactName=" + contactName + "&disableCombox=" + disableCombox;
		break;
	case "containerCarry":// 集卡中的带货业务，其实质仍然是集卡，因此businessType设为container，以isCarry区分
		businessDgId = "containerCarry_dg";
		moneyWinTitle = "集卡-带货业务费用";
		moneyWinHref = '/fleet-admin/webpage/finance/costs.html?businessId=' + businessId + "&businessType=container" + "&carryType=" + carryType + "&isCarry=" + isCarry + "&formalId=" + formalId + "&isFormal=" + isFormal + "&vehicleId=" + vehicleId + "&vehicleName=" + vehicleName + "&contactId=" + contactId + "&contactName=" + contactName + "&disableCombox=" + disableCombox;
		break;
	case "van":// 厢车业务
		businessDgId = "van_dg";
		moneyWinTitle = "厢车业务费用";
		moneyWinHref = '/fleet-admin/webpage/finance/costs.html?businessId=' + businessId + "&businessType=" + businessType + "&carryType=" + carryType + "&isCarry=" + isCarry + "&formalId=" + formalId + "&isFormal=" + isFormal + "&vehicleId=" + vehicleId + "&vehicleName=" + vehicleName + "&contactId=" + contactId + "&contactName=" + contactName + "&disableCombox=" + disableCombox;
		break;

	case "bulkVehicle":// 散货车业务
		businessDgId = "bulkVehicle_dg";
		moneyWinTitle = "散货车-拖卡业务费用";
		moneyWinHref = '/fleet-admin/webpage/finance/costs.html?businessId=' + businessId + "&businessType=" + businessType + "&isFormal=" + isFormal + "&formalId=" + formalId + "&vehicleId=" + vehicleId + "&vehicleName=" + vehicleName + "&contactId=" + contactId + "&contactName=" + contactName + "&disableCombox=" + disableCombox;
		break;
	case "bulkVehicleCarry":// businessType设为bulkVehicle，以isCarry区分
		businessDgId = "bulkVehicleCarry_dg";
		moneyWinTitle = "散货车-带货业务费用";
		moneyWinHref = '/fleet-admin/webpage/finance/costs.html?businessId=' + businessId + "&businessType=bulkVehicle" + "&carryType=" + carryType + "&isCarry=" + isCarry + "&formalId=" + formalId + "&isFormal=" + isFormal + "&vehicleId=" + vehicleId + "&vehicleName=" + vehicleName + "&contactId=" + contactId + "&contactName=" + contactName + "&disableCombox=" + disableCombox;
		break;

	case "frozenVehicle":// 冷藏车业务
		businessDgId = "frozenVehicle_dg";
		moneyWinTitle = "冷藏车业务费用";
		moneyWinHref = '/fleet-admin/webpage/finance/costs.html?businessId=' + businessId + "&businessType=" + businessType + "&carryType=" + carryType + "&isCarry=" + isCarry + "&formalId=" + formalId + "&isFormal=" + isFormal + "&vehicleId=" + vehicleId + "&vehicleName=" + vehicleName + "&contactId=" + contactId + "&contactName=" + contactName + "&disableCombox=" + disableCombox;
		break;

	case "danVehicle":// 拖卡总单
		businessDgId = "danVehicle_dg";
		moneyWinTitle = "危化品车-拖卡业务费用";
		moneyWinHref = '/fleet-admin/webpage/finance/costs.html?businessId=' + businessId + "&businessType=" + businessType + "&isFormal=" + isFormal + "&formalId=" + formalId + "&vehicleId=" + vehicleId + "&vehicleName=" + vehicleName + "&contactId=" + contactId + "&contactName=" + contactName + "&disableCombox=" + disableCombox;
		break;

	case "danVehicleCarry":// 带货总单
		businessDgId = "danVehicleCarry_dg";
		moneyWinTitle = "危化品车-带货业务费用";
		moneyWinHref = '/fleet-admin/webpage/finance/costs.html?businessId=' + businessId + "&businessType=danVehicle" + "&isCarry=" + isCarry + "&formalId=" + formalId + "&isFormal=" + isFormal + "&vehicleId=" + vehicleId + "&vehicleName=" + vehicleName + "&contactId=" + contactId + "&contactName=" + contactName + "&disableCombox=" + disableCombox;
		break;

	case "extra":// 特殊费用
		businessDgId = "";
		moneyWinTitle = carryType + '————特殊费用（与运单无关的费用）';
		moneyWinHref = '/fleet-admin/webpage/finance/costs.html?vehicleId=' + vehicleId + "&businessType=" + businessType + "&contactId=" + contactId;
		break;
	default:
		businessDgId = "";
	}
	$dgId = $("#" + businessDgId);
}

/* 费用弹窗通过easyui-window的href加载，其中的参数通过正则匹配后进行获取，作进一步操作 */
function getCostsParam(name) {
	var reg = new RegExp("(^|&)" + name + "=([^&]*)(&|$)");
	var currHref = $('#moneyWin').window('options').href;
	var r = currHref.substring(currHref.lastIndexOf('?') + 1, currHref.length).match(reg);
	if (r != null)
		// return unescape(r[2]);
		return unescape(decodeURI(r[2]));
	return null;
}

/* 费用窗口打开 */
function popCostsWin(businessId, businessType, carryType, isCarry, vehicleId, vehicleName, contactId, contactName, disableCombox, isFormal, formalId) {
	// 特殊费用的判断
	if (businessType == "extra" && vehicleId == "" && contactId == "") {
		$.messager.alert('提示', '请选择需要添加特殊费用的车辆或往来户！', 'error');
		return;
	}
	if (contactId == "") {
		$.messager.alert('提示', '请选择客户！', 'error');
		return;
	}
	if (vehicleId == "") {
		$.messager.alert('提示', '请选择车辆！', 'error');
		return;
	}
	switchBusiness(businessId, businessType, carryType, isCarry, vehicleId, vehicleName, contactId, contactName, disableCombox, isFormal, formalId);
	if ($("#moneyWin").length == 0) {// 动态创建初始化费用窗口所需的div
		var oDiv = document.createElement('div');
		oDiv.id = "moneyWin";
		document.body.appendChild(oDiv);
	} else {
		$("#moneyWin").window('open');
	}
	$('#moneyWin').window({
		title : '费用编辑',
		iconCls : 'icon-money',
		width : 830,
		height : 280,
		modal : true,
		collapsible : false,
		href : moneyWinHref
	});
	$('#moneyWin').window('setTitle', moneyWinTitle);
	$dgId.datagrid('unselectAll');
	if($('#business_dg')[0]!=undefined)//费用录入页面打开录入窗口选中当前行
		$("#business_dg").datagrid('unselectAll');
}
