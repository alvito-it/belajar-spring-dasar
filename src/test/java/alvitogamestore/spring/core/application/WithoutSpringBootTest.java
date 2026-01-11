package alvitogamestore.spring.core.application;

import alvitogamestore.spring.core.data.Foo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class WithoutSpringBootTest {
    private ConfigurableApplicationContext ctx;

    @BeforeEach
    void setUp() {
        ctx = new AnnotationConfigApplicationContext(FooApplication.class);
    }

    @AfterEach
    void tearDown() {
        ctx.close();
    }

    @Test
    void getBeans() {
        Foo foo = ctx.getBean("foo2", Foo.class);
    }
}
