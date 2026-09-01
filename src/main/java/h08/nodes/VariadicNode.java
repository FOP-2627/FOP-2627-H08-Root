package h08.nodes;

import h08.interfaces.MyStringVariadicFunction;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * A node that supplies a string value with an arbitrary amount of operands(variadic operation):
 * {@link MyStringVariadicFunction}.
 */
public class VariadicNode implements Node {

    private final MyStringVariadicFunction function;
    private final Node[] operands;

    /**
     * @param function the function to be applied to the operands
     * @param operands the operands to apply the function to
     */
    @DoNotTouch
    public VariadicNode(MyStringVariadicFunction function, Node... operands) {
        this.function = function;
        this.operands = operands;
    }

    /**
     * Evaluates all operands and applies the variadic function to their results.
     *
     * @return the result of the variadic function application
     */
    @StudentImplementationRequired("H8.5.3")
    @Override
    public String evaluate() {
        String[] evaluatedOperands = new String[operands.length];
        for (int i = 0; i < operands.length; i++) {
            evaluatedOperands[i] = operands[i].evaluate();
        }
        return function.apply(evaluatedOperands);
    }
}
