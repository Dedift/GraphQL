package mm.graphql.resolver;

import mm.graphql.User;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

@Controller
public class UserFieldResolver {

    @SchemaMapping(typeName = "User", field = "email")
    public String email(User user) {
        return user.getEmail();
    }
}
