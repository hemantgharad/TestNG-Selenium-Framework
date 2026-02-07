package com.company.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionTest 
{
	@Test
	public void hardAssretExample()
	{
		System.out.println("step 1");
		Assert.assertEquals("Login", "Dashboard");
		
		System.out.println("step 2");
		Assert.assertTrue(true);
		
		System.out.println("Test 3 - Test Completed");
	}
}
