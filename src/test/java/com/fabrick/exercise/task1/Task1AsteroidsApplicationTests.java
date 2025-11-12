package com.fabrick.exercise.task1;

import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.io.IOException;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
class AsteroidControllerTest {

    static MockWebServer server;

    @Autowired
    WebTestClient webTestClient;

    @BeforeAll
    static void setup() throws IOException {
        server = new MockWebServer();
        server.start();
    }

    @AfterAll
    static void tearDown() throws IOException {
        server.shutdown();
    }

    @DynamicPropertySource
    static void props(DynamicPropertyRegistry r) {
        r.add("app.nasa.base-url", () -> server.url("/").toString());
        r.add("app.nasa.api-key", () -> "TEST_KEY");
    }

    @Test
    void shouldBuildPathsFromCloseApproachBlocks() {
        String body = """
        {
          "close_approach_data": [
            {"close_approach_date":"1917-04-30","orbiting_body":"Juptr"},
            {"close_approach_date":"1920-05-01","orbiting_body":"Juptr"},
            {"close_approach_date":"1930-06-01","orbiting_body":"Earth"},
            {"close_approach_date":"1937-02-04","orbiting_body":"Earth"},
            {"close_approach_date":"1950-08-07","orbiting_body":"Juptr"},
            {"close_approach_date":"1991-06-22","orbiting_body":"Juptr"}
          ]
        }
        """;
        server.enqueue(new MockResponse()
    .setResponseCode(200)
    .setHeader("Content-Type", "application/json")
    .setBody(body));

	webTestClient.get()
    .uri(uriBuilder -> uriBuilder
        .path("/api/fabrick/v1.0/asteroids/3542519/paths")
        .queryParam("fromDate", "1900-01-01")
        .queryParam("toDate", "1995-12-31")
        .build())
    .exchange()
    .expectStatus().isOk()
    .expectBody()
    .jsonPath("$[0].fromPlanet").isEqualTo("Juptr")
    .jsonPath("$[0].toPlanet").isEqualTo("Earth")
    .jsonPath("$[0].fromDate").isEqualTo("1917-04-30")
    .jsonPath("$[0].toDate").isEqualTo("1930-06-01")
    .jsonPath("$[1].fromPlanet").isEqualTo("Earth")
    .jsonPath("$[1].toPlanet").isEqualTo("Juptr")
    .jsonPath("$[1].fromDate").isEqualTo("1930-06-01")
    .jsonPath("$[1].toDate").isEqualTo("1950-08-07");

	

    }
}
