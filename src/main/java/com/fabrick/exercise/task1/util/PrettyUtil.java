package com.fabrick.exercise.task1.util;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Map;

public final class PrettyUtil {
    private PrettyUtil(){}

    private static final Map<String,String> PLANET_NAMES = Map.of(
        "Merc","Mercury",
        "Venus","Venus",
        "Earth","Earth",
        "Mars","Mars",
        "Juptr","Jupiter",
        "Jupiter","Jupiter",
        "Saturn","Saturn",
        "Uranus","Uranus",
        "Neptune","Neptune"
    );

    public static String prettyPlanet(String raw) {
        return PLANET_NAMES.getOrDefault(raw, raw);
    }

    public static long daysBetween(String fromDate, String toDate) {
        LocalDate f = DateUtil.parse(fromDate);
        LocalDate t = DateUtil.parse(toDate);
        return ChronoUnit.DAYS.between(f, t);
    }
}