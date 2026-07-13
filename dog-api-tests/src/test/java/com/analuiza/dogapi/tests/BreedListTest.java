package com.analuiza.dogapi.tests;

import com.analuiza.dogapi.config.BaseTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class BreedListTest extends BaseTest {

    @Test
    void shouldReturnAllDogBreeds(){

        given()
        .when()
            .get("/breeds/list/all")
        .then()
            .statusCode(200)
            .body("status", equalTo("success"))
            .body("message", notNullValue());

    }

}
