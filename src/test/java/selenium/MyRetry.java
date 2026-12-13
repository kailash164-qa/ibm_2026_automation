package selenium;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class MyRetry implements IRetryAnalyzer {

	int count = 0;
	int maxCount = 3;

	public boolean retry(ITestResult result) {
		if (!result.isSuccess()) {

			if (count < maxCount) {
				count++;
				return true;

			}

		}
		return false;

	}

}
