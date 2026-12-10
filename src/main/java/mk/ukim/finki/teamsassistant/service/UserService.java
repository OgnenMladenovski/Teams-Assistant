package mk.ukim.finki.teamsassistant.service;

import lombok.RequiredArgsConstructor;
import mk.ukim.finki.teamsassistant.model.User;
import mk.ukim.finki.teamsassistant.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Корисникот не постои: " + id));
    }

    public User create(String email, String username, String password, String fullName) {
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Постои корисник со тој email.");
        }
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Постои корисник со тоа корисничко име.");
        }
        return userRepository.save(new User(email, username, password, fullName));
    }
}