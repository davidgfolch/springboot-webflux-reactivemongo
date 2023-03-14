package com.lokiero.user.it;

import com.lokiero.user.dao.UserDao;
import com.lokiero.user.usecase.UserUC;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.util.Objects;

import static com.lokiero.user.Constants.USER_VALID;
import static com.lokiero.user.Constants.USER_VALID_2;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class UserBodyMassIndexIT extends BaseMongoTestcontainers {

    public static final int BMI_SIZE = 10;

    @Autowired
    private UserUC uc;
    @Autowired
    private UserDao dao;

    @Test
    void userAndBmi() {
        final var user1 = uc.saveOrUpdate(USER_VALID).block();
        final var user2 = uc.saveOrUpdate(USER_VALID_2).block();
        assertNotNull(user1);
        assertNotNull(user2);
        final var currentYear = LocalDate.now().getYear();
        final var entity1 = dao.findFirstByUsername(user1.username()).block();
        assertNotNull(entity1);
        for (int i = 0; i < BMI_SIZE; i++) {
            entity1.yearBmi().put(currentYear - i, entity1.averageBmi() - (i * 0.5));
        }
        assertNotNull(dao.save(entity1).block());
        final var user = Objects.requireNonNull(uc.list().collectList().block()).stream()
                .filter(u -> u.username().equals(user1.username()))
                .findFirst().get();
        final var userWithBmis = uc.saveOrUpdate(user).block(); //force average calculation in uc
        assertEquals(BMI_SIZE, userWithBmis.yearBmi().size());
        assertEquals(25.431660899653984, userWithBmis.averageBmi());
    }

}
