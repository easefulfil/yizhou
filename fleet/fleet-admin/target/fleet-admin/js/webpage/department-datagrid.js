var datagrid;
var editRow = undefined; //行编辑标志
$(function () {
  datagrid = $('#datagrid').datagrid({
    //url : '${pageContext.request.contextPath}/department/list.do',
    url: '/fleet-admin/department/list.do',
    title: '部门信息',
    iconCls: 'icon-save',
    /* pagination : true,//进度条
	pageSize : 10,//每页显示10条
	pageList : [ 10, 20, 30, 40, 50 ],//选择每页显示条数 */
    fit: true,
    fitColumns: true, //设置false页面变窄时显示横向滚动条
    nowrap: true, //设置为false表格内容自动折行但是影响性能
    border: false,
    striped: true,
    idField: 'dptId', //翻页选择标记（便于多页删除）
    sortName: 'dptId',
    sortOrder: 'desc',
    remoteSort: false,
    columns: [
      [{
        title: '复选框',
        field: 'ck',
        checkbox: true,
      },
      //{
        //  title: '部门代码',
        //  field: 'dptCode',
        //  width: 100,
        //  sortable: true,
        //  /* styler : function(value, row, index) {
        //				if (value) {
        //					return 'text-transform:uppercase';
        //				}
        //			}, */
        //  editor: {
        //    type: 'validatebox',
        //    options: {
        //        missingMessage: '请填写部门代码',
        //        required: true
        //    }
        //  }
        //},
      {
        title: '部门名称',
        field: 'dptName',
        width: 100,
        sortable: true,
        editor: {
          type: 'validatebox',
          options: {
              missingMessage: '请填写部门名称',
              required: true
          }
        }
      },
      {
        title: '部门职能',
        field: 'dptFunction',
        width: 100,
        sortable: true,
        formatter: function (value, rowData, rowIndex) {
          if (value != null) {
            return rowData.dptFunction.toUpperCase();
          } else {
            return value;
          }
        },
        editor: {
          type: 'textarea',
          options: {
              missingMessage: '请填写部门职能',
              required: true
          }
        }
      }
      /*, {
				     title : '修改时间',
					 field : 'editTime',
				     width : 100,
					 sortable : true,
					 editor : {
							type : 'datetimebox',
							options : {
								required : true
							}
					 }
				} */
      ,
      {
        title: '操作',
        field: 'dptId',
        width: 100,
        align: 'center',
        //hidden: true,
        formatter: function (value, row, index) {
          return '<img src="../../easyui/themes/icons/no.png" align="absmiddle"/><span class="l-btn l-btn-plain easyui-tooltips">删除</span>';
        }
      },
      ]
    ], //合并单元格
    toolbar: [
      {
    	id:'RESOURCE_999960',
        text: '增加',
        iconCls: 'icon-add',
        handler: function () {
          add();
        }
      },
      '-',
      {
    	id:'RESOURCE_999990',
        text: '删除',
        iconCls: 'icon-remove',
        handler: function () {
          remove();
        }
      },
      '-',
      {
    	id:'RESOURCE_1000020',
        text: '修改',
        iconCls: 'icon-edit',
        handler: function () {
          edit();
        }
      },
      '-',
      {
    	id:'RESOURCE_1000050',
        text: '保存',
        iconCls: 'icon-save',
        handler: function () {
          endEdit();
          save();
        }
      },
      '-', /* {
					text : '取消一行',
					iconCls : 'icon-redo',
					title : '取消一行',
					handler : function() {
						redo();
					}
				}, '-', */
      {
        text: '取消',
        iconCls: 'icon-redo',
        handler: function () {
          redoall();
        }
      },
      '-' /* , {
					text : '导出Excel',
					iconCls : 'icon-tableexport',
					handler : function() {
						tableexport();
					}
				}, '-' */
    ],
    //onClickRow:autoChange,
    onAfterEdit: function () {
      //endEdit();
      save();
      datagrid.datagrid('acceptChanges');
      datagrid.datagrid('unselectRow', editRow);
      editRow = undefined;
    },
    onDblClickRow: function (rowIndex, rowData) { //双击编辑行
      if (editRow != undefined) {
        if ($('.validatebox-invalid').length > 0) //判断双击行切换编辑的时候是否有必填项为空
        {
          $.messager.show({title:'警告', msg:'必填信息不能为空！'});
          return;
        }
        datagrid.datagrid('endEdit', editRow);
      }
      if (editRow == undefined) {
        //var rows = datagrid.datagrid('getRows');
        datagrid.datagrid('beginEdit', rowIndex);
        editRow = rowIndex;
        datagrid.datagrid('selectRow', editRow); //选中编辑行
        var ed = $('#datagrid').datagrid('getEditors', editRow);
        for (var i = 0; i < ed.length; i++)
        {
          var e = ed[i];
          if (e.field == 'dptCode')
          {
            $(e.target).bind('keyup', function () {
              return toUpper($(this));
            }).bind('change', function () {
              return toUpper($(this));
            });
          }
        }
      }
    },
    onClickCell: function (rowIndex, field, value) { //采用点击单元格的方式执行删除，操作更便捷
      if (field == 'dptId') {
        datagrid.datagrid('unselectAll');
        $.messager.confirm('请确认', '您确定要删除当前选择的所有项吗？', function (b) {
          if (b) {
            datagrid.datagrid('selectRow', rowIndex); //这两行代码为了保证获得点击行的id正确对应
            remove2(value);
          }
        });
      }
    },
  });
  function endEdit() {
    var rows = datagrid.datagrid('getRows');
    for (var i = 0; i < rows.length; i++) {
      datagrid.datagrid('endEdit', i);
    }
  }
  function tableexport() {
    var url = '../export.do?method=rowSpanExport';
    window.location.href = url;
  }
  function add() {
    if (editRow != undefined) {
      datagrid.datagrid('endEdit', editRow);
      $.messager.show({
        title: '提示',
        msg: '必填信息不能为空'
      });
    }
    //datagrid.datagrid('appendRow', {//末尾增加
    //});

    if (editRow == undefined) { //判断一次只能增加一行
      datagrid.datagrid('insertRow', { //首行增加
        index: 0,
        row: {
        }
      });
      //datagrid.datagrid('beginEdit', rows.length - 1);//开启行编辑模式，在末尾插入index索引从零开始，因此减1
      datagrid.datagrid('beginEdit', 0);
      editRow = 0;
      datagrid.datagrid('selectRow', editRow); //选中编辑行
      var ed = $('#datagrid').datagrid('getEditors', editRow);
      for (var i = 0; i < ed.length; i++)
      {
        var e = ed[i];
        if (e.field == 'dptCode')
        {
          $(e.target).bind('keyup', function () {
            return toUpper($(this));
          }).bind('change', function () {
            return toUpper($(this));
          });
        }
      }
    }
  }
  function remove() {
    if ($('.datagrid-row-editing').length > 0) {
      $.messager.show({title:'提示', msg:'存在未保存数据，不能执行删除操作，取消编辑请点击“取消”！'});
      return;
    }
    var rows = datagrid.datagrid('getSelections'); //获得选中项
    //alert(rows.length);
    if (rows.length > 0) {
      $.messager.confirm('请确认', '您确定要删除当前选择的所有项吗？', function (b) {
        if (b) {
          var ids = [
          ];
          for (var i = 0; i < rows.length; i++) {
            ids.push(rows[i].dptId);
          }
          console.info(ids.join(','));
          $.ajax({
            url: '/fleet-admin/department/delete.do',
            data: {
              ids: ids.join(',')
            },
            dataType: 'json',
            success: function (r) {
              datagrid.datagrid('load');
              datagrid.datagrid('unselectAll');
              $.messager.show({
                title: '提示',
                msg: '删除成功'
              });
            },error:function(){
				$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
			}
          });
        }
      });
      //console.info(rows)
    } else {
      $.messager.alert('提示', '请选择要删除的记录', 'error');
    }
  }
  function remove2(value) {
    $.ajax({
      url: '/fleet-admin/department/delete.do',
      data: {
        ids: value
      },
      dataType: 'json',
      success: function (r) {
        datagrid.datagrid('load');
        datagrid.datagrid('unselectAll');
        $.messager.show({
          title: '提示',
          msg: '删除成功'
        });
      },error:function(){
			$.messager.alert('提示', '系统内部错误请联系管理员！', 'error');
		}
    });
  }
  function edit() {
    var rows = datagrid.datagrid('getSelections');
    if (rows.length != 1 && rows.length != 0) {
      var dptNames = [
      ];
      for (var i = 0; i < rows.length; i++) {
        dptNames.push(rows[i].dptName);
      }
      $.messager.show({
        msg: '只能择一个部门进行编辑！您已经选择了【' + dptNames.join(',') + '】' + rows.length + '个部门',
        title: '提示'
      });
    }
    if (rows.length == 1) {
      if (editRow != undefined) {
        datagrid.datagrid('endEdit', editRow);
      }
      if (editRow == undefined) {
        var index = datagrid.datagrid('getRowIndex', rows[0]);
        datagrid.datagrid('beginEdit', index);
        editRow = index;
        //datagrid.datagrid('unselectAll');
        datagrid.datagrid('selectRow', editRow); //选中编辑行
        var ed = $('#datagrid').datagrid('getEditors', editRow);
        for (var i = 0; i < ed.length; i++)
        {
          var e = ed[i];
          if (e.field == 'dptCode')
          {
            $(e.target).bind('keyup', function () {
              return toUpper($(this));
            }).bind('change', function () {
              return toUpper($(this));
            });
          }
        }
      }
    }
  }
  function save() {
    var changeRows = datagrid.datagrid('getChanges');
    for (var i = 0; i < changeRows.length; i++)
    if (isEmptyObject(changeRows[i])) {
      $.messager.show({
        title: '警告',
        msg: '存在不合法输入'
      });
      return;
    }
    if (datagrid.datagrid('getChanges').length) {
      var inserted = datagrid.datagrid('getChanges', 'inserted');
      var updated = datagrid.datagrid('getChanges', 'updated');
      var effectRow = {};
      if (inserted.length) {
        effectRow['inserted'] = JSON.stringify(inserted);
      }
      if (updated.length) {
        effectRow['updated'] = JSON.stringify(updated);
      }
      $.post('/fleet-admin/department/save.do', effectRow, function (data) {
        if (data == 'success') {
          $.messager.show({
            title: '提示',
            msg: '保存成功'
          });
          //  datagrid.datagrid('reload');
        }
      }, 'JSON').error(function () {
        $.messager.show({
          title: '提示',
          msg: '保存失败'
        });
      });
    }
  }
  function redoall() {
    editRow = undefined;
    datagrid.datagrid('rejectChanges');
    datagrid.datagrid('reload', {
    });
    datagrid.datagrid('unselectAll');
  }
  function redo() {
    var rows = datagrid.datagrid('getSelections'); //获取你选择的所有行
    if (rows) {
      $.messager.confirm('请确认', '您确定要取消当前编辑的项吗？', function (b) {
        if (b) {
          for (var i = 0; i < rows.length; i++) {
            var index = datagrid.datagrid('getRowIndex', rows[i]); //获取某行的行号     
            datagrid.datagrid('deleteRow', index);
          }
        }
      });
    }
    if (!rows) {
      editRow = undefined;
      datagrid.datagrid('rejectChanges');
      datagrid.datagrid('unselectAll');
    }
  }
  function autoChange(rowIndex, rowData) {
    $('#datagrid').datagrid('beginEdit', rowIndex);
    var ed = $('#datagrid').datagrid('getEditors', rowIndex);
    for (var i = 0; i < ed.length; i++)
    {
      var e = ed[i];
      if (e.field == 'dptCode')
      {
        $(e.target).bind('keyup', function ()
        {
          return toUpper($(this));
        }).bind('change', function ()
        {
          return toUpper($(this));
        });
      }
    }
  }
  function toUpper(validatebox) //小写转大写
  {
    var currentWords = $(validatebox).val();
    if (currentWords)
    {
      $(validatebox).val($(validatebox).val().toUpperCase());
    }
  }
});
