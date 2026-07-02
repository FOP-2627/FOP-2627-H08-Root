package h08.nodesSimple;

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

}
