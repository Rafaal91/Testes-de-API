package testeapi;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import org.junit.Test;
import pages.Base;

//Testes para o Endpoint GetTest
public class GetTest extends Base{
	
	
	    @Test
	    public void testGet() {
	    	runTest("Get Test", () -> {
	    	 given()
	    	 	.log().all()
	   	        .when()
	   	            .get("/test")
	   	        .then()
	   	        	.log().all()
	   	            .statusCode(200)
	   	            .body("status", containsString("ok"))
	   	        	.body("method", containsString("GET"));
	    	});
     
    	}
}
