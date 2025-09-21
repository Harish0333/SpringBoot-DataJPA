package com.nt.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.entity.StockInfo;
import com.nt.repository.IStockInfoRepository;

@Service
public class StockMgmtServiceImpl implements IStockMgmtService {
	@Autowired
	private  IStockInfoRepository  stockRepo;

	@Override
	public String removestockbyids(List<Integer> ids) 
	{
		List<StockInfo> list=stockRepo.findAllById(ids);
		if(list.size()>0)
		{
			stockRepo.deleteAllByIdInBatch(ids);
			return list.size()+"No of records deleted";
		}
		return "No records are matched for deleted";
	}

}
