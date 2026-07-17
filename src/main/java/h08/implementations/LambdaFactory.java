package h08.implementations;

import h08.interfaces.MyStringVariadicFunction;
import h08.interfaces.MyStringBiFunction;
import h08.interfaces.MyStringFunction;
import h08.interfaces.MyStringSupplier;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

@SuppressWarnings({"CodeBlock2Expr", "unused", "JavaExistingMethodCanBeUsed", "DuplicatedCode"})
public final class LambdaFactory {

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    @DoNotTouch
    private LambdaFactory() {
        // do not instantiate helper class
        throw new UnsupportedOperationException("do not instantiate helper class");
    }

    /**
     * Returns a supplier that provides the greeting string.
     *
     * @return supplier that produces {@code "Hello World!"}
     */
    @StudentImplementationRequired("H8.1.2")
    public static MyStringSupplier helloWorld() {
        return () -> "Hello World!";
    }

    /**
     * Returns a function that creates a Markdown heading from the input string.
     * A Markdown heading is a string that starts with a hash symbol (#) followed by a space and the heading text.
     *
     * @return function that formats the text as a Markdown heading (# text)
     */
    @StudentImplementationRequired("H8.2.2")
    public static MyStringFunction heading() {
        return text -> "# " + text;
    }

    /**
     * Returns a function that creates bold Markdown text from the input string.
     *
     * @return function that formats the text as bold (**text**)
     */
    @StudentImplementationRequired("H8.2.3")
    public static MyStringFunction bold() {
        return text -> "**" + text + "**";
    }

    /**
     * Returns a binary function that concatenates two strings.
     *
     * @return function that concatenates its two inputs
     */
    @StudentImplementationRequired("H8.3.2")
    public static MyStringBiFunction concat() {
        return (String x, String y) -> {
            return x + y;
        };
    }

    /**
     * Returns a binary function that replaces occurrences of the target substring.
     *
     * @param target the substring to replace
     * @return function that replaces {@code target} in the input text
     */
    @StudentImplementationRequired("H8.3.4")
    public static MyStringBiFunction replace(String target) {
        return (String text, String replacement) -> {
            return text.replace(target, replacement);
        };
    }

    /**
     * Returns a variadic function that creates an acronym from an array of strings using title case.
     *
     * @return function that forms an acronym from the first letters of capitalized words
     */
    @StudentImplementationRequired("H8.4.2")
    public static MyStringVariadicFunction acronym() {
        return (String[] words) -> {
            StringBuilder sb = new StringBuilder();
            for (String word : words) {
                if (word.isEmpty()) continue;
                char c = word.charAt(0);
                if (c >= 'A' && c <= 'Z') sb.append(c);
            }
            return sb.toString();
        };
    }

    /**
     * Returns a variadic function that joins strings with the given delimiter.
     *
     * @param delimiter the string used between elements
     * @return function that joins the input strings with {@code delimiter}
     */
    @StudentImplementationRequired("H8.4.3")
    public static MyStringVariadicFunction join(String delimiter) {
        return (String[] words) -> {
            return String.join(delimiter, words);
        };
    }
}
