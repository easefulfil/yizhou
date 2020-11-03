package com.mz3co.fleet.ws.manager;

import net.sf.json.JSONObject;

import com.mz3co.fleet.ws.bean.MailSendBean;

public interface MailManager {

	public JSONObject sendMail(MailSendBean mail);
}
