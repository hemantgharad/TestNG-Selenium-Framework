package com.company.tests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class AnnotationTest 
{
	@BeforeSuite
	public void beforeSuite()
	{
		System.out.println("Before suite - DB Connection");
	}
	
	@BeforeClass
	public void beforeClass()
	{
		System.out.println("Before class - Launch Browser");
	}
	
	@BeforeMethod
	public void beforeMethod()
	{
		System.out.println("Before method - Login");
	}
	
	@Test
	public void test1()
	{
		System.out.println("Test case 1");
	}
	
	@Test
	public void test2()
	{
		System.out.println("Test case 2");
	}
	
	@AfterMethod
	public void afterMethod()
	{
		System.out.println("After Method - Logout");
	}
	
	@AfterClass
	public void afterClass()
	{
		System.out.println("After class - Close Browser");
	}
	
	@AfterSuite
	public void afterSuite()
	{
		System.out.println("After suite close - BD");
	}
}
