package client;

import java.io.IOException;
import java.net.URI;

import config.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiClient {
	
	private static RequestSpecification requestspec;
	
	static {
		try {
			RestAssured.baseURI = ConfigManager.getInstance().getBaseurl();
			requestspec  = RestAssured.given().header("Content-Type","application/json");
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	private static RequestSpecification getrequestspec() {
		return requestspec;
				
	}
	
	public static Response getresponse(String endpoint) {
		 
		return getrequestspec().when().get(endpoint).then().extract().response();
		
	}
	
	public static Response getresponseByid(String endpoint, int id) {
		 
		return getrequestspec().when().get(endpoint+"/"+ id).then().extract().response();
			}

	public static Response post(String endpoint, String payload) {
		return getrequestspec().body(payload).when().post(endpoint).then().extract().response();
		
		
	}
	
	public static Response putcall(String endpoint, String payload, int id) {
		return getrequestspec().body(payload).when().put(endpoint+"/"+ id).then().extract().response();
				
	}
	
	
	public static Response deletecall(String endpoint, int id) {
		return getrequestspec().when().delete(endpoint+"/"+id).then().extract().response();
		
	}
}
