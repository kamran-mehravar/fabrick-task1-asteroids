package com.fabrick.exercise.task1.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class DateUtil {
    private DateUtil(){}

    public static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static LocalDate parse(String s){ return LocalDate.parse(s, FMT); }
    public static String fmt(LocalDate d){ return d.format(FMT); }
    public static LocalDate defaultFrom(){ return LocalDate.now().minusYears(100); }
    public static LocalDate defaultTo(){ return LocalDate.now(); }
}
