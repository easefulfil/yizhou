package com.ezhen.fleet.gwms.service;

import com.mz3co.fleet.dataaccess.model.GwmsTransportMsg;

public interface TransportMsgService {


    boolean insert( GwmsTransportMsg transportMsg );


    GwmsTransportMsg getHeaderMSG ( String bbType );

    String insertMSG ( GwmsTransportMsg transportMsg );
}
