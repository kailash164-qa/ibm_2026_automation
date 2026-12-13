package api_testcases;

import static io.restassured.RestAssured.given;

import org.json.JSONObject;

import io.restassured.path.json.JsonPath;

public class UsingPojoHandlePayload {

	@org.testng.annotations.Test(description = "post request using jSONObject")
	public void postCallUsingJSONObject() {

		UsingPOJO map = new UsingPOJO();
		map.setName("kumar");
		map.setJob("Web Devloper");

		System.out.println("printing map:" + map);
		System.out.println("using to string" + map.toString());

		String resp = given().header("content-type", "application/json").body(map).when()
				.post("https://reqres.in/api/users").then().statusCode(201).log().all().extract().asPrettyString();

		System.out.println("printing respomse:" + resp);
		JsonPath js = new JsonPath(resp);

		System.out.println(js.getString("job"));

		int id = js.getInt("id");
		System.out.println(id);

		System.out.println(js.getString("name"));

	}
}
