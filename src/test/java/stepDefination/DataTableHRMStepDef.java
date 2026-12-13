package stepDefination;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DataTableHRMStepDef {
	
	  WebDriver driver;
	    WebDriverWait wait;

	    @Given("user is on  login page")
	    public void user_is_on_login_page() {
	      
	        driver.get("https://opensource-demo.orangehrmlive.com/");
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

	    @When("user enters following credentials")
	    public void user_enters_following_credentials(DataTable dataTable) {

	        List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);

	        for (Map<String, String> row : data) {

	            String username = row.get("username");
	            String password = row.get("password");
	            String expectedStatus = row.get("status");

	            // Enter Username
	            WebElement userField = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.name("username")));
	            userField.clear();
	            userField.sendKeys(username);

	            // Enter Password
	            WebElement passField = driver.findElement(By.name("password"));
	            passField.clear();
	            passField.sendKeys(password);

	            // Click Login
	            driver.findElement(By.xpath("//button[@type='submit']")).click();

	            // 🔹 Validation
	            if (expectedStatus.equalsIgnoreCase("success")) {

	                wait.until(ExpectedConditions.urlContains("dashboard"));
	                boolean isDashboard = driver.getCurrentUrl().contains("dashboard");

	                if (isDashboard) {
	                    System.out.println(username + " -> Login SUCCESS");
	                    
	                    // Logout for next iteration
	                    wait.until(ExpectedConditions.elementToBeClickable(
	                        By.xpath("//span[@class='oxd-userdropdown-tab']"))).click();

	                    wait.until(ExpectedConditions.elementToBeClickable(
	                        By.xpath("//a[text()='Logout']"))).click();
	                }

	            } else {

	                wait.until(ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//p[text()='Invalid credentials']")));

	                System.out.println(username + " -> Login FAILED");
	            }
	        }
	    }
	
	
	
	
	
	
	@Then("login status should be validated")
    public void login_status_should_be_validated() {
       System.out.println(driver.getTitle());
    }
	
}