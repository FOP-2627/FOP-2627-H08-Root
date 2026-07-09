package h08.implementations;

import h08.interfaces.MyStringVariadicFunction;
import h08.interfaces.MyStringBiFunction;
import h08.interfaces.MyStringFunction;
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
    public static MyStringBiFunction replaceSpaces() {
        return Methods::replaceSpaces;
    }

    @StudentCreationRequired("H8.4.2")
    public static MyStringVariadicFunction acronym() {
        return Methods::acronym;
    }

    @StudentCreationRequired("H8.4.3")
    public static MyStringVariadicFunction joinWithSpaces() {
        return Methods::joinWithSpaces;
    }
}
