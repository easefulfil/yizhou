系统ip或dns切换时首先可通过下面的地址测试微信接口程序部署是否成功.
http://ip:port/test.html

查询ccesstocken 及过期时间
http://ip:port/getToken

重新获取(重置)token ,加参数 resetToken=1
http://ip:port/getToken?resetToken=1
 
成功后,需修改以下几个地方
1 js/util.js文件 
2 init.properties文件