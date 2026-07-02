package h08.nodesSimple;

import h08.Links;
import h08.TestUtils;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mockito;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.assertions.Context;
import org.tudalgo.algoutils.tutor.general.reflections.TypeLink;

import java.lang.reflect.Array;

import static h08.TestUtils.assertDoubleEquals;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
public class ChainNodeTests {

    @ParameterizedTest
    @ValueSource(doubles = {1, 2, 3, 4, 5})
    public void testEvaluate_oneOp(double value) {
        TypeLink myDoubleFunctionLink = Links.MY_DOUBLE_FUNCTION_LINK.get();
        Node node = () -> value;
        String nodeLambda = "() -> %f".formatted(value);
        Object functionsArray = Array.newInstance(myDoubleFunctionLink.reflection(), 1);
        Array.set(functionsArray, 0, Mockito.mock(myDoubleFunctionLink.reflection(), invocation -> {
            if (TestUtils.methodSignatureEquals(invocation.getMethod(), "apply", double.class)) {
                return invocation.getArgument(0, Double.class) + 1;
            } else {
                return invocation.callRealMethod();
            }
        }));
        ChainNode chainNodeInstance = callObject(() -> Links.CHAIN_NODE_CONSTRUCTOR_LINK.get()
            .invoke(node, functionsArray));

        Context context = contextBuilder()
            .add("ChainNode constructor argument 1", nodeLambda)
            .add("ChainNode constructor argument 2", "[x -> x + 1]")
            .build();
        assertDoubleEquals(node.evaluate() + 1, chainNodeInstance.evaluate(), 1e-6, context,
            r -> "evaluate() did not return the correct value");
    }

    @ParameterizedTest
    @ValueSource(doubles = {1, 2, 3, 4, 5})
    public void testEvaluate_nonCommutativeOps(double value) {
        TypeLink myDoubleFunctionLink = Links.MY_DOUBLE_FUNCTION_LINK.get();
        Node node = () -> value;
        String nodeLambda = "() -> %f".formatted(value);
        Object functionsArray = Array.newInstance(myDoubleFunctionLink.reflection(), 3);
        Array.set(functionsArray, 0, Mockito.mock(myDoubleFunctionLink.reflection(), invocation -> {
            if (TestUtils.methodSignatureEquals(invocation.getMethod(), "apply", double.class)) {
                return invocation.getArgument(0, Double.class) - 1;
            } else {
                return invocation.callRealMethod();
            }
        }));
        Array.set(functionsArray, 1, Mockito.mock(myDoubleFunctionLink.reflection(), invocation -> {
            if (TestUtils.methodSignatureEquals(invocation.getMethod(), "apply", double.class)) {
                return invocation.getArgument(0, Double.class) / 2;
            } else {
                return invocation.callRealMethod();
            }
        }));
        Array.set(functionsArray, 2, Mockito.mock(myDoubleFunctionLink.reflection(), invocation -> {
            if (TestUtils.methodSignatureEquals(invocation.getMethod(), "apply", double.class)) {
                return invocation.getArgument(0, Double.class) - 10;
            } else {
                return invocation.callRealMethod();
            }
        }));
        ChainNode chainNodeInstance = callObject(() -> Links.CHAIN_NODE_CONSTRUCTOR_LINK.get()
            .invoke(node, functionsArray));

        Context context = contextBuilder()
            .add("ChainNode constructor argument 1", nodeLambda)
            .add("ChainNode constructor argument 2", "[x -> x - 1, x -> x / 2, x -> x - 10]")
            .build();
        assertDoubleEquals((node.evaluate() - 1) / 2 - 10, chainNodeInstance.evaluate(), 1e-6, context,
            r -> "evaluate() did not return the correct value");
    }
}
