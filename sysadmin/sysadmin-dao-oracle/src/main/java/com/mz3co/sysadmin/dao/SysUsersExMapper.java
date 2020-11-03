package com.mz3co.sysadmin.dao;

import com.mz3co.sysadmin.model.SysUsers;
import com.mz3co.sysadmin.model.SysUsersExample;
import java.math.BigDecimal;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface SysUsersExMapper {
    int insertSelectiveAndGetId(SysUsers record);
}