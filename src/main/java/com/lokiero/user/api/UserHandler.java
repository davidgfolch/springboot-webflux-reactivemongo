package com.lokiero.user.api;

import com.lokiero.user.dao.model.UserDto;
import com.lokiero.user.model.User;
import com.lokiero.user.usecase.UserUC;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/user")
public class UserHandler {

    private final UserUC uc;

    public UserHandler(UserUC uc) {
        this.uc = uc;
    }

    @PostMapping
    public Mono<User> save(@RequestBody User user) {
        return uc.saveOrUpdate(user).share();
    }

    @GetMapping("/list")
    public Flux<User> list() {
        return uc.list();
    }

    @GetMapping("/listYearBmi")
    public Flux<User> listYearBmi() {
        return uc.listByAverageBmi();
    }

}
