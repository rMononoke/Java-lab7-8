package mpt.it.app.security;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Profile("!practice7")
public class SecurityInitializer implements ApplicationRunner {
    private final AppUserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public SecurityInitializer(AppUserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (repository.count() == 0) {
            repository.saveAll(java.util.List.of(
                    new AppUser("user@test.com", passwordEncoder.encode("user123"), Role.USER),
                    new AppUser("admin@test.com", passwordEncoder.encode("admin123"), Role.ADMIN)
            ));
        }
    }
}
