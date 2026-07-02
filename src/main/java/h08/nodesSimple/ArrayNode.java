package h08.nodesSimple;

import h08.functions.MyStringArrayFunction;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

/**
 * A node that applies a StringArrayFunction to an arbitrary amount of operands.
 */
public class ArrayNode implements Node {

    private final MyStringArrayFunction function;
    private final Node[] operands;

    /**
     * @param function the function to be applied to the operands
     * @param operands the operands to apply the function to
     */
    public ArrayNode(MyStringArrayFunction function, Node... operands) {
        this.function = function;
        this.operands = operands;
    }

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
