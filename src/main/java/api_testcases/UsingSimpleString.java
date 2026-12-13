package api_testcases;

import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.testng.annotations.Test;

public class UsingSimpleString {
	
	@Test(description = "post request using simple string")
	public void postCallUsingHashMap() {

		
		given().header("content-type", "application/json").body("{\r\n"
				+ "  \"name\": \"kapil sharma2\",\r\n"
				+ "  \"job\": \"comedian2\"\r\n"
				+ "}").when().post("https://reqres.in/api/users").then()
				.statusCode(201).log().all();

	}

}
