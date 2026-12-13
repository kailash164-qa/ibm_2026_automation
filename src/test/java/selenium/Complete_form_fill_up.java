package selenium;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Complete_form_fill_up {
	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.edge.driver",
				"C:\\Users\\kailash_bangad\\Downloads\\interviews\\seismic_automation\\drivers\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/automation-practice-form");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));

		Thread.sleep(2000);
		String parentID = driver.getWindowHandle();
		driver.findElement(By.id("firstName")).sendKeys("Sakshi");
		Thread.sleep(2000);
		driver.findElement(By.id("lastName")).sendKeys("Pallod");
		Thread.sleep(2000);
		driver.findElement(By.id("userEmail")).sendKeys("PallodSakshi@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[contains(@id,'gender-radio-2')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("userNumber")).sendKeys("9175441214");
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,100)");
		
		
		 driver.findElement(By.id("dateOfBirthInput")).click();
		 Thread.sleep(2000);
		
		WebElement date_cal = driver.findElement(By.xpath("//div[@class='react-datepicker__month-dropdown-container react-datepicker__month-dropdown-container--select']"));
		
		date_cal.click();
		Thread.sleep(2000);
		Select s=new Select(driver.findElement(By.xpath("//select[@class='react-datepicker__month-select']")));
		Thread.sleep(2000);
		s.selectByIndex(4);
		Thread.sleep(2000);
		WebElement year_cal = driver.findElement(By.xpath("//div[@class='react-datepicker__year-dropdown-container react-datepicker__year-dropdown-container--select']"));
		
		year_cal.click();
		Thread.sleep(2000);
		Select sel=new Select(driver.findElement(By.xpath("//select[@class='react-datepicker__year-select']")));
		Thread.sleep(2000);
		sel.selectByIndex(95);
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//div[@aria-label='Choose Saturday, May 13th, 1995']")).click();
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("//div//input[@id='subjectsInput']")).sendKeys("Software Testing");
		Thread.sleep(2000);

		js.executeScript("window.scrollBy(0,400)");

		driver.findElement(By.xpath("//div//input[@id='hobbies-checkbox-3']")).click();
		Thread.sleep(2000);

		driver.findElement(By.id("uploadPicture")).sendKeys(
				"C:\\Users\\kailash_bangad\\OneDrive - Persistent Systems Limited\\Documents\\kailash\\AzharShaikhAutomationQA.pdf");
		Thread.sleep(2000);
		driver.findElement(By.id("currentAddress")).sendKeys("Deccan FC Road!!");
		Thread.sleep(2000);

		// WebElement element = driver.findElement(By.xpath("//div[text()='Select
		// State']"));

		driver.findElement(By.tagName("body")).sendKeys(Keys.PAGE_UP);
		Thread.sleep(2000);
		driver.findElement(By.tagName("body")).sendKeys(Keys.PAGE_DOWN);
		Thread.sleep(2000);
//		JavascriptExecutor js=(JavascriptExecutor)driver;
//		js.executeScript("arguments[0].scrollIntoView", element);

		// element.click();

		// new Select(element).selectByVisibleText("")

		driver.findElement(By.xpath("//button[text()='Submit']")).click();
		Thread.sleep(2000);

		js.executeScript("window.scrollBy(0,400)");
		Thread.sleep(2000);
		
		Set<String> windowHandles = driver.getWindowHandles();
		
		for(String handle:windowHandles) {
			
			if (!parentID.equals(windowHandles)) {
				
				driver.switchTo().window(handle);
				
			}
			String text = driver.findElement(By.xpath("//div[text()='Thanks for submitting the form']")).getText();
			System.out.println(text);
			
			WebElement ele = driver.findElement(
					By.xpath("//div[@class='modal-footer']//button[@id='closeLargeModal']"));
				
			js.executeScript("arguments[0].scrollIntoView();", ele);
			
			
			
			
			
			driver.switchTo().defaultContent();
		
			
			
		
		}
		
		
	

		Thread.sleep(2000);

	}

}
