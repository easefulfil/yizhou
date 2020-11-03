package com.mz3co.business.service.impl;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.business.service.WinxinAccountService;
import com.mz3co.fleet.dataaccess.dao.ContactMapper;
import com.mz3co.fleet.dataaccess.dao.WinxinAccountMapper;
import com.mz3co.fleet.dataaccess.model.Client;
import com.mz3co.fleet.dataaccess.model.ClientExample;
import com.mz3co.fleet.dataaccess.model.Contact;
import com.mz3co.fleet.dataaccess.model.ContactExample;
import com.mz3co.fleet.dataaccess.model.Driver;
import com.mz3co.fleet.dataaccess.model.DriverExample;
import com.mz3co.fleet.dataaccess.model.WinxinAccount;
import com.mz3co.fleet.dataaccess.model.WinxinAccountExample;

@Service(value = "weixinAccountService")
public class WinxinAccountServiceImpl implements WinxinAccountService {
	@Autowired
	private WinxinAccountMapper winxinAccountMapper;

//	@Autowired
//	private DriverMapper driverMapper;
//
//	@Autowired
//	private ClientMapper clientMapper;
	@Autowired
	private ContactMapper contactMapper;

	@Override
	public String bandingWXOpendIdByPhone(Map<String, String> map) {
		WinxinAccount record = new WinxinAccount();

		// Long phone = 0L;
		String tel = map.get("phoneNumber");
		if (tel == null || "".equals(tel))
			return "手机号输入不正确！";
		// TODO 增加密码判断
		// criteria.andPasswordEqualTo(PasswordUtil.md5(password));

		String type = this.getWinAccountType(tel);

		if ("".equals(type))
			return "你的手机号码是不是没有在系统上登记啊,请与管理员联系吧.";

		record.setTel(tel);
		record.setType(type);

		record.setOpneId(map.get("openId"));

		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		record.setBandingTime(df.format(new Date()));// // new Date()

		if (winxinAccountMapper.insert(record) == 1)
			return "绑定成功";

		return "绑定失败";
	}

	/**
	 * 根据手机号返回 微信帐户的用户类型
	 * 
	 * @param tel
	 * @return
	 */
	private String getWinAccountType(String tel) {
		
		ContactExample example = new ContactExample();

		//DriverExample example = new DriverExample();
		com.mz3co.fleet.dataaccess.model.ContactExample.Criteria criteria = example.createCriteria();
		

		criteria.andTelEqualTo(tel).andTypeLike("%司机%");

		List<Contact> listDriver = contactMapper.selectByExample(example);

		if (listDriver.size() > 0) return "司机";
		else {
			example = new ContactExample();
			criteria = example.createCriteria();
			criteria.andTelEqualTo(tel).andTypeLike("%车队%");
			listDriver = contactMapper.selectByExample(example);
			if (listDriver.size() > 0) return "车队";
			else{
				example = new ContactExample();
				criteria = example.createCriteria();
				criteria.andTelEqualTo(tel).andTypeLike("%客户%");
				listDriver = contactMapper.selectByExample(example);
				if (listDriver.size() > 0) return "客户";
				else return "";
			}
		}
		/*ClientExample example1 = new ClientExample();
		com.mz3co.fleet.dataaccess.model.ClientExample.Criteria criteria1 = example1
				.createCriteria();

		criteria1.andClientTelEqualTo(tel);

		List<Client> listClient = clientMapper.selectByExample(example1);

		if (listClient.size() > 0)

			return listClient.get(0).getType();

		return "";
		}
		*/


	}

	@Override
	public String getPhoneByWXOpenId(String wxOpenId) {

		WinxinAccountExample example = new WinxinAccountExample();
		com.mz3co.fleet.dataaccess.model.WinxinAccountExample.Criteria criteria = example
				.createCriteria();

		criteria.andOpneIdEqualTo(wxOpenId);

		List<WinxinAccount> winxinAccounts = winxinAccountMapper
				.selectByExample(example);

		if (winxinAccounts.size() > 0) {
			WinxinAccount winxinAccount = (WinxinAccount) winxinAccounts.get(0);
			return winxinAccount.getTel();
		}

		return "";
	}

	@Override
	public boolean delWXOpendIdByPhone(String phoneNumber, String openId,
			String password) {
		// TODO Auto-generated method stub

		Contact record = new Contact();

//		Long phone = 0L;
		if (StringUtils.isEmpty(phoneNumber))
			return false;
		

		// record.setTel(phone);
		record.setWeixinId("");

		SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");// 璁剧疆鏃ユ湡鏍煎紡
		record.setBandingTime(df.format(new Date()));// // new
														// Date()涓鸿幏鍙栧綋鍓嶇郴缁熸椂闂�

		ContactExample example = new ContactExample();
		com.mz3co.fleet.dataaccess.model.ContactExample.Criteria criteria = example
				.createCriteria();

		criteria.andTelEqualTo(phoneNumber);
		criteria.andWeixinIdEqualTo(openId);

		return contactMapper.updateByExampleSelective(record, example) == 1 ? true : false;
	}

}
