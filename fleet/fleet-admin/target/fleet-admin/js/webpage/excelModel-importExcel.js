var listTableData = [];
var comboboxData = [];
$(function() {	
	
	
    $('#dlg').dialog({
        title: '添加Excel模板',
        width: 700,
        height: 500,
        cache: false,
        iconCls: 'icon-standard-page-excel',
        maximizable: true,
        minimizable: true,
        modal: true,
        toolbar: [{
            id: 'tooltipExcel',
            text: '添加Excel源',
            iconCls: 'icon-standard-page-excel',
            handler: function() {
            	
            	chooseExcel();
            }
        },
        '-', {
            text: '选择目标表<input id="chooseTableCombo" />',
            iconCls: 'icon-standard-database-table',
            handler: function() {
            }
        },
        '-', {
            text: '保存模板',
            iconCls: 'icon-save',
            handler: function() {
                saveModel();
            }
        },
        '-',{
            text: '取消',
            iconCls: 'icon-redo',
            handler: rejectOperate,
        }],
        onOpen: function(){initExcelOperate();},
        onClose: function(){rejectOperate();},
    });
    
    //Excel字段加载到datagrid中初始化
    $("#ExcelHead").datagrid({
        title: 'Excel字段',
        url: '',
        rownumbers: true,
        fitColumns: true,
        idField: 'name',
        toolbar: "#tb",
        fit : true,
        frozenColumns: [[{
            field: 'ck',
            checkbox: true
        },]],
        columns: [[ {
            title: '选择字段',
            field: 'name',
            width: 60,
            sortable: true,
        }/*{
            title: '操作',
            field: 'opt',
            width: 60,
            align: 'center',
            formatter: function(value, rec) {
                return '<span style="color:#08f;cursor:pointer;" onclick="kankan(this)">添加</span>';
            }
        }*/]],
        onSelect:function(rowIndex, rowData){
        	if(rowData.name == '<div style="text-align:center;color:red">选择Excel文件！</div>')
        		chooseExcel();
        }
    });
});
function initData(){
	$.ajax({//加载数据库table，采用同步的方式是为一劳永逸，否则修改模板的时候数据加载很慢
	    url: '/fleet-admin/commonImport/listTableName.do',
	    dataType: 'json',
	    async: false,
	    success: function (rec) {
	    	listTableData = rec;
	    },error:function(){
			$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
		}
	  });
	 //重新封装data中的数据放到datagrid的combobox中选择	  
	  for (var i = 0; i < listTableData.length; i++) {
	    var code = listTableData[i].code;
	    var name = listTableData[i].name;
	    var field = listTableData[i].field.split(',');
	    var text = listTableData[i].text.split(',');
	    for (var j = 0; j < field.length; j++) {
	      fields = field[j];
	      texts = text[j];
	      comboboxData.push({
	        'code': code,
	        'name': name,
	        'field': fields,
	        'text': texts,
	      });
	    }
	  }
}


function initTabeData(){
	$.ajax({//加载数据库table，采用同步的方式是为一劳永逸，否则修改模板的时候数据加载很慢
	    url: '/fleet-admin/commonImport/listTableName.do',
	    dataType: 'json',
	    async: false,
	    success: function (rec) {
	    	listTableData = rec;
	    },error:function(){
			$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
		}
	  });

}

function initTabeColumnData(tableCode,tableName){
	
	if(tableCode == "" || tableCode == null || tableCode == undefined)
		return ;
	
	$.ajax({//加载数据库table，采用同步的方式是为一劳永逸，否则修改模板的时候数据加载很慢
	    url: '/fleet-admin/commonImport/listTableColumnName.do',
	    data:{
	    	tableName:tableCode
	    	
	    },
	    dataType: 'json',
	    async: false,
	    success: function (jsonTableColumn) {
	    	
	    	
//	   	 //重新封装data中的数据放到datagrid的combobox中选择	  
	  	 
//	  	    var code = listTableData[i].code;
//	  	    var name = listTableData[i].name;
	  	    var field = jsonTableColumn.field.split(',');
	  	    var text = jsonTableColumn.text.split(',');
	  	    
	  	  comboboxData = [];
	  	    for (var j = 0; j < field.length; j++) {
	  	      fields = field[j];
	  	      texts = text[j];
	  	      comboboxData.push({
	  	        'code': tableCode,
	  	        'name': tableName,
	  	        'field': fields,
	  	        'text': texts,
	  	      });
	  	    }
	  	  
	    	
	    	
	    },error:function(){
			$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
		}
	  });
	
//	
//	$.ajax({//加载数据库table，采用同步的方式是为一劳永逸，否则修改模板的时候数据加载很慢
//	    url: '/fleet-admin/commonImport/listTableName.do',
//	    dataType: 'json',
//	    async: false,
//	    success: function (rec) {
//	    	listTableData = rec;
//	    },
//	  });
//	 //重新封装data中的数据放到datagrid的combobox中选择	  
//	  for (var i = 0; i < listTableData.length; i++) {
//	    var code = listTableData[i].code;
//	    var name = listTableData[i].name;
//	    var field = listTableData[i].field.split(',');
//	    var text = listTableData[i].text.split(',');
//	    for (var j = 0; j < field.length; j++) {
//	      fields = field[j];
//	      texts = text[j];
//	      comboboxData.push({
//	        'code': code,
//	        'name': name,
//	        'field': fields,
//	        'text': texts,
//	      });
//	    }
//	  }
}
//通过表名code对数据进行筛选相应的字段进行匹配
function getRegions(tableCode,tableName) {

  if (tableCode == null || tableCode == "")
		return false;
	
  initTabeColumnData(tableCode,tableName);
  
  var rtnArray = [
  ];
  
  for (var i = 0; i < comboboxData.length; i++) {
    if (comboboxData[i].code == tableCode) {
      rtnArray[rtnArray.length] = comboboxData[i];
    }
  }
  return rtnArray;
}
function initExcelOperate() {
	
	 initTabeData();
	 
	 
    $('#chooseTableCombo').combobox({
    	data: listTableData,
        valueField: 'code',
        textField: 'name',
        filter:filterPinYin,
        onShowPanel: function(){
        	$(this).combobox('setValue','');
        },
        onSelect: function (rec) {
        	
        	
        	  var tableCodes = $('#chooseTableCombo').combobox('getValue');
        	  var tableNames = $('#chooseTableCombo').combobox('getText');
        	  var notSub = '<span style="color:red">是否主表</span><input id="notSub" name="notSub" type="checkbox" value="' + tableCodes + '"/>';
        	  if (!$('#tt').tabs('exists', tableNames)) { //判断tab是否已经创建，如果已创建则选中
        	    $('#tt').tabs('add', {
        	      title: tableNames,
        	      content: '<div class="easyui-panel" data-options="fit:true,border:false" style="padding:2px"><table id="' + tableCodes + '" title="' + tableNames + '" ></table></div>',
        	      closable: true
        	    });
        	  } else {
        	    $('#tt').tabs('select', tableNames);
        	  }
        	 
        	  initTableDg(tableCodes); //初始化选中tab中的dg
        	  $('#' + tableCodes).datagrid('getColumnOption', 'tableCode').editor.options.data = getRegions(tableCodes,tableNames);//将数据加载到dg的combobx中，按照表名匹配
        	  $('#' + tableCodes).datagrid('getPanel').panel('setTitle', tableNames + notSub); //设置选中的tab中的dg的title（对应数据库表名）
        	}

    });    
}

function chooseExcel(){
	
	//首先选择目标表，然后选择对于得excle
	if( $('#chooseTableCombo').combobox('getValue') == ""){
		alert("请选择导入的表格！");
		return false;
	}
	
	
	$("#chooseExcelWin").window('open');
	$('#ExcelHead').datagrid('unselectAll');
	$('#form1').form({
        success: function(data) {
            $('#chooseExcelWin').window('close');            
            var ExcelHeadData = eval(data); //获取选择的内容[object][object]对象，需要将其序列化
            var getExcelHead = {
              total: data.length,
              rows: ExcelHeadData
            };
            $('#ExcelHead').datagrid('loadData', getExcelHead); 
        }
    });
}

function rejectChooseExcel(){
	$("#chooseExcelWin").window('close');
	$('#ExcelHead').datagrid('unselectAll');
}

function kankan() {	
	if($('#tt').tabs('tabs').length==0||$("#ExcelHead").datagrid('getData').total==0){
		$.messager.alert('警告','请选择要导入的Excel及导入的目标表！','error');
		return;
	}
	var a = $('#tt').tabs('getSelected').panel('options').content;//获取当前选择的panel中包含dg的content
	var b = a.split('id="')[1];//从content中获取table的id，通过字符串分割，先取得id="之后的字符串
	var tableCodes = b.split('" title')[0];//再分割出table的id="之后及下一个属性之前的字符串即为id内容
    var bb = $("#ExcelHead").datagrid("getSelections"); //获取选择的内容[object][object]对象
    $(function() {
    	for(var i=0;i<bb.length;i++){  //一次插入多行，直接将左侧选中数据插入到右侧选中的dg中
    		$("#"+tableCodes).datagrid('appendRow',{
            		name:bb[i].name,
            		notNull:1,
            });
    	}
    });
}

function initTableDg(tableCodes){	
	$("#"+tableCodes).datagrid({
        singleSelect: true,
        width:480,
        fitColumns : true,
        fit : true,
        rownumbers: true,
        columns: [[{
            title: '已选字段',
            field: 'name',
            width: 80,
            align: 'center'
        },
        {
            title: '选择字段',
            field: 'tableCode',
            width: 100,
            align: 'center',
            editor:{
            	type:'combobox',
            	options:{
                    valueField: 'field',
                    textField: 'text',
                    filter:filterPinYin,
            	}
            },
            formatter: function(value, rowData, rowIndex) {
				return rowData.text;
			},
        },
        {
            title: '不为空',
            field: 'notNull',
            width: 60,
            align: 'center',
            editor:{type:'checkbox',options:{on:'1',off:'0'}},
            formatter:function(value){
            	if(value==1){
    				return "是";
    			}else{
    				return "否";
    			}
            }
        },
        {
            title: '移除字段',
            field: 'remove',
            width: 100,
            align: 'center',
            formatter: function(value,row,index) {
                return '<img src="../../easyui/themes/icons/no.png" align="absmiddle" onclick="removeSelected(this)"/><span class="l-btn l-btn-plain easyui-tooltips" onclick="removeSelected(this)">移除</span>';
            }
        },]],
        onClickRow:function(rowIndex, rowData){
        	$("#"+tableCodes).datagrid('beginEdit', rowIndex);
        },
    });
}
function getRowIndex(target){
	var tr = $(target).closest('tr.datagrid-row');
	return parseInt(tr.attr('datagrid-row-index'));
}
function removeSelected(target) {
	var a = $('#tt').tabs('getSelected').panel('options').content;
	var b = a.split('id="')[1];
	var tableCodes = b.split('" title')[0];
	$('#'+tableCodes).datagrid('deleteRow', getRowIndex(target));
}

function saveModel(){//保存导入Excel的模板
	//保存之前先获取id，如果id存在则执行模板修改，id不存在则执行插入新纪录
	var selectedRow = $('#model_dg').datagrid('getSelected');
	var selectedId = '';
	if(selectedRow == null)
		selectedId = '';
	else
	    selectedId = selectedRow.id;
	var m = 0;
	var notSub_checkbox = $('[name=\'notSub\']'); // 判断主副表个数
	for (var i = 0; i < notSub_checkbox.length; i++) {
	  if (notSub_checkbox[i].checked == true) {
	    m = m + 1;
	  }
	}
	if(notSub_checkbox.length == 2 && m != 1){
		$.messager.show({
			title:'提示',
			msg:'请勾选一个表作为主表，您当前选择了'+m+'个表作为主表！'
		});
		return;
	}else if(notSub_checkbox.length == 0||notSub_checkbox.length > 2){
		$.messager.show({
			title:'提示',
			msg:'请选择表，最多只能有两个表！'
		});
		return;
	}

	var maintable = [];//主表
	var subtable =[];//副表
	var table = [];//总表,如果只有一个表，则默认为主表	
	notSub_checkbox.each(function () {
		  var checkFlag = $(this).is(':checked');
		  var dgId = $(this).val(); //通过checkbox的值获取dg
		  var temp = $('#' + dgId).datagrid('getRows');
		  for (var i = 0; i < temp.length; i++) {
		    $('#' + dgId).datagrid('endEdit', i);
		  }
		  var codeTemp = '';
		  var code = '';
		  var nameTemp = '';
		  var name = '';
		  var notNullTemp = '';
		  var notNull = '';
		  temp.map(function (e) {
		    codeTemp += e.tableCode + ',';
		    code = codeTemp.substring(0, codeTemp.length - 1); //去掉最后一个逗号
		    nameTemp += e.name + ',';
		    name = nameTemp.substring(0, nameTemp.length - 1);
		    notNullTemp += e.notNull + ',';
		    notNull = notNullTemp.substring(0, notNullTemp.length - 1);
		  });
		  if (checkFlag == true || notSub_checkbox.length == 1) { //判断checkbox是否选中也可以直接使用this.checked,如果只有一个表，则默认为主表			  
		    maintable.push({
		      'name': dgId,
		      'description': $('#' + dgId).datagrid('options').title,
		      'code': code,
		      'excelName': name,
		      'notNull': notNull,
		    });
		  } else { //不选中则设为副表
		    subtable.push({
		      'name': dgId,
		      'description': $('#' + dgId).datagrid('options').title,
		      'code': code,
		      'excelName': name,
		      'notNull': notNull,
		    });
		  }
		});

		if(notSub_checkbox.length==2){
			table.push({'maintable':maintable,'subtable':subtable,'tmpId':selectedId});
		}else if(notSub_checkbox.length == 1){
			table.push({'maintable': maintable,'tmpId':selectedId});
		}else{
			$.messager.show({
				title:'提示',
				msg:'最多只能有一个主表和副表！'
			});
		}
	
	console.info(table);
	var resultsJson = new Object();
	resultsJson['table'] = JSON.stringify(table);
	console.info(resultsJson);
	$.post("/fleet-admin/commonImport/savexml.do", resultsJson,
			function(data) {
				if (data == 'success') {
					$('#dlg').dialog('close');
					$.messager.show({
						title : '提示',
						msg : '保存成功'
					});
					$('#model_dg').datagrid('reload');	
					$('#model_dg').datagrid('options').onLoadSuccess = function(){};//将原本的initData函数置空，不重载已经在页面打开的时候加载过的数据库数据
				}
			}, "JSON").error(function() {
		$.messager.show({
			title : '提示',
			msg : '保存失败'
		});
	});
}


function rejectOperate() {//取消导入操作
	var alltabs = $('#tt').tabs('tabs');
	$.each(alltabs, function (i, n) {//点击取消的时候需要关闭所有编辑状态，否则报错且不能执行
	  var a = $(n).panel('options').content;
	  var b = a.split('id="') [1];
	  var tableCodes = b.split('" title') [0];
	  var temp = $('#' + tableCodes).datagrid('getRows');
	  for (var i = 0; i < temp.length; i++) {
	    $('#' + tableCodes).datagrid('endEdit', i);
	  }
	});
	
	if($("#ExcelHead").datagrid('getRows').length!=0 || $('#tt').tabs('tabs').length!=0){
		//销毁左侧Excel选择
	    $("#ExcelHead").datagrid('unselectAll');
	    $("#ExcelHead").datagrid('loadData', { total: 0, rows: [] });
	    //销毁右侧已选择表
	    $(".tabs li").each(function(index, obj) {
	    //获取所有可关闭的选项卡
	      var tab = $(".tabs-closable", this).text();
	      $(".easyui-tabs").tabs('close', tab);
	    });
	    $('#dlg').dialog('close');
	}else{//确保点击关闭按钮能够销毁组件，所以人为增加一行数据到左侧的dg中，同时也增加了用户体验
		$("#ExcelHead").datagrid('appendRow', { name: '<div style="text-align:center;color:red">选择Excel文件！</div>' }).datagrid('mergeCells', { index: 0, field: 'name'});
	}    
}
  
