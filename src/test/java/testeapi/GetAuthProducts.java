package testeapi;

import static io.restassured.RestAssured.given;
import org.junit.Test;
import io.restassured.http.ContentType;
import static org.hamcrest.Matchers.*;
import pages.Base;


//Testes para o Endpoint GetAuthProducts
public class GetAuthProducts  extends Base{
	 private static final String TOKEN = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9."
	 		+ "eyJpZCI6MSwidXNlcm5hbWUiOiJlbWlseXMiLCJlbWFpbCI6ImVtaWx5LmpvaG5zb25AeC5kdW1teWp"
	 		+ "zb24uY29tIiwiZmlyc3ROYW1lIjoiRW1pbHkiLCJsYXN0TmFtZSI6IkpvaG5zb24iLCJnZW5kZXIiOiJmZ"
	 		+ ".MpmdHvEzKyJdlpfCO-mSMO8WHLLq2KYEyjaspRtCEQc";


	    @Test
	    public void testGetAuthProducts() {
	    	runTest("Get Auth Products", () -> {
	        given()
	        	.log().all()
	            .contentType(ContentType.JSON)
	            .header("Authorization:", "Bearer"+TOKEN)
	        .when()
	            .get("/auth/products")
	        .then()
	        	.log().all()
	            .statusCode(401)
//	            .body("name", equalTo("JsonWebTokenError"))
	            .body("message", equalTo("Invalid/Expired Token!"));
	    	});

	    }
	}
	



