package com.lokiero.user.dao.model;

import com.lokiero.user.model.User;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigInteger;
import java.time.LocalDate;
import java.util.Map;
import java.util.function.Function;

@Document("user")
public record UserDto(
        @Id
        BigInteger id,
        @Indexed(unique = true)
        String username,
        String password,
        @Indexed
        LocalDate birthdate,
        Double height,
        Byte weight,
        Map<Integer, Double> yearBmi,
        Double averageBmi) {

    public static UserDto from(User user, Map<Integer, Double> yearBmi, Function<Map<Integer, Double>,Double> averageBmi) {
        return new UserDto(null, user.username(), user.password(), user.birthdate(), user.height(), user.weight(),
                yearBmi, averageBmi.apply(yearBmi));
    }

    public static UserDto from(UserDto user, Double height, Byte weight, Map<Integer, Double> yearBmi,
                               Function<Map<Integer, Double>,Double> averageBmi) {
        return new UserDto(user.id, user.username(), user.password(), user.birthdate(), height, weight, yearBmi,
                averageBmi.apply(yearBmi));
    }

    public User toModel() {
        return new User(username, password, birthdate, height, weight, yearBmi, averageBmi);
    }
}