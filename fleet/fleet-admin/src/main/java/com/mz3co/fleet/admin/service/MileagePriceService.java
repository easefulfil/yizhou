package com.mz3co.fleet.admin.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.mz3co.fleet.admin.httpModel.HttpReturnWeightAndPrice;
import com.mz3co.fleet.dataaccess.model.MileagePrice;

public interface MileagePriceService {
	public Map<String, Object> getMileagePriceByPage(MileagePrice mileagePrice,
			Integer pageSize, Integer pageNow);

	public MileagePrice insert(MileagePrice mileagePrice);

	public MileagePrice update(MileagePrice mileagePrice);

	public MileagePrice getByPrimaryKey(Long id);
	


	public MileagePrice delete(MileagePrice mileagePrice);
	
	public List <HttpReturnWeightAndPrice> getMileagePrice(Date startTime,Long mileageId, String priceType);

	List<HttpReturnWeightAndPrice> getMileagePrice(Date startTime, Long id);
	
	List<MileagePrice> getMileagePriceByMileageId(Date startTime, Long id);
	
	
	 

}
