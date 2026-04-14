package mm.graphql.codefirst;

import mm.graphql.Role;
import mm.graphql.UserInput;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class UserGraphQlMapper {

    public UserInput toUserInput(Map<String, Object> input) {
        return new UserInput(
                (Boolean) input.get("active"),
                (String) input.get("email"),
                input.get("role") == null ? null : Role.valueOf(input.get("role").toString())
        );
    }
}
