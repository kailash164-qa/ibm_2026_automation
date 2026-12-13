
package testng;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class HandleSVG {

	public WebDriver driver;
	public Properties prop;
	public WebDriverWait wait;
	public String url;

	// SVG Element
	@FindBy(xpath = "(//*[name()='svg'])[2]")
	private WebElement facebook_svg_ele;

	// Click on Facebook SVG
	public void clickOnFBSVG() {

		wait.until(ExpectedConditions.visibilityOf(facebook_svg_ele));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", facebook_svg_ele);

		wait.until(ExpectedConditions.elementToBeClickable(facebook_svg_ele)).click();
	}

	@BeforeMethod
	public void setUp() {

		System.out.println("Test Execution Starts..");
	}

	@Test(testName = "Handle SVG Element-Tc01", description = "Using xpath=//*[name()='svg']", priority = 1, enabled = true, groups = "smoke")
	@Parameters("browser")
	public void handleSVG(String browser) throws IOException {

		// Read Properties File
		File file = new File(System.getProperty("user.dir") + File.separator + "src" + File.separator + "test"
				+ File.separator + "java" + File.separator + "testng" + File.separator + "config.properties");

		prop = new Properties();

		try (FileInputStream fis = new FileInputStream(file)) {
			prop.load(fis);
		}

		url = prop.getProperty("url");

		System.out.println("Reading properties file Key-URL: " + url);
		System.out.println("Browser Name: " + browser);

		// Browser Initialization
		if (browser.equalsIgnoreCase("chrome")) {

			driver = new ChromeDriver();

			driver.manage().window().maximize();

			// Explicit Wait
			wait = new WebDriverWait(driver, Duration.ofSeconds(Long.parseLong(prop.getProperty("timeUnits"))));

			// Initialize PageFactory AFTER driver creation
			PageFactory.initElements(driver, this);

			driver.get(url);

			// SVG Element Handling
			clickOnFBSVG();

		} else {

			System.out.println("Invalid Browser!!");
		}
	}

	@AfterMethod
	public void tearDown() throws InterruptedException {

		System.out.println("Test Execution end....");

		Thread.sleep(2000);
		driver.quit();

	}
}
