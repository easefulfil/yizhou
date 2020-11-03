package com.mz3co.fleet.admin.service.impl;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.httpModel.HttpAddrCombobox;
import com.mz3co.fleet.admin.httpModel.HttpMileageMilesAndPriceDTO;
import com.mz3co.fleet.admin.httpModel.HttpReturnWeightAndPrice;
import com.mz3co.fleet.admin.service.CostsService;
import com.mz3co.fleet.admin.service.MileagePriceService;
import com.mz3co.fleet.admin.service.MileageService;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.dataaccess.dao.ContactMapper;
import com.mz3co.fleet.dataaccess.dao.CostsMapper;
import com.mz3co.fleet.dataaccess.dao.FrozenVehicleMapper;
import com.mz3co.fleet.dataaccess.dao.FrozenVehicleTaskMapper;
import com.mz3co.fleet.dataaccess.dao.MileageDictionaryMapper;
import com.mz3co.fleet.dataaccess.dao.MileageMapper;
import com.mz3co.fleet.dataaccess.dao.MileagePriceMapper;
import com.mz3co.fleet.dataaccess.model.Costs;
import com.mz3co.fleet.dataaccess.model.CostsExample;
import com.mz3co.fleet.dataaccess.model.FrozenVehicle;
import com.mz3co.fleet.dataaccess.model.FrozenVehicleExample;
import com.mz3co.fleet.dataaccess.model.FrozenVehicleTask;
import com.mz3co.fleet.dataaccess.model.FrozenVehicleTaskExample;
import com.mz3co.fleet.dataaccess.model.Mileage;
import com.mz3co.fleet.dataaccess.model.MileageDictionary;
import com.mz3co.fleet.dataaccess.model.MileageDictionaryExample;
import com.mz3co.fleet.dataaccess.model.MileageExample;
import com.mz3co.fleet.dataaccess.model.MileageExample.Criteria;
import com.mz3co.fleet.dataaccess.model.MileagePrice;
import com.mz3co.fleet.dataaccess.model.MileagePriceExample;
import com.mz3co.fleet.page.Page;

@Service("mileageService")
public class MileageServiceImpl implements MileageService {

	@Autowired
	private MileageMapper mileageMapper;
	@Autowired
	private MileagePriceMapper mileagePriceMapper;
	@Autowired
	private MileageDictionaryMapper mileageDictionaryMapper;
	@Autowired
	private MileagePriceService mileagePriceService;

	@Autowired
	private ContactMapper contactMapper;
	@Autowired
	private CostsMapper costsMapper;
	@Autowired
	private FrozenVehicleMapper frozenVehicleMapper;
	@Autowired
	private FrozenVehicleTaskMapper frozenVehicleTaskMapper;
	@Autowired
	private CostsService costsService;


	private static DecimalFormat df = new DecimalFormat("#0.000");

	@Override
	public Mileage getByPrimaryKey(Long id) {
		return mileageMapper.selectByPrimaryKey(id);
	}

	@Override
	public Map<String, Object> getMileageByPage(Mileage mileage,
			Integer pageSize, Integer pageNow, String startLocation,
			String endLocation, String vehicleType) {

		MileageExample example = new MileageExample();
		// example.setOrderByClause(" id desc");
		Criteria criteria = example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1);
		// ----------------------------------
		if (!StringUtils.isEmpty(startLocation))
			criteria.andStartAddrLike("%" + startLocation.trim() + "%");
		if (!StringUtils.isEmpty(endLocation))
			criteria.andEndAddrLike("%" + endLocation.trim() + "%");
		if (!StringUtils.isEmpty(vehicleType))
			criteria.andVehicleTypeEqualTo(vehicleType.trim());

		int totalRecords = mileageMapper.countByExample(example);
		Page page = new Page();
		page.setBegin((pageNow - 1) * pageSize);
		page.setEnd(pageNow * pageSize);
		example.setPage(page);

		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		config.registerJsonValueProcessor(Date.class,
				new DateJsonValueProcessor("yyyy-MM-dd HH:mm:ss"));
		List<Mileage> mileageList = mileageMapper.selectByExample(example);
		Map<String, Object> map = new HashMap<String, Object>();
		JSONArray resultArray = JSONArray.fromObject(mileageList, config);
		map.put("rows", resultArray);
		map.put("total", totalRecords);
		return map;
	}

	@Override
	public Mileage insert(Mileage mileage) {
		mileage.setDelStatus((short) 0);
		mileageMapper.insertSelective(mileage);
		return mileage;
	}

	@Override
	public Mileage update(Mileage mileage) {
		mileageMapper.updateByPrimaryKeySelective(mileage);
		return mileage;
	}

	@Override
	public Mileage delete(Mileage mileage) {
		mileage.setDelStatus((short) 1);
		mileageMapper.updateByPrimaryKeySelective(mileage);
		return mileage;
	}

	@Override
	public Collection<HttpAddrCombobox> getAddrCombobox(String businessType) {
		MileageExample example = new MileageExample();
		Criteria criteria = example.createCriteria();
		criteria.andDelStatusNotEqualTo((short) 1); // not deleted
		criteria.andVehicleTypeLike("%" + businessType + "%");
		List<Mileage> list = mileageMapper.selectByExample(example);
		Map<String, HttpAddrCombobox> httpMap = new LinkedHashMap<String, HttpAddrCombobox>();
		for (Mileage m : list) {
			HttpAddrCombobox sa = new HttpAddrCombobox();
			BeanUtils.copyProperties(m, sa);
			httpMap.put(sa.getStartAddr(), sa);
		}

		return httpMap.values();
	}

	@Override
	public Collection<HttpAddrCombobox> getByStartAddr(String startAddr,
			String businessType) {
		MileageExample example = new MileageExample();
		Criteria criteria = example.createCriteria();
		criteria.andStartAddrEqualTo(startAddr).andDelStatusEqualTo((short) 0);
		criteria.andVehicleTypeLike("%" + businessType + "%");
		List<Mileage> list = mileageMapper.selectByExample(example);
		List<String> endAddrList = new ArrayList<String>();
		for (Mileage mileage : list) {
			
			//去除空的目的地
			if(StringUtils.isEmpty(mileage.getEndAddr()))
				continue;
			
			if ("东洲".equals(mileage.getEndAddr()))
				endAddrList.add("东洲（直装）");
			else if ("东洲（直装）".equals(mileage.getEndAddr()))
				endAddrList.add("东洲");
			else
				endAddrList.add(mileage.getEndAddr());
		}
		example = new MileageExample();
		criteria = example.createCriteria();
		criteria.andDelStatusEqualTo((short) 0);
		criteria.andStartAddrIn(endAddrList);
		// criteria.andStartAddrIn(endAddrList.subList(0, endAddrList.size() /
		// 5)).andStartAddrIn(endAddrList.subList(endAddrList.size() / 5,
		// endAddrList.size() * 2 /
		// 5)).andStartAddrIn(endAddrList.subList(endAddrList.size() * 2 / 5,
		// endAddrList.size() * 3 /
		// 5)).andStartAddrIn(endAddrList.subList(endAddrList.size() * 3 / 5,
		// endAddrList.size() * 4 /
		// 5)).andStartAddrIn(endAddrList.subList(endAddrList.size() * 4 / 5,
		// endAddrList.size()));
		criteria.andVehicleTypeLike("%" + businessType + "%");
		list.addAll(mileageMapper.selectByExample(example));
		Map<String, HttpAddrCombobox> map = new LinkedHashMap<String, HttpAddrCombobox>();

		for (Mileage v : list) {
			HttpAddrCombobox hv = new HttpAddrCombobox();
			BeanUtils.copyProperties(v, hv);
			map.put(hv.getEndAddr(), hv);
		}

		return map.values();
	}

	@Override
	public List<HttpAddrCombobox> getByStartAndEndAddr(String startAddr,
			String endAddr, String businessType) {
		MileageExample example = new MileageExample();
		Criteria criteria = example.createCriteria();
		criteria.andStartAddrEqualTo(startAddr).andDelStatusEqualTo((short) 0);
		criteria.andCityEqualTo(endAddr);
		criteria.andVehicleTypeEqualTo(businessType);
		List<Mileage> list = mileageMapper.selectByExample(example);
		List<HttpAddrCombobox> httpList = new ArrayList<HttpAddrCombobox>();

		for (Mileage v : list) {
			HttpAddrCombobox hv = new HttpAddrCombobox();
			BeanUtils.copyProperties(v, hv);
			httpList.add(hv);
		}

		return httpList;
	}

	private List<HttpReturnWeightAndPrice> getMileageBaseTonScaleAndMiles(
			String startAddr, String endAddr, String vehicleType,
			String scatterOrTray, String isPin) {
		MileageExample example = new MileageExample();
		Criteria criteria = example.createCriteria();
		criteria.andStartAddrEqualTo(startAddr).andDelStatusEqualTo((short) 0);
		criteria.andEndAddrEqualTo(endAddr);
		criteria.andVehicleTypeEqualTo(vehicleType);
		criteria.andIsPinEqualTo(isPin);
		criteria.andScatterOrTrayEqualTo(scatterOrTray);
		List<Mileage> list = mileageMapper.selectByExample(example);
		List<HttpReturnWeightAndPrice> httpList = new ArrayList<HttpReturnWeightAndPrice>();

		for (Mileage v : list) {
			HttpReturnWeightAndPrice hv = new HttpReturnWeightAndPrice();
			BeanUtils.copyProperties(v, hv);
			httpList.add(hv);
		}
		return httpList;
	}

	private List<HttpReturnWeightAndPrice> getMileageBaseTonScaleAndMiles(
			String startAddr, String endAddr, String vehicleType) {
		MileageExample example = new MileageExample();
		Criteria criteria = example.createCriteria();
		criteria.andStartAddrEqualTo(startAddr).andDelStatusEqualTo((short) 0);
		criteria.andEndAddrEqualTo(endAddr);
		criteria.andVehicleTypeEqualTo(vehicleType);
		List<Mileage> list = mileageMapper.selectByExample(example);
		List<HttpReturnWeightAndPrice> httpList = new ArrayList<HttpReturnWeightAndPrice>();

		for (Mileage v : list) {
			HttpReturnWeightAndPrice hv = new HttpReturnWeightAndPrice();
			BeanUtils.copyProperties(v, hv);
			httpList.add(hv);
		}
		return httpList;
	}

//	@Override
//	public String bulkAutoCal(HttpMileageMilesAndPriceDTO[] dtoList) {
//		StringBuffer result = new StringBuffer();
//		result.append("[");
//		for (HttpMileageMilesAndPriceDTO dto : dtoList) {
//			Long contactId = dto.getContactId();
//			Long costChange = 0L;
//			// if (contactId != null) {
//			// Contact contact = contactMapper.selectByPrimaryKey(contactId);
//			// costChange = contact.getCostChange();
//			// }
//			Double priceFinal = 0.0;
//			Double priceFinalOut = 0.0;
//			// 记重
//			Double count = Double.valueOf(dto.getPieceCount());
//			// 获得发运时间
//			Date startTime = getStartTime(dto);
//			// 公里数
//			String finMiles = null;
//			// 单价
//			String finPrice = null;
//			// 公里数(付)
//			String finMilesOut = null;
//			// 单价(付)
//			String finPriceOut = null;
//			List<HttpReturnWeightAndPrice> list = getMileageBaseTonScaleAndMiles(
//					dto.getStartAddr(), dto.getEndAddr(), dto.getVehicleType());
//			// 判断里程表中是否包含对应的起点、终点、运单类型、货物类型、是否拼车等信息，以查询出对应的里程表数据。
//			if (list.size() == 0) {
//				// 如果里程表没查到对应起点、终点、运单类型、货物类型、是否拼车等信息的数据。
//				// 获取中转信息
//				MileageDictionaryExample example = new MileageDictionaryExample();
//				MileageDictionaryExample.Criteria criteria = example
//						.createCriteria();
//				criteria.andStartAddrEqualTo(dto.getStartAddr());
//				criteria.andVehicleTypeEqualTo(dto.getVehicleType());
//				List<MileageDictionary> dictionaryList = mileageDictionaryMapper
//						.selectByExample(example);
//				if (dictionaryList.size() == 0 || dictionaryList.size() > 1) {
//					continue;
//				}
//				MileageDictionary mileageDictionary = dictionaryList.get(0);
//				Long id = mileageDictionary.getMileageId();
//				Mileage mileage = mileageMapper.selectByPrimaryKey(id);
//				// 直接计算价格
//				// 第一段价格
//
//				List<HttpReturnWeightAndPrice> priceList = mileagePriceService
//						.getMileagePrice(startTime, mileage.getId(), "驾驶员");
//				if (priceList.size() == 0 || priceList.size() > 1) {
//					continue;
//				}
//				// 驾驶员公里数
//				Double miles = Double.valueOf(priceList.get(0).getMiles());
//
//				// 单价
//				Double price = Double.valueOf(priceList.get(0).getPrice());
//				df.applyPattern("#0.00");
//				finPrice = df.format(price);
//				df.applyPattern("#0.00");
//				// 总价
//				try {
//					priceFinal = Math.round(miles) * count
//							* df.parse(finPrice).doubleValue();
//				} catch (ParseException e) {
//					e.printStackTrace();
//					continue;
//				}
//				// 付
//				List<HttpReturnWeightAndPrice> priceListOut = mileagePriceService
//						.getMileagePrice(startTime, mileage.getId(), "中烟");
//				if (priceListOut.size() == 0 || priceListOut.size() > 1) {
//					continue;
//				}
//
//				// 中烟公里数
//				Double milesOut = Double
//						.valueOf(priceListOut.get(0).getMiles());
//
//				// 单价
//				Double priceOut = Double
//						.valueOf(priceListOut.get(0).getPrice());
//				df.applyPattern("#0.00");
//				finPriceOut = df.format(priceOut);
//				df.applyPattern("#0.00");
//				// 总价
//				try {
//					priceFinalOut = Math.round(milesOut) * count
//							* df.parse(finPriceOut).doubleValue();
//				} catch (ParseException e) {
//					e.printStackTrace();
//					continue;
//				}
//
//				// 第二段价格
//				MileageExample mileageExample = new MileageExample();
//				mileageExample
//						.or()
//						.andStartAddrEqualTo(
//								mileageDictionary.getTransferAddr())
//						.andEndAddrEqualTo(dto.getEndAddr())
//						.andVehicleTypeEqualTo(dto.getVehicleType())
//						.andDelStatusEqualTo((short) 0);
//				List<Mileage> mileageList = mileageMapper
//						.selectByExample(mileageExample);
//				if (mileageList.size() == 0 || mileageList.size() > 1) {
//					continue;
//				}
//				Mileage mileage2 = mileageList.get(0);
//
//				List<HttpReturnWeightAndPrice> priceList1 = mileagePriceService
//						.getMileagePrice(startTime, mileage2.getId(), "驾驶员");
//				if (priceList1.size() == 0 || priceList1.size() > 1) {
//					continue;
//				}
//
//				// 获取驾驶员公里数
//				Double miles1 = Double.valueOf(priceList1.get(0).getMiles());
//
//				// 单价
//				Double price1 = Double.valueOf(priceList1.get(0).getPrice());
//				// 总价
//				finMiles = Math.round(miles) + "/" + Math.round(miles1);
//				df.applyPattern("#0.00");
//				finPrice = df.format(price) + "/" + df.format(price1);
//				df.applyPattern("#0.00");
//				try {
//					priceFinal += miles1
//							* df.parse(df.format(price1)).doubleValue() * count;
//				} catch (ParseException e) {
//					e.printStackTrace();
//					continue;
//				}
//				List<HttpReturnWeightAndPrice> priceList1Out = mileagePriceService
//						.getMileagePrice(startTime, mileage2.getId(), "中烟");
//				if (priceList1Out.size() == 0 || priceList1Out.size() > 1) {
//					continue;
//				}
//
//				// 获取中烟公里数
//				Double miles1Out = Double.valueOf(priceList1Out.get(0)
//						.getMiles());
//				// 单价
//				Double price1Out = Double.valueOf(priceList1Out.get(0)
//						.getPrice());
//				// 总价
//				finMilesOut = Math.round(milesOut) + "/"
//						+ Math.round(miles1Out);
//				df.applyPattern("#0.00");
//				finPriceOut = df.format(priceOut) + "/" + df.format(price1Out);
//				df.applyPattern("#0.00");
//
//				try {
//					priceFinalOut += Math.round(miles1Out) * count
//							* df.parse(df.format(price1Out)).doubleValue();
//				} catch (ParseException e) {
//					e.printStackTrace();
//					continue;
//				}
//			}
//			// 存在里程表信息
//			else {
//				HttpReturnWeightAndPrice priceRecord = list.get(0);
//				// 里程表记录的id
//				Long mileageId = priceRecord.getId();
//				// 根据发运时间和里程表记录的id，获得对应时间的单价
//				List<HttpReturnWeightAndPrice> priceList = mileagePriceService
//						.getMileagePrice(startTime, mileageId, "驾驶员");
//				if (priceList.size() == 0 || priceList.size() > 1) {
//					continue;
//				}
//				// 公里数
//				Double miles = Double.valueOf(priceList.get(0).getMiles());
//				// 单价
//				Double price = Double.valueOf(priceList.get(0).getPrice());
//				// 总价
//				finMiles = String.valueOf(Math.round(miles));
//				df.applyPattern("#0.00");
//				finPrice = df.format(price);
//				df.applyPattern("#0.00");
//				try {
//					priceFinal = Math.round(miles) * count
//							* df.parse(finPrice).doubleValue();
//				} catch (ParseException e1) {
//					e1.printStackTrace();
//					continue;
//				}
//
//				List<HttpReturnWeightAndPrice> zyPriceList = mileagePriceService
//						.getMileagePrice(startTime, mileageId, "中烟");
//				if (zyPriceList.size() == 0 || zyPriceList.size() > 1) {
//					continue;
//				}
//				// 中烟公里数
//				Double milesOut = Double.valueOf(zyPriceList.get(0).getMiles());
//				// 单价
//				Double priceOut = Double.valueOf(zyPriceList.get(0).getPrice());
//				// 总价
//
//				finMilesOut = String.valueOf(Math.round(milesOut));
//				df.applyPattern("#0.00");
//				finPriceOut = df.format(priceOut);
//				df.applyPattern("#0.00");
//				try {
//					priceFinalOut = Math.round(milesOut) * count
//							* df.parse(finPriceOut).doubleValue();
//				} catch (ParseException e) {
//					e.printStackTrace();
//					continue;
//				}
//			}
//			df.applyPattern("#0.00");
//			result.append("{rowIndex:'" + dto.getRowIndex() + "',milesOut:'"
//					+ finMiles.toString() + "',priceOut:'"
//					+ finPrice.toString() + "',priceFinalOut:'"
//					+ df.format(priceFinal) + "',miles:'"
//					+ finMilesOut.toString() + "',price:'"
//					+ finPriceOut.toString() + "',priceFinal:'"
//					+ df.format(priceFinalOut + costChange) + "'},");
//			insertOrUpdateCost(dto, priceFinalOut, costChange);
//		}
//		if (!"[".equals(result.toString()))
//			result.deleteCharAt(result.length() - 1);
//		result.append("]");
//		return result.toString();
//	}

	@Override
	public String danAutoCal(HttpMileageMilesAndPriceDTO[] dtoList) {
		StringBuffer result = new StringBuffer();
		result.append("[");
		for (HttpMileageMilesAndPriceDTO dto : dtoList) {
			Long contactId = dto.getContactId();
			Long costChange = 0L;
			// if (contactId != null) {
			// Contact contact = contactMapper.selectByPrimaryKey(contactId);
			// costChange = contact.getCostChange();
			// }
			Double priceFinal = 0.0;
			Double priceFinalOut = 0.0;
			// 记重
			Double count = Double.valueOf(dto.getPieceCount());
			// 获得发运时间
			Date startTime = getStartTime(dto);
			// 公里数
			String finMiles = null;
			// 单价
			String finPrice = null;
			// 公里数(付)
			String finMilesOut = null;
			// 单价(付)
			String finPriceOut = null;
			List<HttpReturnWeightAndPrice> list = getMileageBaseTonScaleAndMiles(
					dto.getStartAddr(), dto.getEndAddr(), dto.getVehicleType());
			// 判断里程表中是否包含对应的起点、终点、运单类型、货物类型、是否拼车等信息，以查询出对应的里程表数据。
			if (list.size() == 0) {
				// 如果里程表没查到对应起点、终点、运单类型、货物类型、是否拼车等信息的数据。
				// 获取中转信息
				MileageDictionaryExample example = new MileageDictionaryExample();
				MileageDictionaryExample.Criteria criteria = example
						.createCriteria();
				criteria.andStartAddrEqualTo(dto.getStartAddr());
				criteria.andVehicleTypeEqualTo(dto.getVehicleType());
				List<MileageDictionary> dictionaryList = mileageDictionaryMapper
						.selectByExample(example);
				if (dictionaryList.size() == 0 || dictionaryList.size() > 1) {
					continue;
				}
				MileageDictionary mileageDictionary = dictionaryList.get(0);
				Long id = mileageDictionary.getMileageId();
				Mileage mileage = mileageMapper.selectByPrimaryKey(id);
				// 直接计算价格
				// 第一段价格

				List<HttpReturnWeightAndPrice> priceList = mileagePriceService
						.getMileagePrice(startTime, mileage.getId(), "驾驶员");
				if (priceList.size() == 0 || priceList.size() > 1) {
					continue;
				}

				// 驾驶员公里数
				Double miles = Double.valueOf(priceList.get(0).getMiles());

				// 单价
				Double price = Double.valueOf(priceList.get(0).getPrice());
				df.applyPattern("#0.00");
				finPrice = df.format(price);
				df.applyPattern("#0.00");
				// 总价
				try {
					priceFinal = Math.round(miles) * count
							* df.parse(finPrice).doubleValue();
				} catch (ParseException e) {
					e.printStackTrace();
					continue;
				}
				// 付
				List<HttpReturnWeightAndPrice> priceListOut = mileagePriceService
						.getMileagePrice(startTime, mileage.getId(), "客户");
				if (priceListOut.size() == 0 || priceListOut.size() > 1) {
					continue;
				}

				// 中烟公里数
				Double milesOut = Double
						.valueOf(priceListOut.get(0).getMiles());

				// 单价
				Double priceOut = Double
						.valueOf(priceListOut.get(0).getPrice());
				df.applyPattern("#0.00");
				finPriceOut = df.format(priceOut);
				df.applyPattern("#0.00");
				// 总价
				try {
					priceFinalOut = Math.round(milesOut) * count
							* df.parse(finPriceOut).doubleValue();
				} catch (ParseException e) {
					e.printStackTrace();
					continue;
				}

				// 第二段价格
				MileageExample mileageExample = new MileageExample();
				mileageExample
						.or()
						.andStartAddrEqualTo(
								mileageDictionary.getTransferAddr())
						.andEndAddrEqualTo(dto.getEndAddr())
						.andVehicleTypeEqualTo(dto.getVehicleType())
						.andDelStatusEqualTo((short) 0);
				List<Mileage> mileageList = mileageMapper
						.selectByExample(mileageExample);
				if (mileageList.size() == 0 || mileageList.size() > 1) {
					continue;
				}
				Mileage mileage2 = mileageList.get(0);

				List<HttpReturnWeightAndPrice> priceList1 = mileagePriceService
						.getMileagePrice(startTime, mileage2.getId(), "驾驶员");
				if (priceList1.size() == 0 || priceList1.size() > 1) {
					continue;
				}

				// 驾驶员里程
				Double miles1 = Double.valueOf(priceList1.get(0).getMiles());

				// 单价
				Double price1 = Double.valueOf(priceList1.get(0).getPrice());
				// 总价
				finMiles = Math.round(miles) + "/" + Math.round(miles1);
				df.applyPattern("#0.00");
				finPrice = df.format(price) + "/" + df.format(price1);
				df.applyPattern("#0.00");
				try {
					priceFinal += miles1
							* df.parse(df.format(price1)).doubleValue() * count;
				} catch (ParseException e) {
					e.printStackTrace();
					continue;
				}
				List<HttpReturnWeightAndPrice> priceList1Out = mileagePriceService
						.getMileagePrice(startTime, mileage2.getId(), "客户");
				if (priceList1Out.size() == 0 || priceList1Out.size() > 1) {
					continue;
				}

				Double miles1Out = Double.valueOf(priceList1Out.get(0)
						.getMiles());

				// 单价
				Double price1Out = Double.valueOf(priceList1Out.get(0)
						.getPrice());
				// 总价
				finMilesOut = Math.round(milesOut) + "/"
						+ Math.round(miles1Out);
				df.applyPattern("#0.00");
				finPriceOut = df.format(priceOut) + "/" + df.format(price1Out);
				df.applyPattern("#0.00");

				try {
					priceFinalOut += Math.round(miles1Out) * count
							* df.parse(df.format(price1Out)).doubleValue();
				} catch (ParseException e) {
					e.printStackTrace();
					continue;
				}
			}
			// 存在里程表信息
			else {
				HttpReturnWeightAndPrice priceRecord = list.get(0);

				// 里程表记录的id
				Long mileageId = priceRecord.getId();
				// 根据发运时间和里程表记录的id，获得对应时间的单价
				List<HttpReturnWeightAndPrice> priceList = mileagePriceService
						.getMileagePrice(startTime, mileageId, "驾驶员");
				if (priceList.size() == 0 || priceList.size() > 1) {
					continue;
				}

				// 公里数
				Double miles = Double.valueOf(priceList.get(0).getMiles());
				// 单价
				Double price = Double.valueOf(priceList.get(0).getPrice());
				// 总价
				finMiles = String.valueOf(Math.round(miles));
				df.applyPattern("#0.00");
				finPrice = df.format(price);
				df.applyPattern("#0.00");
				try {
					priceFinal = Math.round(miles) * count
							* df.parse(finPrice).doubleValue();
				} catch (ParseException e1) {
					e1.printStackTrace();
					continue;
				}

				List<HttpReturnWeightAndPrice> zyPriceList = mileagePriceService
						.getMileagePrice(startTime, mileageId, "客户");
				if (zyPriceList.size() == 0 || zyPriceList.size() > 1) {
					continue;
				}

				// 中烟公里数
				Double milesOut = Double.valueOf(zyPriceList.get(0).getMiles());
				// 单价
				Double priceOut = Double.valueOf(zyPriceList.get(0).getPrice());
				// 总价

				finMilesOut = String.valueOf(Math.round(milesOut));
				df.applyPattern("#0.00");
				finPriceOut = df.format(priceOut);
				df.applyPattern("#0.00");
				try {
					priceFinalOut = Math.round(milesOut) * count
							* df.parse(finPriceOut).doubleValue();
				} catch (ParseException e) {
					e.printStackTrace();
					continue;
				}
			}
			df.applyPattern("#0.00");
			result.append("{rowIndex:'" + dto.getRowIndex() + "',milesOut:'"
					+ finMiles.toString() + "',priceOut:'"
					+ finPrice.toString() + "',priceFinalOut:'"
					+ df.format(priceFinal) + "',miles:'"
					+ finMilesOut.toString() + "',price:'"
					+ finPriceOut.toString() + "',priceFinal:'"
					+ df.format(priceFinalOut + costChange) + "'},");
			insertOrUpdateCost(dto, priceFinalOut, costChange);
		}
		if (!"[".equals(result.toString()))
			result.deleteCharAt(result.length() - 1);
		result.append("]");
		return result.toString();
	}

	private void insertOrUpdateCost(HttpMileageMilesAndPriceDTO dto,
			Double priceFinalOut, Long costChange) {
		CostsExample example = new CostsExample();
		CostsExample.Criteria criteria = example.createCriteria();
		criteria.andBusinessIdEqualTo(new BigDecimal(dto.getBusinessId()));
		criteria.andBusinessTypeEqualTo(dto.getBusinessType());
		// criteria.andFleetNameEqualTo(dto.getContactId().toString());
		criteria.andCostNameEqualTo("带货费");
		criteria.andRemarkEqualTo("自动导入");
		criteria.andInExpEqualTo("收");
		criteria.andDelStatusEqualTo((short) 0);
		// criteria.andVehicleIdEqualTo(new BigDecimal(dto.getVehicleId()));
		criteria.andIsFormalEqualTo((short) 0);
		if (dto.getIsFormal() == 0) {
			criteria.andFormalIdIsNull();
		} else {
			criteria.andFormalIdEqualTo(new BigDecimal(dto.getFormalId()));
		}
		List<Costs> costs = costsMapper.selectByExample(example);
		if (costs.size() > 0) {
			Costs cost = costs.get(0);
			cost.setVehicleId(new BigDecimal(dto.getVehicleId()));
			cost.setFleetName(dto.getContactId().toString());
			cost.setCostMoney(df.format(priceFinalOut + costChange));
			costsMapper.updateByPrimaryKeySelective(cost);
		} else {
			Costs cost = new Costs();
			cost.setBusinessId(new BigDecimal(dto.getBusinessId()));
			cost.setBusinessType(dto.getBusinessType());
			cost.setCostName("带货费");
			cost.setCheckFlag("0");
			cost.setDelStatus((short) 0);
			cost.setFleetName(dto.getContactId().toString());
			cost.setInExp("收");
			cost.setCostMoney(df.format(priceFinalOut + costChange));
			cost.setRemark("自动导入");
			cost.setIsFormal((short) 0);
			if (dto.getIsFormal() == 1) {
				cost.setFormalId(new BigDecimal(dto.getFormalId()));
			}
			cost.setVehicleId(new BigDecimal(dto.getVehicleId()));
			costsMapper.insertSelective(cost);
		}
	}

//	/**
//	 * 自动计算集卡带货费用
//	 */
//	@Override
//	public String getMileageResult(HttpMileageMilesAndPriceDTO[] dtoList) {
//		StringBuffer result = new StringBuffer();
//		result.append("[");
//		for (HttpMileageMilesAndPriceDTO dto : dtoList) {
//			Long contactId = dto.getContactId();
//			Long costChange = 0L;
//			if (contactId != null) {
//				Contact contact = contactMapper.selectByPrimaryKey(contactId);
//				costChange = contact.getCostChange();
//			}
//			Double priceFinal = 0.0;
//			Double priceFinalOut = 0.0;
//			// 件数
//			Double count = Double.valueOf(dto.getPieceCount());
//			// 获得发运时间
//			Date startTime = getStartTime(dto);
//			// 公里数
//			String finMiles = null;
//			// 吨位
//			String finTon = null;
//			// 单价
//			String finPrice = null;
//			// 公里数(付)
//			String finMilesOut = null;
//			// 吨位(付)
//			String finTonOut = null;
//			// 单价(付)
//			String finPriceOut = null;
//			List<HttpReturnWeightAndPrice> list = getMileageBaseTonScaleAndMiles(
//					dto.getStartAddr(), dto.getEndAddr(), dto.getVehicleType(),
//					dto.getScatterOrTray(), dto.getIsPin());
//			// 判断里程表中是否包含对应的起点、终点、运单类型、货物类型、是否拼车等信息，以查询出对应的里程表数据。
//			if (list.size() == 0) {
//				// 如果里程表没查到对应起点、终点、运单类型、货物类型、是否拼车等信息的数据。
//				// 获取中转信息
//				MileageDictionaryExample example = new MileageDictionaryExample();
//				MileageDictionaryExample.Criteria criteria = example
//						.createCriteria();
//				criteria.andStartAddrEqualTo(dto.getStartAddr());
//				criteria.andVehicleTypeEqualTo(dto.getVehicleType());
//				List<MileageDictionary> dictionaryList = mileageDictionaryMapper
//						.selectByExample(example);
//				if (dictionaryList.size() == 0 || dictionaryList.size() > 1) {
//					continue;
//				}
//				MileageDictionary mileageDictionary = dictionaryList.get(0);
//				Long id = mileageDictionary.getMileageId();
//				Mileage mileage = mileageMapper.selectByPrimaryKey(id);
//				// 直接计算价格
//				// 第一段价格
//				Double baseTon = Double.valueOf(mileage.getBaseTon());
//				Double realTon = count / Double.valueOf(mileage.getScale());
//				realTon = realTon > baseTon ? realTon : baseTon;
//
//				;
//				List<HttpReturnWeightAndPrice> priceList = mileagePriceService
//						.getMileagePrice(startTime, mileage.getId(), "驾驶员");
//				if (priceList.size() == 0 || priceList.size() > 1) {
//					continue;
//				}
//				Double miles = Double.valueOf(priceList.get(0).getMiles());
//
//				// 单价
//				Double price = Double.valueOf(priceList.get(0).getPrice());
//				df.applyPattern("#0.00");
//				finPrice = df.format(price);
//				df.applyPattern("#0.0");
//				finTon = df.format(realTon);
//				df.applyPattern("#0.00");
//				// 总价
//				try {
//					priceFinal = Math.round(miles)
//							* df.parse(finTon).doubleValue()
//							* df.parse(finPrice).doubleValue();
//				} catch (ParseException e) {
//					e.printStackTrace();
//					continue;
//				}
//
//				List<HttpReturnWeightAndPrice> priceListOut = mileagePriceService
//						.getMileagePrice(startTime, mileage.getId(), "中烟");
//				if (priceListOut.size() == 0 || priceListOut.size() > 1) {
//					continue;
//				}
//				// 中烟公里数
//				Double milesOut = Double
//						.valueOf(priceListOut.get(0).getMiles());
//
//				// 单价
//				Double priceOut = Double
//						.valueOf(priceListOut.get(0).getPrice());
//				df.applyPattern("#0.00");
//				finPriceOut = df.format(priceOut);
//				df.applyPattern("#0.0");
//				finTonOut = df.format(realTon);
//				df.applyPattern("#0.00");
//				// 总价
//				try {
//					priceFinalOut = Math.round(milesOut)
//							* df.parse(finTonOut).doubleValue()
//							* df.parse(finPriceOut).doubleValue();
//				} catch (ParseException e) {
//					e.printStackTrace();
//					continue;
//				}
//
//				// 第二段价格
//				MileageExample mileageExample = new MileageExample();
//				mileageExample
//						.or()
//						.andStartAddrEqualTo(
//								mileageDictionary.getTransferAddr())
//						.andEndAddrEqualTo(dto.getEndAddr())
//						.andVehicleTypeEqualTo(dto.getVehicleType())
//						.andDelStatusEqualTo((short) 0)
//						.andScatterOrTrayEqualTo(dto.getScatterOrTray())
//						.andIsPinEqualTo(dto.getIsPin());
//				List<Mileage> mileageList = mileageMapper
//						.selectByExample(mileageExample);
//				if (mileageList.size() == 0 || mileageList.size() > 1) {
//					continue;
//				}
//				Mileage mileage2 = mileageList.get(0);
//				Double baseTon1 = Double.valueOf(mileage2.getBaseTon());
//				Double realTon1 = count / Double.valueOf(mileage2.getScale());
//				realTon1 = realTon1 > baseTon1 ? realTon1 : baseTon1;
//
//				List<HttpReturnWeightAndPrice> priceList1 = mileagePriceService
//						.getMileagePrice(startTime, mileage2.getId(), "驾驶员");
//				if (priceList1.size() == 0 || priceList1.size() > 1) {
//					continue;
//				}
//
//				Double miles1 = Double.valueOf(priceList1.get(0).getMiles());
//
//				// 单价
//				Double price1 = Double.valueOf(priceList1.get(0).getPrice());
//				String temp = null;
//				// 总价
//				finMiles = Math.round(miles) + "/" + Math.round(miles1);
//				df.applyPattern("#0.00");
//				finPrice = df.format(price) + "/" + df.format(price1);
//				df.applyPattern("#0.0");
//				finTon = df.format(realTon) + "/" + df.format(realTon1);
//				temp = df.format(realTon1);
//				df.applyPattern("#0.00");
//				try {
//					priceFinal += miles1
//							* df.parse(df.format(price1)).doubleValue()
//							* df.parse(temp).doubleValue();
//				} catch (ParseException e) {
//					e.printStackTrace();
//					continue;
//				}
//				List<HttpReturnWeightAndPrice> priceList1Out = mileagePriceService
//						.getMileagePrice(startTime, mileage2.getId(), "中烟");
//				if (priceList1Out.size() == 0 || priceList1Out.size() > 1) {
//					continue;
//				}
//
//				Double miles1Out = Double.valueOf(priceList1Out.get(0)
//						.getMiles());
//
//				// 单价
//				Double price1Out = Double.valueOf(priceList1Out.get(0)
//						.getPrice());
//				// 总价
//				finMilesOut = Math.round(milesOut) + "/"
//						+ Math.round(miles1Out);
//				df.applyPattern("#0.00");
//				finPriceOut = df.format(priceOut) + "/" + df.format(price1Out);
//				df.applyPattern("#0.0");
//				finTonOut = df.format(realTon) + "/" + df.format(realTon1);
//				temp = df.format(realTon1);
//				df.applyPattern("#0.00");
//
//				try {
//					priceFinalOut += Math.round(miles1Out)
//							* df.parse(temp).doubleValue()
//							* df.parse(df.format(price1Out)).doubleValue();
//				} catch (ParseException e) {
//					e.printStackTrace();
//					continue;
//				}
//			}
//			// 存在里程表信息
//			else {
//				HttpReturnWeightAndPrice priceRecord = list.get(0);
//				// 保底吨位
//				Double baseTon = Double.valueOf(priceRecord.getBaseTon());
//				// 吨件比
//				Double scale = Double.valueOf(priceRecord.getScale());
//
//				// 里程表记录的id
//				Long mileageId = priceRecord.getId();
//				// 根据发运时间和里程表记录的id，获得对应时间的单价
//				List<HttpReturnWeightAndPrice> priceList = mileagePriceService
//						.getMileagePrice(startTime, mileageId, "驾驶员");
//				if (priceList.size() == 0 || priceList.size() > 1) {
//					continue;
//				}
//				// 公里数
//				Double miles = Double.valueOf(priceList.get(0).getMiles());
//				// 单价
//				Double price = Double.valueOf(priceList.get(0).getPrice());
//				// 是拼车，保底5吨
//				if ("是".equals(dto.getIsPin())) {
//					// 存在拼车，计算
//					baseTon = 5.0d;
//				}
//				// 不是拼车，按照正常保底
//				// 计算吨位
//				Double realTon = count / scale;
//				realTon = realTon > baseTon ? realTon : baseTon;
//				// 总价
//				finMiles = String.valueOf(Math.round(miles));
//				df.applyPattern("#0.00");
//				finPrice = df.format(price);
//				df.applyPattern("#0.0");
//				finTon = df.format(realTon);
//				df.applyPattern("#0.00");
//				try {
//					priceFinal = Math.round(miles)
//							* df.parse(finTon).doubleValue()
//							* df.parse(finPrice).doubleValue();
//				} catch (ParseException e1) {
//					e1.printStackTrace();
//					continue;
//				}
//
//				List<HttpReturnWeightAndPrice> zyPriceList = mileagePriceService
//						.getMileagePrice(startTime, mileageId, "中烟");
//				if (zyPriceList.size() == 0 || zyPriceList.size() > 1) {
//					continue;
//				}
//				// 中烟公里数
//				Double milesOut = Double.valueOf(zyPriceList.get(0).getMiles());
//				// 单价
//				Double priceOut = Double.valueOf(zyPriceList.get(0).getPrice());
//				// 总价
//
//				finMilesOut = String.valueOf(Math.round(milesOut));
//				df.applyPattern("#0.00");
//				finPriceOut = df.format(priceOut);
//				df.applyPattern("#0.0");
//				finTonOut = df.format(realTon);
//				df.applyPattern("#0.00");
//				try {
//					priceFinalOut = Math.round(milesOut)
//							* df.parse(finTonOut).doubleValue()
//							* df.parse(finPriceOut).doubleValue();
//				} catch (ParseException e) {
//					e.printStackTrace();
//					continue;
//				}
//			}
//			df.applyPattern("#0.00");
//			result.append("{rowIndex:'" + dto.getRowIndex() + "',milesOut:'"
//					+ finMiles.toString() + "',priceOut:'"
//					+ finPrice.toString() + "',weightCalcualteOut:'"
//					+ finTon.toString() + "',priceFinalOut:'"
//					+ df.format(priceFinal) + "',miles:'"
//					+ finMilesOut.toString() + "',price:'"
//					+ finPriceOut.toString() + "',weightCalcualte:'"
//					+ finTonOut.toString() + "',priceFinal:'"
//					+ df.format(priceFinalOut + costChange) + "'},");
//			insertOrUpdateCost(dto, priceFinalOut, costChange);
//		}
//		if (!"[".equals(result.toString()))
//			result.deleteCharAt(result.length() - 1);
//		result.append("]");
//		return result.toString();
//	}

	private Date getStartTime(HttpMileageMilesAndPriceDTO dto) {
		Date startTime = null;
		try {
			startTime = DateUtils.parseDate(
					dto.getStartTime().substring(0,
							dto.getStartTime().indexOf(" ")==-1?10:dto.getStartTime().indexOf(" ")), "yyyy-MM-dd");
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return startTime;
	}

//	@Override
//	public boolean vanAutoCal(BigDecimal ids[]) {
//		int sum = 0;
//		VanExample example = new VanExample();
//		example.or().andIdIn(Arrays.asList(ids));
//		List<Van> vanList = vanMapper.selectByExample(example);
//		MileageDictionaryExample mileageDictionaryExample = new MileageDictionaryExample();
//		mileageDictionaryExample.or().andVehicleTypeEqualTo("厢车");
//		List<MileageDictionary> dics = mileageDictionaryMapper
//				.selectByExample(mileageDictionaryExample);
//		for (Van van : vanList) {
//			if (!StringUtils.isEmpty(van.getCheckSign())
//					&& van.getCheckSign().equals("是"))
//				continue;
//			VanTaskExample vanTaskExample = new VanTaskExample();
//			vanTaskExample.or().andBusinessIdEqualTo(van.getId())
//					.andDelStatusEqualTo((short) 0);
//			List<VanTask> vanTaskList = vanTaskMapper
//					.selectByExample(vanTaskExample);
//			// 没有任务
//			if (vanTaskList.size() < 1)
//				continue;
//
//			// 目的地map
//			Map<String, Integer> map = new HashMap<String, Integer>();
//			for (VanTask vt : vanTaskList) {
//				String endAddr = vt.getUnloadName();
//				if (endAddr != null) {
//					if (map.containsKey(endAddr)) {
//						int val = map.get(endAddr) + 1;
//						map.put(endAddr, val);
//					} else {
//						map.put(endAddr, 1);
//					}
//				}
//			}
//
//			// 有一条任务,不拼车
//			for (VanTask vanTask : vanTaskList) {
//				String startAddr = vanTask.getStartFrom(); // 出发地
//				String endAddr = vanTask.getUnloadName(); // 目的地
//				String transportType = vanTask.getTransportType();
//				// 出发地 目的地 数量 运输类型是否为空
//				if (StringUtils.isEmpty(transportType)
//						|| StringUtils.isEmpty(startAddr)
//						|| StringUtils.isEmpty(endAddr)
//						|| StringUtils.isEmpty(vanTask.getAmount())) {
//					continue;
//				}
//				double amount = Double.parseDouble(vanTask.getAmount()); // 件数
//
//				if (map.get(endAddr) > 1 || vanTaskList.size() == 1)
//					vanTask.setUnloadCode("否");
//				else
//					vanTask.setUnloadCode("是");
//
//				boolean b_flag = false;// 不再计算下一条
//				if (map.get(endAddr) > 1) {
//					b_flag = true;
//					amount = 0;
//					for (VanTask vtt : vanTaskList) {
//						amount += Double.parseDouble(vtt.getAmount());
//					}
//				}
//				//
//				// 中转站是否存在于中间表中
//					
//				boolean flag = false;
//				MileageExample mileExample = new MileageExample();
//				mileExample.or().andStartAddrEqualTo(startAddr)
//						.andEndAddrEqualTo(endAddr)
//						.andDelStatusEqualTo((short) 0);//todo 添加时间段
//				if (mileageMapper.selectByExample(mileExample).size() > 0)
//					flag = true;
//
//				if (flag) {// 不分段
//
//					if (_vanCal(vanTask, startAddr, endAddr, transportType,
//							amount))
//						vanTaskMapper.updateByPrimaryKeySelective(vanTask);
//
//				} else {// 分段
//					// 暂时先这样
//					VanTask v1 = new VanTask();
//					BeanUtils.copyProperties(vanTask, v1);
//
//					if (_vanCal(vanTask, startAddr, "东洲（直装）", transportType,
//							amount)
//							&& _vanCal(v1, "东洲", endAddr, transportType, amount)) {
//						vanTask.setTaskMileage(vanTask.getTaskMileage() + "/"
//								+ v1.getTaskMileage());
//						vanTask.setStandardMileage(vanTask.getStandardMileage()
//								+ "/" + v1.getStandardMileage());
//						BigDecimal tOutput = new BigDecimal(
//								vanTask.getTaskOutput()).add(new BigDecimal(v1
//								.getTaskOutput()));
//						vanTask.setTaskOutput(tOutput.toString());
//						BigDecimal sOutput = new BigDecimal(
//								vanTask.getStandardOutput())
//								.add(new BigDecimal(v1.getStandardOutput()));
//						vanTask.setStandardOutput(sOutput.toString());
//						vanTask.setCostRate(vanTask.getCostRate().add(
//								v1.getCostRate()
//										.multiply(new BigDecimal(0.001))));
//						vanTask.setStandardRate(vanTask.getStandardRate().add(
//								v1.getStandardRate().multiply(
//										new BigDecimal(0.001))));
//						vanTaskMapper.updateByPrimaryKeySelective(vanTask);
//					}
//				}
//
//				if (b_flag == true)
//					break;
//
//			}
//
//		} // 拼车任务
//
//		for (BigDecimal id : ids) {
//			vanTaskService.companyCal(id);
//		}
//		return true;
//	}
//
//	private boolean _vanCal(VanTask vanTask, String startAddr, String endAddr,
//			String transportType, double amount) {
//		MileageExample mileageExample = new MileageExample();
//		mileageExample.or().andStartAddrEqualTo(startAddr)
//				.andEndAddrEqualTo(endAddr).andVehicleTypeEqualTo("厢车")
//				.andIsPinEqualTo(vanTask.getUnloadCode())
//				.andScatterOrTrayEqualTo(transportType)
//				.andDelStatusEqualTo((short) 0);
//		List<Mileage> mileages = mileageMapper.selectByExample(mileageExample);
//		if (mileages.size() != 1)
//			return false;
//		Mileage mileage = mileages.get(0);
//
//		double baseTon = Double.parseDouble(mileage.getBaseTon()); // 保底吨位
//		double scale = Double.parseDouble(mileage.getScale()); // 件吨比
//
//		MileagePriceExample mileagePriceExample1 = new MileagePriceExample();
//		mileagePriceExample1.or().andMileageIdEqualTo(mileage.getId())
//				.andPriceTypeEqualTo("驾驶员").andDelStatusEqualTo((short) 0)
//				.andEndTimeGreaterThanOrEqualTo(new Date());
//		List<MileagePrice> prices = mileagePriceMapper
//				.selectByExample(mileagePriceExample1);
//		if (prices.size() != 1 || prices.get(0).getPrice() == null)
//			return false;
//
//		double standardMileage = Double.parseDouble(prices.get(0).getMiles()); // 驾驶员里程
//		double standardRate = Double.parseDouble(prices.get(0).getPrice()); // 任务费率(付)
//
//		MileagePriceExample mileagePriceExample2 = new MileagePriceExample();
//		mileagePriceExample2.or().andMileageIdEqualTo(mileage.getId())
//				.andPriceTypeEqualTo("中烟").andDelStatusEqualTo((short) 0)
//				.andEndTimeGreaterThanOrEqualTo(new Date());
//		List<MileagePrice> prices2 = mileagePriceMapper
//				.selectByExample(mileagePriceExample2);
//		if (prices2.size() != 1 || prices2.get(0).getPrice() == null)
//			return false;
//		double taskMileage = Double.parseDouble(prices2.get(0).getMiles()); // 中烟里程
//		double costRate = Double.parseDouble(prices2.get(0).getPrice()); //
//		double ton = amount / scale < baseTon ? baseTon : amount / scale;
//		double taskOutput = ton * taskMileage * costRate;
//		double standardOutput = ton * standardMileage * standardRate;
//		df.applyPattern("#0.000");
//		vanTask.setTaskMileage(prices2.get(0).getMiles());
//		vanTask.setTaskTon(new BigDecimal(ton));
//		vanTask.setCostRate(new BigDecimal(costRate));
//		vanTask.setTaskOutput(df.format(taskOutput));
//		vanTask.setStandardMileage(prices.get(0).getMiles());
//		vanTask.setStandardRate(new BigDecimal(standardRate));
//		vanTask.setStandardOutput(df.format(standardOutput));
//		return true;
//	}

	@Override
	public boolean frozenAutoCal(BigDecimal[] ids) {
		int sum = 0;
		FrozenVehicleExample example = new FrozenVehicleExample();
		example.or().andIdIn(Arrays.asList(ids));
		List<FrozenVehicle> frozenVehicleList = frozenVehicleMapper
				.selectByExample(example);
		MileageDictionaryExample mileageDictionaryExample = new MileageDictionaryExample();
		mileageDictionaryExample.or().andVehicleTypeEqualTo("冷藏");
		List<MileageDictionary> dics = mileageDictionaryMapper
				.selectByExample(mileageDictionaryExample);
		for (FrozenVehicle frozenVehicle : frozenVehicleList) {
			if (!StringUtils.isEmpty(frozenVehicle.getCheckSign())
					&& frozenVehicle.getCheckSign().equals("是"))
				continue;
			FrozenVehicleTaskExample frozenVehicleTaskExample = new FrozenVehicleTaskExample();
			frozenVehicleTaskExample.or()
					.andBusinessIdEqualTo(frozenVehicle.getId())
					.andDelStatusEqualTo((short) 0);
			List<FrozenVehicleTask> frozenVehicleTaskList = frozenVehicleTaskMapper
					.selectByExample(frozenVehicleTaskExample);
			// 没有任务
			if (frozenVehicleTaskList.size() < 1)
				continue;

			// 目的地map
			Map<String, Integer> map = new HashMap<String, Integer>();
			for (FrozenVehicleTask vt : frozenVehicleTaskList) {
				String endAddr = vt.getUnloadName();
				if (endAddr != null) {
					if (map.containsKey(endAddr)) {
						int val = map.get(endAddr) + 1;
						map.put(endAddr, val);
					} else {
						map.put(endAddr, 1);
					}
				}
			}

			// 有一条任务,不拼车
			for (FrozenVehicleTask frozenVehicleTask : frozenVehicleTaskList) {
				String startAddr = frozenVehicleTask.getStartFrom(); // 出发地
				String endAddr = frozenVehicleTask.getUnloadName(); // 目的地
				String transportType = frozenVehicleTask.getTransportType();
				// 冷藏没有运输类型
				/*
				 * if (StringUtils.isEmpty(transportType) ||
				 * StringUtils.isEmpty(startAddr) ||
				 * StringUtils.isEmpty(endAddr) ||
				 * StringUtils.isEmpty(frozenVehicleTask.getAmount())) {
				 * continue; }
				 */

				double amount = 0;
				if (!StringUtils.isEmpty(frozenVehicleTask.getAmount()))
					amount = Double.parseDouble(frozenVehicleTask.getAmount()); // 件数

				if (map.get(endAddr) > 1 || frozenVehicleTaskList.size() == 1)
					frozenVehicleTask.setUnloadCode("否");
				else
					frozenVehicleTask.setUnloadCode("是");

				boolean b_flag = false;// 不再计算下一条
				if (map.get(endAddr) > 1) {
					b_flag = true;
					amount = 0;
					for (FrozenVehicleTask vtt : frozenVehicleTaskList) {
						amount += Double.parseDouble(vtt.getAmount());
					}
				}
				//
				// 中转站是否存在于中间表中

				boolean flag = false;
				MileageExample mileExample = new MileageExample();
				mileExample.or().andStartAddrEqualTo(startAddr)
						.andEndAddrEqualTo(endAddr)
						.andDelStatusEqualTo((short) 0);
				if (mileageMapper.selectByExample(mileExample).size() > 0)
					flag = true;

				if (flag) {// 不分段

					if (_frozenCal(frozenVehicleTask, startAddr, endAddr,
							transportType, amount)) {
						frozenVehicleTaskMapper
								.updateByPrimaryKeySelective(frozenVehicleTask);
						_insertFrozenCost(frozenVehicleTask, frozenVehicle);
					}

				} else {// 分段
					// 暂时先这样
					FrozenVehicleTask v1 = new FrozenVehicleTask();
					BeanUtils.copyProperties(frozenVehicleTask, v1);

					if (_frozenCal(frozenVehicleTask, startAddr, "东洲（直装）",
							transportType, amount)
							&& _frozenCal(v1, "东洲", endAddr, transportType,
									amount)) {
						frozenVehicleTask.setTaskMileage(frozenVehicleTask
								.getTaskMileage() + "/" + v1.getTaskMileage());
						frozenVehicleTask.setStandardMileage(frozenVehicleTask
								.getStandardMileage()
								+ "/"
								+ v1.getStandardMileage());
						BigDecimal tOutput = new BigDecimal(
								frozenVehicleTask.getTaskOutput())
								.add(new BigDecimal(v1.getTaskOutput()));
						frozenVehicleTask.setTaskOutput(tOutput.toString());
						BigDecimal sOutput = new BigDecimal(
								frozenVehicleTask.getStandardOutput())
								.add(new BigDecimal(v1.getStandardOutput()));
						frozenVehicleTask.setStandardOutput(sOutput.toString());
						frozenVehicleTask.setCostRate(frozenVehicleTask
								.getCostRate().add(
										v1.getCostRate().multiply(
												new BigDecimal(0.001))));
						frozenVehicleTask.setStandardRate(frozenVehicleTask
								.getStandardRate().add(
										v1.getStandardRate().multiply(
												new BigDecimal(0.001))));
						frozenVehicleTaskMapper
								.updateByPrimaryKeySelective(frozenVehicleTask);
						_insertFrozenCost(frozenVehicleTask, frozenVehicle);
					}
				}

				if (b_flag == true)
					break;

			}

		} // 拼车任务

		return true;
	}

	private void _insertFrozenCost(FrozenVehicleTask frozenVehicleTask,
			FrozenVehicle frozenVehicle) {
		CostsExample costsExample = new CostsExample();
		costsExample.or()
				.andBusinessIdEqualTo(frozenVehicleTask.getBusinessId())
				.andBusinessTypeEqualTo("frozenVehicle")
				.andCostNameEqualTo("带货费").andDelStatusEqualTo((short) 0);
		List<Costs> costs = costsMapper.selectByExample(costsExample);
		if (costs.size() < 1) {// 插入一条新的
			Costs cost = new Costs();
			cost.setFleetName(frozenVehicle.getClientName());
			cost.setInExp("收");
			cost.setCostName("带货费");
			cost.setCostMoney(frozenVehicleTask.getTaskOutput().toLowerCase());
			cost.setHappenDate(new Date());
			cost.setRemark("自动计算");
			cost.setCheckFlag("0");
			cost.setDelStatus((short) 0);
			cost.setBusinessId(frozenVehicle.getId());
			cost.setIsCarry((short) 0);
			cost.setCarryType("0");
			cost.setBusinessType("frozenVehicle");
			cost.setVehicleId(new BigDecimal(frozenVehicle.getVehicleNo()));
			cost.setIsFormal((short) 0);
			costsMapper.insert(cost);
		} else {// 修改那一条带货费
			Costs cost = costs.get(0);
			cost.setCostMoney(frozenVehicleTask.getTaskOutput().toString());
			costsMapper.updateByPrimaryKeySelective(cost);
		}
	}

	private boolean _frozenCal(FrozenVehicleTask frozenVehicleTask,
			String startAddr, String endAddr, String transportType,
			double amount) {
		MileageExample mileageExample = new MileageExample();
		mileageExample.or().andStartAddrEqualTo(startAddr)
				.andEndAddrEqualTo(endAddr).andVehicleTypeEqualTo("冷藏")
				.andDelStatusEqualTo((short) 0);
		List<Mileage> mileages = mileageMapper.selectByExample(mileageExample);
		if (mileages.size() != 1)
			return false;
		Mileage mileage = mileages.get(0);

		// double baseTon = Double.parseDouble(mileage.getBaseTon()); // 保底吨位
		// double scale = Double.parseDouble(mileage.getScale()); // 件吨比

		MileagePriceExample mileagePriceExample1 = new MileagePriceExample();
		mileagePriceExample1.or().andMileageIdEqualTo(mileage.getId())
				.andPriceTypeEqualTo("驾驶员").andDelStatusEqualTo((short) 0)
				.andEndTimeGreaterThanOrEqualTo(new Date());
		List<MileagePrice> prices = mileagePriceMapper
				.selectByExample(mileagePriceExample1);
		if (prices.size() != 1 || prices.get(0).getPrice() == null)
			return false;

		double standardMileage = Double.parseDouble(prices.get(0).getMiles()); // 驾驶员里程
		double standardRate = Double.parseDouble(prices.get(0).getPrice()); // 任务费率(付)

		MileagePriceExample mileagePriceExample2 = new MileagePriceExample();
		mileagePriceExample2.or().andMileageIdEqualTo(mileage.getId())
				.andPriceTypeEqualTo("客户").andDelStatusEqualTo((short) 0)
				.andEndTimeGreaterThanOrEqualTo(new Date());
		List<MileagePrice> prices2 = mileagePriceMapper
				.selectByExample(mileagePriceExample2);
		if (prices2.size() != 1 || prices2.get(0).getPrice() == null)
			return false;
		double taskMileage = Double.parseDouble(prices2.get(0).getPrice()); // 中烟里程
		double costRate = Double.parseDouble(prices2.get(0).getPrice()); //
		double ton = frozenVehicleTask.getTaskTon().doubleValue(); // / scale <
																	// baseTon ?
																	// baseTon :
																	// amount/scale;
		double taskOutput = ton * taskMileage * costRate;
		double standardOutput = ton * standardMileage * standardRate;
		df.applyPattern("#0.000");
		frozenVehicleTask.setTaskMileage(prices2.get(0).getPrice());
		// frozenVehicleTask.setTaskTon(new BigDecimal(ton));
		frozenVehicleTask.setCostRate(new BigDecimal(costRate));
		frozenVehicleTask.setTaskOutput(df.format(taskOutput));
		frozenVehicleTask.setStandardMileage(prices.get(0).getPrice());
		frozenVehicleTask.setStandardRate(new BigDecimal(standardRate));
		frozenVehicleTask.setStandardOutput(df.format(standardOutput));
		return true;
	}

	@Override
	public Mileage getMileage(Mileage mileage) {
		// TODO Auto-generated method stub
		
		MileageExample mileageExample = new MileageExample();
		Criteria criteria = mileageExample.createCriteria();
		
		this._setCriteria(criteria, mileage);
		
		List<Mileage> mileages = mileageMapper.selectByExample(mileageExample);
		
		if(mileages == null || mileages.size() == 0)
			return null;
		
		
		
		return mileages.get(0);
	}
	
	private void  _setCriteria(Criteria criteria,Mileage mileage){
		
		criteria.andStartAddrEqualTo(mileage.getStartAddr());
		criteria.andEndAddrEqualTo(mileage.getEndAddr());
		criteria.andVehicleTypeEqualTo(mileage.getVehicleType());
		criteria.andDelStatusEqualTo((short) 0);
		
		if(!StringUtils.isEmpty(mileage.getIsPin()))
			criteria.andIsPinEqualTo(mileage.getIsPin());
		
		if(!StringUtils.isEmpty(mileage.getScatterOrTray()))
			criteria.andScatterOrTrayEqualTo(mileage.getScatterOrTray());
		
		
	}
	
}
