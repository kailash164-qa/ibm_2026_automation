package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class AllAnnotationsDemo {

    WebDriver driver;

    // Runs only once before entire suite
    @BeforeSuite
    public void beforeSuite() {

        System.out.println("Connect with Database");
    }

    // Runs before <test> tag in testng.xml
    @BeforeTest
    public void beforeTest() {

        System.out.println("Initialize Test Environment");
    }

    // Runs once before class
    @BeforeClass
    public void beforeClass() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        System.out.println("Browser Launched");
    }

    // Runs before every test method
    @BeforeMethod
    public void beforeMethod() {

        driver.get("https://opensource-demo.orangehrmlive.com/");

        System.out.println("Login to Application");
    }

    // Test Case 1
    @org.testng.annotations.Test(priority = 1)
    public void verifyTitle() {

        System.out.println("Verify Page Title");
    }

    // Test Case 2
    @org.testng.annotations.Test(priority = 2)
    public void verifyLogo() {

        System.out.println("Verify Logo");
    }

    // Runs after every test method
    @AfterMethod
    public void afterMethod() {

        System.out.println("Logout from Application");
    }

    // Runs once after class
    @AfterClass
    public void afterClass() {

        driver.quit();

        System.out.println("Close Browser");
    }

    // Runs after <test> execution
    @AfterTest
    public void afterTest() {

        System.out.println("Delete Temporary Files");
    }

    // Runs once after entire suite
    @AfterSuite
    public void afterSuite() {

        System.out.println("Disconnect DB & Generate Report");
    }
}
