package UsingRequestBuilder;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RequestSpec {
	
	
	static RequestSpecification GetRequestSpec() {
		
		RequestSpecBuilder requestbuilder = new RequestSpecBuilder();
		requestbuilder.setBaseUri("https://reqres.in/");
		requestbuilder.setBasePath("api/users");
		
		RequestSpecification Requestspec = requestbuilder.build();
		
		return Requestspec;
		
		
		
	}
	
	 static  void withoutparam() {
		 
		Response resp = RestAssured
		 .given()
		 .spec(GetRequestSpec())
		 .when()
		 .get();
		 
		resp.getBody().prettyPrint();
		  
	 }

}
