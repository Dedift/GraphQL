package mm.graphql.codefirst;

import graphql.ExecutionInput;
import graphql.GraphQL;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/graphql")
@RequiredArgsConstructor
public class GraphQlController {

    private final GraphQL graphQL;

    @PostMapping
    public Map<String, Object> execute(@RequestBody GraphQlRequest request) {
        ExecutionInput executionInput = ExecutionInput.newExecutionInput()
                .query(request.query())
                .operationName(request.operationName())
                .variables(request.variables() == null ? Map.of() : request.variables())
                .build();

        return graphQL.execute(executionInput).toSpecification();
    }
}
