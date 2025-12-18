package api.test;

import java.time.Instant;
import java.time.format.DateTimeFormatter;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.StoreEndPoints2;
import api.payload.Store;
import io.restassured.response.Response;

public class StoreTests2 {

	public Faker faker;
	public Store storePayload;
	public Logger logger;
	
	@BeforeClass
	public void setup() {
		faker = new Faker();
		storePayload = new Store();
		
		Instant now = Instant.now();
        String formatted = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSX")
                                            .withZone(java.time.ZoneOffset.UTC)
                                            .format(now);
		storePayload.setId(faker.idNumber().hashCode());
		storePayload.setPetId(faker.idNumber().hashCode());
		storePayload.setQuantity(1);
		storePayload.setStatus("placed");
		storePayload.setComplete(true);
        storePayload.setShipDate(formatted);
		
		logger = LogManager.getLogger(this.getClass());
	}
	
	@Test(priority=1)
	public void testGetStoreInventory() {
		logger.info("******* Reading Store Inventory  *************");
		Response response = StoreEndPoints2.getStoreInventory();
		response.then().log().body();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.getContentType(), "application/json");
		
		logger.info("******* Store inventory displayed *************");
	}
	
	@Test(priority=2)
	public void testCreateOrderFromStore() {
		logger.info("******* Creating PET Order *************");
		Response response = StoreEndPoints2.orderPetFromStore(storePayload);
		response.then().log().body();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.getContentType(), "application/json");
		
		Assert.assertEquals(response.jsonPath().getInt("id"), this.storePayload.getId());
		Assert.assertEquals(response.jsonPath().getInt("petId"), this.storePayload.getPetId());
		Assert.assertEquals(response.jsonPath().getInt("quantity"), 1);
		Assert.assertEquals(response.jsonPath().getString("status"), "placed");
		Assert.assertEquals(response.jsonPath().getString("complete"), "true");
	
		
		logger.info("******* PET Order created *************");
	}
	
	@Test(priority=3)
	public void testGetPetInfoByOrderId() {
		logger.info("******* Get PET details by orderID *************");
		
		Response response = StoreEndPoints2.getPetInfoByOrderId(this.storePayload.getId());
		response.then().log().body();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.getContentType(), "application/json");
		
		logger.info("********* PET details by orderID are displayed *************");
	}
	
	@Test(priority=4)
	public void testDeletePetByOrderId() {
		logger.info("******* Delete PET by orderID *************");
		
		Response response = StoreEndPoints2.deletePetByOrderId(this.storePayload.getId());
		response.then().log().body();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.getContentType(), "application/json");
		
		logger.info("******* PET by orderID is deleted *************");
	}
}
