package alvitogamestore.spring.core;

import alvitogamestore.spring.core.data.Bar;
import alvitogamestore.spring.core.data.Foo;
import alvitogamestore.spring.core.scope.DoubletonScope;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.config.CustomScopeConfigurer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
@Slf4j
public class CustomScopeConfiguration {
    @Bean
    public CustomScopeConfigurer customScopeConfigurer() {
        CustomScopeConfigurer configurer = new CustomScopeConfigurer();
        configurer.addScope("doubleton", new DoubletonScope());
        return configurer;
    }

    @Bean
    @Scope(value = "prototype")
    public Foo foo() {
        log.info("Create new Foo");
        return new Foo();
    }

    @Bean
    @Scope(value = "doubleton")
    public Bar bar() {
        log.info("Create new Bar");
        return new Bar();
    }
}
