package h08;

import h08.nodesComplex.MyChainedFunction;
import h08.nodesSimple.ChainNode;
import h08.nodesSimple.Node;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.sourcegrade.jagr.api.rubric.TestForSubmission;
import org.tudalgo.algoutils.tutor.general.assertions.Context;

import static h08.TestUtils.assertDoubleEquals;
import static org.tudalgo.algoutils.tutor.general.assertions.Assertions2.*;

@TestForSubmission
public class MyChainedFunctionTests {

    @ParameterizedTest
    @ValueSource(doubles = {1, 2, 3, 4, 5})
    public void testAdd2Sqrt(double value) {
        Context context = contextBuilder()
            .add("add2sqrt argument 1", "() -> " + value)
            .build();
        Node add2sqrtNode = callObject(() -> MyChainedFunction.add2sqrt(() -> value), context,
            r -> "An exception occurred while invoking MyChainedFunction.add2sqrt(Node)");

        assertDoubleEquals(Math.sqrt(value + 2), add2sqrtNode.evaluate(), 1e-6, context,
            r -> "The node returned by MyChainedFunction.add2sqrt(Node) did not evaluate to the correct value");
    }

    @Test
    public void testVA() {
        Context context = contextBuilder()
            .add("add2sqrt argument 1", "() -> 1")
            .build();
        Node add2sqrtNode = callObject(() -> MyChainedFunction.add2sqrt(() -> 1), context,
            r -> "An exception occurred while invoking MyChainedFunction.add2sqrt(Node)");

        assertTrue(add2sqrtNode instanceof ChainNode, context,
            r -> "The node returned by MyChainedFunction.add2sqrt(Node) is not an instance of ChainNode");
    }
}
