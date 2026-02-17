package com.rb.groups;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class GroupsExample {
	@Test(groups="smoke",enabled=false)
	public void test1() {
		System.out.println("TEST1");
	}
	@Ignore
	@Test(groups="sanity")
	public void test2() {
		System.out.println("TEST2");
	}
	@Test(groups="smoke")
	public void test3() {
		System.out.println("TEST3");
	}
	@Test(groups="regression")
	public void test4() {
		System.out.println("TEST4");
	}
	@Test(groups="sanity")
	public void test5() {
		System.out.println("TEST5");
	}
	@Test
	public void test6() {
		System.out.println("TEST6");
	}
	@Test
	public void test7() {
		System.out.println("TEST7");
	}
}
