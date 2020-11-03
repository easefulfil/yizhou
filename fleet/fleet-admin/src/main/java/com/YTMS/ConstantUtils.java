package com.YTMS;

public class ConstantUtils {


    public static String GWMS_USERNAME = "YTMS_USER";
    public static String GWMS_PASSWORD = "Yaf4I0u9o7sk";
    
    public static String WSDL_PATH = "E:/tomcat-config/fleet";
    //public static String WSDL_PATH = "C:/zjl/shulianshixi/zhongyan/fleet/gwms-wsdl/";


    public static class SendTransportInv{
        
        
        public static String WSDL_ADDRESS = "https://pitest.zjtobacco.com:443/XISOAPAdapter/MessageServlet?senderParty=&senderService=Srv_YTMS&receiverParty=&receiverService=&interface=oa_YTMS_SendTransportInv&interfaceNamespace=urn:zjtobacco-com:bm_otms:transaction:i_bms_phase_2";
        public static String WSDL_FILENAME = WSDL_PATH + "oa_YTMS_SendTransportInvService.wsdl";
        public static final String WSDL_FILENAME1 = WSDL_PATH + "oa_YTMS_SendTransportInvService.wsdl";


    }


    public static  class CancelTransportInv{
        public static String WSDL_ADDRESS = "https://pitest.zjtobacco.com:443/XISOAPAdapter/MessageServlet?senderParty=&senderService=Srv_YTMS&receiverParty=&receiverService=&interface=os_YTMS_CancelTransportInv&interfaceNamespace=urn:zjtobacco-com:bm_otms:transaction:i_bms_phase_2";
        public static String WSDL_FILENAME = WSDL_PATH + "os_YTMS_CancelTransportInvService.wsdl";
    }


    public static class SendVehicleArriveInfo{
        public static String WSDL_ADDRESS = "https://pitest.zjtobacco.com:443/XISOAPAdapter/MessageServlet?senderParty=&senderService=Srv_YTMS&receiverParty=&receiverService=&interface=oa_YTMS_SendVehicleArriveInfo&interfaceNamespace=urn:zjtobacco-com:bm_otms:transaction:i_bms_phase_2";
        public static String WSDL_FILENAME = WSDL_PATH + "oa_YTMS_SendVehicleArriveInfoService.wsdl";

    }


}
