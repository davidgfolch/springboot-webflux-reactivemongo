package com.lokiero.user.usecase;

import com.lokiero.user.dao.UserDao;
import com.lokiero.user.dao.model.UserDto;
import com.lokiero.user.model.User;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import static com.lokiero.user.usecase.BodyMassIndexCalculator.addYearBmi;

@Service
@Validated
public class UserUC {

    public static final Sort SORT_BIRTH_DATE = Sort.by("birthDate");
    public static final Sort SORT_AVERAGE_BMI = Sort.by("averageBmi");
    private static final Logger LOG = LoggerFactory.getLogger(UserUC.class);
    private final UserDao dao;

    public UserUC(UserDao dao) {
        this.dao = dao;
    }

    public Mono<User> saveOrUpdate(@Valid User user) {
        return dao.findFirstByUsername(user.username())
                .map(dto -> UserDto.from(dto, user.height(), user.weight(),
                        addYearBmi(user.yearBmi(), user.height(), user.weight()),
                        BodyMassIndexCalculator::calculateAverageBmi))
                .defaultIfEmpty(UserDto.from(user,
                        addYearBmi(user.yearBmi(), user.height(), user.weight()),
                        BodyMassIndexCalculator::calculateAverageBmi))
                .flatMap(dto -> {
                    LOG.info((dto.id() == null ? "Insert" : "Update") + " user {}", dto);
                    return dao.save(dto).map(UserDto::toModel);
                })//.log()
                .doOnError(ex -> LOG.error("Could not process user ", ex));
    }

    public Flux<User> list() {
        return dao.findAll(SORT_BIRTH_DATE).map(UserDto::toModel);
    }

    public Flux<User> listByAverageBmi() {
        return dao.findAll(SORT_AVERAGE_BMI).map(UserDto::toModel);
    }

}
