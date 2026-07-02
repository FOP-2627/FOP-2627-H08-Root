package h08.nodesSimple;

import h08.Links;
import h08.TestUtils;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mockito;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.assertions.Context;
import org.tudalgo.algoutils.tutor.general.reflections.TypeLink;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
public class UnaryNodeTests {

    @ParameterizedTest
    @ValueSource(doubles = {1, 2, 3, 4, 5})
    public void testEvaluate(double value) {
        TypeLink myDoubleFunctionLink = Links.MY_DOUBLE_FUNCTION_LINK.get();
        Object myDoubleFunctionInstance = Mockito.mock(myDoubleFunctionLink.reflection(), invocation -> {
            if (TestUtils.methodSignatureEquals(invocation.getMethod(), "apply", double.class)) {
                return 2 * invocation.getArgument(0, Double.class);
            } else {
                return invocation.callRealMethod();
            }
        });
        Node node = () -> value + 2 * value;
        String nodeLambda = "() -> %f + 2 * %f".formatted(value, value);
        UnaryNode unaryNodeInstance = callObject(() -> Links.UNARY_NODE_CONSTRUCTOR_LINK.get()
            .invoke(myDoubleFunctionInstance, node));

        Context context = contextBuilder()
            .add("UnaryNode constructor argument 1", "x -> 2 * x")
            .add("UnaryNode constructor argument 2", nodeLambda)
            .build();
        assertEquals(2 * node.evaluate(), unaryNodeInstance.evaluate(), context,
            r -> "evaluate() did not return the correct value");
    }
}
