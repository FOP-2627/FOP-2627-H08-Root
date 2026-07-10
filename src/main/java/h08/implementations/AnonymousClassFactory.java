package h08.implementations;

import h08.interfaces.MyStringBiFunction;
import h08.interfaces.MyStringFunction;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

@SuppressWarnings({"Convert2Lambda", "unused"})
public final class AnonymousClassFactory {

    @DoNotTouch
    private AnonymousClassFactory() {
        // do not instantiate helper class
        throw new UnsupportedOperationException("do not instantiate helper class");
    }

    @StudentImplementationRequired("H8.2.2")
    public static MyStringFunction heading() {
        return new MyStringFunction() {
            @Override
            public String apply(String text) {
                return "# " + text;
            }
        };
    }

    @StudentImplementationRequired("H8.2.3")
    public static MyStringFunction bold() {
        return new MyStringFunction() {
            @Override
            public String apply(String text) {
                return "**" + text + "**";
            }
        };
    }

    @StudentImplementationRequired("H8.3.2")
    public static MyStringBiFunction concat() {
        return new MyStringBiFunction() {
            @Override
            public String apply(String x, String y) {
                return x + y;
            }
        };
    }

    @StudentImplementationRequired("H8.3.4")
    public static MyStringBiFunction replace(String target) {
        return new MyStringBiFunction() {
            @Override
            public String apply(String text, String replacement) {
                return text.replace(target, replacement);
            }
        };
    }
}
