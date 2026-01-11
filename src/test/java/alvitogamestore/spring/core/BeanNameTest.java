package alvitogamestore.spring.core;

import alvitogamestore.spring.core.data.Foo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class BeanNameTest {
    private ApplicationContext context;

    @BeforeEach
    void setUp() {
        context = new AnnotationConfigApplicationContext(BeanNameConfiguration.class);
    }

    @Test
    void get() {
        Foo foo1 = context.getBean(Foo.class);
        Foo foo2 = context.getBean("fooFirst", Foo.class);
        Foo foo3 = context.getBean("fooSecond", Foo.class);

        Assertions.assertSame(foo1, foo2);
        Assertions.assertNotSame(foo2, foo3);
    }
}
