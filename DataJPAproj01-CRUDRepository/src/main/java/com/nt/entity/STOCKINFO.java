package com.nt.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="STOCKINFO_TAB")
@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor

public class STOCKINFO 
{
	@Id
	@Column(name="STOCK_ID")
	//@GeneratedValue(strategy=GenerationType.AUTO)
	@GeneratedValue(generator ="gen1",strategy=GenerationType.SEQUENCE)
	@SequenceGenerator(name="gen1",initialValue = 100,allocationSize = 1,sequenceName = "STOCK_SEQ")
	private Integer stockid;
	
	@NonNull
	@Column(name="STOCK_NAME",length = 20)
	private String stockname;
	
	@Column(name="STOCK_TYPE",length = 20)
	@NonNull
	private String stocktype;
	
	@NonNull
	@Column(name="EXCAHNGE_Name",length = 20)
	private String exchangename;
	@NonNull
	@Column(name="COMPANY",length = 20)
	private String company;
	@NonNull
	@Column(name="PRICE")
	private Double price;
	@NonNull
	@Column(name="AVAILABLE_UNITS")
	private Double availableunits;

}
