package h08.implementations.classes;

import h08.interfaces.MyStringBiFunction;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired("H8.3.4")
public class ReplaceSpaces implements MyStringBiFunction {

    @Override
    public String apply(String text, String replacement) {
        return text.replace(" ", replacement);
    }
}
