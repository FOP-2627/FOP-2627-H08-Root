package h08.nodesSimple;

import h08.interfaces.MyStringFunction;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * A node that applies a unary StringFunction to one operand.
 */
public class UnaryNode implements Node {

    private final MyStringFunction function;
    private final Node operand;

    /**
     * @param function the function to be applied to the one operand
     * @param operand  the single operand
     */
    public UnaryNode(MyStringFunction function, Node operand) {
        this.function = function;
        this.operand = operand;
    }

    @StudentImplementationRequired("H8.5.1")
    @Override
    public String evaluate() {
        return function.apply(operand.evaluate());
    }
}
