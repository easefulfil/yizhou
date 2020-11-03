package com.mz3co.fleet.admin.service;

import java.math.BigDecimal;
import java.util.Map;

import com.mz3co.fleet.dataaccess.model.Accessory;

public interface AccessoryService {
  public  BigDecimal insert(Accessory accessory);
  public Accessory delete(Accessory accessory);
  public Accessory getByPrimaryKey(BigDecimal Id);
  public BigDecimal update(Accessory accessory);
  public Map<String,Object> getAccessoryByPage(Accessory accessory,Integer pageSize,Integer pageNow);

}
