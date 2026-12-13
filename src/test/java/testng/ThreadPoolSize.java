package testng;

import org.testng.annotations.Test;

public class ThreadPoolSize {

	@Test(threadPoolSize = 3, invocationCount = 6)
	public void testCaseWithThreadPool() {
	    // Code to be executed 10 times by 3 threads concurrently
	    System.out.println("Executing on thread: " + Thread.currentThread().getId());
	}

}
