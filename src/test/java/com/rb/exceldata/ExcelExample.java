package com.rb.exceldata;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.rb.dataprovdr.ExcelDataProvider;
import com.rb.listeners.MyListener;



@Listeners(MyListener.class)
public class ExcelExample {
	@Test(dataProvider = "excelDataProvider", dataProviderClass = ExcelDataProvider.class)
	public void testExcelData(String username, String password) {
		/*
		 * STEP1 -- Create Testdata excel in test resources folder STEP2 -- Create Excel
		 * Util class to get excel data from test data excel STEP3 -- Create Data
		 * provider by giving filepath and sheetname using Excel Util class STEP4 --
		 * create EXCEL test and using Data prpvider
		 * 
		 * 
		 */
		System.out.println("UserName :" + username);
		System.out.println("Password " + password);
	}
}
