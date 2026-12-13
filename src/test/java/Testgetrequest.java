import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class Testgetrequest {
	
	
	@Test
	
	public void tc01() {
        Response res = RestAssured.get("https://reqres.in/api/users/2");
        
        System.out.println("response code"+ res.getStatusCode());
        System.out.println("response body"+ res.getBody().asString());
        System.out.println("response time"+ res.getTime());
        System.out.println("response header"+res.getHeader("Content-Type"));
        
          int act = res.getStatusCode();
          int exp= 201;
          
          Assert.assertEquals(act, exp);
}
}