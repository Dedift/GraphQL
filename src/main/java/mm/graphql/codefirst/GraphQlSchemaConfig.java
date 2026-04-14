package mm.graphql.codefirst;

import graphql.GraphQL;
import graphql.schema.GraphQLSchema;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static graphql.schema.GraphQLSchema.newSchema;

@Configuration
public class GraphQlSchemaConfig {

    @Bean
    GraphQL graphQL(GraphQlTypes graphQlTypes, GraphQlCodeRegistryFactory codeRegistryFactory) {
        GraphQLSchema schema = newSchema()
                .additionalType(graphQlTypes.uuidType())
                .codeRegistry(codeRegistryFactory.create())
                .query(graphQlTypes.queryType())
                .mutation(graphQlTypes.mutationType())
                .build();

        return GraphQL.newGraphQL(schema).build();
    }
}
