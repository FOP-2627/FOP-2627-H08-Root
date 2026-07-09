package h08.implementations;

import h08.interfaces.MyStringVariadicFunction;
import h08.interfaces.MyStringBiFunction;
import h08.interfaces.MyStringFunction;
import h08.interfaces.MyStringSupplier;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

@SuppressWarnings({"CodeBlock2Expr", "unused", "JavaExistingMethodCanBeUsed", "DuplicatedCode"})
public final class LambdaFactory {

    @DoNotTouch
    private LambdaFactory() {
        // do not instantiate helper class
        throw new UnsupportedOperationException("do not instantiate helper class");
    }

    @StudentImplementationRequired("H8.1.2")
    public static MyStringSupplier hello() {
        return () -> "Hello";
    }

    @StudentImplementationRequired("H8.1.2")
    public static MyStringSupplier world() {
        return () -> "World";
    }

    @StudentImplementationRequired("H8.2.2")
    public static MyStringFunction heading() {
        return text -> "# " + text;
    }

    @StudentImplementationRequired("H8.2.3")
    public static MyStringFunction bold() {
        return text -> "**" + text + "**";
    }

    @StudentImplementationRequired("H8.3.2")
    public static MyStringBiFunction concat() {
        return (String x, String y) -> {
            return x + y;
        };
    }

    @StudentImplementationRequired("H8.3.3")
    public static MyStringBiFunction replace(String target) {
        return (String text, String replacement) -> {
            return text.replace(target, replacement);
        };
    }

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

    @StudentImplementationRequired("H8.4.3")
    public static MyStringVariadicFunction join(String delimiter) {
        return (String[] words) -> {
            return String.join(delimiter, words);
        };
    }
}
