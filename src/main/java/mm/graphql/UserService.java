package mm.graphql;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getUsers() {
        return userRepository.findAll().stream()
                .sorted(Comparator.comparing(User::getEmail, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    public User getUserById(UUID id) {
        return userRepository.findById(id).orElse(null);
    }

    public User createUser(UserInput input) {
        User user = User.builder()
                .id(UUID.randomUUID())
                .active(Boolean.TRUE.equals(input.active()))
                .email(input.email())
                .role(input.role())
                .build();
        return userRepository.save(user);
    }

    public User updateUser(UserInput input) {
        User existing = userRepository.findByEmailIgnoreCase(input.email())
                .orElseGet(() -> User.builder().id(UUID.randomUUID()).build());

        existing.setActive(Boolean.TRUE.equals(input.active()));
        existing.setEmail(input.email());
        existing.setRole(input.role());
        return userRepository.save(existing);
    }
}
