$(function(){ 
	    //设置报表的初始月份
	    $('#timeEnd').val( $.date.format(new Date(),'yyyy-MM-dd'));
	    $('#timeStart').val( $.date.format($.date.addMonths(new Date(),-1),'yyyy-MM-dd'));
	
}); 
/*String businessType, // 拖卡/带货
			String io,//收/付
			String client, //客户
			String timeStart, String timeEnd,*/
function export1(){
	/*$.get('/fleet-admin/costs/containerExcel.do', {businessType:'拖卡',io:'收',client:'',timeStart:'2010-01-01',timeEnd:'2016-02-01'}, function (data){
		console.log(data);
	})*/
	
	if($('#timeStart').val() == "" || $('#timeEnd').val() == ''){
		
		alert('请选择报表时间!');	
		return;
	}
	
	if($('#businessType').combobox('getValue')  == '' || $('#io').combobox('getValue')  == ''){
		
		alert('托卡或收付类型!');	
		return;
	}
	
	
	if($('#cc').combobox('getValue')  == '' || $('#cc').combobox('getValue')  == undefined){
	
		alert('请选择客户!');	
		return;
	}
	

	
	var form=$("#SearchForm");
	form.attr("action","/fleet-admin/costs/containerExcel.do");
	form.submit();
}
function export5(){
	/*$.get('/fleet-admin/costs/containerExcel.do', {businessType:'拖卡',io:'收',client:'',timeStart:'2010-01-01',timeEnd:'2016-02-01'}, function (data){
		console.log(data);
	})*/
	
	if($('#timeStart').val() == "" || $('#timeEnd').val() == ''){
		
		alert('请选择报表时间!');	
		return;
	}
	
//	if($('#cc').combobox('getValue')  == '' || $('#cc').combobox('getValue')  == undefined){
//	
//		alert('请选择客户!');	
//		return;
//	}
	

	
	var form=$("#SearchForm");
	form.attr("action","/fleet-admin/costs/containerExcel2.do");
	form.submit();
}

function export2(){
	/*$.get('/fleet-admin/costs/containerExcel.do', {businessType:'拖卡',io:'收',client:'',timeStart:'2010-01-01',timeEnd:'2016-02-01'}, function (data){
		console.log(data);
	})*/
	
if($('#timeStart').val() == "" || $('#timeEnd').val() == ''){
		
		alert('请选择报表时间!');	
		return;
	}

	
	
	if($('#cc').combobox('getValue')  == '' || $('#cc').combobox('getValue')  == undefined){
	
		alert('请选择客户!');	
		return;
	}
	
	
	var form=$("#SearchForm");
	form.attr("action","/fleet-admin/costs/containerExcelA.do");
	form.submit();
}

function export3(){
	/*$.get('/fleet-admin/costs/containerExcel.do', {businessType:'拖卡',io:'收',client:'',timeStart:'2010-01-01',timeEnd:'2016-02-01'}, function (data){
		console.log(data);
	})*/
	
if($('#timeStart').val() == "" || $('#timeEnd').val() == ''){
		
		alert('请选择报表时间!');	
		return;
	}


	if($('#vehicleBelong').combobox("getValue") == ''){
	alert('请选择车辆类型!');	
	return;
	
}

	
	var form=$("#SearchForm");
	form.attr("action","/fleet-admin/costs/vehicleExport.do");
	form.submit();
}
function export4() {
	/*
	 * $.get('/fleet-admin/costs/containerExcel.do',
	 * {businessType:'拖卡',io:'收',client:'',timeStart:'2010-01-01',timeEnd:'2016-02-01'},
	 * function (data){ console.log(data); })
	 */

	if ($('#timeStart').val() == "" || $('#timeEnd').val() == '') {

		alert('请选择报表时间!');
		return;

	}
	if($('#vehicleBelong').combobox("getValue") == ''){
		alert('请选择车辆类型!');
		return;
		
	}
	if($('#vehicleBelong').combobox("getValue") == ''){
		alert('请选择审核类型！');
		return;
		
	}
	if($('#cc').combobox("getValue") == ''){
		 alert('请选择客户类型!');
		 return;
			
		 }
/*	 $.ajax({
         cache: true,
         type: "POST",
         url:"/fleet-admin/costs/exportExcel.do",
         data:$('#SearchForm').serialize(),// 你的formid
         async: true,
         dataType:"json",
         error: function(request) {
             alert("Connection error");
         },
         success: function(data) {
            alert(data.result);
         }
     });*/
	var form = $("#SearchForm");
	form.attr("action", "/fleet-admin/costs/exportExcel.do");
	form.submit();
}

function exportDriverReport(){
	/*$.get('/fleet-admin/costs/containerExcel.do', {businessType:'拖卡',io:'收',client:'',timeStart:'2010-01-01',timeEnd:'2016-02-01'}, function (data){
		console.log(data);
	})*/
	
	
if($('#timeStart').val() == "" || $('#timeEnd').val() == ''){
		
		alert('请选择报表时间!');	
		return;
	}

if($('#businessType').combobox("getValue") == ''){
	alert('请选择车辆类型!');	
	return;
	
}
	var form=$("#SearchForm");
	form.attr("action","/fleet-admin/costs/driverExport.do");
	form.submit();
}


function clear1(){
	$('#SearchForm').form('clear');
}


