package com.nt.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.nt.entity.StockInfo;

public interface IStockMgmtService {
   public String removestockbyids(List<Integer>ids);
   }
