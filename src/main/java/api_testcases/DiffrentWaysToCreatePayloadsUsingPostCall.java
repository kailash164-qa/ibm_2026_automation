package api_testcases;

import static io.restassured.RestAssured.*;
import java.util.HashMap;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.annotations.Test;

public class DiffrentWaysToCreatePayloadsUsingPostCall {

	@Test(enabled = false, description = "post request using hashMap")
	public void postCallUsingHashMap() {

		HashMap<String, String> map = new HashMap<String, String>();
		map.put("name", "morpheus");
		map.put("job", "leader");

		given().header("content-type", "application/json").body(map).when().post("https://reqres.in/api/users").then()
				.statusCode(201).log().all();

	}

	
}
