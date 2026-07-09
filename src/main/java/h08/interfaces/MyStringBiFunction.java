package h08.interfaces;

import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

/**
 * A functional interface representing a binary (String, String) -> String function.
 */
@StudentCreationRequired("H8.3.1")
@FunctionalInterface
public interface MyStringBiFunction {

    /**
     * Applies this binary function to the two input parameters
     *
     * @param x the first/left input parameter
     * @param y the second/right input parameter
     * @return the result of the function application
     */
    String apply(String x, String y);

}
