package mm.graphql.resolver;

import lombok.RequiredArgsConstructor;
import mm.graphql.User;
import mm.graphql.UserInput;
import mm.graphql.UserService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class UserMutationResolver {

    private final UserService userService;

    @MutationMapping
    public User createUser(@Argument("input") UserInput input) {
        return userService.createUser(input);
    }

    @MutationMapping
    public User updateUser(@Argument("input") UserInput input) {
        return userService.updateUser(input);
    }
}
