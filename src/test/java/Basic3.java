import java.util.List;
import static io.restassured.RestAssured.*;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Basic3 {

	public static void main(String[] args) {

		Response response = given()
                .baseUri("https://reqres.in")
        .when()
                .get("/api/users?page=2");

        JsonPath js = response.jsonPath();

        // Single value
        String firstName = js.getString("data[0].first_name");
        System.out.println("First Name: " + firstName);

        // List extraction
        List<String> emails = js.getList("data.email");
        System.out.println("Emails: " + emails);

        // Object extraction
        Object id = js.get("data[0].id");
        System.out.println("ID: " + id);

	}

}
