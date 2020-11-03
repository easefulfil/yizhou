package com.ezhen.fleet.gwms.service;

import com.ezhen.fleet.gwms.utils.HttpTransportInvItemSearchForm;
import com.mz3co.fleet.dataaccess.model.GwmsTransportInvItem;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;

public interface TransportInvItemService {


    Map <String, Object> listByTaskInvSid ( String taskInvSid );

    Map <String, Object> getInvItemByPage ( HttpTransportInvItemSearchForm taskItemSearchForm,
                                            Integer pageSize, Integer pageNow );

    Map <String, Object> listByInvId ( BigDecimal invId );


    boolean update ( GwmsTransportInvItem invItem );

    boolean insertInvItems ( List <GwmsTransportInvItem> invItems );

    boolean insert ( GwmsTransportInvItem invItem, BigDecimal taskId );

    boolean updateInvStatus ( BigDecimal invId, String status );

    GwmsTransportInvItem getByPrimaryKey ( BigDecimal id );


    List <BigDecimal> getInvIdsByTaskInvSid ( String taskInvSids );

    //根据中烟派车单ID，获取同一派车单下的不同中烟任务明细（只需要包含这几个字段：taskInvSid,fromCorpSid,toCorpName ）
    List <GwmsTransportInvItem> getInvItems ( BigDecimal invId );


    List <GwmsTransportInvItem> getInvItemByInvIds ( List <BigDecimal> invIds );

    boolean cancelInvItemsByIds_EX ( List <BigDecimal> invItemIds );

    @Transactional
    Set<BigDecimal>  cancelInvItemsByIds ( List <BigDecimal> invItemIds);

    boolean cancelInvItemsByTmsInvSids ( List tmsInvSids );
}
