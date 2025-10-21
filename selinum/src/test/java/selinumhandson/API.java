package selinumhandson;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class API {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	given()
    .when().get("/api/user/123")
    .then()
    .assertThat()
    .body("id", equalTo(123))
    .body("name", notNullValue())
    .body("email", matchesPattern(".+@.+\\..+"));
	}
}
public class ApiTest {
    public static void main(String[] args) {
        given()
            .header("Content-Type", "application/json")
            .body("{\"name\": \"Akash\", \"email\": \"akash@example.com\"}")
        .when()
            .post("https://api.example.com/users")
        .then()
            .statusCode(201)
            .body("name", equalTo("Akash"))
            .body("email", equalTo("akash@example.com"))
        	.jsonPath().getInt("id");
    }
}
