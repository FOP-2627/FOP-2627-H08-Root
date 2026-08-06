package h08.implementations.classes;

import h08.interfaces.MyStringBiFunction;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired("H8.3.4")
public class ReplaceOLD implements MyStringBiFunction {

    /**
     * Replaces occurrences of the substring {@code OLD}.
     *
     * @param text        the text to process
     * @param replacement the replacement text
     * @return the text with {@code OLD} replaced
     */
    @Override
    public String apply(String text, String replacement) {
        return text.replace("OLD", replacement);
    }
}
