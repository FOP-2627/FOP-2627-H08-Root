package h08.implementations.classes;

import h08.functions.MyStringArrayFunction;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired("H8.4.2")
public class Acronym implements MyStringArrayFunction {
    @Override
    public String apply(String[] values) {
        StringBuilder sb = new StringBuilder();
        for (String value : values) {
            if (!value.isEmpty()) {
                sb.append(value.charAt(0));
            }
        }
        return sb.toString();
    }
}
