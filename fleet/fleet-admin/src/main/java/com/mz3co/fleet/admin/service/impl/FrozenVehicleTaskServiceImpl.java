package com.mz3co.fleet.admin.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.service.FrozenVehicleTaskService;
import com.mz3co.fleet.dataaccess.dao.FrozenVehicleTaskMapper;
import com.mz3co.fleet.dataaccess.dao.TrackingLogMapper;
import com.mz3co.fleet.dataaccess.model.FrozenVehicleTask;
import com.mz3co.fleet.dataaccess.model.FrozenVehicleTaskExample;
import com.mz3co.fleet.dataaccess.model.FrozenVehicleTaskExample.Criteria;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.util.TrackingLogCode;

@Service
public class FrozenVehicleTaskServiceImpl implements FrozenVehicleTaskService {

	@Autowired
	private FrozenVehicleTaskMapper frozenVehicleTaskMapper;

	@Autowired
	private TrackingLogMapper trackingLogMapper;

	@Override
	public boolean update(FrozenVehicleTask frozenVehicleTask, String employeeName) {

		if (!this.doTracking(frozenVehicleTask, employeeName))
			return false;

		return frozenVehicleTaskMapper.updateByPrimaryKeySelective(frozenVehicleTask) == 1 ? true
				: false;
	}

	

	private boolean doTracking(FrozenVehicleTask frozenVehicleTask,
			String employeeName) {

		TrackingLog trackingLog = new TrackingLog();

		// 根据id
		trackingLog.setBusinessId(frozenVehicleTask.getBusinessId());
		// 厢车
		trackingLog.setType(TrackingLogCode.TYPE[3]);
		// 操作人
		trackingLog.setEmployeeName(employeeName);

		trackingLog.setTime(new Date());
		trackingLog.setStatus(TrackingLogCode.STATUS[0]);

		/*// 录带货
		if (vanTask.getId() == null) {

			trackingLog.setOprate(TrackingLogCode.CONTAINERCARRY_OPRATE[0]);
			trackingLog.setRemark("运费" + vanTask.getMoney);

			return trackingLogMapper.insert(trackingLog) == 1 ? true : false;
		}

		VanTask oldcontainer = this.getByPrimaryKey(vanTask
				.getId());

		if (oldcontainer != null && !"".equals(containerCarry.getMoney())) {
			// 录运费
			if (oldcontainer.getMoney() == null
					|| "".equals(oldcontainer.getMoney()))
				trackingLog.setOprate(TrackingLogCode.CONTAINERCARRY_OPRATE[1]);
			// 修改运费
			else if (!containerCarry.getMoney().equals(oldcontainer.getMoney())) {
				trackingLog.setOprate(TrackingLogCode.CONTAINERCARRY_OPRATE[2]);
				trackingLog.setRemark("修改前的运费是:" + oldcontainer.getMoney());

			}

		}*/
		return trackingLogMapper.insert(trackingLog) == 1 ? true : false;

	}

	@Override
	public boolean insert(FrozenVehicleTask frozenVehicleTask, String employeeName) {

		if (!this.doTracking(frozenVehicleTask, employeeName))
			return false;

		frozenVehicleTask.setDelStatus((short) 0); // ����

		return frozenVehicleTaskMapper.insert(frozenVehicleTask) == 1 ? true : false;
	}

	@Override
	public boolean delete(FrozenVehicleTask frozenVehicleTask) {
		
		frozenVehicleTask.setDelStatus((short) 1);
		
		
		
		return  frozenVehicleTaskMapper.updateByPrimaryKeySelective(frozenVehicleTask) == 1?true:false;
	}

	@Override
	public List<FrozenVehicleTask> getFrozenVehicleTaskByBusinessId(
			BigDecimal businessId) {

		FrozenVehicleTaskExample example = new FrozenVehicleTaskExample();
		Criteria criteria = example.createCriteria();
		criteria.andBusinessIdEqualTo(businessId);
		criteria.andDelStatusNotEqualTo((short) 1);
		List<FrozenVehicleTask> list = frozenVehicleTaskMapper
				.selectByExample(example);
		return list;
	}

	@Override
	public FrozenVehicleTask getByPrimaryKey(BigDecimal id) {
		return frozenVehicleTaskMapper.selectByPrimaryKey(id);
	}

	

}
