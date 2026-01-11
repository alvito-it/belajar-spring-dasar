package alvitogamestore.spring.core;

import alvitogamestore.spring.core.listener.LoginAgainSuccessListener;
import alvitogamestore.spring.core.listener.LoginSuccessListener;
import alvitogamestore.spring.core.service.UserService;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import(value = {
        LoginSuccessListener.class,
        LoginAgainSuccessListener.class,
        UserService.class
})
public class EventListenerConfiguration {
}
