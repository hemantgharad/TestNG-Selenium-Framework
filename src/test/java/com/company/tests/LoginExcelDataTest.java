package com.company.tests;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import utils.ExcelUtils;

public class LoginExcelDataTest 
{
	@DataProvider(name = "excelLoginData")
	public Object[][] getData() throws Exception {

	    String excelPath = System.getProperty("user.dir")
	            + "/testdata/TestData.xlsx";

	    return ExcelUtils.getExcelData(excelPath, "Login");
	}


@Test(dataProvider = "excelLoginData", groups = "regression")
public void loginTest(String username, String password) {
    System.out.println("Login with: " + username + " | " + password);
}
}
