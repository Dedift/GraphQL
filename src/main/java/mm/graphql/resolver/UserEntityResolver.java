package mm.graphql.resolver;

import lombok.RequiredArgsConstructor;
import mm.graphql.User;
import mm.graphql.UserService;
import org.springframework.graphql.data.federation.EntityMapping;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.stereotype.Controller;

import java.util.UUID;

@Controller
@RequiredArgsConstructor
public class UserEntityResolver {

    private final UserService userService;

    @EntityMapping
    public User user(@Argument UUID id) {
        return userService.getUserById(id);
    }
}
