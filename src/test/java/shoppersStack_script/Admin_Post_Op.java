package shoppersStack_script;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Admin_Post_Op 
{
	public static void main(String[] args) 
	{
		String obj="{\r\n"
				+ "  \"city\": \"Hassan\",\r\n"
				+ "  \"country\": \"India\",\r\n"
				+ "  \"createdDateTime\": \"2023-09-04T13:25:35.658Z\",\r\n"
				+ "  \"dob\": \"\",\r\n"
				+ "  \"email\": \"Apitest@gmail.com\",\r\n"
				+ "  \"firstName\": \"Apitester\",\r\n"
				+ "  \"gender\": \"Male\",\r\n"
				+ "  \"imageId\": \"string\",\r\n"
				+ "  \"jwtToken\": \"string\",\r\n"
				+ "  \"lastName\": \"Api\",\r\n"
				+ "  \"password\": \"Apitester@\",\r\n"
				+ "  \"phone\": \"8756549875\",\r\n"
				+ "  \"role\": \"ADMIN\",\r\n"
				+ "  \"state\": \"Karnataka\",\r\n"
				+ "  \"status\": \"ACTIVE\",\r\n"
				+ "  \"token\": \"string\",\r\n"
				+ "  \"zoneId\": \"string\"\r\n"
				+ "}";
		RestAssured.baseURI="https://www.shoppersstack.com/shopping";
		RequestSpecification r = RestAssured.given();
		r.contentType(ContentType.JSON);
		r.body(obj);
		Response res = r.request(Method.POST,"/admin");
		
		res.prettyPrint();
		 
		
	}
}
