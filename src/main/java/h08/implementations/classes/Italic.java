package h08.implementations.classes;

import h08.interfaces.MyStringFunction;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired("H8.2.4")
public class Italic implements MyStringFunction {

    /**
     * Formats the input string as italic Markdown text.
     *
     * @param text the text to format
     * @return the italic formatted text
     */
    @Override
    public String apply(String text) {
        return "*" + text + "*";
    }
}
