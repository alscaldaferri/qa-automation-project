package com.analuiza.dogapi.tests;

import com.analuiza.dogapi.base.BaseTest;
import com.analuiza.dogapi.services.DogService;

import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.*;

public class RandomImageTest extends BaseTest {

    DogService dogService = new DogService();

    @Test
    public void shouldReturnRandomDogImage(){

        dogService.getRandomImage()

                .then()
                .statusCode(200)
                .body("status", equalTo("success"))
                .body("message", containsString("https"));

    }

}
