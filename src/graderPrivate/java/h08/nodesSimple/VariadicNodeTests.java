package h08.nodesSimple;

import h08.Links;
import h08.TestUtils;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.mockito.Mockito;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.assertions.Context;
import org.tudalgo.algoutils.tutor.general.reflections.TypeLink;

import java.util.Arrays;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
public class VariadicNodeTests {

    @ParameterizedTest
    @ArgumentsSource(TestUtils.SeriesProvider_5.class)
    public void testEvaluate_associative(double[] values) {
        testEvaluate(vals -> Arrays.stream(vals).reduce(Double::sum).orElseThrow(),
            """
                values -> {
                        double result = 0;
                        for (double value : values) {
                            result += value;
                        }
                        return result;
                    }""",
            Arrays.stream(values).mapToObj(value -> (Node) () -> value).toArray(Node[]::new),
            Arrays.stream(values).mapToObj(value -> "() -> " + value).toArray(String[]::new));
    }

    @ParameterizedTest
    @ArgumentsSource(TestUtils.SeriesProvider_5.class)
    public void testEvaluate_nonAssociative(double[] values) {
        testEvaluate(vals -> Arrays.stream(vals).reduce((x, y) -> x - y).orElseThrow(),
            """
            values -> {
                    double result = 0;
                    for (double value : values) {
                        result -= value;
                    }
                    return result;
                }""",
            Arrays.stream(values).mapToObj(value -> (Node) () -> value).toArray(Node[]::new),
            Arrays.stream(values).mapToObj(value -> "() -> " + value).toArray(String[]::new));
    }

    private void testEvaluate(ArrayFunction function,
                              String functionExpression,
                              Node[] nodes,
                              String[] nodeExpressions) {
        TypeLink myDoubleArrayFunctionLink = Links.MY_DOUBLE_ARRAY_FUNCTION_LINK.get();
        Object myDoubleArrayFunctionInstance = Mockito.mock(myDoubleArrayFunctionLink.reflection(), invocation -> {
            if (TestUtils.methodSignatureEquals(invocation.getMethod(), "apply", double[].class)) {
                return function.apply(invocation.getArgument(0));
            } else {
                return invocation.callRealMethod();
            }
        });
        VariadicNode arrayNodeInstance = callObject(() -> Links.ARRAY_NODE_CONSTRUCTOR_LINK.get()
            .invoke(myDoubleArrayFunctionInstance, nodes));

        Context context = contextBuilder()
            .add("ArrayNode constructor argument 1", functionExpression)
            .add("ArrayNode constructor argument 2", String.join(", ", nodeExpressions))
            .build();
        assertEquals(function.apply(Arrays.stream(nodes).mapToDouble(Node::evaluate).toArray()), arrayNodeInstance.evaluate(), context,
            r -> "evaluate() did not return the correct value");
    }

    private interface ArrayFunction {
        double apply(double[] values);
    }
}
