package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class GoogleLoginTest {

    private WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    @Test
    public void verifyGoogleHomePageTitle() {

        // Navigate to Google Search page
        driver.get("https://www.google.com");

        // Get page title
        String actualTitle = driver.getTitle();

        // Validate title
        Assert.assertEquals(
                actualTitle,
                "Google",
                "Google homepage title validation failed!"
        );

        System.out.println("Title validated successfully: " + actualTitle);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}