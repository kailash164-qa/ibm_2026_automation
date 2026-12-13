package stepDefination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OrangeHRM {
	
	public static WebDriver driver;
	@Given("user is on OrangeHRM login page")
	public void user_is_on_orange_hrm_login_page() {
	   
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	@When("user enters username {string}")
	public void user_enters_username(String un) {
	  driver.findElement(By.name("username")).sendKeys(un);
	}
	@When("user enters password {string}")
	public void user_enters_password(String pwd) {
		 driver.findElement(By.name("password")).sendKeys(pwd);
	 
	}
	@When("user clicks on login button")
	public void user_clicks_on_login_button() {
	  driver.findElement(By.xpath("//button[text()=' Login ']")).click();
	}
	@Then("login status should be {string}")
	public void login_status_should_be(String status) throws InterruptedException {

        Thread.sleep(2000); // Better to use WebDriverWait in real projects

        if (status.equalsIgnoreCase("success")) {
            boolean dashboard = driver.getCurrentUrl().contains("dashboard");
            if (dashboard) {
                System.out.println("Login Successful");
            } else {
                System.out.println("Login Failed");
            }
        } else if (status.equalsIgnoreCase("failure")) {
            boolean error = driver.findElements(By.xpath("//p[text()='Invalid credentials']")).size() > 0;
            if (error) {
                System.out.println("Error message displayed");
            } else {
                System.out.println("Unexpected behavior");
            }
        }

        driver.quit();
	   
	}


}
