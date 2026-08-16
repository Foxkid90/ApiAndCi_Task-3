package ru.netology.task;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

import static org.hamcrest.Matchers.equalTo;

public class PostmanEchoRequestTest {

    @Test
    public void shouldSendDetailedResponse() {

        given()
                .baseUri("https://postman-echo.com")
                .contentType(ContentType.JSON)
                .body("{  \"movieName\": \"Бладшот\",\n" +
                        "  \"genre\": \"Боевик\"\n}")
                .when()
                .log()
                .all()
                .post("/post")
                .then()
                .log()
                .all()
                .statusCode(200)
                .body("data.movieName", equalTo("Бладшот"))
                .body("data.genre", equalTo("Боевик"));


    }


}
