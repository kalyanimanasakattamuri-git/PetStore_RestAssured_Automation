package api.test;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints2;
import api.payload.User;
import io.restassured.response.Response;

public class UserTests2 {

	public Faker faker;
	public User userPayload;
	
	public Logger logger;
	
	@BeforeClass
	public void setup() {
		faker = new Faker();
		userPayload = new User();
		
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5,10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
		logger = LogManager.getLogger(this.getClass());
	}
	
	@Test(priority=1)
	public void testPostUser() {
		logger.info("******  Creating User  **********");
		Response response = UserEndPoints2.createUser(userPayload);
		response.then().log().body();
		response.then().statusCode(200);
		
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.getContentType(), "application/json");
		logger.info("******  User created  **********");
	}
	
	@Test(priority=2)
	public void testGetUser() {
		logger.info("******  Reading User details  **********");
		Response response = UserEndPoints2.readUser(this.userPayload.getUsername());
		response.then().log().body();
		
		// validation of status code
		Assert.assertEquals(response.getStatusCode(), 200);
		
		// validation of response body
		Assert.assertEquals((response.jsonPath().getString("firstName")),this.userPayload.getFirstName());
		Assert.assertEquals((response.jsonPath().getString("lastName")),this.userPayload.getLastName());
		Assert.assertEquals((response.jsonPath().getString("username")),this.userPayload.getUsername());
		Assert.assertEquals((response.jsonPath().getString("email")),this.userPayload.getEmail());
		Assert.assertEquals((response.jsonPath().getString("phone")),this.userPayload.getPhone());
		
		//validation of header
		Assert.assertEquals(response.getContentType(), "application/json");
		
		logger.info("******  User details are displayed  **********");
	}
	
	@Test(priority=3)
	public void testUpdateUser() {
		logger.info("******  Updating User details **********");
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		
		Response response = UserEndPoints2.updateUser(this.userPayload.getUsername(), userPayload);
		response.then().log().all();
		
		// validation of status code
		Assert.assertEquals(response.getStatusCode(), 200);

		//validation of header
		Assert.assertEquals(response.getContentType(), "application/json");
		
		logger.info("******  User details are updated  **********");
	}
	
	@Test(priority=4)
	public void testDeleteUser() {
		Response response = UserEndPoints2.deleteUser(this.userPayload.getUsername());
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.getContentType(), "application/json");
		
		logger.info("******  Deleted User  **********");
	}
}
