package alvitogamestore.spring.core;

import alvitogamestore.spring.core.data.Bar;
import alvitogamestore.spring.core.data.Foo;
import alvitogamestore.spring.core.data.FooBar;
import alvitogamestore.spring.core.data.MultiFoo;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import java.util.Optional;

@Configuration
@Import(value = MultiFoo.class)
public class OptionalDIConfiguration {
    @Bean
    public Foo foo1() {
        return new Foo();
    }

    @Bean
    public Foo foo2() {
        return new Foo();
    }

    @Bean
    public Foo foo3() {
        return new Foo();
    }

    @Bean
    public FooBar fooBar(@Qualifier(value = "foo1") Optional<Foo> foo, Optional<Bar> bar) {
        return new FooBar(foo.orElse(null), bar.orElse(null));
    }
}
