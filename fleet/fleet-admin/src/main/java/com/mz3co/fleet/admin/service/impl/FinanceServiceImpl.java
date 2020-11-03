package com.mz3co.fleet.admin.service.impl;
import com.mz3co.fleet.admin.httpModel.CostsSum;
import com.mz3co.fleet.admin.httpModel.HttpCosts;
import com.mz3co.fleet.admin.httpModel.HttpSubitemSearchForm;
import com.mz3co.fleet.admin.service.FinanceService;
import com.mz3co.fleet.admin.util.*;
import com.mz3co.fleet.dataaccess.dao.*;
import com.mz3co.fleet.dataaccess.model.*;
import com.mz3co.fleet.page.Page;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JsonConfig;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
//树形结构数据的封装
@Service
public class FinanceServiceImpl implements FinanceService {
	@Autowired
	private CostsMapper costsMapper;
	@Autowired
	private MonthAccountMapper monthAccountMapper;
	@Autowired
	private MonthAccountMapperEx monthAccountMapperEx;
    @Autowired
    private ContactMapper contactMapper;
    @Autowired
    private VehicleMapper vehicleMapper;

	public List<EasyuiTreeNode> getTree(String contactId, String queryText,
			Contact contact) {
		String cname = null;
		ContactExample example = new ContactExample();
        ContactExample.Criteria criteria = example.createCriteria();
		List<Contact> conlist = new ArrayList<Contact>();
		if (!StringUtils.isEmpty(contactId))
			criteria.andIdEqualTo(new Long(contactId));
		else
			criteria.andIdIsNotNull();
		criteria.andDelStatusNotEqualTo((short) 1);
		/*
		 * if(client.getClientName()!=null){ try { clientName= new
		 * String(client.getClientName().getBytes("ISO-8859-1"), "UTF-8");
		 * criteria.andClientNameLike("%"+clientName+"%"); } catch
		 * (UnsupportedEncodingException e) { // TODO Auto-generated catch block
		 * e.printStackTrace(); }}
		 */
		if (!StringUtils.isEmpty(queryText))
			criteria.andCnameLike("%" + queryText + "%");
		example.setOrderByClause("ID");// 注意这里的ID并不是属性名，而是数据库的字段名

		conlist = contactMapper.selectByExample(example);
		List<String> list = new ArrayList<String>();
		for (Contact con : conlist) {
			String type = con.getType();
			if (type != null)
				list.add(type);
		}
		HashSet<String> h = new HashSet<String>(list);
		list.clear();
		list.addAll(h);
		List<EasyuiTreeNode> tree = new ArrayList<EasyuiTreeNode>();
		for (int i = 0; i < list.size(); i++) {
			for (Contact con : conlist) {
				if (con.getType() == list.get(i)) {
					EasyuiTreeNode node = new EasyuiTreeNode();
					node.setId(con.getId().toString());
					node.setType(con.getType());
					node.setIconCls("icon-lorryadd");
					// node.setText(veh.getVehicleNo());
					if (!StringUtils.isEmpty(con.getCname()))
						node.setChildren(getSubCatalog(con.getType(),
								queryText, cname));
					tree.add(node);
				}
			}
		}
		// System.out.print(tree);
		return tree;
	}

	private List<EasyuiTreeNode> getSubCatalog(String type, String queryText,
			String cname) {
		ContactExample example = new ContactExample();
        ContactExample.Criteria criteria = example.createCriteria();
		List<Contact> conlist = new ArrayList<Contact>();
		if (type != null)
			criteria.andTypeEqualTo(type);
		else
			criteria.andTypeIsNull();
		List<EasyuiTreeNode> tree = new ArrayList<EasyuiTreeNode>();
		criteria.andDelStatusNotEqualTo((short) 1);
		/*
		 * if(!StringUtils.isEmpty(clientName))
		 * criteria.andClientNameLike("%"+clientName+"%");
		 */
		if (!StringUtils.isEmpty(queryText))
			criteria.andCnameLike("%" + queryText + "%");
		conlist = contactMapper.selectByExample(example);
		for (Contact con : conlist) {
			EasyuiTreeNode node = new EasyuiTreeNode();
			node.setId(con.getId().toString());
			node.setText(con.getCname());
			node.setType(con.getType());
			node.setIconCls("icon-search");
			tree.add(node);
		}
		return tree;
	}

    /**
     * 分项审核列表
     * @param subitemSearchForm
     * @param nodeText
     * @param rootType
     * @param businessType  现在业务类型已经无关
     * @param checkFlag
     * @param page
     * @param rows
     * @return
     */
    @Override
    public Map<String, Object> auditList(HttpSubitemSearchForm subitemSearchForm,String nodeText, String rootType, String businessType,
                                         String checkFlag, Integer page, Integer rows) {
        if (rows == null)
            rows = Integer.MAX_VALUE;
        if (page == null)
            page = new Integer(1);

        Page examplePage = new Page();
        examplePage.setBegin((page - 1) * rows);
        examplePage.setEnd(page * rows);

        /*String happenDateStr = subitemSearchForm.getHappenDate();
        Date happenDate = null;
        if(!StringUtils.isEmpty(happenDateStr))
            happenDate = DateHandler.strToDate(happenDateStr, "yyyy-MM");*/
        String timeStart = subitemSearchForm.getTimeStart();
        String timeEnd = subitemSearchForm.getTimeEnd();
        String monthAccountId = subitemSearchForm.getMonthAccountId();
        String inExp = subitemSearchForm.getInExp();

        List<Costs> list = new ArrayList<Costs>();
        Integer totalRecords = null;
        List<String> types=  Arrays.asList(checkFlag.split(","));

        CostsExample example = new CostsExample();
        example.setPage(examplePage);
        CostsExample.Criteria criteria = example.createCriteria();
        /*if (happenDate != null) {
            criteria.andHappenDateGreaterThanOrEqualTo(happenDate);
            Calendar calendar = new GregorianCalendar();
            calendar.setTime(happenDate);
            calendar.add(Calendar.MONTH, 1);
            Date tomorrow = calendar.getTime();
            criteria.andHappenDateLessThan(tomorrow);
        }*/
        //时间段
        if (!StringUtils.isEmpty(timeStart)) {
			try {
				criteria.andHappenDateGreaterThanOrEqualTo(FleetUtils.formatDate(timeStart));
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		if (!StringUtils.isEmpty(timeEnd)) {
			try {
				criteria.andHappenDateLessThanOrEqualTo(FleetUtils.formatDate(timeEnd));
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
        criteria.andDelStatusEqualTo((short)0).andFormalIdIsNotNull();
        if (!FleetUtils.isEmptyStr(monthAccountId)) {
            criteria.andMonthAccountIdEqualTo(monthAccountId);
        }
        //收付标记
        if (!FleetUtils.isEmptyStr(inExp)) {
            criteria.andInExpEqualTo(inExp);
        }
        //审核标记
        if (!FleetUtils.isEmptyStr(checkFlag)) {
            criteria.andCheckFlagIn(Arrays.asList(checkFlag.split(",")));
        }
        //费用名称
        if(!FleetUtils.isEmptyStr(subitemSearchForm.getCostName()))
        	//criteria.andCostNameEqualTo(subitemSearchForm.getCostName());//单选费用
        {
        	String[] costNames = subitemSearchForm.getCostName().split(",");
        	List<String> costnameList = new ArrayList<String>();
    		for (String costname : costNames) {
    			costnameList.add(costname);
    		}
    		criteria.andCostNameIn(costnameList);
        }
        //费用类型：集卡、厢车、特殊费用等
        if(!FleetUtils.isEmptyStr(subitemSearchForm.getBusinessType()))
        	criteria.andBusinessTypeEqualTo(subitemSearchForm.getBusinessType());
        
        if (!StringUtils.isEmpty(rootType)&&rootType.toLowerCase().equals("vehicleno")) {//分项中按车辆查询
            List<Costs> Relist = new ArrayList<Costs>();
            if (!FleetUtils.isEmptyStr(nodeText)) {
                criteria.andVehicleIdEqualTo(new BigDecimal(nodeText));
            }
            
            List<Costs> lis = costsMapper.selectByExample(example);
            Relist.addAll(lis);
            list.addAll(Relist);
        } else if(!StringUtils.isEmpty(rootType)&&rootType.toLowerCase().equals("cname")) {//分项中按客户查询
            List<Costs> Relist = new ArrayList<Costs>();
            if (!FleetUtils.isEmptyStr(nodeText)) {
                criteria.andFleetNameEqualTo(nodeText);
            }
            List<Costs> lis = costsMapper.selectByExample(example);
            Relist.addAll(lis);
            list.addAll(Relist);
        } else {
        	
            List<Costs> lis = costsMapper.selectByExample(example);
            list.addAll(lis);
        }
//        else {//月账单中按月账单id查询，需要去重
//            List<CostsEx> Relist = new ArrayList<CostsEx>();
//            for (String eachType : types) {
//                List<CostsEx> lis = costsExMapper.selectByVehicleNoPage(nodeText,eachType,inExp,happenDate,monthAccountId,pageBegin,pageEnd);
//                Relist.addAll(lis);
//            }
//            for (String eachType : types) {
//                List<CostsEx> lis = costsExMapper.selectByClientNamePage(nodeText,eachType,inExp,happenDate,monthAccountId,pageBegin,pageEnd);
//                Relist.addAll(lis);
//            }
//            list.addAll(Relist);
//            totalRecords = list.size();
//        }
        //车牌、客户、结算单位（往来户）id到名称的映射
        List<HttpCosts> httpCostsList=new ArrayList<HttpCosts>();
        for(Costs cosex:list){//httpCosts增加返回字段，前端通过formatter将对应的id映射到新增的字段上
            HttpCosts httpCos=new HttpCosts();
            BeanUtils.copyProperties(cosex, httpCos);
            if(cosex.getFleetName()!=null){
                Contact contact=FleetConst.CONTACT_ID_MAP.get(new Long(cosex.getFleetName()));
                httpCos.setFleetNameTxt(contact.getCname());
            }
            if(cosex.getVehicleId()!=null){
                Vehicle vehicle=FleetConst.VEHICLE_ID_MAP.get(cosex.getVehicleId());
                httpCos.setVehicleNoTxt(vehicle.getVehicleNo());
                //添加车辆自编号
                httpCos.setSelfCode(vehicle.getSelfCode());
            }
            httpCostsList.add(httpCos);
        }
//        //循环遍历去重
//        for(int i=0;i<httpCostsList.size()-1;i++)
//        {
//            for(int j=i+1;j<httpCostsList.size();j++)
//            {
//                if(httpCostsList.get(j).getHappenDate().equals(httpCostsList.get(i).getHappenDate())
//                        &&httpCostsList.get(j).getVehicleNoTxt().equals(httpCostsList.get(i).getVehicleNoTxt())
//                        &&httpCostsList.get(j).getClientNameTxt().equals(httpCostsList.get(i).getClientNameTxt())
//                        &&httpCostsList.get(j).getFleetName().equals(httpCostsList.get(i).getFleetName())
//                        &&httpCostsList.get(j).getCostName().equals(httpCostsList.get(i).getCostName())
//                        &&httpCostsList.get(j).getInExp().equals(httpCostsList.get(i).getInExp())
//                        &&httpCostsList.get(j).getCostMoney().equals(httpCostsList.get(i).getCostMoney())
//                        )
//                {
//                    httpCostsList.remove(j);
//                }
//            }
//
//        }
        //
        
        totalRecords = costsMapper.countByExample(example);
        
        JsonConfig config = new JsonConfig();
        config.setIgnoreDefaultExcludes(false);
        config.registerJsonValueProcessor(Date.class,
                new DateJsonValueProcessor("yyyy-MM-dd"));
        Map<String, Object> map = new HashMap<String, Object>();
        JSONArray resultArray = JSONArray.fromObject(httpCostsList, config);
        map.put("rows", resultArray);
        map.put("total", totalRecords);
        return map;
    }

	// 月账单列表实现
	@Override
	public Map<String, Object> getMonthAccountByPage(MonthAccount monthAccount,
			Integer pageSize, Integer pageNow, String nodeTexts, Short checkFlag, Long monthAccountId) {

		MonthAccountExample example = new MonthAccountExample();
		MonthAccountExample.Criteria criteria = example
				.createCriteria();
		if(!StringUtils.isEmpty(nodeTexts))
		    criteria.andContactNameIn(this.stringsToMap(nodeTexts));
		if(checkFlag!=null)
		    criteria.andCheckFlagEqualTo(checkFlag);
		if(monthAccountId!=null)
		    criteria.andIdEqualTo(monthAccountId);

		criteria.andDelStatusNotEqualTo((short) 1);

		int totalRecords = monthAccountMapper.countByExample(example);
		if (pageNow != null || pageSize != null) {
			Page page = new Page();
			page.setBegin((pageNow - 1) * pageSize);
			page.setEnd(pageNow * pageSize);
			example.setPage(page);
		}
		JsonConfig config = new JsonConfig();
		config.setIgnoreDefaultExcludes(false);
		config.registerJsonValueProcessor(Date.class,
				new DateJsonValueProcessor("yyyy-MM-dd"));
		List<MonthAccount> monthAccountList = monthAccountMapper
				.selectByExample(example);
		Map<String, Object> map = new HashMap<String, Object>();
		JSONArray resultArray = JSONArray.fromObject(monthAccountList, config);
		map.put("rows", resultArray);
		map.put("total", totalRecords);
		return map;
	}

    @Override
    public CostsSum getCostsSum(List<Costs> costsList, boolean isAudited) {
        CostsSum sum = new CostsSum();
        sum.setInSum("0");
        sum.setOutSum("0");
        sum.setType(isAudited ? "audited" : "unaudited");
        for (Costs costs : costsList) {
            BigDecimal addInCosts = new BigDecimal("0");
            BigDecimal addOutCosts = new BigDecimal("0");
            if (costs.getInExp().equals("收")) {
                addInCosts = addInCosts.add(new BigDecimal(costs.getCostMoney()));
            } else if (costs.getInExp().equals("付")) {
                addOutCosts = addOutCosts.add(new BigDecimal(costs.getCostMoney()));
            }
            sum.setInSum(new BigDecimal(sum.getInSum()).add(addInCosts).toString());
            sum.setOutSum(new BigDecimal(sum.getOutSum()).add(addOutCosts).toString());
        }
        return sum;
    }

    private List<String> stringsToMap(String nodeTexts) {
		List<String> list = new ArrayList<String>();

		String[] nos = nodeTexts.split(",");
		for (String no : nos) {

			list.add(no);
		}
		return list;
	}

    @Override
    @Transactional
    public String rebutCosts(String ids,String rebutRows) {
        List<BigDecimal> costIds = MyUtil.idsToList(ids);
        if(this.isLockedCosts(costIds))
			return "error";//费用被锁定，不能够驳回
        for (BigDecimal eachCostId : costIds) {
            Costs costs = costsMapper.selectByPrimaryKey(eachCostId);
            String monthAccountId = costs.getMonthAccountId();
            MonthAccount account = monthAccountMapper.selectByPrimaryKey(Long.valueOf(monthAccountId));
            if (costs.getInExp().equals("收")) {
                account.setInTotal(account.getInTotal().subtract(new BigDecimal(costs.getCostMoney())));
            } else if (costs.getInExp().equals("付")) {
                account.setOutTotal(account.getOutTotal().subtract(new BigDecimal(costs.getCostMoney())));
            }
            if (account.getInTotal().compareTo(BigDecimal.ZERO) <= 0 &&
                    account.getOutTotal().compareTo(BigDecimal.ZERO) <= 0) {
                monthAccountMapper.deleteByPrimaryKey(account.getId());
            } else {
                account.setUpdateDate(new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").format(new Date()));
                monthAccountMapper.updateByPrimaryKey(account);
            }
        }
        if (!this.doRebutCosts(costIds)) {
            return "error";
        }
        return "success";
    }

    private boolean doCheckCosts(List<BigDecimal> costIds, MonthAccount monthAccount) {

        Costs cost = new Costs();

        cost.setCheckFlag("1");
        cost.setInvoiceNo(new SimpleDateFormat("yyyyMM").format(new Date()));

        cost.setMonthAccountId(monthAccount.getId().toString());
        CostsExample example = new CostsExample();

        example.or().andIdIn(costIds);

        return costsMapper.updateByExampleSelective(cost, example) ==0 ?false:true;
    }

	/*
	 * 审核 分项费用 ，计算“收”和“付”的费用，并插入到MONTH_ACCOUNT表中，生成月账单，
	 * 按照车牌号、客户、业务类型、发票号（审核年月）进行区分
	 */
	@Override
	@Transactional
	public String checkCosts(String checkedRows) {
		Map<MonthAccount, List<BigDecimal> >costMap = new HashMap<>();//account所关联的cost映射

		List<MonthAccount> monthAccounts = this.costsToMonthAccount(checkedRows, costMap);

        //对所有的拟录入月账单记录进行遍历，如果("结算单位名字"+"发票号")相同，则归并，否则插入一条月账单记录
        for (MonthAccount account : monthAccounts) {
            MonthAccount oldMonthAccount = this.getMonthAccount(account.getContactName(), account.getInvoiceNo());
            if (oldMonthAccount == null) {
                Contact contact = contactMapper.selectByPrimaryKey(account.getContactId().longValue());
                account.setContactType(contact.getType());
                account.setCreateDate(DateHandler.dateToStr(new Date(), "yyyy-MM-dd hh:mm:ss"));
                monthAccountMapperEx.insertSelectiveAndGetId(account);
            } else {
                oldMonthAccount.setInTotal(oldMonthAccount.getInTotal().add(account.getInTotal()));
                oldMonthAccount.setOutTotal(oldMonthAccount.getOutTotal().add(account.getOutTotal()));
                oldMonthAccount.setUpdateDate(DateHandler.dateToStr(new Date(), "yyyy-MM-dd hh:mm:ss"));
                account.setId(oldMonthAccount.getId());
                monthAccountMapper.updateByPrimaryKeySelective(oldMonthAccount);
            }
            if (!this.doCheckCosts(costMap.get(account), account)) {
                return "error";
            }
        }

        return "success";
	}
	
	
	private MonthAccount getMonthAccount(String contactName,String invoiceNum){
		
		MonthAccountExample example = new MonthAccountExample();
		
		MonthAccountExample.Criteria critera =
				example.createCriteria();
		
		critera.andContactNameEqualTo(contactName);
		critera.andInvoiceNoEqualTo(invoiceNum);
		
		List<MonthAccount> monthAccount =  monthAccountMapper.selectByExample(example);
		
		if(monthAccount == null || monthAccount.size() == 0 || monthAccount.size() >1)
			return null;

		return monthAccount.get(0);
	}
	

	/**
	 * 根据审核/驳回的费用记录生成月账单，同时设置费用Id List
	 * @param checkedRows
	 * @param costIds
	 * @return
	 */
	private List<MonthAccount> costsToMonthAccount(String checkedRows,Map<MonthAccount, List<BigDecimal> > costMap) {
		JSONArray jsonArray = JSONArray.fromObject(checkedRows);
		@SuppressWarnings("unchecked")
		List<Costs> listCosts = (List<Costs>) JSONArray.toCollection(jsonArray,
				Costs.class);
        DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        try {
            for (int i = 0; i < jsonArray.size(); i++) {
                JSONObject object = jsonArray.optJSONObject(i);
                listCosts.get(i).setHappenDate(format.parse(object.getString("happenDate")));
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }

		List<MonthAccount> result = new ArrayList<>();
        List<BigDecimal> costList = new ArrayList<>();
        Map<String, MonthAccount> duResultMap = new HashMap<>();//这里的duResultMap表示映射"发送日期"+"结算单位"->Cost记录
        MonthAccount monthAccount = null;

		for (int i = 0; i < listCosts.size(); i++) {
            Costs cost = listCosts.get(i);
            String formattedHappenDate = new SimpleDateFormat("yyyyMM").format(cost.getHappenDate());
            String key = formattedHappenDate + "," + cost.getFleetName();
            if (!duResultMap.containsKey(key)) {
                monthAccount = new MonthAccount();
                monthAccount.setInTotal(new BigDecimal("0"));
                monthAccount.setOutTotal(new BigDecimal("0"));
                monthAccount.setDelStatus((short) 0);
                monthAccount.setInvoiceNo(formattedHappenDate);
                duResultMap.put(key, monthAccount);
                result.add(monthAccount);
            } else {
                monthAccount = duResultMap.get(key);
            }

            if (!costMap.containsKey(monthAccount)) {
                costList = new ArrayList<>();
                costMap.put(monthAccount, costList);
            } else {
                costList = costMap.get(monthAccount);
            }
            costList.add(cost.getId());
			
			if(monthAccount.getId() == null && !StringUtils.isEmpty(cost.getMonthAccountId())){
				monthAccount.setId(Long.parseLong(cost.getMonthAccountId()));
			}

            monthAccount.setContactId(new BigDecimal(jsonArray.getJSONObject(i).getString("fleetName")));
            monthAccount.setContactName(jsonArray.getJSONObject(i).getString("fleetNameTxt"));
			
			if ("收".equals(cost.getInExp())){
                monthAccount.setInTotal(monthAccount.getInTotal().add(new BigDecimal(cost.getCostMoney())));
			} else if ("付".equals(cost.getInExp())){
                monthAccount.setOutTotal(monthAccount.getOutTotal().add(new BigDecimal(cost.getCostMoney())));
			}
        }
		return result;
	}
	
	//判断是否有锁定的费用
	private boolean isLockedCosts(List<BigDecimal> costIds){
		/*if(costIds ==  null || costIds.size() == 0)
			return false;*/
		CostsExample example = new CostsExample();
		example.or().andIdIn(costIds).andCheckFlagEqualTo("9");
		
		List<Costs> costs = costsMapper.selectByExample(example);
		
		if(costs ==  null || costs.size() == 0)
			return false;
		
		return true;
		
	}
	private boolean doRebutCosts(List<BigDecimal> costIds){
		
		Costs cost = new Costs();
		
		cost.setCheckFlag("0");
		cost.setInvoiceNo("");

		//取消与月帐单关联
		cost.setMonthAccountId("");
		
		CostsExample example = new CostsExample();
		
		
		example.or().andIdIn(costIds);
		
		return costsMapper.updateByExampleSelective(cost, example) ==0 ?false:true;
	}

	@Override
	public String checkMonthAccount(String ids) {
		 
		
		//锁定
		this.lockCosts(MyUtil.idsToStrList(ids), "9");
		
		MonthAccount monthAccount = new MonthAccount();
		
		
		monthAccount.setCheckFlag((short)1);
		monthAccount.setCheckDate(new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").format(new Date()));
		
		// TODO Auto-generated method stub
		MonthAccountExample example = new MonthAccountExample();
		
		example.or().andIdIn(MyUtil.idsToLongList(ids));
		
		
		
		return monthAccountMapper.updateByExampleSelective(monthAccount, example) ==0?"error":"success";
	}

	
	private void lockCosts(List<String> monthAccountIds,String checkFlag){
		
		Costs cost = new Costs();
		
		cost.setCheckFlag(checkFlag);//表示该费用对应的月账单已被审核，需对该费用进行锁定，不能被驳回
		
		CostsExample example = new CostsExample();
		example.or().andMonthAccountIdIn(monthAccountIds);
		
		
		costsMapper.updateByExampleSelective(cost, example);
	}
	
	@Override
	public boolean isUnchecked(List<BigDecimal> ids){
		
		CostsExample example = new CostsExample();
		example.createCriteria().andIdIn(ids).andFormalIdIsNull().andDelStatusEqualTo((short)0);
		List<Costs> list = costsMapper.selectByExample(example);
		if(list.size() > 0) return true;
		return false;
	}
	
	@Override
	public String rebutMonthAccount(String ids) {
		
		//判断审核的费用记录是否包含运单号，即是否已经驳回了
		//TODO 
		
		//改为 审核状态
		this.lockCosts(MyUtil.idsToStrList(ids), "1");
		
		MonthAccount monthAccount = new MonthAccount();
	
		monthAccount.setCheckFlag((short)0);
		monthAccount.setCheckDate(new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").format(new Date()));
		
		// TODO Auto-generated method stub
		MonthAccountExample example = new MonthAccountExample();
		
		example.or().andIdIn(MyUtil.idsToLongList(ids));
		
		
		
		return monthAccountMapper.updateByExampleSelective(monthAccount, example) ==0?"error":"success";
	}




}
