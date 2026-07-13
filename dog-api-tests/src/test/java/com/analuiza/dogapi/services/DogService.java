package com.analuiza.dogapi.services;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class DogService {

    public Response getAllBreeds(){
        return
            given()
            .when()
            .get("/breeds/list/all");
    }

    public Response getRandomImage(){
        return
            given()
            .when()
            .get("/breeds/image/random");
    }

    public Response getBreedImages(String breed){
        return
            given()
            .pathParam("breed", breed)
            .when()
            .get("/breed/{breed}/images");
    }

}
