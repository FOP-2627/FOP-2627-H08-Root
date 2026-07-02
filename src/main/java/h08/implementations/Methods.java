package h08.implementations;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

@SuppressWarnings("DuplicatedCode")
public final class Methods {

    @DoNotTouch
    private Methods() {
        // do not instantiate helper class
        throw new UnsupportedOperationException("do not instantiate helper class");
    }

    /**
     * Creates a Markdown header from the input string
     *
     * @param text the text to be converted to a header
     * @return the text formatted as a Markdown header (# text)
     */
    @StudentImplementationRequired("H8.2.2")
    public static String heading(String text) {
        return "# " + text;
    }

    /**
     * Creates a Markdown bold text from the input string
     *
     * @param text the text to be made bold
     * @return the text formatted as bold (**text**)
     */
    @StudentImplementationRequired("H8.2.3")
    public static String bold(String text) {
        return "**" + text + "**";
    }

    /**
     * Concatenates two strings
     *
     * @param x first string
     * @param y second string
     * @return x + y
     */
    @StudentImplementationRequired("H8.3.2")
    public static String concat(String x, String y) {
        return x + y;
    }

    /**
     * Replaces occurrences of a substring in a string
     *
     * @param text        the original text
     * @param replacement the replacement text (not used in this signature, but for method reference pattern)
     * @return the modified text
     */
    @StudentImplementationRequired("H8.3.3")
    public static String replaceSpaces(String text, String replacement) {
        return text.replace(" ", replacement);
    }

    /**
     * Creates an acronym from an array of strings
     *
     * @param words the input words
     * @return the acronym formed from first letters of each word
     */
    @StudentImplementationRequired("H8.4.2")
    public static String acronym(String[] words) {
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            if (word.isEmpty()) continue;
            char c = word.charAt(0);
            if (c >= 'A' && c <= 'Z') sb.append(c);
        }
        return sb.toString();
    }

    /**
     * Joins strings with a separator
     *
     * @param words the input words
     * @return the words joined with spaces
     */
    @StudentImplementationRequired("H8.4.3")
    public static String joinWithSpaces(String[] words) {
        return String.join(" ", words);
    }
}
