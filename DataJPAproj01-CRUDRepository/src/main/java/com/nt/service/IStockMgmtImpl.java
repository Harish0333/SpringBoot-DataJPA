package com.nt.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.Respository.IStockDetailsRespository;
import com.nt.entity.STOCKINFO;

@Service("stockmgmtservice")
public class IStockMgmtImpl implements IStockMgmtService 
{
	@Autowired
	private IStockDetailsRespository stockrepo;

	@Override
	public String Register(STOCKINFO info) 
	{
		int idval =stockrepo.save(info).getStockid();
		return "Object is asaved with ID value :"+idval;
	}

	@Override
	public String RegisterStocks(List<STOCKINFO> list) 
	{
		stockrepo.saveAll(list);
		return list.size()+" No of Records are inserted.";
	}

	@Override
	public String CheckStockAvalibilty(int id) 
	{
		return stockrepo.existsById(id)?id+" Stock available":id+" Stock not available";
		
	}

	@Override
	public long ShowsStockCount() 
	{
		long c=stockrepo.count();
		return c;
	}

	@Override
	public String DeleteById(int id) {
		Optional<STOCKINFO> opt=stockrepo.findById(id);
		if(opt.isPresent())
		{
			stockrepo.deleteById(id);
			return id+"record id deleted";
		}
		return "Record is not deleted";
	}

}
