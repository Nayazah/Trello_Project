package test;
import org.apache.log4j.PropertyConfigurator;
import org.testng.Assert;
import org.testng.annotations.Test;

 
import client.ApiClient;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class APIClientTest {
	
	int boardid;
	
	@Test (enabled = false)
	public void testGetallPosts() {
		
		
		
		Response response = ApiClient.getresponse("/posts");
		
		Assert.assertEquals(response.statusCode(), 200);
		
		System.out.println(response.asString());	
		
	}
	
	@Test
	public void testGetPostbyID() {
		
      PropertyConfigurator.configure("Log4jtest.properties");
		
		RestFWlogs.starttestcase("testGetPostbyID");
		
		Response response = ApiClient.getresponseByid("/posts", 10);
		
		Assert.assertEquals(response.statusCode(), 200);
		System.out.println(response.asString());	
		Assert.assertEquals(response.jsonPath().getInt("id"), 10);
	}
	
	@Test
	public void testbyPost() {
		

	      PropertyConfigurator.configure("Log4jtest.properties");
			
			RestFWlogs.starttestcase("testbyPost");
		
		String payload = 
			 """
		     	{    				     
				    "title": "API automation",
				    "body": "Rest assured framework",
				    "userId": 1
				  }
				""";		  		
			  		
		
		Response response =  ApiClient.post("/posts", payload);
		
		Assert.assertEquals(response.statusCode(), 201);
		
		System.out.println(response.asString());
		 	
		String responsestring = response.getBody().asString();
  		JsonPath responsebody = new JsonPath(responsestring);
  		boardid = responsebody.get("id");	
  		System.out.println("user id " + boardid);
}
	@Test
	
	public void testupdatebyPUT() {
		
		 PropertyConfigurator.configure("Log4jtest.properties");
			
			RestFWlogs.starttestcase("testupdatebyPUT");
			
		String payload =  
				"""
				  {    	
				       "id" : 1,	     
					    "title": "Updated API automation",
					    "body": "Rest assured framework",
					    "userId": 1
					  }
					""";
				
		Response response = ApiClient.putcall("/posts", payload, 1);		
		System.out.println(response.asString());	
		
		Assert.assertEquals(response.statusCode(), 200);
		System.out.println("Api response code" + response.statusCode());
			
		
	}
	
	@Test  
	public void VtestVdeletePost() {
		
		PropertyConfigurator.configure("Log4jtest.properties");
		
		RestFWlogs.starttestcase("VtestVdeletePost");
		
		Response response = ApiClient.deletecall("/posts", 12);
		
		
	}
	
}

