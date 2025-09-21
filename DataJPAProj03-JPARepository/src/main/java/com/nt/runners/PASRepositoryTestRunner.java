package com.nt.runners;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import com.nt.entity.StockInfo;
import com.nt.service.IStockMgmtService;

@Component
public class PASRepositoryTestRunner implements CommandLineRunner {
	@Autowired
	private IStockMgmtService  stockService;

	@Override
	public void run(String... args) throws Exception 
	{
		try 
		{
			String msg=stockService.removestockbyids(List.of(104,105));
			System.out.println(msg);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
