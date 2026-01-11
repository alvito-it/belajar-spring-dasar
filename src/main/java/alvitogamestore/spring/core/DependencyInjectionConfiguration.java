package alvitogamestore.spring.core;

import alvitogamestore.spring.core.data.Bar;
import alvitogamestore.spring.core.data.Foo;
import alvitogamestore.spring.core.data.FooBar;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class DependencyInjectionConfiguration {
//    @Bean
//    public Foo foo() {
//        Foo foo = new Foo();
//        return foo;
//    }

    @Primary
    @Bean(value = "fooFirst")
    public Foo foo1() {
        Foo foo = new Foo();
        return foo;
    }

    @Bean(value = "fooSecond")
    public Foo foo2() {
        Foo foo = new Foo();
        return foo;
    }

    @Bean
    public Bar bar() {
        Bar bar = new Bar();
        return bar;
    }

    @Bean
    public FooBar fooBar(@Qualifier(value = "fooSecond") Foo foo, Bar bar) {
        FooBar fooBar = new FooBar(foo, bar);
        return fooBar;
    }
}
