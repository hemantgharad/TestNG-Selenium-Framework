package tests;

import org.testng.annotations.Test;
import base.BaseTest;

public class ParallelLoginTest extends BaseTest {

    @Test
    public void test1() {
        getDriver().get("https://www.google.com");
        System.out.println("Test1 Thread: " + Thread.currentThread().getId());
    }

    @Test
    public void test2() {
        getDriver().get("https://www.amazon.in");
        System.out.println("Test2 Thread: " + Thread.currentThread().getId());
    }
}
