package com.lokiero.user;

import com.lokiero.user.dao.model.UserDto;
import com.lokiero.user.model.User;

import java.math.BigInteger;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class Constants {

    public static final LocalDate BIRTHDATE_VALID = LocalDate.now().minusYears(18);
    public static final User USER_VALID = new User("username", "pass", BIRTHDATE_VALID, 1.7, (byte) 80, null, null);
    public static final User USER_VALID_2 = new User("username2", "pass", BIRTHDATE_VALID, 1.8, (byte) 90, null, null);
    public static final User USER_EXPECTED = new User("username","pass", BIRTHDATE_VALID, 1.7, (byte) 80, null, null);
    public static final double AVERAGE_BMI = 27.68166089965398;
    public static final Map<Integer, Double> YEAR_BMI = Map.of(2023, AVERAGE_BMI);
    public static final User USER_W_BMI_EXPECTED = new User("username","pass", BIRTHDATE_VALID, 1.7, (byte) 80, YEAR_BMI, AVERAGE_BMI);
    public static final UserDto USER_DTO = new UserDto(null,"username","pass", BIRTHDATE_VALID, 1.7, (byte) 80, YEAR_BMI, AVERAGE_BMI);
    public static final UserDto USER_DTO_W_ID = new UserDto(BigInteger.ONE,"username","pass", BIRTHDATE_VALID, 1.7, (byte) 80, YEAR_BMI, AVERAGE_BMI);
    public static final UserDto USER_DTO_EXPECTED = new UserDto(BigInteger.ONE,"username","pass", BIRTHDATE_VALID, 1.7, (byte) 80, YEAR_BMI, AVERAGE_BMI);
    public static final List<User> USER_LIST_EXPECTED = List.of(USER_W_BMI_EXPECTED);

}
