package com.mz3co.fleet.admin.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import com.mz3co.fleet.admin.httpModel.HttpFactoryCombox;
import com.mz3co.fleet.dataaccess.model.VendorRepfactory;

public interface VendorRepfactoryService {
	public Boolean insert(VendorRepfactory vendorRepfactory);

	public Boolean update(VendorRepfactory vendorRepfactory);

	public VendorRepfactory delete(VendorRepfactory vendorRepfactory);

	public VendorRepfactory getByPrimaryKey(BigDecimal Id);

	public Map<String, Object> getVendorRepfactoryByPage(
			VendorRepfactory vendorRepfactory, Integer pageSize, Integer pageNow);

	public List<HttpFactoryCombox> getFactoryCombox(String type);
}
