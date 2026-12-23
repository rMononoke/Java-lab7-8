package mpt.it.app.security;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.regex.Pattern;
import org.springframework.context.annotation.Profile;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@Profile("!practice7")
public class AuthController {
    private static final Pattern EMAIL = Pattern.compile("[^@\\s]+@[^@\\s]+\\.[^@\\s]+");
    private final AppUserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AppUserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new RegistrationForm("", ""));
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("user") RegistrationForm form, Model model) {
        String email = form.email() == null ? "" : form.email().strip().toLowerCase(Locale.ROOT);
        String password = form.password();
        if (email.length() > 255 || !EMAIL.matcher(email).matches()) {
            return registrationError(model, email, "Введите корректный email.");
        }
        if (password == null || password.isBlank() || password.length() < 6
                || password.getBytes(StandardCharsets.UTF_8).length > 72) {
            return registrationError(model, email, "Пароль должен содержать от 6 символов до 72 байт.");
        }
        try {
            repository.saveAndFlush(new AppUser(email, passwordEncoder.encode(password), Role.USER));
        } catch (DataIntegrityViolationException exception) {
            if (repository.findByEmail(email).isEmpty()) {
                throw exception;
            }
            return registrationError(model, email, "Этот email уже зарегистрирован.");
        }
        return "redirect:/login?registered";
    }

    private String registrationError(Model model, String email, String message) {
        model.addAttribute("user", new RegistrationForm(email, ""));
        model.addAttribute("registrationError", message);
        return "register";
    }

    public record RegistrationForm(String email, String password) {
    }
}
