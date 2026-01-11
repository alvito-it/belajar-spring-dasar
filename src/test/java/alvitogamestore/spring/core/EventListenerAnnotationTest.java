package alvitogamestore.spring.core;

import alvitogamestore.spring.core.service.UserService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class EventListenerAnnotationTest {
    private ConfigurableApplicationContext ctx;

    @BeforeEach
    void setUp() {
        ctx = new AnnotationConfigApplicationContext(EventListenerAnnotationConfiguration.class);
    }

    @AfterEach
    void tearDown() {
        ctx.close();
    }

    @Test
    void getBeans() {
        UserService userService = ctx.getBean(UserService.class);
        userService.login("username", "password");
        userService.login("username", "rahasia");
        userService.login("alvito", "password");
        userService.login("madisyahputra", "rahasia");
    }
}
