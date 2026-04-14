package mm.graphql.codefirst;

import graphql.schema.DataFetcher;
import graphql.schema.FieldCoordinates;
import graphql.schema.GraphQLCodeRegistry;
import mm.graphql.UserService;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Objects;

@Component
public class GraphQlCodeRegistryFactory {

    private final UserService userService;
    private final UserGraphQlMapper userGraphQlMapper;

    public GraphQlCodeRegistryFactory(UserService userService, UserGraphQlMapper userGraphQlMapper) {
        this.userService = userService;
        this.userGraphQlMapper = userGraphQlMapper;
    }

    public GraphQLCodeRegistry create() {
        return GraphQLCodeRegistry.newCodeRegistry()
                .dataFetcher(
                        FieldCoordinates.coordinates("Query", "users"),
                        (DataFetcher<?>) _ -> userService.getUsers()
                )
                .dataFetcher(
                        FieldCoordinates.coordinates("Query", "user"),
                        (DataFetcher<?>) environment -> userService.getUserById(environment.getArgument("id"))
                )
                .dataFetcher(
                        FieldCoordinates.coordinates("Mutation", "createUser"),
                        (DataFetcher<?>) environment -> userService.createUser(
                                userGraphQlMapper.toUserInput(requiredInput(environment.getArgument("input")))
                        )
                )
                .dataFetcher(
                        FieldCoordinates.coordinates("Mutation", "updateUser"),
                        (DataFetcher<?>) environment -> userService.updateUser(
                                userGraphQlMapper.toUserInput(requiredInput(environment.getArgument("input")))
                        )
                )
                .build();
    }

    private Map<String, Object> requiredInput(Object argument) {
        @SuppressWarnings("unchecked")
        Map<String, Object> input = (Map<String, Object>) Objects.requireNonNull(argument);
        return input;
    }
}
