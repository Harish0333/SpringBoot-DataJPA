package com.nt.service;

import java.util.List;

import com.nt.entity.STOCKINFO;

public interface IStockMgmtService 
{
	public String Register(STOCKINFO info);
	public String RegisterStocks(List<STOCKINFO> list);
	public String CheckStockAvalibilty(int id);
	public long ShowsStockCount();
	public String DeleteById(int id); 
}
