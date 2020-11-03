package com.ezhen.fleet.gwms.service;

import com.ezhen.fleet.gwms.utils.HttpTransportInvSearchForm;
import com.ezhen.fleet.gwms.utils.HttpTransportTaskDetail;
import com.mz3co.fleet.dataaccess.model.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.text.Bidi;
import java.util.List;
import java.util.Map;

/**
 * 推送派车信息接口
 */

public interface TransportInvService {

    boolean updateTonnage(BigDecimal invId);

    String getvehicleMark(String tmsInvSid);


    Map<String, Object> getInvByPage(HttpTransportInvSearchForm invSearchForm,
                                     Integer pageSize, Integer pageNow);

    boolean insert(GwmsTransportInv inv);

    boolean update(GwmsTransportInv inv);

    boolean updateInvStatus(BigDecimal invId, String status);

    boolean uploadInvPhoto(MultipartFile []files,String invId,String path);

    GwmsTransportInv getByPrimaryKey(BigDecimal id);

    boolean delete(BigDecimal invId);

    boolean delete(List<BigDecimal> invIds);

    boolean distributeTaskDetail ( HttpTransportTaskDetail httpTaskDetail,String tmsInvSid);

    boolean distributeInvItems ( List <BigDecimal> taskDetailIds,BigDecimal invId,String tmsInvSid );

    @Transactional
    boolean confirmInv ( GwmsTransportMsg transportMsg, List <GwmsTransportInvLog> invLogs );

    boolean confirmInv( List <GwmsTransportInvLog>invLogs);

    @Transactional
    boolean cancelInvByIds ( List <BigDecimal> invIds );

    @Transactional
    boolean sendInvToGWMS ( List <BigDecimal> invIds );


    boolean cancelInvToGWMS ( List <BigDecimal> invIds );

    boolean sendVehicleArriveInfoTOGWMS ( List <BigDecimal> invIds );

    String vechicleMarkbyTmsInvId(String TmsInvId);

    GwmsTransportInv insertNullInv ( String employeeName );

    List<GwmsTransportInvLog> listByTmsInvSid (String tmsInvSid);
}
