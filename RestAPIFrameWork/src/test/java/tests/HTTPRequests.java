package tests;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import org.testng.annotations.Test;
import io.restassured.path.json.JsonPath;



public class HTTPRequests {

	String id;
	@Test(priority = -1)
	public void getUser() {
		given()
		
		.when()
			.get("https://reqres.in/api/users?page=2")
		.then()	
			.statusCode(200)
			.body("page", equalTo(2))
			.body("per_page", equalTo(6))
			.body("data.id[0]", equalTo(7))
			.body("data.first_name[0]", equalTo("Michael"))
			.log().all();
			
	}
	
	@Test
	public void createUser() {
		HashMap data = new HashMap();
		data.put("name", "Apple MacBook Pro 16");
	//	data.put("job", "QA Engineer");
		
		id = 	given()
			.contentType("application/json")
			.body(data)
		
		.when()
			.post("https://api.restful-api.dev/objects")
			.jsonPath().getString("id");
			
			
			
//		.then()
//			.statusCode(200)
//			.log().all();
	}
	@Test(priority = 1)
	public void updateUser() {
		
		HashMap data = new HashMap();
		data.put("name", "Apple MacBook Pro 18");
		
		
		given()
				.contentType("application/json")
				.body(data)
				
				.when()
			.put("https://api.restful-api.dev/objects/"+id)
			
				.then()
					.statusCode(200)
					.log().all();
	}
	
}
