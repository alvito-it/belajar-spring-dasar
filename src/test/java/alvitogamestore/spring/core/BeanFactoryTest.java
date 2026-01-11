package alvitogamestore.spring.core;

import alvitogamestore.spring.core.data.Foo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class BeanFactoryTest {
    private ConfigurableApplicationContext applicationContext;

    @BeforeEach
    void setUp() {
        applicationContext = new AnnotationConfigApplicationContext(OptionalDIConfiguration.class);
    }

    @AfterEach
    void tearDown() {
        applicationContext.close();
    }

    @Test
    void getBeans() {
        ObjectProvider<Foo> fooObjectProvider = applicationContext.getBeanProvider(Foo.class);
        List<Foo> foos = fooObjectProvider.stream().collect(Collectors.toList());

        System.out.println(foos);

        String[] beans = applicationContext.getBeanNamesForType(Foo.class);
        System.out.println(Arrays.toString(beans));

        Map<String, Foo> beansOfType = applicationContext.getBeansOfType(Foo.class);
        System.out.println(beansOfType);
    }
}
