package com.lokiero.user;

import com.lokiero.user.model.User;
import com.lokiero.user.usecase.UserUC;
import jakarta.validation.Valid;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;

import java.time.LocalDate;
import java.util.List;

@ShellComponent("hola")
public class ShellApplication {

    private final UserUC userUC;

    public ShellApplication(UserUC userUC) {
        this.userUC = userUC;
    }

    @ShellMethod
    public User saveOrUpdate(String username, String pass, String birthdate, Double height, Byte weight) {
        @Valid User user = new User(username, pass, LocalDate.parse(birthdate), height, weight, null, null);
        return userUC.saveOrUpdate(user).block();
    }

    @ShellMethod
    public List<User> list() {
        return userUC.list().collectList().block();
    }

    @ShellMethod
    public List<User> listByAverageBmi() {
        return userUC.listByAverageBmi().collectList().block();
    }

}
