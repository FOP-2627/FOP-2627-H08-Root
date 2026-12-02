package h08.implementations.classes;

import h08.interfaces.MyStringVariadicFunction;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired("H8.4.3")
public class JoinWithSpaces implements MyStringVariadicFunction {

    /**
     * Joins the input strings with spaces.
     *
     * @param values the strings to join
     * @return the joined string
     */
    @Override
    public String apply(String[] values) {
        return String.join(" ", values);
    }
}
