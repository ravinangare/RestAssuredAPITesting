package tests;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ParsingResponseBody {

	@Test
	public void ParsingResponseBodyTest() {
		
	Response res = given()
			.contentType(ContentType.JSON)
			
		.when()
			.get("https://reqres.in/api/users?page=2");
		Assert.assertEquals(res.getStatusCode(), 200);
		Assert.assertEquals(res.header("Content-Type"),"application/json; charset=utf-8");
			
		String first_name = res.jsonPath().get("data[0].first_name").toString();
		Assert.assertEquals(first_name,"Michael");
	}
	@Test
	public void ParsingResponseJsonOnject() {
		
	Response res = given()
			.contentType(ContentType.JSON)
			
		.when()
			.get("https://reqres.in/api/users?page=2");
		
	JSONObject jo = new JSONObject(res.toString());
	
	for(int i =0; i<jo.getJSONArray("data").length();i++ ) {
		String Get_email = jo.getJSONArray("data").getJSONObject(i).get("email").toString();
		System.out.println(Get_email);
	}
	}
}
