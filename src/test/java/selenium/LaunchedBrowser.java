package selenium;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class LaunchedBrowser {
	// instance variable
	public static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {

		String browser = "edge";

		if (browser.equals("chrome")) {

			// launch browser
			driver = new ChromeDriver();
		}

		else if (browser.equals("edge")) {
			System.setProperty("webdriver.edge.driver",
					"C:\\Users\\kailash_bangad\\Downloads\\interviews\\seismic_automation\\drivers\\msedgedriver.exe");
			driver = new EdgeDriver();

		} else if (browser.equals("firefox")) {

			driver = new FirefoxDriver();

		}

		else if (browser.equals("safari")) {

			driver = new SafariDriver();

		}

		else {
			System.out.println("No Browser Selected");
		}
		driver.manage().deleteAllCookies();

		/*
		 * Implicit wait in Selenium is a global wait applied to all web elements
		 * Implicit Wait is used to tell Selenium WebDriver to wait for a certain amount
		 * of time before throwing NoSuchElementException.if an element is not found.”
		 * 
		 * If the element is found before the given time, Selenium proceeds immediately.
		 */
		// driver.manage().deleteCookieNamed("cookieName");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://www.google.com/");
		driver.manage().window().maximize();

		Thread.sleep(4000);

		// driver.manage().window().fullscreen();
//		Thread.sleep(4000);
//		driver.manage().window().minimize();
//		Thread.sleep(4000);
//		driver.manage().window().maximize();
//		Thread.sleep(2000);
//		
		// getURL
//
//		String currentUrl = driver.getCurrentUrl();
//
//		System.out.println("URL:" + currentUrl);

		// get page title

		// System.out.println(driver.getTitle());

		// get page source

		// System.out.println(driver.getPageSource());

//		driver.navigate().to("https://www.opencart.com/index.php?route=cms/demo");
//		Thread.sleep(2000);
//		
//		driver.navigate().back();
//		Thread.sleep(2000);
//		driver.navigate().forward();
//		Thread.sleep(2000);
//
//		driver.navigate().refresh();
//		Thread.sleep(2000);

		// get browser window size

//		Dimension size = driver.manage().window().getSize();
//		
//		System.out.println(size.getHeight());
//		System.out.println(size.getWidth());

		// set browser windown size

//		Dimension d=new Dimension(600, 550);
//		driver.manage().window().setSize(d);

		// Get Browser Window Position

//		Point position = driver.manage().window().getPosition();
//		System.out.println("pointX:"+position.getX());
//		System.out.println("pointY:"+position.getY());

//		Point p = new Point(200,100);
//
//		driver.manage().window().setPosition(p);

		List<WebElement> elements = driver.findElements(By.tagName("a"));

		System.out.println("All Links size:"+elements.size());

		for (int i = 0; i < elements.size(); i++) {

			String text = elements.get(i).getText();

			System.out.println(text);

		}
		
		System.out.println("Using For-Each Loop: ");
		
		for(WebElement ele:elements) {
			
			System.out.println(ele.getText());
			
		}

		Thread.sleep(6000);
		driver.quit();

	}

}

