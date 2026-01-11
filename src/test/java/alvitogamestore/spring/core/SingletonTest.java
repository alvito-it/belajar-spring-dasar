package alvitogamestore.spring.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SingletonTest {
    @Test
    void create() {
        Database database1 = Database.getInstance();
        Database database2 = Database.getInstance();

        Assertions.assertEquals(database1, database2);
        Assertions.assertSame(database1, database2);
    }
}
