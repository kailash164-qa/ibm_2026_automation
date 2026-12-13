package lambdaTest;

import java.net.MalformedURLException;
import java.net.URL;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TC02 {

    public static String username = "kailashbangad13";
    public static String accesskey = "LT_BKclacywl2kkzePeSfzxzBSHuUNN4JjLBSV8IOPMvP3qcgU";
    static RemoteWebDriver driver = null;
   // String gridURL = "@hub.lambdatest.com/wd/hub";
    boolean status = false;

    public static void main(String[] args) {
        new TC02().test();
    }

    public void test() {
        setUp();

        try {
            // Step 1: Open the Selenium Playground page
            driver.get("https://www.testmuai.com/selenium-playground/");

            // Step 2: Click Drag & Drop Sliders
            driver.findElement(By.linkText("Drag & Drop Sliders")).click();

            // Step 3: Locate the slider with default value 15
            WebElement slider = driver.findElement(By.xpath("//input[@value='15']"));

            // Step 4: Drag slider to 95 using Actions
            Actions action = new Actions(driver);

            // Move slider → NOTE: slider movement offset may vary with screen resolution
            // Dragging roughly right by 200px will reach near 95
            action.dragAndDropBy(slider, 200, 0).perform();

            // Step 5: Validate slider value shows 95
            WebElement value = driver.findElement(By.id("range"));

            if (value.getText().equals("95")) {
                status = true;
            } else {
                System.out.println("Slider value is: " + value.getText());
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            tearDown();
        }
    }

    private void setUp() {
        DesiredCapabilities capabilities = new DesiredCapabilities();

        capabilities.setCapability("browserName", "chrome");
        capabilities.setCapability("version", "latest");
        capabilities.setCapability("platform", "Windows 11");
        capabilities.setCapability("build", "Slider-Scenario1");
        capabilities.setCapability("name", "Slider-Drag-Value-951");

        try {
            driver = new RemoteWebDriver(new URL("https://" + username + ":" + accesskey +"@hub.lambdatest.com/wd/hub"), capabilities);
        } catch (MalformedURLException e) {
            System.out.println("Invalid grid URL");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void tearDown() {
        if (driver != null) {
            ((JavascriptExecutor) driver).executeScript("lambda-status=" + status);
            driver.quit();
        }
    }
}
