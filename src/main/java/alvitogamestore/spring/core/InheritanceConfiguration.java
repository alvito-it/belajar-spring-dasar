package alvitogamestore.spring.core;

import alvitogamestore.spring.core.service.MerchantServiceImpl;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import(value = {
        MerchantServiceImpl.class
})
public class InheritanceConfiguration {
}
