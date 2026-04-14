package mm.graphql;

public record UserInput(
        Boolean active,
        String email,
        Role role
){}