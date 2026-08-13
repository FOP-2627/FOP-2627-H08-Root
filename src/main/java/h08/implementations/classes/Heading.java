package h08.implementations.classes;

import h08.interfaces.MyStringFunction;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

@SuppressWarnings("JavaExistingMethodCanBeUsed")
@StudentCreationRequired("H8.2.2")
public class Heading implements MyStringFunction {

    /**
     * Creates a Markdown heading from the input string.
     * A Markdown heading is a string that starts with a hash symbol (#) followed by a space and the heading text.
     *
     * @param text the text to be converted to a heading
     * @return the text formatted as a Markdown heading (# text)
     */
    @Override
    public String apply(String text) {
        if (text.startsWith("#")) return "#" + text;
        return "# " + text;
    }
}
