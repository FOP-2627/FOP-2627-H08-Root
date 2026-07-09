package h08.implementations.classes;

import h08.interfaces.MyStringBiFunction;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired("H8.3.2")
public class Concat implements MyStringBiFunction {
    @Override
    public String apply(String x, String y) {
        return x + y;
    }
}
