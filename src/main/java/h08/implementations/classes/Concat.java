package h08.implementations.classes;

import h08.interfaces.MyStringBiFunction;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired("H8.3.2")
public class Concat implements MyStringBiFunction {
    
    /**
     * Concatenates the two input strings.
     *
     * @param x the first string
     * @param y the second string
     * @return {@code x + y}
     */
    @Override
    public String apply(String x, String y) {
        return x + y;
    }
}
