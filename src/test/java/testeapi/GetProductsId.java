package testeapi;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import org.junit.Test;
import pages.Base;

//Testes para o Endpoint GetProductsid
public class GetProductsId extends Base {
	
	
    @Test
    public void testGetProductsId() {
    		runTest("Get Products Por ID", () -> {
			given()
			.log().all()
	        .when()
	            .get("/products/1")
	        .then()
	        	.log().all()
	            .statusCode(200)
	            .body("title", containsString("Essence Mascara Lash Princess"))
	        	.body("category", containsString("beauty"))
	        	.body("price", equalTo(9.99F))
	        	.body("stock", equalTo(99));
    		});

}

}