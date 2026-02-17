package com.rb.dataprovdr;

import java.io.IOException;

import org.testng.annotations.DataProvider;

import com.rb.util.ExcelUtil;

public class ExcelDataProvider {
	
	@DataProvider(name="excelDataProvider")
	public Object[][] getExcelData() throws IOException{
		
		String path = System.getProperty("user.dir")+"/src/test/resources/testData/TestData.xlsx";
		Object[][] data = ExcelUtil.getExcelData(path, "LoginData");
		
		return data;
		
	}

}
