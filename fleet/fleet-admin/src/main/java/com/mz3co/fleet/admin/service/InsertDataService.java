package com.mz3co.fleet.admin.service;

import java.io.IOException;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.mz3co.fleet.dataaccess.model.Container;



public interface InsertDataService {
	

	//public String insertData(MultipartFile clientFile,String tbName,Connection conn);
	public List<Container> insertData(MultipartFile clientFile,String tbName) throws IOException;

	//Connection getConnection() throws Exception;
}
