package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListeners implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("started......."+result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("passed......."+result.getName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Failed......."+result.getName());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("skipped......."+result.getName());
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println("onTestFailedButWithinSuccessPercentage......."+result.getName());
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		System.out.println("onTestFailedWithTimeout......."+result.getName());
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("onStart......."+context.getName());
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("onFinish......."+context.getName());
	}

}
