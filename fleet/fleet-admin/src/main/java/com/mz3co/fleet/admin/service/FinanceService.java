package com.mz3co.fleet.admin.service;
import com.mz3co.fleet.admin.httpModel.CostsSum;
import com.mz3co.fleet.admin.httpModel.HttpSubitemSearchForm;
import com.mz3co.fleet.admin.util.EasyuiTreeNode;
import com.mz3co.fleet.dataaccess.model.Client;
import com.mz3co.fleet.dataaccess.model.Contact;
import com.mz3co.fleet.dataaccess.model.Costs;
import com.mz3co.fleet.dataaccess.model.MonthAccount;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
public interface FinanceService 
{
	
	public String checkMonthAccount(String  ids);
	
	public String rebutMonthAccount(String  ids);
	
	public List<EasyuiTreeNode> getTree(String contactId,String queryText,Contact contact );

	Map auditList(HttpSubitemSearchForm subitemSearchForm, String nodeText,String rootType,String businessType,String checkFlag,Integer page,Integer rows);

	public String checkCosts(String checkedRows);

	public String rebutCosts(String ids, String rebutRows);

	public Map<String, Object> getMonthAccountByPage(MonthAccount monthAccount,
			Integer pageSize, Integer pageNow, String nodeTexts, Short checkFlag, Long monthAccountId);

    public CostsSum getCostsSum(List<Costs> costsList, boolean isAudited);

	boolean isUnchecked(List<BigDecimal> ids);
}
