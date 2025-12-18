package api.endpoints;

import static io.restassured.RestAssured.given;

import api.payload.Store;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class StoreEndPoints {

	public static Response orderPetFromStore(Store payload) {
		Response response = given()
								.contentType(ContentType.JSON)
								.accept(ContentType.JSON)
								.body(payload)
		
							.when()
								.post(Routes.post_pet_order);
		return response;
	}
	
	public static Response getStoreInventory() {
		Response response = given()
								.accept(ContentType.JSON)
							.when()
								.get(Routes.get_store_inventory);
		return response;
		
		
	}
	
	public static Response getPetInfoByOrderId(int orderId) {
		Response response = given()
								.accept(ContentType.JSON)
								.pathParam("id", orderId)
							.when()
								.get(Routes.get_pet_orderID);
		return response;
	}
	
	public static Response deletePetByOrderId(int orderId) {
		Response response = given()
								.pathParam("id", orderId)
							.when()
								.delete(Routes.delete_pet_orderID);
		return response;
	}
}
