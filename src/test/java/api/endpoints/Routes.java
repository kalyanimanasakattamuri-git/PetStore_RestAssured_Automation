package api.endpoints;

/*
 Swagger URI - https://petstore.swagger.io/
 
 Create User(POST) : https://petstore.swagger.io/v2/user
 Get User(GET) : https://petstore.swagger.io/v2/user/{username}
 Update User(PUT) : https://petstore.swagger.io/v2/user/{username}
 Delete User(DELETE) : https://petstore.swagger.io/v2/user/{username}
 
 */

public class Routes {
	
	public static String base_url = "https://petstore.swagger.io/v2";
	
	// User Model
	public static String post_url = base_url+"/user";
	public static String get_url = base_url+"/user/{username}";
	public static String put_url = base_url+"/user/{username}";
	public static String delete_url = base_url+"/user/{username}";
	
	// Store Model
	public static String get_store_inventory = base_url+"/store/inventory";
	public static String post_pet_order = base_url+"/store/order";
	public static String get_pet_orderID = base_url+"/store/order/{id}";
	public static String delete_pet_orderID = base_url+"/store/order/{id}";
}
