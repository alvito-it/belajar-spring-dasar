package alvitogamestore.spring.core;

import alvitogamestore.spring.core.service.AuthService;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import(value = {
        AuthService.class
})
public class AwareConfiguration {
}
