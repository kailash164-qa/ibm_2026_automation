package api_testcases;

import static io.restassured.RestAssured.given;

import org.json.JSONObject;

import io.restassured.path.json.JsonPath;

public class UsingJSONObjectPayload {

	@org.testng.annotations.Test(description = "post request using jSONObject")
	public void postCallUsingJSONObject() {

		JSONObject map = new JSONObject();
		map.put("name", "kailash");
		map.put("job", "QA");

		System.out.println("printing map:" + map);
		System.out.println("using to string" + map.toString());

		String resp = given().header("content-type", "application/json").body(map.toString()).when()
				.post("https://reqres.in/api/users").then().statusCode(201).log().all().extract().asPrettyString();

		System.out.println("printing respomse:" + resp);
		JsonPath js = new JsonPath(resp);

		int id = js.getInt("id");
		System.out.println(id);

		//given().when().get("https://reqres.in/api/users/" + id).then().statusCode(200).and().log().all();

	}

}
