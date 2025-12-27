package specBuilder;

import io.restassured.RestAssured;
import io.restassured.specification.ResponseSpecification;

public class Spec_runner_03 {

	
	public static void main(String[] args) {
		
		Spec_builder_class sp = new Spec_builder_class();
		ResponseSpecification res = sp.response(200,"HTTP/1.1 200 ",3000l);
		
		
		RestAssured.given().auth()
		.oauth2("eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pOTA5MDk5QGdtYWlsLmNvbSBTSE9QUEVSIiwiZXhwIjoxNzY0NDI3ODQyLCJpYXQiOjE3NjQzOTE4NDJ9.IA8NZJe07G1853n4c7BYxUb3IJWuDEblySraYRmW6F8")
		.relaxedHTTPSValidation().pathParam("shopperId","324466")
		.when().get("https://www.shoppersstack.com/shopping/shoppers/{shopperId}")
		.then().spec(res).log().all();
		
		
	}
	
	
}
