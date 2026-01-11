package alvitogamestore.spring.core;

import alvitogamestore.spring.core.repository.CustomerRepository;
import alvitogamestore.spring.core.service.CustomerService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class FieldDITest {
    private ConfigurableApplicationContext context;

    @BeforeEach
    void setUp() {
        context = new AnnotationConfigApplicationContext(FieldDIConfiguration.class);
    }

    @AfterEach
    void tearDown() {
        context.close();
    }

    @Test
    void getBeans() {
        CustomerService customerService = context.getBean(CustomerService.class);
        CustomerRepository customerRepository = context.getBean(CustomerRepository.class);

        Assertions.assertSame(customerRepository, customerService.getCustomerRepository());
    }
}
