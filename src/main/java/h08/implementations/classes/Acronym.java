package h08.implementations.classes;

import h08.interfaces.MyStringVariadicFunction;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@SuppressWarnings({"DuplicatedCode"})
@StudentCreationRequired("H8.4.2")
public class Acronym implements MyStringVariadicFunction {

    /**
     * Builds an acronym from capitalized words.
     *
     * @param words the input words
     * @return the acronym formed from the initial letters of capitalized words
     */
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
