package alvitogamestore.spring.core.application;

import alvitogamestore.spring.core.data.Foo;
import alvitogamestore.spring.core.listener.AppStartingListener;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
@Slf4j
public class FooApplication {
    @Bean
    public Foo foo() {
        return new Foo();
    }

//    public static void main(String[] args) {
//        ConfigurableApplicationContext ctx = SpringApplication.run(FooApplication.class, args);
//        Foo foo = ctx.getBean(Foo.class);
//
//        log.info(foo.toString());
//    }

//    public static void main(String[] args) {
//        SpringApplication application = new SpringApplication(FooApplication.class);
//        application.setBannerMode(Banner.Mode.OFF);
//        application.setListeners(List.of(
//                new AppStartingListener()
//        ));
//
//        ConfigurableApplicationContext ctx = application.run(args);
//
//        Foo foo = ctx.getBean(Foo.class);
//        log.info(foo.toString());
//    }
}
