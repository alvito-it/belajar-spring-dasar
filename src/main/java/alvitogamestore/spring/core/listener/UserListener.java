package alvitogamestore.spring.core.listener;

import alvitogamestore.spring.core.event.LoginSuccessEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class UserListener {
    // The different from Application Listener interface is
    // Event Listener annotation usage can have multiple event in 1 bean

    @EventListener(classes = {
            LoginSuccessEvent.class
    })
    public void onLoginSuccessEvent(LoginSuccessEvent event) {
        log.info("Success login for user {}", event.getUser());
    }

    @EventListener(classes = {
            LoginSuccessEvent.class
    })
    public void onLoginSuccessEvent2(LoginSuccessEvent event) {
        log.info("Success login again 2 for user {}", event.getUser());
    }

    @EventListener(classes = {
            LoginSuccessEvent.class
    })
    public void onLoginSuccessEvent3(LoginSuccessEvent event) {
        log.info("Success login again 3 for user {}", event.getUser());
    }
}
