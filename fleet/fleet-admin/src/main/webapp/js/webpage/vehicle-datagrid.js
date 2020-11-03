	var vehicle_dg;
	var vehicleDialog;
	var vehicleForm;
	var vehicleNoInput;
	var driverDialog;
	var statusDialog;
	var curr_time = new Date();
	var year = curr_time.getFullYear();
	var month = curr_time.getMonth() + 1;
	var date = curr_time.getDate();
	var todayTime = year + "-" + month + "-" +date;
	var seasonTime = year + "-" + month + "-" +(date+5);
	var yearTime = year + "-" + month + "-" +(date+10);
	$(function() {
	vehicleForm = $('#vehicleForm').form();
	vehicleNoInput = vehicleForm.find('[name=vehicleNo]').validatebox({//vehicleNo is validate
			required : true
		});
	vehicleDialog = $('#vehicleDialog').show().dialog({
			modal : true,
			title : '车辆信息',
			minimizable:true,
			maximizable:true,
			buttons : [ {
				text : '确定',
				iconCls : 'icon-save',
				plain : true,
				handler : function() {
					 if(vehicleForm.find('[name=id]').val()!='') {//如果id不为空则执行修改
					 var updated = serializeObject($('#vehicleForm'));
                     var updatedStr=JSON.stringify(updated);
                     var url='/fleet-admin/vehicle/save.do?updated='+updatedStr;
						vehicleForm.form('submit', {
							url :url ,
							success : function(data) {
								vehicleDialog.dialog('close');
								$.messager.show({
									msg : '车辆信息编辑成功！',
									title : '提示'
								});
								vehicle_dg.datagrid('reload');
							}
						});
					} else {//如果车牌号为空则执行增加
					 var inserted = serializeObject($('#vehicleForm'));
                     var insertedStr=JSON.stringify(inserted);
                     var url='/fleet-admin/vehicle/save.do?inserted='+insertedStr;
					 vehicleForm.form('submit', {
							url : url,
							success : function(data) {
								console.info(data)
								try {
									var d = $.parseJSON(data);
									if (d) {
										vehicleDialog.dialog('close');
										$.messager.show({
											msg : '车辆信息创建成功！',
											title : '提示'
										});
									}
								} catch (e) {
									$.messager.show({
										msg : '车辆已存在！',
										title : '提示'
									});
								}
							}
						});
					}
				}
			} ,{
			text:'取消',
			iconCls :'icon-no',
			plain : true,
			handler:function(){
			 $('#vehicleDialog').show().dialog('close');
			 vehicle_dg.datagrid('unselectAll');//确保能够双击行编辑，与双击行中selectRow配合使用
			}
			}]
		}).dialog('close');
		
		    driverDialog = $('#driverDialog').show().dialog({
			modal : true,
			title : '司机分配',
			maximizable:true,
			minimizable:true,
			buttons : [ {
				text : '确定',
				iconCls : 'icon-save',
				plain : true,
				handler : function() {
					 var driver = $('#driverFront + span .combo-text').val();
					 $('#driverHidden').val(driver);
					 var updated = serializeObject($('#driverForm'));
					 if(!updated.driver) {updated.driver='';}
					 if(!updated.deputyDriver) {updated.deputyDriver='';}
					 if(!updated.replaceDriver) {updated.replaceDriver='';}
					 if(!updated.supercargo) {updated.supercargo='';}
                     var updatedStr=JSON.stringify(updated);
                     var url='/fleet-admin/vehicle/save.do?updated='+updatedStr;
						driverForm.form('submit', {
							url :url,
							success : function(data) {
								driverDialog.dialog('close');
								$.messager.show({
									msg : '司机分配成功！',
									title : '提示'
								});
								vehicle_dg.datagrid('reload');
							}
						});					
				}
			} ,{
			text:'取消',
			iconCls :'icon-no',
			plain : true,
			handler:function(){
			 $('#driverDialog').show().dialog('close');
			 vehicle_dg.datagrid('unselectAll');//确保能够双击行编辑，与双击行中selectRow配合使用
			}
			}]
		}).dialog('close'); 
		    
		    statusDialog = $('#statusDialog').show().dialog({
				modal : true,
				title : '状态修改',
				maximizable:true,
				minimizable:true,
				buttons : [ {
					text : '确定',
					iconCls : 'icon-save',
					plain : true,
					handler : function() {
						 var updated = serializeObject($('#statusForm'));
	                     var updatedStr=JSON.stringify(updated);
	                     var url='/fleet-admin/vehicle/save.do?updated='+updatedStr;
	                     statusForm.form('submit', {
								url :url,
								success : function(data) {
									statusDialog.dialog('close');
									$.messager.show({
										msg : '修改车辆状态成功！',
										title : '提示'
									});
									vehicle_dg.datagrid('reload');
								}
							});					
					}
				} ,{
				text:'取消',
				iconCls :'icon-no',
				plain : true,
				handler:function(){
				 $('#statusDialog').show().dialog('close');
				 vehicle_dg.datagrid('unselectAll');//确保能够双击行编辑，与双击行中selectRow配合使用
				}
				}]
			}).dialog('close'); 
		
   vehicle_dg = $('#vehicle_dg').datagrid({
			url : "/fleet-admin/vehicle/list.do",
			method:"get",
			title : '车辆信息',
			iconCls : '',
			pagination : true,
			pageSize : 30,//每页显示10条
			pageList : [ 30, 40, 50, 100, 200, 400, 1000 ],//选择每页显示条数
			fit : true,
			fitColumns : false,
			nowarp : false,
			border : false,
			idField : 'id',
			sortName : 'id',
			sortOrder : 'desc',
			remoteSort: false,
			frozenColumns:[[{title :'id',field :'id',width : 100,sortable:true,checkbox:true,	
			} , 
			{title : '车牌号',field : 'vehicleNo',width : 100,sortable : true,
			},  
			]],
			columns : [[
            {title : '保险人',field : 'insurer',width : 100,sortable : true,rowspan:2
			}, 
			{title : '车型',field : 'vehicleType',width : 100,sortable : true,rowspan:2				
			}, 
			{title : '车辆归属',field : 'vehicleBelong',width : 100,sortable : true,rowspan:2				
			}, 
			{title : '所属公司',field : 'ownCompany',width : 80,sortable : true,rowspan:2				
			}, 
			{title : '入户时间',field : 'owenDate',width : 80,sortable : true,rowspan:2
			}, 
			{title : '发动机号',field : 'engineNo',width : 100,sortable : true,rowspan:2
			}, 
			{title : '营运证号',field : 'serviceNo',width : 100,sortable : true,rowspan:2
			}, 
			{title : '备注',field : 'remark',width : 100,sortable : true,rowspan:2
			} , 
			/*{title : '车辆状态',field : 'status',width : 100,sortable : true,rowspan:2
			}, 
			{title : '当前位置',field : 'nowaddr',width : 100,sortable : true,rowspan:2
			}, 
			{title : '当前时间',field : 'nowtime',width : 100,sortable : true,rowspan:2
			},
			{title : '出发地点',field : 'leaveaddr',width : 100,sortable : true,rowspan:2
			},
			{title : '出发时间',field : 'leavetime',width : 100,sortable : true,rowspan:2
			}, 
			{title : '卸货地点',field : 'unloadaddr',width : 100,sortable : true,rowspan:2
			}, 
			{title : '卸货时间',field : 'unloadtime',width : 100,sortable : true,rowspan:2
			}, 
			{title : '返回地点',field : 'backaddr',width : 100,rowspan:2
			}, 
			{title : '预计时间',field : 'predicttime',width : 100,rowspan:2
			} , */
			{title : '车辆吨数',field : 'vehicleTon',width : 80,sortable : true,rowspan:2
			}, 
			{title : '是否自有车辆',field : 'isDhy',width : 80,sortable : true,rowspan:2
			},  
			{title : '最大托盘数',field : 'trayNum',width : 80,sortable : true,rowspan:2
			} , 
			{title : 'GPS卡号',field : 'gpsSim',width : 80,sortable : true,rowspan:2
			} ,
			{title : '中烟自编号',field : 'selfCode',width : 100,sortable : true,rowspan:2
			} ,
			{title : '获保期限',field : 'insuranceDateStart',width : 80,sortable : true,rowspan:2
			} ,
			{title : '最大香烟件数',field : 'maxCigaretteNum',width : 100,sortable : true,rowspan:2
			} ,
			{title : '车辆档案号',field : 'serviceFileNo',width : 100,sortable : true,rowspan:2
			} ,
			{title : '挂车号',field : 'trailerNo',width : 80,sortable : true,rowspan:2
			},
			{title : '车架号',field : 'frameNo',width : 80,sortable : true,rowspan:2
			},
			{title : '购置证号',field : 'purchaseNo',width : 100,sortable : true,rowspan:2
			},
			{title : '挂车架号',field : 'handFrameNo',width : 80,sortable : true,rowspan:2
			},
			{title : '等级评定',field : 'gradeEvaluation',width : 80,sortable : true,rowspan:2
			},
			{title : '营运证号（挂）',field : 'licenseNumberHand',width : 80,sortable : true,rowspan:2
			},
			{title : '车头外廓尺寸',field : 'profileDimensions',width : 100,sortable : true,rowspan:2
			},
			{title : '车挂外廓尺寸',field : 'carDemensions',width : 100,sortable : true,rowspan:2
			},
			{title : '罐体检测',field : 'tankTest',width : 80,sortable : true,rowspan:2
			},
			{title : '购买日期',field : 'buyDate',width : 80,sortable : true,rowspan:2
			},
			{title : '编号',field : 'vehicleNumber',width : 100,sortable : true,rowspan:2
			},
			{title : '厂牌',field : 'vehicleLable',width : 80,sortable : true,rowspan:2
			},
			{title : '内廓尺寸（内）',field : 'vehicleInSize',width : 60,sortable : true,rowspan:2
			},
			{title : '外廓尺寸（外）',field : 'vehicleOutSize',width : 60,sortable : true,rowspan:2
			},
			{title : '箱体尺寸',field : 'boxSize',width : 80,sortable : true,rowspan:2
			},
			{title : '换证日期',field : 'renewalDate',width : 100,sortable : true,rowspan:2
			},
			{title : '轮毂保养时间',field : 'hubRemind',width : 80,sortable : true,rowspan:2
			},
			{title : '机油保养时间',field : 'oilRemind',width : 80,sortable : true,rowspan:2
			},	
			{title : '状态',field : 'status',width : 80,sortable : true,rowspan:2
			},
			{title : '修改时间',field : 'statusEdittime',width : 180,sortable : true,rowspan:2
			},
			{title:'业务类型',colspan:5},
			{title:'司机管理',colspan:5},
			{title:'强制保险',colspan:3}, 
			{title:'商业保险',colspan:3}, 
			{title:'货运保险（承运人保险）',colspan:3}, 
			{title:'季检时间',colspan:4},
			{title : '年检时间',colspan:3},], 
			
			[
			 {title : '集卡', field : 'isjk', checked : true, width : 60,  sortable : true,},
			 {title : '厢车', field : 'isxc', width : 60,  sortable : true,},
			 {title : '散货', field : 'issh', width : 60,  sortable : true,},
			 {title : '冷藏', field : 'islc', width : 60,  sortable : true,},
			 {title : '危化品', field : 'iswhp', width : 60,  sortable : true,},
			 
			{title : '主驾司机',field : 'driver',width : 60,sortable : true,//合并【司机管理】单元格
			},
			{title : '副驾司机',field : 'deputyDriver',width : 60,sortable : true,
			},
			{title : '代驾司机',field : 'replaceDriver',width : 60,sortable : true,
			},
			{title : '押运员',field : 'supercargo',width : 60,sortable : true,
			},
			{title : '司机电话',field : 'driverTel',width :100,sortable : true,
			},
			{title : '副驾司机电话',field : 'deputyDriverTel',width :100,hidden : true,
			},
			{title : '代驾司机电话',field : 'replaceDriverTel',width :100,hidden : true,
			},
			{title : '保额',field : 'compulsoryInsurance',width : 60,sortable : true,//合并【强制保险】单元格
			},
			{title : '保险时间',field : 'compulsoryInsuranceTime',width : 80,sortable : true,
			},
			{title : '保险公司',field : 'compulsoryInsuranceCom',width : 100,sortable : true,
			},
			{title : '保额',field : 'businessInsurance',width : 60,sortable : true,//合并【商业保险】单元格
			},
			{title : '保险时间',field : 'businessInsuranceTime',width : 80,sortable : true,
			},
			{title : '保险公司',field : 'businessInsuranceCom',width : 100,sortable : true,
			},
			{title : '保额',field : 'carrierInsurance',width : 100,sortable : true,//合并【货运保险（承运人保险）】单元格
			},
			{title : '保险时间',field : 'carrierInsuranceTime',width : 100,sortable : true,
			},
			{title : '保险公司',field : 'carrierInsuranceCom',width : 100,sortable : true,
			},
			
			{title : '季检时间1',field : 'examineSeasonDate1',width : 80,sortable : true,
			}, 
			{title : '季检时间2',field : 'examineSeasonDate2',width : 80,sortable : true,
			}, 
			{title : '季检时间3',field : 'examineSeasonDate3',width : 80,sortable : true,
			}, 
			{title : '季检时间4',field : 'examineSeasonDate4',width : 80,sortable : true,
			},
			{title : '年检时间1',field : 'serviceExamineDate1',width : 80,sortable : true,
			},
			{title : '年检时间2',field : 'serviceExamineDate2',width : 80,sortable : true,
			},
			{title : '年检情况',field : 'examineResult',width : 80,sortable : true,
			}, ] ],
			toolbar : '#toolbar',
			onRowContextMenu : function(e, rowIndex, rowData) {
				e.preventDefault();
				$(this).datagrid('unselectAll');
				$(this).datagrid('selectRow', rowIndex);
				$('#menu').menu('show', {
					left : e.pageX,
					top : e.pageY
				});
			},
			onDblClickRow : function(rowIndex, rowData) {//双击打开编辑
			    $(this).datagrid('unselectAll');
			    $(this).datagrid('selectRow', rowIndex);//通过索引选中编辑行
			    edit();
			},
		});
	});	
	function append() {
		$('.status').css("display","none");
		vehicleDialog.dialog('open');
		vehicleNoInput.validatebox({
			required : true
		});
		vehicleForm.form('clear');
	}	
	function edit() {
		$('.status').css("display","");
		var rows = vehicle_dg.datagrid('getSelections');
		if (rows.length != 1 && rows.length != 0) {
			var vehicleNos = [];
			for ( var i = 0; i < rows.length; i++) {
				vehicleNos.push(rows[i].vehicleNo);
			}
			$.messager.show({
				msg : '只能选择一辆车进行编辑！您已经选择了车牌号为【' + vehicleNos.join(',') + '】的' + rows.length + '辆车',
				title : '提示'
			});
		} else if (rows.length == 1) {
			vehicleNoInput.validatebox({
				required : false
			});
			vehicleDialog.dialog('open');
			vehicleForm.form('clear');
			vehicleForm.form('load', rows[0]);//如果只载入其中几个值，则使用('load',{xx:rows[0].xx,yy:rows[0].yy...})
		}
	}	
	function removes() {
		var ids = [];
		var rows = vehicle_dg.datagrid('getSelections');
		if (rows.length > 0) {
		    var vehicleNos = [];
			for ( var i = 0; i < rows.length; i++) {
				vehicleNos.push(rows[i].vehicleNo);
			}
			$.messager.confirm('请确认', '您确定要删除车牌号为【' + vehicleNos.join(',') + '】的'+rows.length+'条车辆信息？', function(r) {
				if (r) {
					for ( var i = 0; i < rows.length; i++) {
						ids.push(rows[i].id);
					}
					$.ajax({
						url : '/fleet-admin/vehicle/delete.do',
						data : {
							ids : ids.join(',')
						},
						cache : false,
						dataType : "json",
						success : function(response) {
							vehicle_dg.datagrid('unselectAll');
							vehicle_dg.datagrid('reload');
							$.messager.show({
								title : '提示',
								msg : '删除成功！'
							});
						},
						error:function(){
							$.messager.alert('提示', '删除失败，请联系管理员！', 'error');
						}					});
				}
			});
		} else {
			$.messager.alert('提示', '请选择要删除的记录！', 'error');
		}
	}
	function driverallot(){
	    var rows = vehicle_dg.datagrid('getSelections');
	    if (rows.length > 1) {
			var vehicleNos = [];
			for ( var i = 0; i < rows.length; i++) {
				vehicleNos.push(rows[i].vehicleNo);
			}
			$.messager.show({
				msg : '每次只能选择一辆车分配司机！您已经选择了车牌号为【' + vehicleNos.join(',') + '】的' + rows.length + '辆车',
				title : '提示'
			});
		}else if (rows.length == 1) {
	                driverForm = $('#driverForm').form();
	                driverDialog.dialog('open');
	                driverForm.form('clear');
	                driverForm.form('load', rows[0]);
	                $('#driverFront + span .combo-text').val($('#driverHidden').val());
		}else if(rows.length == 0) {$.messager.alert('提示','请选择需要分配的车辆！','error');}
	}
	
	function editStatus(){
	    var rows = vehicle_dg.datagrid('getSelections');
	    if (rows.length > 1) {
			var vehicleNos = [];
			for ( var i = 0; i < rows.length; i++) {
				vehicleNos.push(rows[i].vehicleNo);
			}
			$.messager.show({
				msg : '每次只能选择一辆车修改状态！您已经选择了车牌号为【' + vehicleNos.join(',') + '】的' + rows.length + '辆车',
				title : '提示'
			});
		}else if (rows.length == 1) {
			statusForm = $('#statusForm').form();
			statusDialog.dialog('open');
			statusForm.form('clear');
			statusForm.form('load', rows[0]);
		}else if(rows.length == 0) {$.messager.alert('提示','请选择需要修改状态的车辆！','error');}
	}
	  function yearplan(){
		$('#checkWindow').empty();
		$('#checkWindow').window({ 
		modal:true,
		collapsible:false,
		width:700, 
		height:450,
		href:'vehicle-yearPlan.html',
		title:'年检计划提醒', 
		iconCls:'icon-hamburg-full-time',
		onClose:function(){$('#vehicleCheckPanel').panel('destroy','forceDestroy');},//因为datagrid id相同，放在panel里确保重复加载的时候销毁
		}); 
	  }
	  function seasonplan(){
	    $('#checkWindow').empty();
		$('#checkWindow').window({ 
		modal:true,
		collapsible:false,
		width:700, 
		height:450,
		href:'vehicle-seasonPlan.html',
		title:'季检计划提醒', 
		iconCls:'icon-hamburg-full-time',
		onClose:function(){$('#vehicleCheckPanel').panel('destroy','forceDestroy');},
		});
	  }
	  

	  function insuranceRemind() {
	    $('#checkWindow').empty();
	    $('#checkWindow').window({
		modal : true,
		collapsible : false,
		width : 700,
		height : 450,
		href : 'vehicle-insuranceRemind.html',
		title : '保险提醒',
		iconCls : 'icon-hamburg-future',
		onClose:function(){$('#vehicleCheckPanel').panel('destroy','forceDestroy');},
	  });
    }
	  function changePickerFmt(){
		 var selectTimeVal = $("#selectTime").combobox('getValue');
		 var timeStartObj = document.getElementById('timeStart');
		 var timeEndObj = document.getElementById('timeEnd');
	     if(selectTimeVal == 'yearPlan'){
	    	 timeStartObj.value = "";
	    	 timeEndObj.value = "";
	    	 timeStartObj.onclick = function(){WdatePicker({dateFmt:'MM'});};
	    	 timeEndObj.onclick = function(){WdatePicker({dateFmt:'MM'});};
         }
	     if(selectTimeVal == 'seasonPlan'){
	    	 timeStartObj.value = "";
	    	 timeEndObj.value = "";
	    	    timeStartObj.onclick = function(){WdatePicker({dateFmt:'MM-dd'});};
	            timeEndObj.onclick = function(){WdatePicker({dateFmt:'MM-dd'});};
	         }
	     if(selectTimeVal == 'oilRemind'||selectTimeVal == 'hubRemind'){
	    	 timeStartObj.value = "";
	    	 timeEndObj.value = "";
	    	    timeStartObj.onclick = function(){WdatePicker({dateFmt:'yyyy-MM-dd'});};
	            timeEndObj.onclick = function(){WdatePicker({dateFmt:'yyyy-MM-dd'});};
	         }
	    }
	function searchVehicle() {
		var status = $('#status').combobox('getValue');
		var selectTimeVal = $("#selectTime").combobox('getValue');
		if(status == '空车'){
			$("#statusQueryOption").attr("value",'空车');
		} else if(status == '装货中'){
			$("#statusQueryOption").attr("value",'装货中');  	
		} else if(status == '运输中'){
			$("#statusQueryOption").attr("value",'运输中');  	
		} else if(status == '卸货中'){
			$("#statusQueryOption").attr("value",'卸货中');  	
		} else if(status == '返程'){
			$("#statusQueryOption").attr("value",'返程');  	
		} else{
			$("#statusQueryOption").attr("value",'');
		}
    	if(selectTimeVal == 'yearPlan'){
    		$("#queryOption").attr("value",'serviceExamineDate');
    	} else if(selectTimeVal == 'seasonPlan'){
    		$("#queryOption").attr("value",'examineSeasonDate');  	
    	} else if(selectTimeVal == 'oilRemind'){
    		$("#queryOption").attr("value",'oilRemind');  	
    	} else if(selectTimeVal == 'hubRemind'){
    		$("#queryOption").attr("value",'hubRemind');  	
    	} 
    	var vehicleType="";
        $("input[name=vehicleType]").each(function() {
            if($(this)[0].checked) {
                vehicleType += $(this).val()+',';
            }
        });
    	//$("#queryOption").attr("value",queryOption);    	
		$('#vehicle_dg').datagrid('load', serializeObject($('#vehicleSearchForm')));
		console.info(  serializeObject($('#vehicleSearchForm'))  );
	}
	function clearSearchVehicle() {
		$('#vehicleSearchForm').form('clear');
		$('#selectTime').combobox('setValue','--请选择--');
		vehicle_dg.datagrid('load', {});
	}
	function importExcel() {
		$('#uploadFile').window('open');//open fileUpload window to import
	    $(function(){  
	        $('#form1').form({  
	            success:function(data){  
	            	if(data == "")
	            		$.messager.show({
	            			title:'系统提示',
	            			msg:'导入成功！'
	            		});
	            	else
	                    $.messager.alert('系统提示', data, 'info');
	            	vehicle_dg.datagrid('load');
	                $('#uploadFile').window('close');  
	            }  
	        });  
	    });
	}
	function rejectChooseExcel(){
		$("#uploadFile").window('close');
	}