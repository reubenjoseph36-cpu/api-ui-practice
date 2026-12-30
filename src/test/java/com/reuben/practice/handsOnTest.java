package com.reuben.practice;

import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class handsOnTest {
    @Test
    void patchProductTitle(){
        String baseUri = "https://dummyjson.com";
        // 1. Log in and keep the token
        String token =
            given()
                .baseUri(baseUri)
                .contentType("application/json")
                .body("{\"username\": \"emilys\", \"password\": \"emilyspass\"}")
            .when()
                .post("/auth/login")
            .then()
                .statusCode(200)
                .extract().path("accessToken");

        // 2. Update the product title using PATCH
        String updatedTitle = "Updated Product Title";
        given()
            .baseUri(baseUri)
            .contentType("application/json")
            .header("Authorization", "Bearer " + token)
            .body("{\"title\": \"" + updatedTitle + "\"}")
        .when()
            .patch("/products/1")
        .then()
            .statusCode(200)
            .body("title", equalTo(updatedTitle));
            System.out.println("Product title updated successfully to: " + updatedTitle);


    }

    
}
