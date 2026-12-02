package h08.implementations;

import h08.interfaces.MyStringBiFunction;
import h08.interfaces.MyStringFunction;
import h08.interfaces.MyStringVariadicFunction;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

@SuppressWarnings({"Convert2Lambda", "unused"})
public final class AnonymousClassFactory {

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    @DoNotTouch
    private AnonymousClassFactory() {
        // do not instantiate helper class
        throw new UnsupportedOperationException("do not instantiate helper class");
    }

    /**
     * Returns a function that creates a Markdown heading from the input string.
     * A Markdown heading is a string that starts with a hash symbol (#) followed by a space and the heading text.
     *
     * @return function that formats the text as a Markdown heading (# text)
     */
    @StudentImplementationRequired("H8.2.2")
    public static MyStringFunction heading() {
        return new MyStringFunction() {
            @Override
            public String apply(String text) {
                if (text.startsWith("#")) return "#" + text;
                return "# " + text;
            }
        };
    }

    /**
     * Returns a binary function that concatenates two strings.
     *
     * @return function that concatenates its two inputs
     */
    @StudentImplementationRequired("H8.3.2")
    public static MyStringBiFunction concat() {
        return new MyStringBiFunction() {
            @Override
            public String apply(String x, String y) {
                return x + y;
            }
        };
    }

    /**
     * Returns a binary function that replaces occurrences of a target substring.
     *
     * @param target the substring to replace
     * @return function that replaces {@code target} in the input text
     */
    @StudentImplementationRequired("H8.3.4")
    public static MyStringBiFunction replace(String target) {
        return new MyStringBiFunction() {
            @Override
            public String apply(String text, String replacement) {
                return text.replace(target, replacement);
            }
        };
    }

    /**
     * Returns a variadic function that joins strings with the given delimiter.
     *
     * @param delimiter the string used between elements
     * @return function that joins the input strings with {@code delimiter}
     */
    @StudentImplementationRequired("H8.4.4")
    public static MyStringVariadicFunction join(String delimiter) {
        return new MyStringVariadicFunction() {
            @Override
            public String apply(String[] words) {
                return String.join(delimiter, words);
            }
        };
    }
}
