package stepDefination;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchLaptopOnGoogleSearchStepDef {

	public static WebDriver driver;

	@Given("user is on Google homepage")
	public void user_is_on_google_homepage() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com");

	}

	@When("user enters {string} in search box")
	public void user_enters_in_search_box(String string) {

		driver.findElement(By.name("q")).sendKeys(string);
		
		
		

	}

	@When("clicks on search button")
	public void clicks_on_search_button() {

		driver.findElement(By.name("btnK")).click();

	}

	@Then("search results should be displayed")
	public void search_results_should_be_displayed() {
		System.out.println(driver.getTitle());
		driver.close();
	}

}
