package chainging;

import org.testng.ITestContext;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class GetUser {

	@Test
	void test_getUser(ITestContext context) {
		int id = (int) context.getAttribute("user_id");
		
		String bearerToken = "00c4a4a68dca5a6f5498cade1a3e36c411be235c8a11ec4207a3496a37c07d0a";
		
		given()
			.headers("Authorization","Bearer "+bearerToken)
			.pathParam("id", id)
		.when()
			.get("https://gorest.co.in/public/v2/users/{id}")
		.then()
			.statusCode(200)
			.log().all();
	}
}
