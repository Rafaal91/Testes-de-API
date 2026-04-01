package testeapi;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import org.junit.Test;
import io.restassured.http.ContentType;
import pages.Base;

//Testes para o Endpoint PostAuthLogin
public class PostAuthLogin extends Base {
	
	@Test
    public void testPostAuthLogin() {
		runTest("Post Auth Login", () -> {
        given()
        	.log().all()
            .contentType(ContentType.JSON)
            .body("{\r\n"
            		+ "    \"username\": \"emilys\",\r\n"
            		+ "    \"password\": \"emilyspass\"\r\n"
            		+ "}")
         
//            .auth().preemptive().basic("emilys", "emilyspass")
        .when()
            .post("auth/login")  
        .then()
        	.log().all()
            .statusCode(201)
        	.body("username", containsString("emilys"));
		});
	
		}
	}
