package selenium;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {
	
	/*
	 * How many ways to scroll in Selenium?
	 * 
	 * You can answer:
	 * 
	 * There are mainly 4 commonly used ways:
	 * 
	 * JavaScriptExecutor Actions Class sendKeys() using keyboard keys 
	 * Selenium 4 Wheel Actions
	 */
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		Thread.sleep(4000);
		
		WebElement element = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		if (element.isDisplayed()) {
			
			element.click();
			
		}
		Thread.sleep(2000);
		
		Select select = new Select(element);
//		select.selectByVisibleText("USD");
//		Thread.sleep(2000);
//		select.selectByIndex(1);
//		Thread.sleep(2000);
//		select.selectByValue("AED");
//		
//		Thread.sleep(2000);
//		
//		element.click();
		
		
		List<WebElement> options = select.getOptions();
		for(WebElement option:options) {
			
			System.out.println(option.getText());
			
		}
		
		
		
		
		
		
		//scroll the web element
		//JavascriptExecutor js = (JavascriptExecutor) driver;

//		js.executeScript("window.scrollBy(0,500)");
//		Thread.sleep(2000);
//		js.executeScript("window.scrollBy(0,-500)");
//		
//		Thread.sleep(2000);
//		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
//		Thread.sleep(2000);
//		js.executeScript("window.scrollTo(0,0)");
		//Thread.sleep(2000);
		//Handling Dropdowns
//		WebElement submit_button = driver.findElement(By.cssSelector("#submit-id-submit"));
//		
//		js.executeScript("arguments[0].scrollIntoView(true);", submit_button);
//		Thread.sleep(2000);
//		submit_button.click();
		
		
		Thread.sleep(4000);
		
		
	}

}
