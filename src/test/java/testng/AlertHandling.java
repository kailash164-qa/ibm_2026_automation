package testng;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.AlertUtils;

public class AlertHandling extends BaseTest {
	
	@Test
	public void alertHandling() throws InterruptedException {
		
		
		driver.findElement(By.id("promtButton")).click();
		Thread.sleep(2000);
		System.out.println(AlertUtils.getAlertText(driver));
		
		
		Thread.sleep(2000);
		AlertUtils.sendKeysToAlert(driver, "kailash");
		Thread.sleep(3000);
		AlertUtils.acceptAlert(driver);
		
		Thread.sleep(4000);
		
	}

}
