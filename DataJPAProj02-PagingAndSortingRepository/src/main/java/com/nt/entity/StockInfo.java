package com.nt.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="STOCKINFO_TAB")
@Data
@AllArgsConstructor
//@NoArgsConstructor
@RequiredArgsConstructor
public class StockInfo {
	@Id
	@Column(name="STOCK_ID")
	//@GeneratedValue(strategy = GenerationType.AUTO)
	@SequenceGenerator(name="gen1",sequenceName = "STOCK_SEQ",initialValue = 1000,allocationSize =1 )	
	@GeneratedValue(generator = "gen1",strategy = GenerationType.SEQUENCE)
	private Integer stockId;
	@NonNull
	@Column(name="STOCK_NAME",length = 20)
	private   String  stockName;
	@Column(name="STOCK_TYPE",length = 20)
	@NonNull
	private String  stockType;
	@Column(name="EXCHANGE_NAME",length = 20)
	@NonNull
	private   String  exchangeName;
	@Column(name="COMPANY",length = 20)
	@NonNull
	private   String   company;
	@Column(name="PRICE")
	@NonNull
	private    Double  price;
	@Column(name="AVAILABLE_UNITS")
	@Transient
	@NonNull
	private    Double   avaialbeUnits;
	
	public  StockInfo() {
		System.out.println("StockInfo:: 0-param constructor");
	}
}
