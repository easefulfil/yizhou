package com.mz3co.fleet.admin.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mz3co.fleet.admin.httpModel.HttpCodeLibrary;
import com.mz3co.fleet.admin.httpModel.HttpCodeLibraryCombox;
import com.mz3co.fleet.admin.service.CodeLibraryService;
import com.mz3co.fleet.admin.util.EasyuiTreeNode;
import com.mz3co.fleet.admin.util.FleetConst;
import com.mz3co.fleet.admin.util.SequenceGenerator;
import com.mz3co.fleet.dataaccess.dao.CodeLibraryMapper;
import com.mz3co.fleet.dataaccess.model.CodeLibrary;
import com.mz3co.fleet.dataaccess.model.CodeLibraryExample;
import com.mz3co.fleet.dataaccess.model.CodeLibraryExample.Criteria;

@Service
public class CodeLibraryServiceImpl implements CodeLibraryService{

	@Autowired
	private CodeLibraryMapper codeLibraryMapper;
	
	@Autowired
	public SequenceGenerator sequenceGenerator;
	
	@Override
	public List<HttpCodeLibrary> getTreegrid(String codePid) {
		CodeLibraryExample example=new CodeLibraryExample();
		Criteria criteria=example.createCriteria();
		List<CodeLibrary> codeList = new ArrayList<CodeLibrary>();
		if(!StringUtils.isEmpty(codePid))
			criteria.andCodePidEqualTo(new BigDecimal(codePid));
		else
			criteria.andCodePidIsNull();
		criteria.andCodeStatusNotEqualTo((short) 1); //閺堫亜鍨归梽銈囨畱
		example.setOrderByClause("seq");
		codeList=codeLibraryMapper.selectByExample(example); //codepid閻╊喖缍嶆稉瀣畱鐎涙劗娲拌ぐ锟�		
		String pText="";
		if(!StringUtils.isEmpty(codePid))
		{
			CodeLibrary pCode=codeLibraryMapper.selectByPrimaryKey(new BigDecimal(codePid));
			pText=pCode.getText();
		}
		
		List<HttpCodeLibrary> httpCodeList=new ArrayList<HttpCodeLibrary>();
		for(CodeLibrary code:codeList)
		{
			HttpCodeLibrary httpCode=new HttpCodeLibrary();
			BeanUtils.copyProperties(code, httpCode);
			httpCode.setpText(pText);
			httpCode.setIconCls(code.getIconcls());
			if(getSubCatalog(code.getCodeId()).size()>0)
			{
				httpCode.setState("closed");
			}
			httpCodeList.add(httpCode);
		}
		return httpCodeList;
	}
	
	public List<CodeLibrary> getSubCatalog(BigDecimal codePid)
	{
		CodeLibraryExample example=new CodeLibraryExample();
		Criteria criteria=example.createCriteria();
		List<CodeLibrary> codeList = new ArrayList<CodeLibrary>();
		if(codePid!=null)
			criteria.andCodePidEqualTo(codePid);
		else
			criteria.andCodePidIsNull();
		criteria.andCodeStatusNotEqualTo((short) 1);
		example.setOrderByClause("seq");
		codeList=codeLibraryMapper.selectByExample(example);
		
		return codeList;
	}
	


	@Override
	public List<EasyuiTreeNode> getTree(String id) {
		CodeLibraryExample example=new CodeLibraryExample();
		Criteria criteria=example.createCriteria();
		List<CodeLibrary> codeList = new ArrayList<CodeLibrary>();
		if(!StringUtils.isEmpty(id))
			criteria.andCodePidEqualTo(new BigDecimal(id));
		else
			criteria.andCodePidIsNull();
		criteria.andCodeStatusNotEqualTo((short) 1);
		example.setOrderByClause(" seq");
		codeList=codeLibraryMapper.selectByExample(example);
		
		List<EasyuiTreeNode> tree = new ArrayList<EasyuiTreeNode>();
		for(CodeLibrary code:codeList)
		{
			EasyuiTreeNode node=new EasyuiTreeNode();
			node.setId(code.getCodeId().toString());
			node.setText(code.getText());
			if(getSubCatalog(code.getCodeId()).size()>0)
				node.setState("closed");
			tree.add(node);
		}
		return tree;
	}

	@Override
	public CodeLibrary insert(HttpCodeLibrary httpCode) {
		CodeLibrary codeLib=new CodeLibrary();
		BeanUtils.copyProperties(httpCode,codeLib);
		codeLib.setIconcls(httpCode.getIconCls());
		String newIdStr=this.sequenceGenerator.nextRechargeOrderSeq("seq_code_library");
		Integer newId=Integer.parseInt(newIdStr)+1;
		codeLib.setCodeId(new BigDecimal(newId));
		codeLib.setCodeStatus((short) 0);
		int result = codeLibraryMapper.insert(codeLib);
		if (result == 1) {
			init_RESOURCES();
		}
		System.out.println();
		return codeLib;
	}

	@Override
	public void update(HttpCodeLibrary httpCode) {
		CodeLibrary codeLib=new CodeLibrary();
		BeanUtils.copyProperties(httpCode,codeLib);
		codeLib.setIconcls(httpCode.getIconCls());
		codeLib.setCodeStatus((short) 0);
		int result = codeLibraryMapper.updateByPrimaryKey(codeLib);	
		if (result == 1) {
			init_RESOURCES();
		}
	}

	@Override
	public void delete(HttpCodeLibrary httpCode) {
		CodeLibrary codeLib=new CodeLibrary();
		BeanUtils.copyProperties(httpCode,codeLib);
		codeLib.setCodeStatus((short) 1);
		int result = this.codeLibraryMapper.updateByPrimaryKeySelective(codeLib);
		if (result == 1) {
			init_RESOURCES();
		}
	}

	@Override
	public List<HttpCodeLibraryCombox> getCodeLibraryCombox(BigDecimal codePid) {
		return FleetConst.CODE_LIBRARY_MAP.get(codePid.intValue());
	}

	@Override
	public void init_RESOURCES() {
		CodeLibraryExample example=new CodeLibraryExample();
		Criteria criteria = example.createCriteria();
		short status = 0;
		criteria.andCodeStatusEqualTo(status);
		criteria.andCodePidIsNotNull();
		example.setOrderByClause("seq");
		List<CodeLibrary> codeLibraries = codeLibraryMapper.selectByExample(example);
		FleetConst.CODE_LIBRARY_MAP = new LinkedHashMap<Integer, List<HttpCodeLibraryCombox>>();
		HttpCodeLibraryCombox combox = null;
		List<HttpCodeLibraryCombox> listCombox = null;
		for (CodeLibrary library : codeLibraries) {
			combox = new HttpCodeLibraryCombox();
			BeanUtils.copyProperties(library, combox);
			if (!FleetConst.CODE_LIBRARY_MAP.containsKey(library.getCodePid().intValue())) {
				listCombox = new ArrayList<HttpCodeLibraryCombox>();
				FleetConst.CODE_LIBRARY_MAP.put(library.getCodePid().intValue(), listCombox);
			} else {
				listCombox = FleetConst.CODE_LIBRARY_MAP.get(library.getCodePid().intValue());
			}
			listCombox.add(combox);
		}
	}
	
	

}