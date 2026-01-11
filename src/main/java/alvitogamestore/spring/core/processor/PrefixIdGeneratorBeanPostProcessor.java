package alvitogamestore.spring.core.processor;

import alvitogamestore.spring.core.aware.IdAware;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class PrefixIdGeneratorBeanPostProcessor implements BeanPostProcessor, Ordered {
    @Override
    public int getOrder() {
        return 2;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        log.info("Checking for Bean {}", beanName);
        if (bean instanceof IdAware) {
            log.info("Set Prefix Id for Bean {}", beanName);
            IdAware idAware = (IdAware) bean;
            idAware.setId("AGS-" + idAware.getId());
        }

        return bean;
    }
}
