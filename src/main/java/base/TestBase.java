package base;

import org.testng.annotations.BeforeClass;

import io.restassured.RestAssured;

public class TestBase {
	

	 @BeforeClass
	    public void setUp() {
	        RestAssured.baseURI = "https://reqres.in"; // You can externalize using properties
	    }


}
