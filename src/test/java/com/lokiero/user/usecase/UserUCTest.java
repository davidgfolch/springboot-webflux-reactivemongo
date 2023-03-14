package com.lokiero.user.usecase;

import com.lokiero.user.dao.UserDao;
import com.lokiero.user.dao.model.UserDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

import static com.lokiero.user.Constants.*;
import static com.lokiero.user.usecase.UserUC.SORT_AVERAGE_BMI;
import static com.lokiero.user.usecase.UserUC.SORT_BIRTH_DATE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class UserUCTest {

    @Mock
    private UserDao dao;
    @InjectMocks
    private UserUC uc;

    private void mockSaveOrUpdate(Mono<UserDto> findResult, UserDto userToSave) {
        given(dao.findFirstByUsername(USER_VALID.username())).willReturn(findResult);
        given(dao.save(userToSave)).willReturn(Mono.just(USER_DTO_EXPECTED));
    }

    @Test
    void save() {
        mockSaveOrUpdate(Mono.empty(), USER_DTO);
        final var actual = uc.saveOrUpdate(USER_VALID).block();
        assertEquals(USER_W_BMI_EXPECTED, actual);
    }

    @Test
    void update() {
        mockSaveOrUpdate(Mono.just(USER_DTO_EXPECTED), USER_DTO_W_ID);
        final var actual = uc.saveOrUpdate(USER_VALID).block();
        assertEquals(USER_W_BMI_EXPECTED, actual);
    }

    @Test
    void list() {
        given(dao.findAll(SORT_BIRTH_DATE)).willReturn(Flux.fromIterable(List.of(USER_DTO_EXPECTED)));
        final var actual = uc.list().collectList().block();
        assertEquals(USER_LIST_EXPECTED, actual);
    }

    @Test
    void listByAverageBmi() {
        given(dao.findAll(SORT_AVERAGE_BMI)).willReturn(Flux.fromIterable(List.of(USER_DTO_EXPECTED)));
        final var actual = uc.listByAverageBmi().collectList().block();
        assertEquals(USER_LIST_EXPECTED, actual);
    }
}