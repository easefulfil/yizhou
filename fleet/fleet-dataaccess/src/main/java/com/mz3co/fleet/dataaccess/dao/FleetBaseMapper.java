package com.mz3co.fleet.dataaccess.dao;

/**
 * Created by huangxin on 28/7/15.
 */
public interface FleetBaseMapper {
    int insertSelectiveAndGetId(Object record);
}
