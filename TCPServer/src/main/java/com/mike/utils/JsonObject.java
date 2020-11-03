package com.mike.utils;

import java.util.Map;

public class JsonObject {
	Map<String,String> header;
	Map<String,String> body;
	
	public String getCmd(){
		return header.get("cmd");
	}
	
	
	public Map<String, String> getHeader() {
		return header;
	}
	
	public Map<String, String> getBody() {
		return body;
	}
	public void setBody(Map<String, String> body) {
		this.body = body;
	}
	public JsonObject(Map<String, String> header, Map<String, String> body) {
		super();
		this.header = header;
		this.body = body;
	}
	public JsonObject() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "JsonObject [header=" + header + ", body=" + body + "]";
	}


	public void setHeader(Map<String, String> header) {
		this.header = header;
	}

	
}
