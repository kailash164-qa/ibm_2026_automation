package stepDefination;

import org.openqa.selenium.By;

import base.BaseTestCucumber;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class GoogleStepDefination extends BaseTestCucumber {

	@Given("user is on Google page")
	public void openGoogle() {

		driver.get("https://www.google.com");
	}

	@When("user enters {string}")
	public void user_enters(String item) {
		driver.findElement(By.name("q")).sendKeys(item);
	}

	@Then("results should be displayed")
	public void results_should_be_displayed() {
		System.out.println("URL->" + driver.getCurrentUrl());
	}

	@Then("validate the Google page Title")
	public void validate_the_google_page_title() throws InterruptedException {
		System.out.println("title->" + driver.getTitle());
		Thread.sleep(2000);

	}

}
