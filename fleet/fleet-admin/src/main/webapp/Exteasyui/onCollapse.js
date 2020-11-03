//在layout的panle全局配置中,增加一个onCollapse处理title
$.extend($.fn.layout.paneldefaults, {
    onCollapse : function () {
        //获取layout容器
        var layout = $(this).parents("body.layout");
                if(layout.length == 0) layout = $(this).parents("div.layout");
        //获取当前region的配置属性
        var opts = $(this).panel("options");
        //获取key
        var expandKey = "expand" + opts.region.substring(0, 1).toUpperCase() + opts.region.substring(1);
        //从layout的缓存对象中取得对应的收缩对象
        var expandPanel = layout.data("layout").panels[expandKey];
        //针对横向和竖向的不同处理方式
        if (opts.region == "west" || opts.region == "east") {
                     if(expandPanel){
                      if(opts.iconCls) icon = '<div class="'+ opts.iconCls +'" style="width:20px"> </div>';
              //竖向的文字打竖,其实就是切割文字加br
              var split = [];
              for (var i = 0; i < opts.title.length; i++) {
                split.push(opts.title.substring(i, i + 1) + '<br>');
              }
                          if(opts.iconCls){
                expandPanel.panel("body").addClass("panel-title").css("text-align", "center").html('<div style="padding-left: 2px; background-position: left center;width:20px"><div class="'+ opts.iconCls +'" style="width:20px"> </div>' + split.join("") +'</div>');
                          }else{
                            expandPanel.panel("body").addClass("panel-title").css("text-align", "center").html(split.join(""));
                          }
                        }
        } else {
                     if(expandPanel){
                      if(opts.iconCls){
                            expandPanel.panel("setTitle", '<div class="'+ opts.iconCls +'" style="padding-left: 20px; background-position: left center;">'+ opts.title +'</div>'); 
                          }else{
                            expandPanel.panel("setTitle", opts.title);
                          }
                        }
        }
    }
});