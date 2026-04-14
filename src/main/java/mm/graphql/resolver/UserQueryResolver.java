package mm.graphql.resolver;

import lombok.RequiredArgsConstructor;
import mm.graphql.User;
import mm.graphql.UserService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.UUID;

@Controller
@RequiredArgsConstructor
public class UserQueryResolver {

    private final UserService userService;

    @QueryMapping
    public List<User> users() {
        return userService.getUsers();
    }

    @QueryMapping
    public User user(@Argument UUID id) {
        return userService.getUserById(id);
    }
}
