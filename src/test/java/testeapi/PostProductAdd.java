package testeapi;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;

import org.junit.Test;

import io.restassured.http.ContentType;
import pages.Base;

//Testes para o Endpoint PostProductAdd
public class PostProductAdd extends Base {
	
	@Test
    public void testPostProductAdd() {

		runTest("Post Product Add", () -> {
        given()
        	.log().all()
            .contentType(ContentType.JSON)
            .body("{\r\n"
            		+ "    \"title\": \"Perfume Oil\",\r\n"
            		+ "    \"description\": \"Mega Discount, Impression of A...\",\r\n"
            		+ "    \"price\": 13,\r\n"
            		+ "    \"discountPercentage\": 8.4,\r\n"
            		+ "    \"rating\": 4.26,\r\n"
            		+ "    \"stock\": 65,\r\n"
            		+ "    \"brand\": \"Impression of Acqua Di Gio\",\r\n"
            		+ "    \"category\": \"fragrances\",\r\n"
            		+ "    \"thumbnail\": \"https://i.dummyjson.com/data/products/11/thumnail.jpg\"\r\n"
            		+ "}")
         
        .when()
            .post("/products/add")  
        .then()
        	.log().all()
            .statusCode(201)
        	.body("title", containsString("Perfume Oil"));

		});
		}	

}
