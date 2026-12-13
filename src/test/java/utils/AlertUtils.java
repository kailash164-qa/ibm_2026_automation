package utils;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertUtils {

    private static final int TIMEOUT = 10;

    // Wait + Switch to Alert
    public static Alert waitForAlert(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT));
        return wait.until(ExpectedConditions.alertIsPresent());
    }

    // Get Alert Text
    public static String getAlertText(WebDriver driver) {
        try {
            Alert alert = waitForAlert(driver);
            return alert.getText();
        } catch (NoAlertPresentException e) {
            return "No Alert Present";
        }
    }

    // Accept Alert
    public static void acceptAlert(WebDriver driver) {
        try {
            waitForAlert(driver).accept();
        } catch (Exception e) {
            System.out.println("Unable to accept alert: " + e.getMessage());
        }
    }

    // Dismiss Alert
    public static void dismissAlert(WebDriver driver) {
        try {
            waitForAlert(driver).dismiss();
        } catch (Exception e) {
            System.out.println("Unable to dismiss alert: " + e.getMessage());
        }
    }

    // Send Keys (Only for Prompt Alert)
    public static void sendKeysToAlert(WebDriver driver, String text) {
        try {
            Alert alert = waitForAlert(driver);
            alert.sendKeys(text);
            alert.accept();
        } catch (Exception e) {
            System.out.println("Not a prompt alert OR unable to send keys: " + e.getMessage());
        }
    }
}