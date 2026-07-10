package h08.implementations.classes;

import h08.interfaces.MyStringBiFunction;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired("H8.3.4")
public class ReplaceOLD implements MyStringBiFunction {

    @Override
    public String apply(String text, String replacement) {
        return text.replace("OLD", replacement);
    }
}
