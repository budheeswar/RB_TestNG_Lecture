package com.rb.dataprovdr;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginWithMultiUsers {
  @Test(dataProvider ="LoginData")
  public void LoginTheApplication(String Username, String Password) {
	  System.out.println("Login with username "+Username);
	  System.out.println("Login With Password "+Password);
	  
  }
  /*
   *  Pavan Pass1
   *  Rajesh Pass2
   *  Mahesh Mahe@123
   *  
   * 
   */
  
  @DataProvider(name="LoginData")
  public Object[][] dataProvider() {
	  
	  return new Object[][] {
		  {"Mahesh","Mahi@123"},
		  {"Raj","Raj@123"},
		  {"Deva","Deva@12345"}
	  };
	  
  }
}
