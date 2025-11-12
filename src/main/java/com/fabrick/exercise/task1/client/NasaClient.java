package com.fabrick.exercise.task1.client;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class NasaClient {

    private final WebClient webClient;
    private final String apiKey;

    public NasaClient(WebClient nasaWebClient, @Value("${app.nasa.api-key}") String apiKey) {
        this.webClient = nasaWebClient;
        this.apiKey = apiKey;
    }

    public Mono<JsonNode> lookupNeoById(String asteroidId) {
        System.out.println(">>>>>> Calling NASA API for asteroidId = " + asteroidId);

        return webClient.get()
                .uri(uri -> uri.path("/neo/{id}")
                        .queryParam("api_key", apiKey)
                        .build(asteroidId))
                .accept(MediaType.APPLICATION_JSON) 
                .retrieve()
                .bodyToMono(JsonNode.class);
    }
}
