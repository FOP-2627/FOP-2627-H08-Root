package h08.implementations.classes;

import h08.interfaces.MyStringVariadicFunction;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired("H8.4.4")
public class JoinWithSpaces implements MyStringVariadicFunction {

    @Override
    public String apply(String[] values) {
        return String.join(" ", values);
    }
}
