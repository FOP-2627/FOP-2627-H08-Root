package h08.implementations;

import h08.interfaces.MyStringBiFunction;
import h08.interfaces.MyStringFunction;
import h08.interfaces.MyStringVariadicFunction;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

public final class MethodReferences {

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    @DoNotTouch
    private MethodReferences() {
        // do not instantiate helper class
        throw new UnsupportedOperationException("do not instantiate helper class");
    }

    /**
     * Returns a function that creates a Markdown heading from the input string.
     * A Markdown heading is a string that starts with a hash symbol (#) followed by a space and the heading text.
     *
     * @return function that formats the text as a Markdown heading (# text)
     */
    @StudentCreationRequired("H8.2.2")
    public static MyStringFunction heading() {
        return Methods::heading;
    }

    /**
     * Returns a function that creates bold Markdown text from the input string.
     *
     * @return function that formats the text as bold (**text**)
     */
    @StudentCreationRequired("H8.2.3")
    public static MyStringFunction bold() {
        return Methods::bold;
    }

    /**
     * Returns a binary function that concatenates two strings.
     *
     * @return function that concatenates its two inputs
     */
    @StudentCreationRequired("H8.3.2")
    public static MyStringBiFunction concat() {
        return Methods::concat;
    }

    /**
     * Returns a binary function that replaces occurrences of the substring "OLD".
     *
     * @return function that replaces {@code OLD} in the input text
     */
    @StudentCreationRequired("H8.3.3")
    public static MyStringBiFunction replaceOLD() {
        return Methods::replaceOLD;
    }

    /**
     * Returns a variadic function that creates an acronym from an array of strings using title case.
     *
     * @return function that forms an acronym from the first letters of capitalized words
     */
    @StudentCreationRequired("H8.4.2")
    public static MyStringVariadicFunction acronym() {
        return Methods::acronym;
    }

    /**
     * Returns a variadic function that joins strings with spaces.
     *
     * @return function that joins the input strings with spaces
     */
    @StudentCreationRequired("H8.4.3")
    public static MyStringVariadicFunction joinWithSpaces() {
        return Methods::joinWithSpaces;
    }
}
