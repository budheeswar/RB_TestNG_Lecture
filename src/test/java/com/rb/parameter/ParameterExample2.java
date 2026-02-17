package com.rb.parameter;

import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterExample2 {
  @Parameters("AppName")
  @Test
  public void Environment(@Optional("NotDefined") String AppName) {
	  System.out.println("Environment"+ AppName);
  }
  @Parameters("AppName")
  @Test
  public void Environment2(@Optional("NotDefined") String AppName) {
	  System.out.println("Environment"+ AppName);
  }
  
  
}
