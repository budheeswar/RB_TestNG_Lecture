package com.rb.parameter;

import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class ParametersExample {
  @Parameters("AppName")
  @Test
  public void launchApp(@Optional("Amazon") String AppName) {
	  System.out.println("Launching APP : "+AppName);
  }
  @Parameters("AppName")
  @Test
  public void launchApp2(@Optional("Amazon") String AppName) {
	  System.out.println("Launching APP : "+AppName);
  }
//  @Test
//  public void launchFacebook() {
//	  System.out.println();
//  }
//  @Test
//  public void launchInstagram() {
//	  System.out.println("");
//  }
}
