package mk.ukim.finki.teamsassistant.config;

import lombok.RequiredArgsConstructor;
import mk.ukim.finki.teamsassistant.repository.UserRepository;
import mk.ukim.finki.teamsassistant.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// TODO: DELETE LATER - Only for testing purposes
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final UserService userService;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            userService.create("demo@finki.ukim.mk", "demo", "demo", "Demo Корисник");
        }
    }
}