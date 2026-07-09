package h08.interfaces;

import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

/**
 * A functional interface representing n-ary (variadic) String[] -> String functions.
 */
@StudentCreationRequired("H8.4.1")
@FunctionalInterface
public interface MyStringVariadicFunction {

    /**
     * Applies this n-ary (variadic) function to the input parameters
     *
     * @param values the input parameters
     * @return the result of the function application
     */
    String apply(String[] values);

}
