package alvitogamestore.spring.core;

import alvitogamestore.spring.core.service.AuthService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AwareTest {
    private ConfigurableApplicationContext applicationContext;

    @BeforeEach
    void setUp() {
        applicationContext = new AnnotationConfigApplicationContext(AwareConfiguration.class);
    }

    @AfterEach
    void tearDown() {
        applicationContext.close();
    }

    @Test
    void getBeans() {
        AuthService authService = applicationContext.getBean(AuthService.class);

        Assertions.assertEquals("alvitogamestore.spring.core.service.AuthService", authService.getBeanName());
        Assertions.assertSame(applicationContext, authService.getApplicationContext());
    }
}
