package specBuilder;

import java.io.IOException;

import org.apache.commons.lang3.RandomStringUtils;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Spec_builder_runner {
	
@Test
public void create() throws IOException {
	
      String r_email = "admin"+RandomStringUtils.randomAlphanumeric(5)+"@gmail.com";
	       ReadProperty rp = new ReadProperty();
	       String baseurl = rp.getProperty("baseurl");
	       String content_type = rp.getProperty("content_type");
	       String Register_as_a_shopper_endpoint = rp.getProperty("Register_as_a_shopper_endpoint");
		
		Spec_builder_class sp = new Spec_builder_class();
		
		RequestSpecification req = sp.request("{\r\n"
				+ "  \"city\": \"banglore\",\r\n"
				+ "  \"country\": \"india\",\r\n"
				+ "  \"email\": \""+r_email+"\",\r\n"
				+ "  \"firstName\": \"add\",\r\n"
				+ "  \"gender\": \"MALE\",\r\n"
				+ "  \"lastName\": \"last\",\r\n"
				+ "  \"password\": \"admin\",\r\n"
				+ "  \"phone\": 9876543898,\r\n"
				+ "  \"state\": \"karnataka\",\r\n"
				+ "  \"zoneId\": \"ALPHA\"\r\n"
				+ "}", content_type);
			
		 ResponseSpecification res = sp.response(201,"HTTP/1.1 201 ",3000l);	
	   Response response = RestAssured.given().spec(req).
		when().post(baseurl+Register_as_a_shopper_endpoint )
		.then().spec(res).extract().response(); //extract data from response
			
	   JsonPath jp = new  JsonPath(response.asPrettyString());    
	    String shopperID = jp.getString("data.userId"); //fetching perticular data from response[shopperID]
	   String email = jp.getString("data.email");//fetching perticular data from response[email]
	   WriteProperty wp= new WriteProperty();  
     	wp.writeProperty("shopperID", shopperID);//write data inside property file along with key and value
	    wp.writeProperty("email", email);//write data inside property file along with key and value [email]		
}
	
	@Test(priority = 1)
	public void login() throws IOException {
		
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
	 Response response = RestAssured.given().spec(req)
	   .when().post(baseurl+Shopper_Login_endpoint)
	   .then().spec(res).extract().response();
	 
	 JsonPath jp = new JsonPath(response.asPrettyString());
	String token = jp.getString("data.jwtToken");
	 WriteProperty wp= new WriteProperty();
	 wp.writeProperty("token",token);
	 
	 
	}
	
	@Test(priority = 2)
	public void get() throws IOException
	{
		
		ReadProperty rp = new ReadProperty();
		String shopperID = rp.getoutputProperty("shopperID");
		String token = rp.getoutputProperty("token");
		String baseurl = rp.getProperty("baseurl");
		String Find_Shopper_data_by_shopperId = rp.getProperty("Find_Shopper_data_by_shopperId");
	
		RestAssured.given().pathParam("shopperId",shopperID)
		.relaxedHTTPSValidation().auth().oauth2(token)
		.when().get(baseurl+Find_Shopper_data_by_shopperId)
		.then().log().all();
		
		
	}
	
	
}
