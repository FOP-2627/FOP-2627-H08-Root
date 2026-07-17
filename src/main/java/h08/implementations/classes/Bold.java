package h08.implementations.classes;

import h08.interfaces.MyStringFunction;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@StudentCreationRequired("H8.2.3")
public class Bold implements MyStringFunction {

    /**
     * Formats the input string as bold Markdown text.
     *
     * @param text the text to format
     * @return the bold formatted text
     */
    @Override
    public String apply(String text) {
        return "**" + text + "**";
    }
}
