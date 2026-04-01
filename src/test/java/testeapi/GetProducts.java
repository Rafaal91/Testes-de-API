package testeapi;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import org.junit.Test;
import pages.Base;

//Testes para o Endpoint GetProducts
public class GetProducts extends Base{
	
    @Test
    public void testGetProducts() {
    		runTest("Get Products", () -> {
   	        given()
   	        .log().all()
   	        .when()
   	            .get("/products")
   	        .then()
   	        	.log().all()
   	            .statusCode(200)
   	            .body("products[0].id", is(1))
   	            .body("products[0].title", equalTo("Essence Mascara Lash Princess"))
   	        	.body("products[0].category", containsString("beauty"))
   	        	.body("products[0].price", equalTo(9.99F))
   	        	.body("products[0].stock", equalTo(99));
    		});

    }

}
