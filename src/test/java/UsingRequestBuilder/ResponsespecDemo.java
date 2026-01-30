package UsingRequestBuilder;

import io.restassured.RestAssured;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;

public class ResponsespecDemo {
	
	
	static ResponseSpecification commonspec() {
		
		ResponseSpecBuilder builder = new ResponseSpecBuilder();
		builder.expectStatusCode(200);
		
		ResponseSpecification responspec = builder.build();
		return responspec;
		
	}
	
	static void test_with() {
		String url = "https://reqres.in/api/users/2";
		
		RestAssured
		 .given()
		 .get(url)
		 .then()
		 .spec(commonspec());
	}

}
