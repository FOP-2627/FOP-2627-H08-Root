package h08.nodes;

import h08.interfaces.MyStringFunction;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * A node that supplies a string value with one operand (unary operation): {@link MyStringFunction}.
 */
public class UnaryNode implements Node {

    private final MyStringFunction function;
    private final Node operand;

    /**
     * @param function the function to be applied to the one operand
     * @param operand  the single operand
     */
    @DoNotTouch
    public UnaryNode(MyStringFunction function, Node operand) {
        this.function = function;
        this.operand = operand;
    }

    /**
     * Evaluates the operand and applies the unary function to its result.
     *
     * @return the result of the unary function application
     */
    @StudentImplementationRequired("H8.5.1")
    @Override
    public String evaluate() {
        return function.apply(operand.evaluate());
    }
}
