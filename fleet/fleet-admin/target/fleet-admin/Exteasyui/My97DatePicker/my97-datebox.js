/**
 * 扩展easyui datagrid中使用My97DatePicker日期输入
 * 1）使用方法，引用WdatePicker.js和本文件
 * 2）editor:{type:'my97'}
 * 3）定制方式，修改本文件初始化init中的dateFmt为所需格式，
 *   如只需月份和日期var input = $('<input class="Wdate" type="text" onclick="WdatePicker({dateFmt:\'MM-dd\'});"  />').appendTo(container);
 * 更多使用方式请访问my97 API
 * */
$.extend($.fn.datagrid.defaults.editors, {
            my97: {
                init: function(container, options){
                    //var input = $('<input class="Wdate" type="text" onclick="WdatePicker({dateFmt:\'yyyy-MM-dd HH:mm:ss\'});"  />').appendTo(container);
                    var input = $('<input class="Wdate" type="text" onclick="WdatePicker({dateFmt:\'MM-dd\'});" />').appendTo(container);
                    return input;
                },
                getValue: function(target){
                    return $(target).val();
                },
                setValue: function(target, value){
                    $(target).val(value);
                },
                resize: function(target, width){
                    var input = $(target);
                    if ($.boxModel == true) {
                        input.width(width - (input.outerWidth() - input.width()));
                    }
                    else {
                        input.width(width);
                    }
                }
            }
        });