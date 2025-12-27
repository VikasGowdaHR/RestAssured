package shoppersStack_script;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Headers;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Shopper_login 
{
	public static void main(String[] args) {
		String obj="{\r\n"
				+ "  \"email\": \"Apitest@gmail.com\",\r\n"
				+ "  \"password\": \"Apitester@\",\r\n"
				+ "  \"role\": \"ADMIN\"\r\n"
				+ "}";
		
		RestAssured.baseURI="https://www.shoppersstack.com/shopping";
		RequestSpecification r = RestAssured.given();
		r.contentType(ContentType.JSON);
		r.body(obj);
		Response res = r.request(Method.POST,"/users/login");
		
		String value = res.asString();
		
		JsonPath path=new JsonPath(value);
		
		String token = path.getString("data.jwtToken");
		//System.out.println(token);
		
	
		
		
		
		
		
		
	}
}
