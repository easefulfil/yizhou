$(function () {
        $("#t1").datagrid({
            title: '日志记录',
            width: 1200,
            height: 400,
            fit:true,
            border:false,
            fitColumns : true,
            method: "get",
            url : '/fleet-admin/systemLog/list.do',
            idField: 'id',
            sortName : 'id',
            sortOrder : 'desc',
            remoteSort: false,
            multiSort: true,
            pagination: true,
            pageSize : 20,
            rownumbers:true,
            frozenColumns: [[
                { field: 'id', title: 'ID', width: 80, sortable: true ,hidden: true}
            ]],
            columns: [[                
                { field: 'empCname', title: '操作员工', width: 140, sortable: true },
                { field: 'logType', title: '操作类型', width: 120, sortable: true },
                { field: 'logLevel', title: 'log_level', width: 120, sortable: true },
                { field: 'pcIp', title: 'IP地址(IP)', width: 140, sortable: true },
                { field: 'logTime', title: '操作时间', width: 140, sortable: true },
                { field: 'logMsg', title: '操作内容', width: 500, sortable: true ,
                    editor:{
                        type:'textarea',
                }},
            ]],
            onDblClickCell:function(index,field,value){
		        $(this).datagrid('beginEdit', index);
		        var ed = $(this).datagrid('getEditor', {index:index,field:field});
		        $(ed.target).focus();
	        },
            
            /* headerContextMenu: [
                { text: "测试菜单1", iconCls: "icon-hamburg-address", disabled: false, handler: function () { alert(1); } },
                { text: "测试菜单2", iconCls: "icon-hamburg-busy", disabled: false, handler: function (e, field) { alert($.string.format("您点击了{0}", field)); } }
            ], */
        });
    });