package alvitogamestore.spring.core;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {
        "alvitogamestore.spring.core.repository",
        "alvitogamestore.spring.core.service",
        "alvitogamestore.spring.core.configuration",
})
public class QualifierConfiguration {
}
