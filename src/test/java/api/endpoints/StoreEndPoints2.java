package api.endpoints;

import static io.restassured.RestAssured.given;

import java.util.ResourceBundle;

import api.payload.Store;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class StoreEndPoints2 {
	
	public static ResourceBundle getURL(){
		ResourceBundle routes = ResourceBundle.getBundle("routes");
		return routes;
	}

	public static Response orderPetFromStore(Store payload) {
		
		String post_url = getURL().getString("createOrder_url"); 
		
		Response response = given()
								.contentType(ContentType.JSON)
								.accept(ContentType.JSON)
								.body(payload)
		
							.when()
								.post(post_url);
		return response;
	}
	
	public static Response getStoreInventory() {
		
		String get_inventory_url = getURL().getString("getStoreInventory_url"); 
		
		Response response = given()
								.accept(ContentType.JSON)
							.when()
								.get(get_inventory_url);
		return response;
		
		
	}
	
	public static Response getPetInfoByOrderId(int orderId) {
		
		String get_url = getURL().getString("getPetInfoByID_url"); 
		
		Response response = given()
								.accept(ContentType.JSON)
								.pathParam("id", orderId)
							.when()
								.get(get_url);
		return response;
	}
	
	public static Response deletePetByOrderId(int orderId) {
		
		String delete_url = getURL().getString("deletePetByID_url"); 
		
		Response response = given()
								.pathParam("id", orderId)
							.when()
								.delete(delete_url);
		return response;
	}
}
