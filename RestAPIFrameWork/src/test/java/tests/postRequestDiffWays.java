package tests;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
import org.json.*;
import io.restassured.path.json.JsonPath;

public class postRequestDiffWays {
	
	String name;
	String location;
	String phone;
	String courses[];
	
	public String getName() {
		return name;
	}

	public String getLocation() {
		return location;
	}

	public String getPhone() {
		return phone;
	}

	public String[] getCourses() {
		return courses;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public void setCourses(String[] courses) {
		this.courses = courses;
	}

	String id;
	@Test(priority = 0)
	public void PostusingHashMap() {
	// 1) Post request using HashMap
	HashMap data = new HashMap();
	data.put("name", "Ravi");
	data.put("location", "pune");
	data.put("phone", "8999353436");
	
	String courseArr[] = {"java","selenium"};
	data.put("courses", courseArr);
	
	id = given()
		.contentType("application/json")
		.body(data)
		
	.when()
		.post("http://localhost:3000/posts")
		.jsonPath().getString("id");
//	.then()
//		.statusCode(201)
//		.body("name", equalTo("Ravi"))
//		.body("location", equalTo("pune"))
//		.body("phone", equalTo("8999353436"))
//		.body("courses[0]", equalTo("java"))
//		.body("courses[1]", equalTo("selenium"))
//		.header("Content-Type", "application/json")
//		.log().all();
	}
	
	@Test(priority = 1)
	public void deleteUser() {
	given()
	
	.when()
		.delete("http://localhost:3000/posts/"+id)

	.then()
		.statusCode(200)
		.log().all();
}
	@Test(priority = 2)
	public void PostusingJsonObject() {
	// 1) Post request using HashMap
	JSONObject data = new JSONObject();
	data.put("name", "Ravi");
	data.put("location", "pune");
	data.put("phone", "8999353436");
	
	String courseArr[] = {"java","selenium"};
	data.put("courses", courseArr);
	
		given()
		.contentType("application/json")
		.body(data.toString())
		
	.when()
		.post("http://localhost:3000/posts")

	.then()
		.statusCode(201)
		.body("name", equalTo("Ravi"))
		.body("location", equalTo("pune"))
		.body("phone", equalTo("8999353436"))
		.body("courses[0]", equalTo("java"))
		.body("courses[1]", equalTo("selenium"))
		.header("Content-Type", "application/json")
		.log().all();
	}
	
	@Test
	public void PojoUsingPost() {
		
		postRequestDiffWays data = new postRequestDiffWays();
		data.setName("Sarvadnya");
		data.setLocation("Ambajogai");
		data.setPhone("9423111564");
		String courses[] = {"Playwright","cypress"};
		data.setCourses(courses);
		
		given()
			.contentType("application/json")
			.body(data)
		.when()
			.post("http://localhost:3000/posts")
		.then()	
		.statusCode(201)
		.body("name", equalTo("Sarvadnya"))
		.body("location", equalTo("Ambajogai"))
		.body("phone", equalTo("9423111564"))
		.body("courses[0]", equalTo("Playwright"))
		.body("courses[1]", equalTo("cypress"))
		.header("Content-Type", "application/json")
		.log().all();
			
	}
	
	@Test
	public void postRequestusingExternalJson() throws FileNotFoundException {
		
		File f = new File(".\\body.json");
		
		FileReader fr = new FileReader(f);
	
		JSONTokener jt = new JSONTokener(fr);
		
		JSONObject data = new JSONObject(jt);
		
		given()
		.contentType("application/json")
		.body(data.toString())
	.when()
		.post("http://localhost:3000/posts")
	.then()	
	.statusCode(201)
	.body("name", equalTo("sarvadnya"))
	.body("location", equalTo("ambajogai"))
	.body("phone", equalTo("9423111564"))
	.body("courses[0]", equalTo("Playwright"))
	.body("courses[1]", equalTo("cypress"))
	.header("Content-Type", "application/json")
	.log().all();
	}
}
