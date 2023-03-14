package com.lokiero.user.usecase;

import java.time.LocalDate;
import java.util.Map;

import static java.util.Optional.ofNullable;

public class BodyMassIndexCalculator {

    private BodyMassIndexCalculator() {}

    public static Map<Integer, Double> addYearBmi(Map<Integer, Double> yearBmi, Double height, Byte weight) {
        return ofNullable(yearBmi).map(map -> {
            map.put(LocalDate.now().getYear(), calculateBmi(height, weight));
            return map;
        }).orElse(Map.of(LocalDate.now().getYear(), calculateBmi(height, weight)));
    }

    public static Double calculateBmi(Double height, Byte weight) {
        return weight / (height * height);
    }

    public static double calculateAverageBmi(Map<Integer, Double> yearBmi) {
        return ofNullable(yearBmi).map(map ->
                map.values().stream().reduce(Double::sum).orElse(0d)/map.size()).orElse(0d);
    }
}
