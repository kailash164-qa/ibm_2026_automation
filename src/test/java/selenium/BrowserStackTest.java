package selenium;

import java.net.URL;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class BrowserStackTest {

    public static final String USERNAME = "kailash_52C49Z";
    public static final String ACCESS_KEY = "oLHNZCYxvB8mEkP9erDq";
    public static final String URL = "https://" + USERNAME + ":" + ACCESS_KEY + "@hub-cloud.browserstack.com/wd/hub";

    WebDriver driver;

    @Test
    @Parameters({"browser","os","os_version"})
    public void testGoogle(String browser,String os,String os_version) throws Exception {

        DesiredCapabilities caps = new DesiredCapabilities();

        caps.setCapability("browserName", browser);
        caps.setCapability("os", os);
        caps.setCapability("osVersion", os_version);

        driver = new RemoteWebDriver(new URL(URL), caps);

        driver.get("https://www.google.com");

        System.out.println(driver.getTitle());

        driver.quit();
    }
}