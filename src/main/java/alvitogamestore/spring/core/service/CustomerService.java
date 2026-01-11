package alvitogamestore.spring.core.service;

import alvitogamestore.spring.core.repository.CustomerRepository;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class CustomerService {
    @Getter
    @Autowired
    @Qualifier(value = "normalCustomerRepository")
    private CustomerRepository customerRepository;
}
