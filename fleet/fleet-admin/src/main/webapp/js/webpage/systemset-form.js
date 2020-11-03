 //加载表单内容 
	window.onload = function() {
	$('#systeminfo').hide();
		$.ajax({
			type : "GET",
			url : '/fleet-admin/SystemSet/get.do',
			data : '',
			dataType : "json",
			success : function(result) {
				if (result != "") {
					$('#sysForm').form('load', result);
				} else {
                    $('#sysForm').form('load', result);
				}
			},
			error : function(XMLHttpRequest, textStatus, errorThrown) {
				//通常情况下textStatus和errorThrown只有其中一个包含信息
				this; //调用本次ajax请求时传递的options参数
				$.messager.alert('提示', '内部错误');
			}
		});
		//单选按钮选中后双击取消选中
		var radios = document.getElementsByTagName("input");
		for ( var i = 0; i < radios.length; i++) {
			if (radios[i].type == "radio") {
				radios[i].ondblclick = function() {
					this.checked = false;
				};
			}
		}
	};
	//提交 
	function onClik() {
		$.ajax({
			type : "POST",
			url : '/fleet-admin/SystemSet/set.do',
			data : serializeObject($('#sysForm')),
			dataType : "json",
			crossDomain : true,
			success : function(result) {
				console.info(result);
				if (result == "success") {
					$.messager.show({
						title : '提示',
						msg : '提交成功！',
						showType:'show'
					});
					$.ajax({
						type : "GET",
						url : '/fleet-admin/SystemSet/get.do',
						data : '',
						dataType : "json",
						success : function(result) {
							if (result != "") {
								$('#sysForm').form('load',result);
							} else {
                                $('#sysForm').form('load',result);
							}
						},
						error : function(XMLHttpRequest, textStatus,errorThrown) {
							//通常情况下textStatus和errorThrown只有其中一个包含信息
							this; //调用本次ajax请求时传递的options参数
							$.messager.alert('提示', '内部错误');
						}
					});
				} else {
					$.messager.alert('提示', '内部错误');
				}
			},
			error : function(XMLHttpRequest, textStatus, errorThrown) {
				//通常情况下textStatus和errorThrown只有其中一个包含信息
				this; //调用本次ajax请求时传递的options参数
				$.messager.alert('提示', '内部错误');
			}
		});
	}

	//清空表单
	function clearForm() {
		$('#sysForm').form('clear');
	}