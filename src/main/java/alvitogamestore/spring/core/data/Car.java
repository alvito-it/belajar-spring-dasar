package alvitogamestore.spring.core.data;

import alvitogamestore.spring.core.aware.IdAware;
import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class Car implements IdAware {
    private String id;
}
