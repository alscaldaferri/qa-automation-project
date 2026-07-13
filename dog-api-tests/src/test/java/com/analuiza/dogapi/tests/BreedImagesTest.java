package com.analuiza.dogapi.tests;

import com.analuiza.dogapi.config.BaseTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class BreedImagesTest extends BaseTest {

    @Test
    void shouldReturnImagesForBreed(){

        given()
        .when()
            .get("/breed/hound/images")
        .then()
            .log().all()
            .statusCode(200)
            .body("status", equalTo("success"))
            .body("message", not(empty()));

    }

}
