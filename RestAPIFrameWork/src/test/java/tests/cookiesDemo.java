package tests;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

public class cookiesDemo {

	@Test
	public void testCookies() {
		given()
		
		.when()
			.get("https://www.google.com")
		.then()
			//.cookie("AEC","AVh_V2h2S01nQM1nqjtkQqljbWB__iAgHo0aUcOP7qbdIVkjwHCUvwhYlj8")
			.log().all();
			
	}
	
	@Test
	public void testCookies1() {
	Response res =	given()
		
		.when()
			.get("https://www.google.com");
	
//		String cookie_val = res.getCookie("AEC");
//		System.out.println("Value of cookies AEC ===>"+cookie_val);
//		
	Map<String,String> cookies_value =	res.getCookies();
	System.out.println(cookies_value.keySet());
	for(String k : cookies_value.keySet()) {
		String cookie_val = res.getCookie(k);
		System.out.println(k+"    "+cookie_val);
	}
	}
	
	
}
