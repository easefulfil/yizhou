$(function() {
	$('#dlg').dialog('close');
});

function openImportDialog() {
	$('#model_dg').datagrid('unselectAll');
	$('#dlg').dialog('open');
	
}
function deleteModel(){
	var ids = [];
	var rows = $('#model_dg').datagrid('getSelections');
	if (rows.length > 0) {
		$.messager.confirm('请确认', '您确定要删除当前选择的所有项吗？', function(r) {
			if (r) {
				var selectedRow = $('#model_dg').datagrid('getSelected');
				var rowIndex = $('#model_dg').datagrid('getRowIndex', selectedRow);
				$('#model_dg').datagrid('deleteRow', rowIndex);
				for ( var i = 0; i < rows.length; i++) {
					ids.push(rows[i].id);
				}
				$.ajax({
					url : '/fleet-admin/excelTemplate/delete.do',
					data : {
						ids : ids.join(',')
					},
					cache : false,
					dataType : "json",
					success : function(response) {
						$('#model_dg').datagrid('unselectAll');
						//$('#model_dg').datagrid('reload');						
						$.messager.show({
							title : '提示',
							msg : '删除成功！'
						});
					},error:function(){
						$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
					}
				});
			}
		});
	} else {
		$.messager.alert('提示', '请选择要删除的记录！', 'error');
	}
}
function formatterModelDetail(value,row,index) {
    return '<img src="../../easyui/themes/icons/large_smartart.png" style="width:16px;height:16px" align="absmiddle"/><span class="l-btn l-btn-plain easyui-tooltips">模板明细</span>';
}
function dateFormatter(value,row,index){
	var time = value.time;
	var str = '';
	str += time;
	var da = new Date(parseInt(str.replace("/Date(","").replace(")/","").split("+")[0]));
	//return da.getFullYear()+"-"+ (da.getMonth()+1)+"-" +da.getDate()+" " +da.getHours()+":"+da.getSeconds()+":"+da.getMinutes(); 
	return da.getFullYear()+"-"+ (da.getMonth()+1)+"-" +da.getDate(); 
}
function nameFormatter(value,row,index){
	if(value.substr(value.length-1,1) == "表")
		return value.substr(0,value.length-1)+"模板";
}
function fileDetail(value,row,index) {
    return value == '' ?'':'<img src="../../easyui/themes/icons/filesave.png" style="width:16px;height:16px" align="absmiddle"/><span class="l-btn l-btn-plain easyui-tooltips">'+
    	'<a href="/fleet-uploads/exceltemplates/'+value+'">excel文件</a></span>';
}

function openModelDetail(rowIndex,field,value){
	 if(field=="code"){
	    $('#model_dg').datagrid('unselectAll');
		$('#model_dg').datagrid('selectRow',rowIndex);//这两行代码为了保证获得点击行的id正确对应
		openImportDialog();
		openDetailDialog(value);
	 }
}
function openDetailDialog(value) {
	var data = [];
	$.ajax({
		url:'/fleet-admin/commonImport/listxml.do',
		data:{type:value},
		dataType:'json',
		async:false,
		success:function(rec){
			data = rec;
		},
		error:function(){
			alert("未找到定义的模板文件!");
			
		}	,error:function(){
			$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
		}	
	});
	
	if(data.length == 0){
	
		return false;
	}
		
	
	  //openImportDialog();
	  var tableNames = [
	  ]; //作为tab的和dg的title
	  var tableCodes = [
	  ]; //作为tab和dg的id
	  
	  
	  var mainDescpt = data[0].maintable.description; //主表或单表的名称
	  var mainName = data[0].maintable.name; //主表或单表的代码		
	  var mainCode = data[0].maintable.code.split(','); //主表或单表的数据库字段
	  var mainexcelName = data[0].maintable.excelName.split(','); //主表或单表的excel字段
	  var mainData = [
	  ];
	  for (var i = 0; i < mainCode.length; i++) { //重新封装主表数据
	    codes = mainCode[i];
	    excelNames = mainexcelName[i];
	    mainData.push({
	      'text': excelNames,
	      'name': excelNames,
	      'tableCode': codes,
	      'notNull': 1
	    });
	  }
	  var dgData = [
	  ];
	  if (data.length == 1) {
	    tableNames.push(mainDescpt);
	    tableCodes.push(mainName);
	    dgData.push(mainData);
	  } else {
	    var subDescpt = data[1].subtable.description; //副表的名称
	    var subName = data[1].subtable.name; //副表的代码
	    var subCode = data[1].subtable.code.split(','); //副表的数据库字段
	    var subexcelName = data[1].subtable.excelName.split(','); //副表的excel字段
	    var subData = [
	    ];
	    for (var i = 0; i < subCode.length; i++) { //重新封装副表数据，如果有的话
	      codes = subCode[i];
	      excelNames = subexcelName[i];
	      subData.push({
	        'text': excelNames,
	        'name': excelNames,
	        'tableCode': codes,
	        'notNull': 1
	      });
	    }
	    tableNames.push(mainDescpt, subDescpt);
	    tableCodes.push(mainName, subName);
	    dgData.push(mainData, subData);
	  }
	  for (var i = 0; i < tableNames.length; i++) {
	    $('#tt').tabs('add', {
	      title: tableNames[i],
	      content: '<div class="easyui-panel" data-options="fit:true,border:false" style="padding:2px"><table id="' + tableCodes[i] + '" title="' + tableNames[i] + '" ></table></div>',
	      closable: true
	    });
	    initTableDg(tableCodes[i]); //初始化tab中的dg
	    var notSub = '<span style="color:red">是否主表</span><input id="notSub" name="notSub" type="checkbox" value="' + tableCodes[i] + '"/>';
	    $('#' + tableCodes[i]).datagrid('getPanel').panel('setTitle', tableNames[i] + notSub);
	    if ($('[name=\'notSub\']').val() == tableCodes[i])
	    $('[name=\'notSub\']').attr('checked', true);
	    $('#' + tableCodes[i]).datagrid('loadData', dgData[i]);
	    $('#' + tableCodes[i]).datagrid('getColumnOption', 'tableCode').editor.options.data = getRegions(tableCodes[i]);
	  }
	}

function endEdit(){//在关闭选中的tab的时候结束dg中的编辑状态，否则会出错
	    var a = $('#tt').tabs('getSelected').panel('options').content;
        var b = a.split('id="')[1];
        var tableCodes = b.split('" title')[0];
        var temp = $('#' + tableCodes).datagrid('getRows');
        for (var i = 0; i < temp.length; i++) {
          $('#' + tableCodes).datagrid('endEdit', i);
        }
}
function commonImport() {
	$('#uploadFile').window('open');//open fileUpload window to import
    $(function(){  
        $('#form1').form({  
            success:function(data){
            	if(data == ""){
            		$.messager.alert('系统提示', '导入成功，请转到相应页面查看数据', 'info');
            		return;
            	}            		
            	else
                    $.messager.alert('系统提示', data, 'info');
                $('#uploadFile').window('close');  
            }  
        });  
    });
}
function rejectChooseExcel(){
	$("#uploadFile").window('close');
}