package alvitogamestore.spring.core;

import alvitogamestore.spring.core.processor.FooBeanFactoryPostProcessor;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import(value = {
        FooBeanFactoryPostProcessor.class
})
public class BeanFactoryPostProcessorConfiguration {
}
