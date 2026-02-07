package com.company.tests;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class softAssertExample 
{
	@Test
	public void softAssertExample()
	{
		SoftAssert soft = new SoftAssert();
		
		System.out.println("Step 1");
		soft.assertEquals("Login", "Expected");
		
		System.out.println("step 2");
		soft.assertTrue(false);
		
		System.out.println("step 3- still executing");
		
		soft.assertAll();
	}
}
