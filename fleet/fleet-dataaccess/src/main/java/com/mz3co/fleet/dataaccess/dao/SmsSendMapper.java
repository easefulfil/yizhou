package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.SmsSend;
import com.mz3co.fleet.dataaccess.model.SmsSendExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface SmsSendMapper {
    int countByExample(SmsSendExample example);

    int deleteByExample(SmsSendExample example);

    int insert(SmsSend record);

    int insertSelective(SmsSend record);

    List<SmsSend> selectByExample(SmsSendExample example);

    int updateByExampleSelective(@Param("record") SmsSend record, @Param("example") SmsSendExample example);

    int updateByExample(@Param("record") SmsSend record, @Param("example") SmsSendExample example);
}