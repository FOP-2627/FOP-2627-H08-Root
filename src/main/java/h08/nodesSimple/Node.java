package h08.nodesSimple;

import h08.interfaces.MyStringFunction;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * Represents a string expression which can be evaluated to its result.
 * Implementors will provide evaluation logic depending on their operand count.
 */
public interface Node {

    /**
     * Evaluates this expression, i.e. computes the String that is the result of this expression.
     *
     * @return the result of this expression
     */
    String evaluate();

    @StudentImplementationRequired("H8.6")
    static Node[] forEachNode(MyStringFunction function, Node... nodes) {
        Node[] result = new Node[nodes.length];
        for (int i = 0; i < nodes.length; i++) {
            result[i] = new UnaryNode(function, nodes[i]);
        }
        return result;
    }
}
