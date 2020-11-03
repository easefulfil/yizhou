package com.mz3co.fleet.admin.util;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 * @author wzw
 */
public class PageBean<T> {

	private int pageNow = 1; // 需要显示的页码
	private int totalPages = 1; // 总页数
	private int pageSize = 10; // 每页记录数
	private int totalRecords = 0; // 总记录数
	private Boolean havePrePage = false; // 是否有上一页
	private Boolean haveNextPage = false; // 是否有下一页
	private String salesAmount;
	private int ticketid;
	
	private T searchData;

	private List<T> pageDatas = new ArrayList<T>();

	public int getPageNow() {
		return pageNow;
	}

	public void setPageNow(int pageNow) {
		this.pageNow = pageNow;
	}

	public int getTotalPages() {
		return totalPages;
	}

	public void setTotalPages(int totalPages) {
		this.totalPages = totalPages;
	}

	public int getPageSize() {
		return pageSize;
	}

	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}

	public int getTotalRecords() {
		return totalRecords;
	}

	public void setTotalRecords(int totalRecords) {
		this.totalRecords = totalRecords;
	}

	public boolean getHavePrePage() {
		if (pageNow == 1 || totalPages == 1) {
			havePrePage = false;
		} else {
			havePrePage = true;
		}
		return havePrePage;
	}

	public boolean getHaveNextPage() {
		if (pageNow == totalPages) {
			haveNextPage = false;
		} else {
			haveNextPage = true;
		}
		return haveNextPage;
	}

	public void setHavePrePage(Boolean havePrePage) {
		this.havePrePage = havePrePage;
	}

	public void setHaveNextPage(Boolean haveNextPage) {
		this.haveNextPage = haveNextPage;
	}

	public T getSearchData() {
		return searchData;
	}

	public void setSearchData(T searchData) {
		this.searchData = searchData;
	}

	public List<T> getPageDatas() {
		return pageDatas;
	}

	public void setPageDatas(List<T> pageDatas) {
		this.pageDatas = pageDatas;
	}

	public String getSalesAmount() {
		return salesAmount;
	}

	public void setSalesAmount(String salesAmount) {
		this.salesAmount = salesAmount;
	}

	public int getTicketid() {
		return ticketid;
	}

	public void setTicketid(int ticketid) {
		this.ticketid = ticketid;
	}

}
