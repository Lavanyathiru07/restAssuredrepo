package day1;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;

public class httpRequest {
	String token;
	String Url="https://practice.expandtesting.com/notes/api";
	String name;
	String email;
	String updatename;
	@Test(priority=2,dependsOnMethods= {"loginUser"})
	void getUser()
	{
		given()
		.header("x-auth-token",token)
		.when()
		.get(Url +"/users/profile")
		
		.then()
		.statusCode(200)
		.body("message",equalTo("Profile successful"))
		.log().all();
	}
	
	@Test(priority=1)
	void registerUser()
	{
		long timestamp=System.currentTimeMillis();
		name="lavanya"+timestamp;
		email="lavanya"+timestamp+"@gmail.com";
	    			
		  String data = "{ \"name\":\""+name+"\", \"email\":\""+email+"\", \"password\":\"Password@123\" }";
		given()
		  .contentType("application/json")
		  .body(data)
		.when()
		  .post(Url+"/users/register")
		.then()
		   .statusCode(201)
		   .log().all();
        }
	@Test(priority=2, dependsOnMethods="registerUser")
	void loginUser()
	{
		 String loginData = "{ \"email\":\"" + email + "\",\"password\":\"Password@123\"}";
		token=given()
		 .contentType("application/json")
		  .body(loginData)
		.when()
		  .post(Url+"/users/login")
		.then()
		   .statusCode(200)
		   .log().all()
          .extract()
          .path("data.token");
	}
	}



