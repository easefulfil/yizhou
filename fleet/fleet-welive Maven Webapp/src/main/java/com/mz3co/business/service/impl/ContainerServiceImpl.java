package com.mz3co.business.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JsonConfig;

import org.codehaus.plexus.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.business.service.ContainerService;
import com.mz3co.business.service.TrackingLogService;
import com.mz3co.business.service.WinxinAccountService;
import com.mz3co.business.util.DateJsonValueProcessor;
import com.mz3co.business.util.RespMessageUtil;
import com.mz3co.fleet.dataaccess.dao.ContactMapper;
import com.mz3co.fleet.dataaccess.dao.ContainerMapper;
import com.mz3co.fleet.dataaccess.dao.CustomContainerMapper;
import com.mz3co.fleet.dataaccess.dao.TrackingLogMapper;
import com.mz3co.fleet.dataaccess.model.Contact;
import com.mz3co.fleet.dataaccess.model.ContactExample;
import com.mz3co.fleet.dataaccess.model.Container;
import com.mz3co.fleet.dataaccess.model.ContainerExample;
import com.mz3co.fleet.dataaccess.model.ContainerExample.Criteria;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.util.TrackingLogCode;

/**
 * @author chengxl@cst.zju.edu.cn
 * @Date: 2014年10月3日
 * 
 */

@Service(value = "containerService")
public class ContainerServiceImpl implements ContainerService {

	@Autowired
	WinxinAccountService winxinAccountService;

	@Autowired
	ContainerMapper containerMapper;

	@Autowired
	CustomContainerMapper customContainerMapper;

	@Autowired
	private TrackingLogService trackingLogService;

	@Autowired
	private ContactMapper contactMapper;

	public ContainerServiceImpl() {
		// TODO Auto-generated constructor stub
	}

	public boolean updateBoxNoAndSealNo(Map<String, String> requestMap) {

		String phone = requestMap.get("phone");

		// String bId = requestMap.get("businessId");
		String id = requestMap.get("businessId");

		if (StringUtils.isEmpty(id))
			return false;

		// BigDecimal businessId = new BigDecimal(bId);
		BigDecimal bId = new BigDecimal(id);

		ContainerExample example = new ContainerExample();
		Criteria criteria = example.createCriteria();
		// criteria.andBusinessIdEqualTo(businessId);
		criteria.andIdEqualTo(bId);
		criteria.andDelStatusEqualTo((short)0);

		Container container = new Container();

		container.setBoxNo(requestMap.get("boxNo").toUpperCase());
		container.setSealNo(requestMap.get("sealNo").toUpperCase());

		Container oldContainer = containerMapper
				.selectByPrimaryKey(new BigDecimal(id));

		String remark = "回复前箱号：" + oldContainer.getBoxNo() + " ,封号： "
				+ oldContainer.getSealNo();

		// String operator
		if (containerMapper.updateByExampleSelective(container, example) == 1
				&& this.doTrackLog(bId, phone,
						TrackingLogCode.CONTAINER_OPRATE[13], remark))
			return true;

		return false;
	}

	public boolean receiveTask(Map<String, String> requestMap) {

		String phone = requestMap.get("phone");

		// String bId = requestMap.get("businessId");

		String id = requestMap.get("businessId");

		if (StringUtils.isEmpty(phone) || StringUtils.isEmpty(id))
			return false;

		// BigDecimal businessId = new BigDecimal(bId);
		BigDecimal bId = new BigDecimal(id);

		ContainerExample example = new ContainerExample();
		Criteria criteria = example.createCriteria();
		criteria.andIdEqualTo(bId);
		criteria.andDelStatusEqualTo((short)0);
		Container container = new Container();

		// 任务接收
		container.setWaybillStatus(TrackingLogCode.CONTAINER_OPRATE[11]);
		// todo 设置任务接收 container.

		if (containerMapper.updateByExampleSelective(container, example) == 1
				&& this.doTrackLog(bId, phone,
						TrackingLogCode.CONTAINER_OPRATE[11], ""))
			return true;

		return false;
	}

	private boolean doTrackLog(BigDecimal businessId, String phone,
			String oprate, String remark) {

		ContactExample example = new ContactExample();
		example.or().andTelEqualTo(phone);

		TrackingLog trackingLog = new TrackingLog();

		//
		trackingLog.setBusinessId(businessId);
		//
		trackingLog.setType(TrackingLogCode.TYPE[0]);
		//
		List<Contact> list = contactMapper.selectByExample(example);
		if (list != null) {
			trackingLog.setEmployeeName(list.get(0).getCname());
		} else {
			trackingLog.setEmployeeName(phone);
		}
		//
		trackingLog.setOprate(oprate);
		//
		trackingLog.setStatus(TrackingLogCode.STATUS[0]);

		trackingLog.setTime(new Date());

		trackingLog.setTag(TrackingLogCode.TAG[2]);
		trackingLog.setRemark(remark);
		if (!trackingLogService.insertTrackLog(trackingLog))
			return false;

		return true;
	}

	public JSONArray getHistoryContainerInfo(Map<String, String> requestMap) {

		// String phone = requestMap.get("phone"); "".equals(phone) ||

		String billNo = requestMap.get("billNo");

		if ("".equals(billNo))
			return null;
		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		config.registerJsonValueProcessor(Date.class,
				new DateJsonValueProcessor("yyyy-MM-dd hh:mm:ss"));

		return JSONArray.fromObject(
				customContainerMapper.selectByBillNo(billNo.toUpperCase()),
				config);
	}

	/**
	 * 
	 * @param requestMap
	 * @param type
	 *            =DRIVER_TASK 司机/车队的最新任务 type=CLIENT_WAYBILL
	 * @return
	 */
	public String getLastestContainerInfo(Map<String, String> requestMap,
			int type) {

		String wxOpenId = requestMap.get("FromUserName");

		String phone = winxinAccountService.getPhoneByWXOpenId(wxOpenId);

		if (StringUtils.isEmpty(phone))
			return "";

		// TODO 需在修改mapper
		List<Container> containers = customContainerMapper
				.selectByDriverTel(new BigDecimal(phone));

		if (containers.size() == 0)
			return "";

		// 最新任务信息
		if (RespMessageUtil.Type.RESP_DRIVER_21 == type)
			return this
					.createDriverLastestTaskMessage(containers.get(0), phone);

		if (RespMessageUtil.Type.RESP_CLIENT_31 == type)
			return this.createClientLastestContainerMessage(containers.get(0),
					phone);

		return "";
	}

	// 设置返回的司机/车队的最新任务信息
	private String createDriverLastestTaskMessage(Container container,
			String phone) {
		String returnMSG = "";
		returnMSG += "	你的最新任务是：\n箱单号：" + container.getBillNo() + ";\n";
		returnMSG += "装柜地点:" + container.getStartAddr() + ";\n\n";

		returnMSG += RespMessageUtil.Content.RESP_DRIVER_21
				.replace("#fromPhone#", phone)
				.replace("#businessId#", container.getId().toString())
				.replace("#sendTimeStamp#",
						Long.toString(System.currentTimeMillis()));

		return returnMSG;

	}

	// 设置返回客户的最新运单信息
	private String createClientLastestContainerMessage(Container container,
			String phone) {
		String returnMSG = "";
		returnMSG += "你的最新运单信息是：\n 箱单号：" + container.getBillNo();
		returnMSG += ";司机姓名:" + container.getDriverName();
		returnMSG += ";司机电话:" + container.getDriverTel();
		returnMSG += ";装柜地点:" + container.getStartAddr();

		returnMSG += RespMessageUtil.Content.RESP_CLIENT_31;
		return returnMSG;

	}

}
