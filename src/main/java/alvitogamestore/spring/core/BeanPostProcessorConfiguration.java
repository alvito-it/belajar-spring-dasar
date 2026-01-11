package alvitogamestore.spring.core;

import alvitogamestore.spring.core.data.Car;
import alvitogamestore.spring.core.processor.IdGeneratorBeanPostProcessor;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import(value = {
        Car.class,
        IdGeneratorBeanPostProcessor.class
})
public class BeanPostProcessorConfiguration {
}
