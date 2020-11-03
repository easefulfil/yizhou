package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.SmsReceive;
import com.mz3co.fleet.dataaccess.model.SmsReceiveExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface SmsReceiveMapper {
    int countByExample(SmsReceiveExample example);

    int deleteByExample(SmsReceiveExample example);

    int insert(SmsReceive record);

    int insertSelective(SmsReceive record);

    List<SmsReceive> selectByExample(SmsReceiveExample example);

    int updateByExampleSelective(@Param("record") SmsReceive record, @Param("example") SmsReceiveExample example);

    int updateByExample(@Param("record") SmsReceive record, @Param("example") SmsReceiveExample example);
}