package h08.nodesSimple;

import h08.functions.MyStringFunction;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * A node that summarizes a chain of unary function applications to one node
 * using composition.
 */
public class ChainNode implements Node {
    private final Node node;
    private final MyStringFunction[] functions;

    /**
     * @param node      the single operand to start with
     * @param functions all functions to be applied in a chain (starting with the first one)
     */
    public ChainNode(Node node, MyStringFunction... functions) {
        this.node = node;
        this.functions = functions;
    }

    @Override
    @StudentImplementationRequired("H8.7.1")
    public String evaluate() {
        String result = node.evaluate();
        for (MyStringFunction function : functions) {
            result = function.apply(result);
        }
        return result;
    }
}
