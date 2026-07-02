package h08.implementations;

import h08.functions.MyStringArrayFunction;
import h08.functions.MyStringBiFunction;
import h08.functions.MyStringFunction;
import h08.functions.MyStringSupplier;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

@SuppressWarnings({"CodeBlock2Expr", "unused", "JavaExistingMethodCanBeUsed"})
public final class Lambdas {

    @DoNotTouch
    private Lambdas() {
        // do not instantiate helper class
        throw new UnsupportedOperationException("do not instantiate helper class");
    }

    @StudentImplementationRequired("H8.1.2")
    public static MyStringSupplier hello() {
        return () -> "Hello World";
    }

    @StudentImplementationRequired("H8.2.2")
    public static MyStringFunction header() {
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
    public static MyStringBiFunction replace() {
        return (String text, String replacement) -> {
            return text.replace("OLD", replacement);
        };
    }

    @StudentImplementationRequired("H8.4.2")
    public static MyStringArrayFunction acronym() {
        return (String[] words) -> {
            StringBuilder sb = new StringBuilder();
            for (String word : words) {
                if (!word.isEmpty()) {
                    sb.append(word.charAt(0));
                }
            }
            return sb.toString();
        };
    }

    @StudentImplementationRequired("H8.4.3")
    public static MyStringArrayFunction join() {
        return (String[] words) -> {
            return String.join(" ", words);
        };
    }
}
