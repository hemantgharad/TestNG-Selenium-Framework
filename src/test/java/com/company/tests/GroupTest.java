package com.company.tests;

import org.testng.annotations.Test;

public class GroupTest 
{
	@Test(groups = "smoke")
	public void loginTest()
	{
		System.out.println("Login Test - SMOKE");
	}
	
	@Test(groups = "smoke")
	public void logoutTest()
	{
		System.out.println("Logout Test - SMOKE");
	}
	
	@Test(groups = "sanity")
	public void addToCartTest()
	{
    	System.out.println("Add To Cart - SANITY");
	}
	
	@Test(groups = "regression")
	public void paymentTest()
	{
		System.out.println("Payment - REGRESSION");
	}
	
	@Test(groups = {"smoke","regression"})
	public void searchTest()
	{
		System.out.println("Search - SMOKE + REGRESSION");
	}
	
}
