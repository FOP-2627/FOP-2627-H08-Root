package h08.implementations.classes;

import h08.interfaces.MyStringVariadicFunction;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@SuppressWarnings({"JavaExistingMethodCanBeUsed", "DuplicatedCode"})
@StudentCreationRequired("H8.4.2")
public class Acronym implements MyStringVariadicFunction {
    @Override
    public String apply(String[] words) {
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            if (word.isEmpty()) continue;
            char c = word.charAt(0);
            if (c >= 'A' && c <= 'Z') sb.append(c);
        }
        return sb.toString();
    }
}
