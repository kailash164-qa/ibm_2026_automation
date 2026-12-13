package api_testcases;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.IOException;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class UsingJsonFile {
	@Test
	public static void usingJacksonApi_objectMapperReading()
			throws StreamReadException, DatabindException, IOException {
		System.out.println(System.getProperty("user.dir"));
		File file = new File(
				"C:\\Users\\Admin\\Desktop\\selenium_2026_practices\\RestAsssuredAPITesting-2026\\RestAsssuredAPITesting\\src\\main\\java\\api_testcases\\input.json");
		UsingPOJO value = new ObjectMapper().readValue(file, UsingPOJO.class);
		System.out.println(value.getJob());

		given().header("content-type", "application/json").body(value).when().post("https://reqres.in/api/users").then()
				.log().all();

	}

}
