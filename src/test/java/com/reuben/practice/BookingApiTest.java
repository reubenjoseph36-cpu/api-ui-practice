package com.reuben.practice;

import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class BookingApiTest {

    @Test
    void getAuthToken() {
        String token =
            given()
                .baseUri("https://restful-booker.herokuapp.com")
                .contentType("application/json")
                .body("{\"username\": \"admin\", \"password\": \"password123\"}")
                .log().all()
            .when()
                .post("/auth")
            .then()
                .log().body()
                .statusCode(200)
                .body("token", notNullValue())
                .extract().path("token");

        System.out.println("My token is: " + token);
    }
        @Test
    void getBookingById() {
        int bookingId =
            given()
                .baseUri("https://restful-booker.herokuapp.com")
            .when()
                .get("/booking")
            .then()
                .statusCode(200)
                .extract().path("[0].bookingid");

        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .accept("application/json")
        .when()
            .get("/booking/" + bookingId)
        .then()
            .log().body()
            .statusCode(200)
            .body("firstname", notNullValue())
            .body("totalprice", greaterThanOrEqualTo(0))
            .body("bookingdates.checkin", notNullValue());
    }
        @Test
    void createAndUpdateBooking() {
        String baseUri = "https://restful-booker.herokuapp.com";

        // 1. Log in and keep the token
        String token =
            given()
                .baseUri(baseUri)
                .contentType("application/json")
                .body("{\"username\": \"admin\", \"password\": \"password123\"}")
            .when()
                .post("/auth")
            .then()
                .statusCode(200)
                .extract().path("token");

        // 2. Create a new booking (POST)
        String newBooking = """
            {
              "firstname": "Reuben",
              "lastname": "Tester",
              "totalprice": 500,
              "depositpaid": true,
              "bookingdates": { "checkin": "2027-01-10", "checkout": "2027-01-12" },
              "additionalneeds": "Breakfast"
            }
            """;

        int bookingId =
            given()
                .baseUri(baseUri)
                .contentType("application/json")
                .accept("application/json")
                .body(newBooking)
            .when()
                .post("/booking")
            .then()
                .statusCode(200)
                .body("booking.firstname", equalTo("Reuben"))
                .body("booking.totalprice", equalTo(500))
                .extract().path("bookingid");

        // 3. Update the price using the token (PUT)
        String updatedBooking = newBooking.replace("500", "750");

        given()
            .baseUri(baseUri)
            .contentType("application/json")
            .accept("application/json")
            .header("Cookie", "token=" + token)
            .body(updatedBooking)
        .when()
            .put("/booking/" + bookingId)
        .then()
            .log().body()
            .statusCode(200)
            .body("totalprice", equalTo(750));
    }
        @Test
    void updateWithoutTokenIsRejected() {
        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .contentType("application/json")
            .body("{\"firstname\": \"Hacker\"}")
        .when()
            .put("/booking/1")
        .then()
            .log().all()
            .statusCode(403);
    }

    @Test
    void loginWithWrongPasswordFails() {
        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .contentType("application/json")
            .body("{\"username\": \"admin\", \"password\": \"wrong\"}")
        .when()
            .post("/auth")
        .then()
            .log().body()
            .body("reason", equalTo("Bad credentials"))
            .body("token", nullValue());
    }

    @Test
    void getMissingBookingReturns404() {
        given()
            .baseUri("https://restful-booker.herokuapp.com")
        .when()
            .get("/booking/99999999")
        .then()
            .statusCode(404);
    }
    @Test
    void createAndDeleteBooking(){
        String baseUri = "https://restful-booker.herokuapp.com";
        //Login and keep the token
        String token =
            given()
                .baseUri(baseUri)
                .contentType("application/json")
                .body("{\"username\": \"admin\", \"password\": \"password123\"}")
            .when()
                .post("/auth")
            .then()
                .statusCode(200)
                .extract().path("token");
    
    //Create a new booking (POST)
        String newBooking = """
            {
              "firstname": "Reuben",
              "lastname": "Tester",
              "totalprice": 500,
              "depositpaid": true,
              "bookingdates": { "checkin": "2027-01-10", "checkout": "2027-01-12" },
              "additionalneeds": "Breakfast"
            }
            """;

        int bookingId =
            given()
                .baseUri(baseUri)
                .contentType("application/json")
                .accept("application/json")
                .body(newBooking)
            .when()
                .post("/booking")
            .then()
                .statusCode(200)
                .body("booking.firstname", equalTo("Reuben"))   
                .body("booking.totalprice", equalTo(500))
                .extract().path("bookingid");
                System.out.println("Created booking with ID: " + bookingId);
        //Delete the booking using the token (DELETE)
        given()
            .baseUri(baseUri)
            .header("Cookie", "token=" + token)
        .when()
                .delete("/booking/" + bookingId)
            .then()
                .log().body()
                .statusCode(201);

//get the deleted booking and verify it returns 404
   
    
    given()
            .baseUri("https://restful-booker.herokuapp.com")
        .when()
                        .get("/booking/" + bookingId)
        .then()
            .statusCode(404);
    }
}



