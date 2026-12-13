package api_testcases;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class JsonSchemaValidation {

	@Test
	public void validateUserSchema() {

		given().header("content-type", "application/json")

				.when().get("https://reqres.in/api/users?page=2")

				.then().statusCode(200).body(matchesJsonSchemaInClasspath("api_testcases/UserSchema.json"));
	}
}