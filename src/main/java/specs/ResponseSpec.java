package specs;


import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;

public class ResponseSpec {
	

	  public static ResponseSpecification resSpec() {
	        return new ResponseSpecBuilder()
	                .expectStatusCode(200)
	               // .expectResponseTime(lessThan(3000L))
	                .build();
	    }


}

