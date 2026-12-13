package testng;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import listeners.MyListeners;




//@Listeners(MyListeners.class)
public class Demo2 {

	@Test(priority = 1)
	public void passedTestcaseSuccessfully1() {
		System.out.println("testcase pass- 1");
	}

	@Test(priority = 5)
	public void passedTestcaseSuccessfully2() {
		System.out.println("testcase pass- 2");
	}

	@Test(priority = 2,enabled  = true)
	public void forceFullyFailedTestcase() {

		Assert.assertTrue(false);
		System.out.println("testcase failed- 3");
	}

	@Test(priority = 3,enabled = true, timeOut = 1000)
	public void failedDueToTimeouts() {

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Failed-Timeout Issue- 4");
	}

	@Test(priority = 4,dependsOnMethods = { "failedDueToTimeouts" })
	public void skippedTestCaseChecking() {

		System.out.println("skipping the testcase  5");
	}

}
