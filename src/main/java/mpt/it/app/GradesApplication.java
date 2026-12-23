package mpt.it.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
public class GradesApplication {
    public static void main(String[] args) {
        SpringApplication.run(GradesApplication.class, args);
    }

    @Configuration(proxyBeanMethods = false)
    @Profile("practice7")
    @EntityScan("mpt.it.app.model")
    @EnableJpaRepositories("mpt.it.app.repository")
    static class Practice7Entities {
    }
}
