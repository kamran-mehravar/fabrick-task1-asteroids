package com.fabrick.exercise.task1.model;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AsteroidPath {
    private String fromPlanet;
    private String toPlanet;
    private String fromDate; // YYYY-MM-DD
    private String toDate;   // YYYY-MM-DD
}
