package h08.implementations.classes;

import h08.interfaces.MyStringFunction;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired("H8.2.2")
public class Heading implements MyStringFunction {

    @Override
    public String apply(String text) {
        return "# " + text;
    }
}
