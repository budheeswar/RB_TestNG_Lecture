package com.rb.dependsAttribute;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsMethodExample {
	@Test(dependsOnMethods = { "createBook" })
	public void getBook() {

		System.out.println("Book ID Received");
	}

	@Test
	public void createBook() {
		System.out.println("Book Created");
		Assert.assertTrue(false);
	}
}
