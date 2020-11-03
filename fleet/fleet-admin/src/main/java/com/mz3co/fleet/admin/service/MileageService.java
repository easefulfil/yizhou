package com.mz3co.fleet.admin.service;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import com.mz3co.fleet.admin.httpModel.HttpAddrCombobox;
import com.mz3co.fleet.admin.httpModel.HttpMileageMilesAndPriceDTO;
import com.mz3co.fleet.dataaccess.model.Mileage;

public interface MileageService {
	public Map<String,Object> getMileageByPage(Mileage mileage, Integer pageSize,
			Integer pageNow, String startLocation, String endLocation,String vehicleType);

	public Mileage insert(Mileage mileage);

	public Mileage update(Mileage mileage);

	public Mileage getByPrimaryKey(Long id);

	public Mileage delete(Mileage mileage);

	public Mileage getMileage(Mileage mileage);

	public Collection<HttpAddrCombobox> getAddrCombobox(String businessType);

	public Collection<HttpAddrCombobox> getByStartAddr(String startAddr, String businessType);

	public List<HttpAddrCombobox> getByStartAndEndAddr(String startAddr,
			String endAddr, String businessType);
	
//    String getMileageResult(HttpMileageMilesAndPriceDTO[] dtoList);

//	boolean vanAutoCal(BigDecimal[] ids);

//    String bulkAutoCal(HttpMileageMilesAndPriceDTO[] dtoList);

	public boolean frozenAutoCal(BigDecimal[] ids);

    public String danAutoCal(HttpMileageMilesAndPriceDTO[] dtoList);
	
}
