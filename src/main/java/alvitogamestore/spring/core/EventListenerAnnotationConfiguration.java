package alvitogamestore.spring.core;

import alvitogamestore.spring.core.listener.UserListener;
import alvitogamestore.spring.core.service.UserService;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import(value = {
        UserService.class,
        UserListener.class
})
public class EventListenerAnnotationConfiguration {
}
