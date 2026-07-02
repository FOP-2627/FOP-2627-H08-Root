package h08.nodesSimple;

import h08.Links;
import h08.TestUtils;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.mockito.Mockito;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.assertions.Context;
import org.tudalgo.algoutils.tutor.general.reflections.TypeLink;

import java.util.function.DoubleBinaryOperator;

import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
public class BinaryNodeTests {

    @ParameterizedTest
    @ArgumentsSource(TestUtils.CartesianProductProvider_5x5.class)
    public void testEvaluate_commutative(double left, double right) {
        testEvaluate(Double::sum,
            "(x, y) -> x + y",
            () -> left,
            "() -> " + left,
            () -> right,
            "() -> " + right);
    }

    @ParameterizedTest
    @ArgumentsSource(TestUtils.CartesianProductProvider_5x5.class)
    public void testEvaluate_nonCommutative(double left, double right) {
        testEvaluate((x, y) -> x / y,
            "(x, y) -> x / y",
            () -> left,
            "() -> " + left,
            () -> right,
            "() -> " + right);
    }

    private void testEvaluate(DoubleBinaryOperator function,
                              String functionExpression,
                              Node left,
                              String leftExpression,
                              Node right,
                              String rightExpression) {
        TypeLink myDoubleBiFunctionLink = Links.MY_DOUBLE_BI_FUNCTION_LINK.get();
        Object myDoubleBiFunctionInstance = Mockito.mock(myDoubleBiFunctionLink.reflection(), invocation -> {
            if (TestUtils.methodSignatureEquals(invocation.getMethod(), "apply", double.class, double.class)) {
                return function.applyAsDouble(invocation.getArgument(0), invocation.getArgument(1));
            } else {
                return invocation.callRealMethod();
            }
        });
        BinaryNode binaryNodeInstance = callObject(() -> Links.BINARY_NODE_CONSTRUCTOR_LINK.get()
            .invoke(myDoubleBiFunctionInstance, left, right));

        Context context = contextBuilder()
            .add("BinaryNode constructor argument 1", functionExpression)
            .add("BinaryNode constructor argument 2", leftExpression)
            .add("BinaryNode constructor argument 3", rightExpression)
            .build();
        assertEquals(function.applyAsDouble(left.evaluate(), right.evaluate()), binaryNodeInstance.evaluate(), context,
            r -> "evaluate() did not return the correct value");
    }
}
