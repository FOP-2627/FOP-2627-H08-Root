package h08.functions;

import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

/**
 * A functional interface representing n-ary String[] -> String functions.
 */
@StudentCreationRequired("H8.4.1")
@FunctionalInterface
public interface MyStringArrayFunction {

    /**
     * Applies this n-ary function to the input parameters
     *
     * @param values the input parameters
     * @return the result of the function application
     */
    String apply(String[] values);

}
