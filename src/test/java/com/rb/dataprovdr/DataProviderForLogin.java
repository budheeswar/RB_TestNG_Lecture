package com.rb.dataprovdr;

import org.testng.annotations.DataProvider;

public class DataProviderForLogin {

	@DataProvider(name = "LoginData")
	public Object[][] dataProvider() {

		return new Object[][] { { "student", "Password123" }, { "Raj", "Raj@123" }, { "Deva", "Deva@12345" } };

	}

}
