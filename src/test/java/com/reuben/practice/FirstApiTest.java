package com.reuben.practice;

import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class FirstApiTest {

    @Test
    void getSinglePost() {
        given()
            .baseUri("https://jsonplaceholder.typicode.com")
            .log().all()
        .when()
            .get("/posts/1")
        .then()
            .log().body()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("userId", equalTo(1))
            .body("title", notNullValue());
    }

    @Test
    void getAllPosts() {
        given()
            .baseUri("https://jsonplaceholder.typicode.com")
        .when()
            .get("/posts")
        .then()
            .statusCode(200)
            .body("size()", equalTo(100))
            .body("[0].id", equalTo(1));
    }
}