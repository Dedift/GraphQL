package mm.graphql.codefirst;

import java.util.Map;

public record GraphQlRequest(
        String query,
        String operationName,
        Map<String, Object> variables
) {
}
