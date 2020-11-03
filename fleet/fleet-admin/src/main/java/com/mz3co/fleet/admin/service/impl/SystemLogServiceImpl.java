package com.mz3co.fleet.admin.service.impl;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.json.JSONArray;
import net.sf.json.JsonConfig;

import oracle.sql.TIMESTAMP;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mz3co.fleet.admin.service.SystemLogService;
import com.mz3co.fleet.admin.util.DateJsonValueProcessor;
import com.mz3co.fleet.dataaccess.dao.LogsMapper;
import com.mz3co.fleet.dataaccess.model.Logs;
import com.mz3co.fleet.dataaccess.model.LogsExample;
import com.mz3co.fleet.dataaccess.model.TrackingLog;
import com.mz3co.fleet.page.Page;
@Service
public class SystemLogServiceImpl implements SystemLogService{
	@Autowired
	private LogsMapper logsMapper;

	@Override
	public Logs getByPrimaryKey(Long Id) {
		return logsMapper.selectByPrimaryKey(Id);
	}

	@Override
	public Map<String, Object> getSystemLogByPage(Logs systemLog,
			Integer pageSize, Integer pageNow) {
		LogsExample example = new LogsExample();
		example.setOrderByClause(" id desc");
		//Criteria criteria = example.createCriteria();
		//criteria.andDelStatusNotEqualTo((short) 1);
		int totalRecords = logsMapper.countByExample(example);
		Page page = new Page();
		page.setBegin((pageNow - 1) * pageSize);
		page.setEnd(pageNow * pageSize);
		example.setPage(page);

		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		/*config.registerJsonValueProcessor(Date.class,
				new DateJsonValueProcessor("yyyy-MM-dd HH:mm:ss"));*/
		List<Logs> systemLogList = logsMapper
				.selectByExample(example);
		for(Logs t:systemLogList){//oracle数据库试用时间戳类型timestamp的处理，date类型不能获得时分秒
			TIMESTAMP ts=(TIMESTAMP) t.getLogTime();
			try{
				Date theDate =ts.dateValue();
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				t.setLogTime(sdf.format(theDate));
			}catch(SQLException e){
				
			}
		}
		Map<String, Object> map = new HashMap<String, Object>();
		JSONArray resultArray = JSONArray.fromObject(systemLogList, config);
		map.put("rows", resultArray);
		map.put("total", totalRecords);
		return map;
	}

}
