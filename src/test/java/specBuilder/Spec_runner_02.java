package specBuilder;

import java.io.IOException;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Spec_runner_02 {

	public static void main(String[] args) throws IOException {
		
              ReadProperty rp = new ReadProperty();
              String baseurl = rp.getProperty("baseurl");
              String Shopper_Login_endpoint = rp.getProperty("Shopper_Login_endpoint");
		       
              String email = rp.getoutputProperty("email");
		
              
		Spec_builder_class sp = new Spec_builder_class();
		RequestSpecification req = sp.request("{\r\n"
				+ "  \"email\": \""+email+"\",\r\n"
				+ "  \"password\": \"admin\",\r\n"
				+ "  \"role\": \"SHOPPER\"\r\n"
				+ "}", "application/json");
		
		  ResponseSpecification res = sp.response(200,"HTTP/1.1 200 ",3000l);
		
		
		
		
		RestAssured.given().spec(req)
		.when().post("https://www.shoppersstack.com/shopping/users/login")
		.then().spec(res).log().all();
		
		
		
		
	}
	
	
	
}
