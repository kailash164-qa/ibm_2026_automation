package com.org.seismic_automation;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AppTest {

	static RemoteWebDriver driver = null;
	boolean status = false;

	public static void main(String[] args) throws MalformedURLException {
		new AppTest().test();
	}

	public void test() throws MalformedURLException {
		setUp();

		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

			// 1. Open Selenium Playground page
			driver.get("https://www.testmuai.com/selenium-playground/");

			// 2. Click Drag & Drop Sliders
			driver.findElement(By.linkText("Drag & Drop Sliders")).click();

			// 3. Locate slider (Default 15 slider)
			WebElement slider = driver.findElement(By.id("slider1"));

			// 4. Drag slider to 95 (80% of width)
			int width = slider.getSize().getWidth();
			int offset = (int) (width * 0.80);

			Actions actions = new Actions(driver);
			actions.dragAndDropBy(slider, offset, 0).perform();

			// 5. Re-locate element after slider update (fix stale element)
			WebElement updatedValue = wait.until(ExpectedConditions
					.refreshed(ExpectedConditions.visibilityOfElementLocated(By.id("range-primary"))));

			// 6. Wait until text becomes 95
			wait.until(ExpectedConditions.textToBePresentInElement(updatedValue, "95"));

			if (updatedValue.getText().equals("95")) {
				status = true;
				System.out.println("✅ Test Passed: Slider moved to 95");
			} else {
				System.out.println("❌ Test Failed: Slider value = " + updatedValue.getText());
			}

		} catch (Exception e) {
			System.out.println("❌ Error: " + e.getMessage());
		} finally {
			tearDown();
		}
	}

	private void setUp() throws MalformedURLException {

		ChromeOptions options = new ChromeOptions();

		// Mandatory top-level W3C capabilities
		options.setPlatformName("Windows 11");
		options.setBrowserVersion("latest");

		// ✅ LambdaTest capabilities MUST be nested inside LT:Options
		HashMap<String, Object> ltOptions = new HashMap<>();
		ltOptions.put("username", "kailashbangad13");
		ltOptions.put("accessKey", "LT_zzcYSkD0pC39dk0WThXINcOSiaPX6C15MZItTk9wehQVdzl");

		// Mandatory LT caps
		ltOptions.put("project", "Slider Project");
		ltOptions.put("build", "Slider Build 95");
		ltOptions.put("name", "Slider Test Case 95");
		ltOptions.put("w3c", true);
		ltOptions.put("selenium_version", "4.18.1");

		// ✅ Required for ChromeOptions on LambdaTest
		ltOptions.put("browserName", "Chrome");

		// Attach LT capabilities
		options.setCapability("LT:Options", ltOptions);

		// ✅ Correct Hub URL
		String hubURL = "https://kailashbangad13:LT_zzcYSkD0pC39dk0WThXINcOSiaPX6C15MZItTk9wehQVdzl@"
				+ "hub.lambdatest.com/wd/hub";

		// ✅ VERY IMPORTANT: assign to class-level driver
		driver = new RemoteWebDriver(new URL(hubURL), options);
	}

	private void tearDown() {
		if (driver != null) {
			((JavascriptExecutor) driver).executeScript("lambda-status=" + status);
			driver.quit();
		}
	}
}