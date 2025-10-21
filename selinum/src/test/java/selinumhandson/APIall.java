package selinumhandson;

import java.util.HashMap;

public class APIall {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	// given () content type, set cookies, add param, set headers info , etc
	// when() get, post, put, delete
	//then () Validate status code, extract result, response body, headers, cookies , etc.
		
		int id;
		
		@Test (priority = 1)
		// Run | Debug
		void getUsers() 
		{
			given()
			.when()
			.get("Url")
			.then()
			.statusCode(200)
			.body("page", equalTo(2))
			.log().all();
		}
		
		@Test (priority = 2)
		// Run | Debug
		void CreateUsers() 
		{
			HashMap data = new HashMap();
			data.put("name", "Akash");
			data.put("job", "IT");
			
			id=given()
			.contentType("application/json")
			.body(data)
			
			.when()
			.post("Url")
			.jsonPath().getInt("id");
			
			//.then()
			//.statusCode(200)
			//.log().all();
			
			
		@Test (priority = 3)
		// Run | Debug
		void UpdateUsers() 
		{
			HashMap data = new HashMap();
			data.put("name", "Akash");
			data.put("job", "IT");
			
			given()
			.contentType("application/json")
			.body(data)
			
			.when()
			.put("Url")
			
			.then()
			.statusCode(200)
			.log().all();
		}
		
		@Test (priority = 4)
		// Run | Debug
		void DeleteUsers() 
		{	
			given()
			
			.when()
			.delete("Url")
			
			.then()
			.statusCode(200)
			.log().all();
	}

}
