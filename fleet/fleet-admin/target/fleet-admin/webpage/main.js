var Index = (function(){

    function getAcd(){
        return  $('#demoLinks');
    }

    /**
     * 初始化Accordion组件及面板数据
     */
    function initAccordion(){

        $.each(demos, function(index,demo) {
            var id = demo.menuid;
            var title = demo.menuname;
            var items = demo.menus;
            var iconCls = demo.iconCls;

            var ul = '<ul class="easyui-tree" data-options=\'animate:true,formatter:function(node){return node.menuname; },';
                ul += 'onClick : Index.createTab,';
                ul += 'data: ' + edjs.JSON.encode(items);
            ul += '\'></ul>';

            var selected = index == 0 ? true : false;
            getAcd().accordion('add',{
                title : title,
                id : 'p-' + id,
                selected: selected,
                content:ul,
                iconCls : iconCls
            });
        });
    }

    

    /**
     * 快速定位demo面板
     * @param index
     */
    function positionPanel(index){
        getAcd().accordion('select',index + 1);
    }

    /**
     * 组装例子源码tabs组件
     * @param id
     * @param url
     */
    function tabDom(id,url,json){
        /*var domHtml = '<div id="tab-'+ id +'" class="easyui-tabs" data-options="fit:true,border:false,tabPosition:\'bottom\'">';
            domHtml += '<div id="example-' + id +'" title="页面" iconCls="icon-tip">';
            domHtml += '<iframe id="iframe-'+id+'" frameborder="0" src="'+url+'" allowTransparency="true" frameborder="0" height="99%" width="100%" scrolling="0"></iframe>';
            domHtml += '</div>';
            domHtml += '<div id="source-' + id + '" title="源码" data-options="iconCls:\'icon-help\'" style="padding:10px">';
            domHtml += '<h2 style="margin:5px 0 10px 45px">' + url+ '</h2>';
            domHtml += '<div id="code-' + id + '" style="height:auto;overflow:auto;direction:ltr;">';
                domHtml += '<pre class="prettyprint linenums" style="border:0"></pre>';
            domHtml += '</div></div>';*/
    	var domHtml = '<iframe id="iframe-'+id+'" frameborder="0" src="'+url+'" allowTransparency="true" frameborder="0" height="100%" width="100%" scrolling="0"></iframe>';

            if(json){
                domHtml += '<div id="json-' + id + '" title="JSON" data-options="iconCls:\'icon-filter\'" style="padding:10px">';
                domHtml += '<div id="data-' + id + '" style="height:auto;overflow:auto;direction:ltr;">';
                domHtml += '<pre class="prettyprint linenums" style="border:0"></pre>';
                domHtml += '</div></div>';
            }
            domHtml += '</div>';

        return domHtml;
    }

    /**
     * 获取example源码
     * @param id
     * @param url
     * @returns {string}
     */
    function getSourceCode(url,dataType){
        dataType = dataType || 'html';
        var data = "";
        $.ajax({
            type: "GET",
            async : false, //同步
            dataType: dataType,
            url: url
        }).done(function(result) {
        	//打印菜单列表
        	//alert(result);
            data = result;
        });
        return data;
    }

    /**
     * 创建tab页
     * @param id
     * @param text
     * @param url
     */
    function createTab(node){
    	console.info(node)
        var target = $('#demoTabs'),
            id = node.domId,
            text = node.menuname,
            iconCls = node.iconCls,
            url = "/fleet-admin"+node.url,
            json = node.json;

        if(!url){return;}

        var isExisted = target.tabs('exists',text);
        if(!isExisted){
            var content = tabDom(id,url,json,iconCls);
            target.tabs('add',{
                id : id,
                title : text,
                iconCls : iconCls,
                closable:true,
                content : content
            });

            var sourceData = getSourceCode(url);
            //alert(sourceData);
            sourceData = sourceData.replace(/(\r\n|\r|\n)/g, '\n');
            sourceData = sourceData.replace(/\t/g, '    ');


            $('#code-' + id).find('pre').text(sourceData);

            if(json){
                var jsonData = getSourceCode(json,"text");
                //alert(jsonData);
                $('#data-' + id).find('pre').text(jsonData);
            }
            //prettyPrint();

        }else{
            target.tabs('select',text);
        }
    }

    
    /**
     * 改变主题风格
     * @param theme
     */
    function onChangeTheme(theme){
        var link = $('head').find('link:last');
        if(theme != bootstrap.defaultTheme) {
            bootstrap.defaultTheme = theme;
            bootstrap.setcookie('theme',theme);
            //location.href = 'index.jsp';
            /*如下方式换肤可以实现iframe中随之改变，无需刷新整个网页*/
            var $easyuiTheme = $('#easyuiTheme');
        	var url = $easyuiTheme.attr('href');
        	var href = url.substring(0, url.indexOf('themes')) + 'themes/' + theme + '/easyui.css';
        	$easyuiTheme.attr('href', href);
            var $iframe = $('iframe');
        	if ($iframe.length > 0) {
        		for ( var i = 0; i < $iframe.length; i++) {
        			var ifr = $iframe[i];
        			$(ifr).contents().find('#easyuiTheme').attr('href', href);
        		}
        	}
        	$.cookie('theme', theme, {//设置cookie缓存浏览器7日
        		expires : 7
        	});
        }
    }
    if ($.cookie('theme')) {
    	onChangeTheme($.cookie('theme'));
    }
    var demos = [];

    $(function(){
        $.ajax({
            type: "GET",
            async : false, //同步
            dataType: "json",
            //url: "webpage/webpage_menu.json"
            url:"/fleet-admin/loginMenu/getMenus.do"
        }).done(function( data ) {      
        	//打印资源页
        	//alert(data);
            demos = $.parseJSON(data).menu.menus;
            var resourceIdsObj = $.parseJSON(data).resourceIds;
            var resourceIds = "";
            $.each(resourceIdsObj,function(i,n){
            	resourceIds += resourceIdsObj[i].id+',';
	        });
            $.cookie("roleResourceIds", resourceIds, {
    			expires : 1
    		});
        });

            initAccordion();
    });

    return {
        createTab : createTab,
        onChangeTheme : onChangeTheme,
        positionPanel : positionPanel
    };
})();

var onlyOpenTitle="";
function removePanel(){//关闭选中tab
	var currentTab = $('#demoTabs').tabs('getSelected');
	if (currentTab){
	var index = $('#demoTabs').tabs('getTabIndex', currentTab);
	$('#demoTabs').tabs('close', index);
	}
}
function refreshPanel(url){//刷新面板
	var currentTab = $('#demoTabs').tabs('getSelected');
	$("#demoTabs").tabs('update',{
        tab: currentTab,
        options:{
            href: url
        }
    });
	currentTab.panel('refresh');
}

function closeAll(){//全部关闭
	var alltabs = $('#demoTabs').tabs('tabs');
	var allTabtitle = [];
	$.each(alltabs,function(i,n){
		allTabtitle.push($(n).panel('options').title);
	});
	$.each(allTabtitle, function (i, n) {
        if (n != onlyOpenTitle){
            $('#demoTabs').tabs('close', n);
		}
    });
}
function closeOther(){//关闭其他
	var alltabs = $('#demoTabs').tabs('tabs');
    var currentTab =$('#demoTabs').tabs('getSelected');
	var allTabtitle = [];
	$.each(alltabs,function(i,n){
		allTabtitle.push($(n).panel('options').title);
	});
	var currtab_title = currentTab.panel('options').title;
    $.each(allTabtitle, function (i, n) {
        if (n != currtab_title && n != onlyOpenTitle)
		{
            $('#demoTabs').tabs('close', n);
		}
    });
}
function closeRight(){//关闭右侧
	var alltabs = $('#demoTabs').tabs('tabs');
    var currentTab =$('#demoTabs').tabs('getSelected');
	var allTabtitle = [];
	$.each(alltabs,function(i,n){
		allTabtitle.push($(n).panel('options').title);
	});
	var tabIndex = $('#demoTabs').tabs('getTabIndex', currentTab);
    if (tabIndex == alltabs.length - 1){
        $.messager.alert('提示','后边没有可关闭的选项卡啦!');
        return false;
    }
    $.each(allTabtitle, function (i, n) {
        if (i > tabIndex) {
            if (n != onlyOpenTitle){
                $('#demoTabs').tabs('close', n);
			}
        }
    });
}
function closeLeft(){//关闭左侧
	var alltabs = $('#demoTabs').tabs('tabs');
    var currentTab =$('#demoTabs').tabs('getSelected');
	var allTabtitle = [];
	$.each(alltabs,function(i,n){
		allTabtitle.push($(n).panel('options').title);
	});
	var tabIndex = $('#demoTabs').tabs('getTabIndex', currentTab);
	if (tabIndex == 0) {
		 $.messager.alert('提示','已关闭前边所有项!');
        return false;
    }
    $.each(allTabtitle, function (i, n) {
        if (i < tabIndex) {
            if (n != onlyOpenTitle){
                $('#demoTabs').tabs('close', n);
			}
        }
    });
}

/*为选项卡绑定右键*/
$("#demoTabs").bind('contextmenu',function(e){
	$('#mm').menu('show', {
		left: e.pageX,
		top: e.pageY
	});
	return false;
});
$("#demoTabs").bind('click',function(){//每次点击tab重载数据，条件是当前数据不存在编辑状态
	var tab = parent.$('#demoTabs').tabs('getSelected');
	var iframe = $(tab.panel('options').content);
	var tbId = $(iframe).attr('id');
	if(tbId==null)
		return;
	else{
		var iframeDg = window.parent.document.getElementById(tbId).contentWindow;
		var editTag =iframeDg.editRow;//editRow是当前处于编辑状态的行索引，如果没有处于编辑状态的数据，则为undefined
		if(editTag==undefined)
			iframeDg.$("#asy_dg").datagrid('reload');//刷新配件,刷新其他，依次添加datagrid对应id即可
		else
			return false;
	}	
});
$('#refresh').click(function(){//右键刷新
	refreshPanel();
});
$('#max').click(function(){//最大化
	togglePanel();
});
$('#close').click(function(){//右键关闭当前
	removePanel();
});
$('#closeall').click(function(){//右键关闭全部
	closeAll();
});
$('#closeother').click(function(){//右键关闭其他
	closeOther();
});
$('#closeright').click(function(){//右键关闭右侧
	closeRight();
});
$('#closeleft').click(function(){//右键关闭左侧
	closeLeft();
});

$("#btnFullScreen").click(function () {
	//设置浏览器全屏，需引入全屏js，详见本项目fullScreen.js
	if (window.fullScreenApi.supportsFullScreen) {		
        fsElement = document.getElementsByTagName('html');       
        if (window.fullScreenApi.isFullScreen()) {           
            window.fullScreenApi.cancelFullScreen(fsElement[0]);
        } else {
        	window.fullScreenApi.requestFullScreen(fsElement[0]);
        }        
    } else {
        $.messager.show({
        	title:'系统提示',
        	msg:'该浏览器需要手动按 F11 切换全屏！'
        });
    }
    return false;
});
function togglePanel(){//最大化选项卡
	$.extend($.fn.layout.methods, {
		fullScreen : function (jq) {
			return jq.each(function () {
				var layout = $(this);
				var center = layout.layout('panel', 'center');
				center.panel('maximize');
				center.parent().css('z-index', 20);
				$(window).on('resize.full', function () {
					layout.layout('unFullScreen').layout('resize');
				});
			});
		},
		unFullScreen : function (jq) {
			return jq.each(function () {
				var center = $(this).layout('panel', 'center');
				center.parent().css('z-index', 'inherit');
				center.panel('restore');
				$(window).off('resize.full');
			});
		}
	});

	var a = $('body').layout('panel','center').panel('options');
	if(a.top==0)//判断中部面板顶部是否到达浏览器顶部
		$("#body").layout("unFullScreen");
	else
	    $("#body").layout("fullScreen");
}
$('#themes').combobox({//切换主题的combobox初始化    
	   url: 'webpage/themes_data.json',
	   method: 'get',
	   valueField:'value',
	   textField:'text',
	   groupField:'group',
	   editable:false,
	   onChange : function(newValue, oldValue){
	       Index.onChangeTheme(newValue);
	   },
	   onLoadSuccess:function(){
	       $(this).combobox('setValue',bootstrap.defaultTheme);
	   },
	   formatter : function(v) {
		   return sy.fs('<span class="{0}" style="display:inline-block;vertical-align:middle;width:32px;height:32px;"></span>{1}', v.value, v.text);
	   }
});





