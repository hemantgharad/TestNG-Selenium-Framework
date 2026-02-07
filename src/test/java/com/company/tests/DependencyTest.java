package com.company.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyTest {

    @Test
    public void loginTest() {
        System.out.println("Login Test");
        Assert.fail("Login failed intentionally");
    }

    @Test(dependsOnMethods = "loginTest")
    public void addToCartTest() {
        System.out.println("Add To Cart Test");
    }

    @Test(dependsOnMethods = "addToCartTest")
    public void paymentTest() {
        System.out.println("Payment Test");
    }

    @Test(dependsOnMethods = "paymentTest", alwaysRun = true)
    public void logoutTest() {
        System.out.println("Logout Test (Cleanup)");
    }
}
