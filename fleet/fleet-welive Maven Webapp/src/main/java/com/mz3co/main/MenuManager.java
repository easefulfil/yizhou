package com.mz3co.main;

import com.mz3co.pojo.AccessToken;
import com.mz3co.pojo.Button;
import com.mz3co.pojo.CommonButton;
import com.mz3co.pojo.ComplexButton;
import com.mz3co.pojo.Menu;
import com.mz3co.util.WeixinUtil;

import org.slf4j.Logger;  
import org.slf4j.LoggerFactory;  
  
/** 
 * 菜单管理器类 
 * 目前自定义菜单最多包括3个一级菜单，每个一级菜单最多包含5个二级菜单。一级菜单最多4个汉字，二级菜单最多7个汉字，多出来的部分将会以“...”代替。
 */  
public class MenuManager {  
    private static Logger log = LoggerFactory.getLogger(MenuManager.class);  
  
    public static void main(String[] args) {  
        // 第三方用户唯一凭证   
        String appId = "wx525aa2cfa9344820";  
        // 第三方用户唯一凭证密钥   
        String appSecret = "62e2e9664b426e3b808cdcb22d1a8e7c";  
       
      	int tt = WeixinUtil.createMenu(getMenu(),"4XPPpUo3-abk1ojjg2uTgZ4kUcgA9Af04tO-PWqx79v-33Upbbo38gO0uPA-JSWsrRBmfeHuLlNraxZ4vHt4ewqFiLPyXnD79-pLu7kfWe8");  

//        // 调用接口获取access_token   
//        AccessToken at = WeixinUtil.getAccessToken(appId, appSecret);  
//        
//        System.out.println("菜单创建成功！"+ at.getToken()); 
//        
//        
//        if (null != at) {  
//            // 调用接口创建菜单   
//            int result = WeixinUtil.createMenu(getMenu(), at.getToken());  
//         	
//            // 判断菜单创建结果   
//            if (0 == result)  
//                log.info("菜单创建成功！");  
//            else  
//                log.info("菜单创建失败，错误码：" + result);  
//        }  
    }  
    
    private static Menu getMenu() { 
    	
    	 CommonButton btn11 = new CommonButton();  
         btn11.setName("空车");  
         btn11.setType("click");  
         btn11.setKey("11"); 
         
         CommonButton btn12 = new CommonButton();  
         btn12.setName("装货中");  
         btn12.setType("click");  
         btn12.setKey("12"); 
         
         CommonButton btn13 = new CommonButton();  
         btn13.setName("运输中");  
         btn13.setType("click");  
         btn13.setKey("13"); 
         CommonButton btn14 = new CommonButton();  
         btn14.setName("卸货中");  
         btn14.setType("click");  
         btn14.setKey("14"); 
         CommonButton btn15 = new CommonButton();  
         btn15.setName("返程");  
         btn15.setType("click");  
         btn15.setKey("15"); 
         
         CommonButton btn21 = new CommonButton();  
         btn21.setName("最新任务");  
         btn21.setType("click");  
         btn21.setKey("21");  
   
         CommonButton btn22 = new CommonButton();  
         btn22.setName("历史任务");  
         btn22.setType("click");  
         btn22.setKey("22"); 
         
         CommonButton btn23 = new CommonButton();  
         btn23.setName("帐户帮定");  
         btn23.setType("click");  
         btn23.setKey("23"); 
         
         CommonButton btn31 = new CommonButton();  
         btn31.setName("最新运单");  
         btn31.setType("click");  
         btn31.setKey("31");  
   
         CommonButton btn32 = new CommonButton();  
         btn32.setName("历史运单");  
         btn32.setType("click");  
         btn32.setKey("32"); 
         
         CommonButton btn33 = new CommonButton();  
         btn33.setName("帐户帮定");  
         btn33.setType("click");  
         btn33.setKey("33"); 
         
              
//         CommonButton btn41 = new CommonButton();  
//         btn41.setName("账号绑定");  
//         btn41.setType("click");  
//         btn41.setKey("41");  
//   
//         CommonButton btn42 = new CommonButton();  
//         btn42.setName("需要帮助");  
//         btn42.setType("click");  
//         btn42.setKey("42");  

         
         ComplexButton mainBtn1 = new ComplexButton();  
         mainBtn1.setName("车辆");
         mainBtn1.setSub_button(new CommonButton[] { btn11, btn12,btn13, btn14, btn15 });  
         
         ComplexButton mainBtn2 = new ComplexButton();  
         mainBtn2.setName("司机/车队");  
         mainBtn2.setSub_button(new CommonButton[] { btn21, btn22,btn23});  

         ComplexButton mainBtn3 = new ComplexButton();  
         mainBtn3.setName("客户");  
         mainBtn3.setSub_button(new CommonButton[] { btn31, btn32,btn33 });  
         
//         ComplexButton mainBtn4 = new ComplexButton();  
//         mainBtn4.setName("我");  
//         mainBtn4.setSub_button(new CommonButton[] { btn41, btn42 });  
         
         /**  
         * 一级菜单下没有二级菜单的情况，menu定义： 
         * menu.setButton(new Button[] { mainBtn1, mainBtn2, btn33 }); 
         */  
        Menu menu = new Menu();  
        menu.setButton(new Button[] { mainBtn1, mainBtn2, mainBtn3});  
  
        return menu;  
    }
    
    
    /** 
     * 组装菜单数据 
     *  
     * @return 
     */  
/*    private static Menu getMenu() {  
        CommonButton btn11 = new CommonButton();  
        btn11.setName("首页");  
        btn11.setType("view");  
        btn11.setUrl("http://www.qq.com");  
  
        CommonButton btn12 = new CommonButton();  
        btn12.setName("个人中心");  
        btn12.setType("view");  
        btn12.setUrl("http://www.baidu.com");  
        
        CommonButton btn21 = new CommonButton();  
        btn21.setName("我要看演出");  
        btn21.setType("click");  
        btn21.setKey("21");  
  
        CommonButton btn22 = new CommonButton();  
        btn22.setName("音乐人排行");  
        btn22.setType("click");  
        btn22.setKey("22");  
  
        CommonButton btn23 = new CommonButton();  
        btn23.setName("歌曲排行");  
        btn23.setType("click");  
        btn23.setKey("23");  
  
        CommonButton btn24 = new CommonButton();  
        btn24.setName("青春那些年");  
        btn24.setType("click");  
        btn24.setKey("24");  
  
        CommonButton btn25 = new CommonButton();  
        btn25.setName("总有不一样");  
        btn25.setType("click");  
        btn25.setKey("25");  
  
        CommonButton btn31 = new CommonButton();  
        btn31.setName("如何听歌");  
        btn31.setType("click");  
        btn31.setKey("31");  
  
        CommonButton btn32 = new CommonButton();  
        btn32.setName("小贴士");  
        btn32.setType("click");  
        btn32.setKey("32");  
  
        CommonButton btn33 = new CommonButton();  
        btn33.setName("我要维权");  
        btn33.setType("view");  
        btn33.setUrl("http://mp.weixin.qq.com/wiki/index.php?title=%E9%A6%96%E9%A1%B5");  
  
        ComplexButton mainBtn1 = new ComplexButton();  
        mainBtn1.setName("我的地盘");  
        mainBtn1.setSub_button(new CommonButton[] { btn11, btn12 });  
  
        ComplexButton mainBtn2 = new ComplexButton();  
        mainBtn2.setName("我的精彩");  
        mainBtn2.setSub_button(new CommonButton[] { btn21, btn22, btn23, btn24, btn25 });  
  
        ComplexButton mainBtn3 = new ComplexButton();  
        mainBtn3.setName("我的更多");  
        mainBtn3.setSub_button(new CommonButton[] { btn31, btn32, btn33 });  
  
        *//**  
         * 一级菜单下没有二级菜单的情况，menu定义： 
         * menu.setButton(new Button[] { mainBtn1, mainBtn2, btn33 }); 
         *//*  
        Menu menu = new Menu();  
        menu.setButton(new Button[] { mainBtn1, mainBtn2, mainBtn3 });  
  
        return menu;  
    }  */
}  
