package com.mz3co.fleet.admin.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import com.mz3co.fleet.dataaccess.model.Accessory;
import com.mz3co.fleet.dataaccess.model.Stock;

public interface StockService {
	public Boolean insert(Stock stock);

	public Stock delete(Stock stock);
	//根据accid得到出入库记录
	public  List<Stock> getByAccId(BigDecimal AccId);

	public Stock getByPrimaryKey(BigDecimal Id);
    public Stock getAccessoryToStock(Accessory accessory,Stock stock);
	public Boolean update(Stock stock);
	public Map<String, Object> getStockByPage(Stock stock, Integer pageSize,
			Integer pageNow);
}
