package alvitogamestore.spring.core;

import alvitogamestore.spring.core.client.PaymentGatewayClient;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class FactoryTest {
    private ConfigurableApplicationContext applicationContext;

    @BeforeEach
    void setUp() {
        applicationContext = new AnnotationConfigApplicationContext(FactoryConfiguration.class);
    }

    @AfterEach
    void tearDown() {
        applicationContext.close();
    }

    @Test
    void getBeans() {
        PaymentGatewayClient client = applicationContext.getBean(PaymentGatewayClient.class);
        Assertions.assertEquals("https://example.com", client.getEndpoint());
        Assertions.assertEquals("PUBLIC", client.getPublicKey());
        Assertions.assertEquals("PRIVATE", client.getPrivateKey());
    }
}
