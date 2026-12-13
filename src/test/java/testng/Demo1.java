package testng;

import org.testng.Assert;
import org.testng.annotations.Test;

import selenium.MyRetry;

public class Demo1 {

	@Test
	public void test1() {
		System.out.println("testcase pass 1");
	}
	
	
	@Test(enabled = true,retryAnalyzer = MyRetry.class)
	public void test2() {
	
		Assert.assertTrue(false);
		System.out.println("testcase  2");
	}
	
	@Test(enabled = true,retryAnalyzer = MyRetry.class)
	public void test3() {
		
		Assert.assertTrue(false);
		System.out.println("testcase  3");
	}
}
