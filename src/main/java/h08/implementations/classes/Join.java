package h08.implementations.classes;

import h08.functions.MyStringArrayFunction;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired("H8.4.4")
public class Join implements MyStringArrayFunction {

    @Override
    public String apply(String[] values) {
        return String.join(" ", values);
    }
}
