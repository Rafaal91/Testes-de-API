package testeapi;


import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import org.junit.Test;
import pages.Base;

//Testes para o Endpoint GetUsers
public class GetUsers extends Base{
	

	    @Test
	    public void usersGetId1() {
	    	runTest("Get User", () -> {
	   	        given()
	   	        .log().all()
	   	        .when()
	   	            .get("/users")
	   	        .then()
	   	        	.log().all()
	   	            .statusCode(200)
	   	            .body("users[0].id", is(1))
	   	            .body("users[0].firstName", containsString("Emily"))
	   	        	.body("users[0].lastName", containsString("Johnson"))
	   	        	.body("users[0].username", equalTo("emilys"))
	   	        	.body("users[0].password", equalTo("emilyspass"));
	    	  });

	    }
	    
	    @Test
	    public void usersGetId2() {
	    	runTest("Get User2", () -> {
   	        given()
   	        .log().all()
   	        .when()
   	            .get("/users")
   	        .then()
   	            .statusCode(200)
   	            .body("users[1].id", is(2))
   	            .body("users[1].firstName", equalTo("Sheldon"))
   	        	.body("users[1].lastName", equalTo("Quigley"))
   	        	.body("users[1].username", equalTo("hbingley1"))
   	        	.body("users[1].password", equalTo("CQutx25i8r"));
	        });


    }

}
