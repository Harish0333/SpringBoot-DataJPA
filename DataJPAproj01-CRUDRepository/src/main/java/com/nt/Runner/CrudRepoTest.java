package com.nt.Runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.entity.STOCKINFO;
import com.nt.service.IStockMgmtService;

@Component
public class CrudRepoTest implements CommandLineRunner {
	@Autowired
	public IStockMgmtService stockservice;

	@Override
	public void run(String... args) throws Exception {
		/*
		 * try { STOCKINFO info=new
		 * STOCKINFO("Bajaj Electronics","Electronics","BSE","BAJAJ",560.35,2350000.0);
		 * String msg=stockservice.Register(info); System.out.println(msg); } catch
		 * (Exception e) { e.printStackTrace(); }
		 */

		/*
		 * try {
		 * 
		 * STOCKINFO info1=new
		 * STOCKINFO("TATA steel","Industries","NSE","TATA",960.5,350000.0); STOCKINFO
		 * info2=new
		 * STOCKINFO("Asian Paints","Furniture","BSE","Berger",680.35,850000.0);
		 * STOCKINFO info3=new
		 * STOCKINFO("Crompton","Electronics","BSE","Crompton",250.35,50000.0); String
		 * msg=stockservice.RegisterStocks(List.of(info1,info2,info3));
		 * System.out.println(msg);
		 * 
		 * } catch (Exception e) { e.printStackTrace(); }
		 * 
		 * try { String msg=stockservice.CheckStockAvalibilty(1011);
		 * System.err.println(msg); } catch (Exception e) { e.printStackTrace(); }
		 */
		
		/*
		 * try { System.out.println("Count of stocks :"+stockservice.ShowsStockCount());
		 * } catch (Exception e) { e.printStackTrace(); }
		 */
		try 
		{
			String msg=stockservice.DeleteById(100);
			System.out.println(msg);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
