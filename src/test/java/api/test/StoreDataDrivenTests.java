package api.test;

import java.time.Instant;
import java.time.format.DateTimeFormatter;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.StoreEndPoints;
import api.payload.Store;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class StoreDataDrivenTests {

	
	@Test(priority=1, dataProvider="StoreData", dataProviderClass = DataProviders.class)
	public void testCreateStoreOrder(String id, String petid, String quantity, String status, String complete) {
		Store storePayload = new Store();
		
		Instant now = Instant.now();
        String formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSX")
                                            .withZone(java.time.ZoneOffset.UTC)
                                            .format(now);
        
		storePayload.setId(Integer.parseInt(id));
		storePayload.setPetId(Integer.parseInt(petid));
		storePayload.setQuantity(Integer.parseInt(quantity));
		storePayload.setShipDate(formatter);
		storePayload.setStatus(status);
		storePayload.setComplete(Boolean.parseBoolean(complete));
		
		Response response = StoreEndPoints.orderPetFromStore(storePayload);
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(response.getContentType(), "application/json");
	}
	
	@Test(priority=2, dataProvider="OrderIds",dataProviderClass = DataProviders.class)
	public void testStoreInfoById(String id) {
		Response response = StoreEndPoints.getPetInfoByOrderId(Integer.parseInt(id));
		response.then().log().body();
		
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority=3, dataProvider="OrderIds",dataProviderClass = DataProviders.class)
	public void testDeleteUser(String id) {
		
		Response response = StoreEndPoints.deletePetByOrderId(Integer.parseInt(id));
		response.then().log().body();
		
		Assert.assertEquals(response.getStatusCode(), 200);
	}
}
