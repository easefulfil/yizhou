		
/*		 控制右侧tag标签隐藏显示 
		根据cookie中保存的权限集合控制页面标签的显示*/
		$(document).ready(function tag_show() {
			console.log("标签过滤器被调用");
			/*先将所有的RESOURCE标签隐藏，然后从cookie中获取权限的标签显示*/
			$("a[id*='RESOURCE_']").hide();
			var resids = $.cookie("roleResourceIds").split(",");
			for (var i = 0; i < resids.length; i++) {
				$("a[id='RESOURCE_" + resids[i] + "']").show();
			}
		})