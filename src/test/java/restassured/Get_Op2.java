package restassured;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Get_Op2
{
	public static void main(String[] args) 
	{
		RestAssured.baseURI="https://reqres.in";
		RequestSpecification req = RestAssured.given();
		Response res = req.request(Method.GET,"/api/users?page=2");
		String value = res.asString();
		JsonPath path=new JsonPath(value);
		String id = path.getString("data[5].id");
		System.out.println(id);
		
		
		
		
		
		
		
	}
}
