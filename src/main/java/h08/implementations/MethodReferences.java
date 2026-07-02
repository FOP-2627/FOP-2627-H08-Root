package h08.implementations;

import h08.functions.MyStringArrayFunction;
import h08.functions.MyStringBiFunction;
import h08.functions.MyStringFunction;
import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentCreationRequired;

public final class MethodReferences {

    @DoNotTouch
    private MethodReferences() {
        // do not instantiate helper class
        throw new UnsupportedOperationException("do not instantiate helper class");
    }

    @StudentCreationRequired("H8.2.2")
    public static MyStringFunction heading() {
        return Methods::heading;
    }

    @StudentCreationRequired("H8.2.3")
    public static MyStringFunction bold() {
        return Methods::bold;
    }

    @StudentCreationRequired("H8.3.2")
    public static MyStringBiFunction concat() {
        return Methods::concat;
    }

    @StudentCreationRequired("H8.3.3")
    public static MyStringBiFunction replace() {
        return Methods::replace;
    }

    @StudentCreationRequired("H8.4.2")
    public static MyStringArrayFunction acronym() {
        return Methods::acronym;
    }

    @StudentCreationRequired("H8.4.3")
    public static MyStringArrayFunction join() {
        return Methods::join;
    }
}
