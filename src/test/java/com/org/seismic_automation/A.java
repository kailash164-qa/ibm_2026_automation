package com.org.seismic_automation;

import java.net.URL;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class A {

    public static RemoteWebDriver driver;

    String username = "kailashbangad13";
    String accessKey = "LT_zzcYSkD0pC39dk0WThXINcOSiaPX6C15MZItTk9wehQVdzl";

    String hubURL = "https://" + username + ":" + accessKey +
            "@hub.lambdatest.com/wd/hub";

    @BeforeClass
    public void setup() throws Exception {

        ChromeOptions options = new ChromeOptions();
        options.setPlatformName("Windows 11");
        options.setBrowserVersion("latest");

        HashMap<String, Object> ltOptions = new HashMap<>();
        ltOptions.put("username", username);
        ltOptions.put("accessKey", accessKey);
        ltOptions.put("project", "Slider Project");
        ltOptions.put("build", "Slider Build TestNG");
        ltOptions.put("name", "Slider 95 Test");
        ltOptions.put("browserName", "Chrome");
      

        options.setCapability("LT:Options", ltOptions);

        driver = new RemoteWebDriver(new URL(hubURL), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void sliderTo95() throws Exception {

        driver.get("https://www.testmuai.com/selenium-playground/");

        driver.findElement(By.linkText("Drag & Drop Sliders")).click();

        WebElement slider = driver.findElement(By.id("slider1"));

        // ✅ Move slider using JavaScript – most stable method on cloud
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = 95; arguments[0].dispatchEvent(new Event('change'));",
                slider
        );

        // ✅ Poll DOM until value becomes 95
        String value = "";
        for (int i = 0; i < 20; i++) {
            value = driver.findElement(By.id("range-primary")).getText();
            if (value.equals("95")) break;
            Thread.sleep(500);
        }

        System.out.println("Slider Value: " + value);
        Assert.assertEquals(value, "95", "Slider did not reach 95!");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            ((JavascriptExecutor) driver)
                    .executeScript("lambda-status=" + (true));
            driver.quit();
        }
    }
}

