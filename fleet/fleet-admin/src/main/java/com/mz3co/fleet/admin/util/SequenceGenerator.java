package com.mz3co.fleet.admin.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.support.incrementer.OracleSequenceMaxValueIncrementer;
import org.springframework.stereotype.Service;


@Service
public class SequenceGenerator {
	@Autowired
	public OracleSequenceMaxValueIncrementer oracleSequenceMaxValueIncrementer;
 
	public String nextRechargeOrderSeq(String seqName){
		oracleSequenceMaxValueIncrementer.setIncrementerName(seqName);
		String currval = oracleSequenceMaxValueIncrementer.nextStringValue();
		return currval;
	}
}
