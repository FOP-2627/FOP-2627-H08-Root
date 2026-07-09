package h08.interfaces;

import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

/**
 * A functional interface representing a unary String -> String function.
 */
@StudentCreationRequired("H8.2.1")
@FunctionalInterface
public interface MyStringFunction {

    /**
     * Applies the unary function to the input parameter
     *
     * @param x the input parameter
     * @return the result of the function application
     */
    String apply(String x);

}
