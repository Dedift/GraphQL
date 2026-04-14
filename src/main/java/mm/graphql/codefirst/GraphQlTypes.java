package mm.graphql.codefirst;

import graphql.scalars.ExtendedScalars;
import graphql.schema.GraphQLArgument;
import graphql.schema.GraphQLEnumType;
import graphql.schema.GraphQLInputObjectField;
import graphql.schema.GraphQLInputObjectType;
import graphql.schema.GraphQLInputType;
import graphql.schema.GraphQLObjectType;
import mm.graphql.Role;
import org.springframework.stereotype.Component;

import static graphql.Scalars.GraphQLBoolean;
import static graphql.Scalars.GraphQLString;
import static graphql.schema.GraphQLFieldDefinition.newFieldDefinition;
import static graphql.schema.GraphQLInputObjectField.newInputObjectField;
import static graphql.schema.GraphQLInputObjectType.newInputObject;
import static graphql.schema.GraphQLList.list;
import static graphql.schema.GraphQLNonNull.nonNull;
import static graphql.schema.GraphQLObjectType.newObject;

@Component
public class GraphQlTypes {

    private final graphql.schema.GraphQLScalarType uuidType = ExtendedScalars.UUID;

    private final GraphQLEnumType roleType = GraphQLEnumType.newEnum()
            .name("Role")
            .value(Role.ADMIN.name(), Role.ADMIN)
            .value(Role.USER.name(), Role.USER)
            .value(Role.GUEST.name(), Role.GUEST)
            .build();

    private final GraphQLObjectType userType = newObject()
            .name("User")
            .field(newFieldDefinition().name("id").type(uuidType))
            .field(newFieldDefinition().name("active").type(GraphQLBoolean))
            .field(newFieldDefinition().name("email").type(GraphQLString))
            .field(newFieldDefinition().name("role").type(roleType))
            .build();

    private final GraphQLInputObjectType userInputType = newInputObject()
            .name("UserInput")
            .field(inputField("active", GraphQLBoolean))
            .field(inputField("email", GraphQLString))
            .field(inputField("role", roleType))
            .build();

    private final GraphQLObjectType queryType = newObject()
            .name("Query")
            .field(newFieldDefinition()
                    .name("users")
                    .type(nonNull(list(nonNull(userType)))))
            .field(newFieldDefinition()
                    .name("user")
                    .type(userType)
                    .argument(argument("id", uuidType)))
            .build();

    private final GraphQLObjectType mutationType = newObject()
            .name("Mutation")
            .field(newFieldDefinition()
                    .name("createUser")
                    .type(nonNull(userType))
                    .argument(argument("input", nonNull(userInputType))))
            .field(newFieldDefinition()
                    .name("updateUser")
                    .type(nonNull(userType))
                    .argument(argument("input", nonNull(userInputType))))
            .build();

    public graphql.schema.GraphQLScalarType uuidType() {
        return uuidType;
    }

    public GraphQLObjectType queryType() {
        return queryType;
    }

    public GraphQLObjectType mutationType() {
        return mutationType;
    }

    private GraphQLInputObjectField inputField(String name, GraphQLInputType type) {
        return newInputObjectField()
                .name(name)
                .type(type)
                .build();
    }

    private GraphQLArgument argument(String name, GraphQLInputType type) {
        return GraphQLArgument.newArgument()
                .name(name)
                .type(type)
                .build();
    }
}
