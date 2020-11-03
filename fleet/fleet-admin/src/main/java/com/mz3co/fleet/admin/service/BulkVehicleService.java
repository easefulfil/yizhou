package com.mz3co.fleet.admin.service;

import com.mz3co.fleet.dataaccess.model.BulkVehicle;

/**
 * @author Best_
 * 2015年11月24日 下午2:23:22
 */
public interface BulkVehicleService extends CommonService<BulkVehicle> {

    BulkVehicle getByBillNo(String billNo);
}
