package com.lokiero.user.dao;

import com.lokiero.user.dao.model.UserDto;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.reactive.ReactiveSortingRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserDao extends ReactiveSortingRepository<UserDto, Long> {

    Mono<UserDto> save(UserDto from);

    Mono<UserDto> findFirstByUsername(String username);

    Flux<UserDto> findAll(Sort sort);
}
