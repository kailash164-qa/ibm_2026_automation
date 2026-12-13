import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import files.Payload;

public class Basic {

	public static void main(String[] args) {


		RestAssured.baseURI="https://rahulshettyacademy.com";

		Response response = given().queryParam("key", "qaclick123").header("Content-Type","application/json")
				.body(Payload.Addplace()).when().post("maps/api/place/add/json").then()
				.assertThat().statusCode(200).body("scope", equalTo("APP"))
				.header("Server", "Apache/2.4.52 (Ubuntu)").extract().response();

		response.path("status"	);

		//System.out.println(response);

	}

}
