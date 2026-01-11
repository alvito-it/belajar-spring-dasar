package alvitogamestore.spring.core;

import alvitogamestore.spring.core.data.Foo;
import alvitogamestore.spring.core.data.FooBar;
import alvitogamestore.spring.core.data.MultiFoo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class OptionalDITest {
    private ConfigurableApplicationContext context;

    @BeforeEach
    void setUp() {
        context = new AnnotationConfigApplicationContext(OptionalDIConfiguration.class);
    }

    @AfterEach
    void tearDown() {
        context.close();
    }

    @Test
    void getBeans() {
        Foo foo = context.getBean(Foo.class);
        FooBar fooBar = context.getBean(FooBar.class);

        Assertions.assertSame(foo, fooBar.getFoo());
        Assertions.assertNull(fooBar.getBar());
    }

    @Test
    void getBeansWithObjectProvider() {
        MultiFoo foos = context.getBean(MultiFoo.class);
        Assertions.assertEquals(3, foos.getFoos().size());
    }
}
