/*
 * 判断页面中的linkbutton,div等标签的id是否与当前登录用户角色的资源匹配
 * 如果不匹配则隐藏相应的按钮
 * 其中角色对应的资源在登录时即存储为cookie，类型为逗号分割开的字符串
 * 页面中的linkbutton、div等标签的id按照RESOURCE_xxxxx的方式定义，需确保xxxxx与数据库资源表中的id一致*/
window.onload = function () {
  var roleResourceIds = $.cookie('roleResourceIds');
  $.each($('a[id ^=\'RESOURCE_\'],div[id ^=\'RESOURCE_\']'), function (i, a) {
    if (roleResourceIds.indexOf($(this).attr('id').split('_') [1]) == - 1) {   	
      $(this).attr('style', 'display:none');
      //下面是美化部分，避免按钮之间出现两个分隔线“||”
      var nextNode = $('#' + $(this).attr('id')).parent().next().children();
      if (nextNode.attr('class') == 'datagrid-btn-separator')
      nextNode.hide();
    }
  });
};