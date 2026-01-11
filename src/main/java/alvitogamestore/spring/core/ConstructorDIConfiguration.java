package alvitogamestore.spring.core;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {
        "alvitogamestore.spring.core.service",
        "alvitogamestore.spring.core.repository"
})
public class ConstructorDIConfiguration {
}
